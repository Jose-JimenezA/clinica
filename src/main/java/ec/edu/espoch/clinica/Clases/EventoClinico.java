package ec.edu.espoch.clinica.Clases;
public class EventoClinico {
    private String hora;
    private String tipo;
    private String descripcion;

    public EventoClinico(String hora, String tipo, String descripcion) 
    {
        this.hora = hora;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    @Override
    public String toString() 
    {
        return hora +""+  tipo  +""+ descripcion;
    }
}