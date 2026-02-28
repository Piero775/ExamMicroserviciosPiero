package pe.idat.ms_alquiler.dto;

import pe.idat.ms_alquiler.model.Alquiler;

public class AlquilerResponseDTO {

    private Alquiler alquiler;
    private AutoDTO auto;

    public AlquilerResponseDTO(Alquiler alquiler, AutoDTO auto) {
        this.alquiler = alquiler;
        this.auto = auto;
    }

    public Alquiler getAlquiler() {
        return alquiler;
    }

    public AutoDTO getAuto() {
        return auto;
    }
}