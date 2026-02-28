package pe.idat.ms_auto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.idat.ms_auto.model.Auto;
import pe.idat.ms_auto.repository.AutoRepository;

import java.util.List;

@RestController
@RequestMapping("/autos")
public class AutoController {

    @Autowired
    private AutoRepository autoRepository;

    @GetMapping
    public List<Auto> listarAutos() {
        return autoRepository.findAll();
    }

    @PostMapping
    public Auto guardarAuto(@RequestBody Auto auto) {
        return autoRepository.save(auto);
    }

    @PutMapping("/{id}")
    public Auto actualizar(@PathVariable Long id, @RequestBody Auto auto) {
        auto.setId(id);
        return autoRepository.save(auto);
    }
    @GetMapping("/{id}")
    public Auto obtenerPorId(@PathVariable Long id) {
        return autoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        autoRepository.deleteById(id);
    }
}