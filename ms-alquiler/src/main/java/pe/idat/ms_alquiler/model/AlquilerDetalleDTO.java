package pe.idat.ms_alquiler.model;

public class AlquilerDetalleDTO {

    private Long id;
    private String cliente;
    private int dias;
    private Auto auto;

    public AlquilerDetalleDTO() {}

    public AlquilerDetalleDTO(Long id, String cliente, int dias, Auto auto) {
        this.id = id;
        this.cliente = cliente;
        this.dias = dias;
        this.auto = auto;
    }

    public Long getId() { return id; }
    public String getCliente() { return cliente; }
    public int getDias() { return dias; }
    public Auto getAuto() { return auto; }

    public void setId(Long id) { this.id = id; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public void setDias(int dias) { this.dias = dias; }
    public void setAuto(Auto auto) { this.auto = auto; }
}