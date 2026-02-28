package pe.idat.ms_alquiler.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import pe.idat.ms_alquiler.dto.AlquilerResponseDTO;
import pe.idat.ms_alquiler.dto.AutoDTO;
import pe.idat.ms_alquiler.model.Alquiler;
import pe.idat.ms_alquiler.repository.AlquilerRepository;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/alquileres")
public class AlquilerController {

    @Autowired
    private AlquilerRepository alquilerRepository;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping
    public List<AlquilerResponseDTO> listar() {

        List<Alquiler> alquileres = alquilerRepository.findAll();

        return alquileres.stream().map(alquiler -> {

            AutoDTO auto = restTemplate.getForObject(
                    "http://localhost:8081/autos/" + alquiler.getAutoId(),
                    AutoDTO.class
            );

            return new AlquilerResponseDTO(alquiler, auto);

        }).collect(Collectors.toList());
    }

    @PostMapping
    public Alquiler guardar(@RequestBody Alquiler alquiler) {
        return alquilerRepository.save(alquiler);
    }

    @GetMapping("/{id}")
    public Alquiler buscar(@PathVariable Long id) {
        return alquilerRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        alquilerRepository.deleteById(id);
    }
}