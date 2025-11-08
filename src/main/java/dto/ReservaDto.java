package dto;

public class ReservaDto {
    private String tituloEvento;
    private String fechaEvento;
    private String nombresUsuario;
    private String apellidosUsuario;
    private String emailUsuario;
    private String nombreTicket;
    private int cantidad;

    public ReservaDto() {
    }

    public ReservaDto(String tituloEvento, String fechaEvento, String nombresUsuario, String apellidosUsuario,
                      String emailUsuario, String nombreTicket, int cantidad) {
        this.tituloEvento = tituloEvento;
        this.fechaEvento = fechaEvento;
        this.nombresUsuario = nombresUsuario;
        this.apellidosUsuario = apellidosUsuario;
        this.emailUsuario = emailUsuario;
        this.nombreTicket = nombreTicket;
        this.cantidad = cantidad;
    }

    public String getTituloEvento() {
        return tituloEvento;
    }

    public void setTituloEvento(String tituloEvento) {
        this.tituloEvento = tituloEvento;
    }

    public String getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(String fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public String getNombresUsuario() {
        return nombresUsuario;
    }

    public void setNombresUsuario(String nombresUsuario) {
        this.nombresUsuario = nombresUsuario;
    }

    public String getApellidosUsuario() {
        return apellidosUsuario;
    }

    public void setApellidosUsuario(String apellidosUsuario) {
        this.apellidosUsuario = apellidosUsuario;
    }

    public String getEmailUsuario() {
        return emailUsuario;
    }

    public void setEmailUsuario(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    public String getNombreTicket() {
        return nombreTicket;
    }

    public void setNombreTicket(String nombreTicket) {
        this.nombreTicket = nombreTicket;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
