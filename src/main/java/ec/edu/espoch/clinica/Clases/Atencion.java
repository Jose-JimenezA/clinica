package ec.edu.espoch.clinica.Clases;

import ec.edu.espoch.clinica.Enumeraciones.EstadoAtencion;
import ec.edu.espoch.clinica.Enumeraciones.Prioridad;

public class Atencion {
    // Atributos
    private String idAtencion;
    private String nombrePaciente;
    private Prioridad prioridad;
    private EstadoAtencion estado;
    private Procedimiento[] procedimientos;
    private int procCount;
    private String[] indicaciones;
    private int indicCount;
    private EventoClinico[] historialEventos;
    private int eventCount;
    private double costoTotal;
    private double costoConCobertura;
    private boolean coberturaAplicada;
    private String motivoCancelacion; 

    // Constructor
    public Atencion(String idAtencion, String nombrePaciente, String horaRegistro) 
    {
        this.idAtencion = idAtencion;
        this.nombrePaciente = nombrePaciente;
        this.estado = EstadoAtencion.REGISTRADA;   
        this.procedimientos = new Procedimiento[10];
        this.indicaciones = new String[10];
        this.historialEventos = new EventoClinico[20];
        this.procCount = 0;
        this.indicCount = 0;
        this.eventCount = 0;
        this.coberturaAplicada = false;

        registrarEvento(horaRegistro, "Registro de llegada", "Paciente " + nombrePaciente + " registrado.");
    }

    public void cambiarEstado(EstadoAtencion nuevoEstado, String motivo, String hora) 
    {
        if (nuevoEstado == EstadoAtencion.ALTA_EMITIDA && this.estado != EstadoAtencion.LISTA_PARA_ALTA) 
        {
            System.out.println("No esta para alta ");
        }
        if (nuevoEstado == EstadoAtencion.CANCELADA) 
        {
            if (this.estado != EstadoAtencion.REGISTRADA && this.estado != EstadoAtencion.ENTRIAJE) {
            }
            if (motivo == null || motivo.trim().isEmpty()) {
                throw new IllegalArgumentException("El motivo de cancelación es obligatorio");
            }
            this.motivoCancelacion = motivo;
        }

        // condicion de alta 
        if (nuevoEstado == EstadoAtencion.LISTA_PARA_ALTA) {
             calcularCostos();
        }

        registrarEvento(hora, "Cambio de Estado", "De " + this.estado + " a " + nuevoEstado);
        this.estado = nuevoEstado;
    }

    // seguro
    public void aplicarCobertura(double porcentajeCobertura, String hora)
    {
        if (this.coberturaAplicada) 
        {
            throw new IllegalStateException("La cobertura ya fue aplicada a esta Atencion.");
        }
        if (this.costoTotal == 0)
        {
            calcularCostos();
        }

        double descuento = this.costoTotal * (porcentajeCobertura / 100.0);
        this.costoConCobertura = this.costoTotal - descuento;
        this.coberturaAplicada = true;
        registrarEvento(hora, "Aplicacion de Cobertura", "Se aplico " + porcentajeCobertura + " de cobertura");
    }
     
    public void añadirIndicacion(String indicacion, String hora) 
    {
        if (this.estado == EstadoAtencion.EN_ATENCION && indicacion.toLowerCase().contains("dosis")) {
             System.out.println("No se puede cambiar dosis"+ EstadoAtencion.EN_ATENCION );
        }
        if (indicCount < indicaciones.length) {
            this.indicaciones[indicCount++] = indicacion;
        }

        if (indicacion.toLowerCase().contains("alergia")) {
            registrarEvento(hora, "Alerta Clinica", "ALERGIA REGISTRADA " + indicacion);
        }
    }
    
    public void añadirProcedimiento(Procedimiento proc)
    {
        if (procCount < procedimientos.length) {
            this.procedimientos[procCount++] = proc;
        }
    }
    
    private void registrarEvento(String hora, String tipo, String descripcion) 
    {
        if (eventCount < historialEventos.length) {
            this.historialEventos[eventCount++] = new EventoClinico(hora, tipo, descripcion);
        }
    }

    private void calcularCostos()
    {
        double total = 0;
        for (int i = 0; i < procCount; i++)
        {
            total = total+procedimientos[i].getCosto();
        }
        this.costoTotal = total;
        this.costoConCobertura = this.costoTotal;
    }

    // Métodos 
    public String getIdAtencion()
    {
        return idAtencion; 
    }
    public EstadoAtencion getEstado()
    { 
        return estado; 
    }
    public double getCostoTotal()
    { 
        return costoTotal; 
    }
    public double getCostoConCobertura() 
    { 
        return costoConCobertura; 
    }
    public String getMotivoCancelacion()
    {
        return motivoCancelacion;
    }
    public EventoClinico[] getHistorialEventos() 
    { 
        return historialEventos; 
    }
    public int getEventCount()
    { 
        return eventCount;
    }
    public void setPrioridad(Prioridad prioridad, String hora) 
    {
        this.prioridad = prioridad;
        registrarEvento(hora, "Asignacion de Prioridad", "Prioridad asignada: " + prioridad);
    }
}