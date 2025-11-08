package dto;

public class TicketDto {
    private String tituloEvento;
    private String descripcionEvento;
    private String fechaEvento;
    private String lugarEvento;
    private String nombreTicket;
    private double precio;
    private int cupoDisponible;

    public TicketDto() {
    }

    public TicketDto(String tituloEvento, String descripcionEvento, String fechaEvento, String lugarEvento,
                     String nombreTicket, double precio, int cupoDisponible) {
        this.tituloEvento = tituloEvento;
        this.descripcionEvento = descripcionEvento;
        this.fechaEvento = fechaEvento;
        this.lugarEvento = lugarEvento;
        this.nombreTicket = nombreTicket;
        this.precio = precio;
        this.cupoDisponible = cupoDisponible;
    }

    public String getTituloEvento() {
        return tituloEvento;
    }

    public void setTituloEvento(String tituloEvento) {
        this.tituloEvento = tituloEvento;
    }

    public String getDescripcionEvento() {
        return descripcionEvento;
    }

    public void setDescripcionEvento(String descripcionEvento) {
        this.descripcionEvento = descripcionEvento;
    }

    public String getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(String fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public String getLugarEvento() {
        return lugarEvento;
    }

    public void setLugarEvento(String lugarEvento) {
        this.lugarEvento = lugarEvento;
    }

    public String getNombreTicket() {
        return nombreTicket;
    }

    public void setNombreTicket(String nombreTicket) {
        this.nombreTicket = nombreTicket;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCupoDisponible() {
        return cupoDisponible;
    }

    public void setCupoDisponible(int cupoDisponible) {
        this.cupoDisponible = cupoDisponible;
    }
}