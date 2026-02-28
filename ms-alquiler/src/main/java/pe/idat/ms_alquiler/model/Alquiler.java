package pe.idat.ms_alquiler.model;

import jakarta.persistence.*;

@Entity
@Table(name = "alquileres")
public class Alquiler {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long autoId;
    private String cliente;
    private int dias;

    public Alquiler() {}

    public Alquiler(Long id, Long autoId, String cliente, int dias) {
        this.id = id;
        this.autoId = autoId;
        this.cliente = cliente;
        this.dias = dias;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getAutoId() { return autoId; }
    public void setAutoId(Long autoId) { this.autoId = autoId; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public int getDias() { return dias; }
    public void setDias(int dias) { this.dias = dias; }
}