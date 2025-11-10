package ec.edu.espoch.clinica;

import ec.edu.espoch.clinica.Clases.Atencion;
import ec.edu.espoch.clinica.Clases.Insumo;
import ec.edu.espoch.clinica.Clases.Procedimiento;
import ec.edu.espoch.clinica.Enumeraciones.EstadoAtencion;
import ec.edu.espoch.clinica.Enumeraciones.Prioridad;
import ec.edu.espoch.clinica.Enumeraciones.TipoProcedimiento;

public class Clinica {
    
    // Insumos 
    private static Insumo insumoGasas = new Insumo("Gasas 10u", 30, 10, "unidades");
    private static Insumo insumoClorhexidina = new Insumo("Clorhexidina 500 ml", 5, 10, "ml"); 
    
    public static void main(String[] args) {
        System.out.println("Hospital");
        simularCasoPaulo();
        System.out.println(" ");
        simularCasoMarcos();
        System.out.println(" ");
        simularCasoClara();
        System.out.println("Reporte ");
        System.out.println("Gasas: " + insumoGasas.getStockActual() + " " + insumoGasas.getUnidadMedida());
        System.out.println("Clorhexidina: " + insumoClorhexidina.getStockActual() + " " + insumoClorhexidina.getUnidadMedida());
    }

    //Metodo

    private static void simularCasoPaulo() {
        String idPaulo = "AT-001";
        String pacientePaulo = "Paulo";
        double coberturaPaulo = 70.44;
        
        System.out.println( pacientePaulo + " Dolor Toracico");
        Atencion atencionPaulo = new Atencion(idPaulo, pacientePaulo, "00:05");
        System.out.println("Paciente registrado Estado " + atencionPaulo.getEstado());

        // 2. Lucas 
        atencionPaulo.setPrioridad(Prioridad.ROJO, "00:12");
        atencionPaulo.cambiarEstado(EstadoAtencion.ENTRIAJE, null, "00:12");
        atencionPaulo.cambiarEstado(EstadoAtencion.EN_ATENCION, null, "00:12"); 
        System.out.println("completo estado-> " + atencionPaulo.getEstado());
        Procedimiento ecg = new Procedimiento(TipoProcedimiento.ECG, "P-101", 80.00);
        Procedimiento lab = new Procedimiento(TipoProcedimiento.LABORATORIO, "L-205", 150.00);
        atencionPaulo.añadirProcedimiento(ecg);
        atencionPaulo.añadirProcedimiento(lab);
        atencionPaulo.añadirIndicacion("Alergia a algo", "00:35");
        ecg.cargarResultados("Ritmo good");
        lab.cargarResultados("10 de 10");
        atencionPaulo.cambiarEstado(EstadoAtencion.LISTA_PARA_ALTA, null, "00:50");
        System.out.println("Resultados cargados estado " + atencionPaulo.getEstado());
        System.out.println("Costo Total sin cobertura " + String.format(" ", atencionPaulo.getCostoTotal()));
        atencionPaulo.aplicarCobertura(coberturaPaulo, "00:50"); 
        System.out.println("Costo Final" + String.format(" ", atencionPaulo.getCostoConCobertura()));
        atencionPaulo.cambiarEstado(EstadoAtencion.ALTA_EMITIDA, null, "00:50");
        System.out.println("Alta Estado: " + atencionPaulo.getEstado());

        System.out.println("atencion Paulo ");
        for(int i = 0; i < atencionPaulo.getEventCount(); i++) 
        {
            System.out.println(atencionPaulo.getHistorialEventos()[i]);
        }
    }
    
    private static void simularCasoMarcos() {
        String idMarcos = "02";
        String pacienteMarcos = "Marcos";
        
        System.out.println( pacienteMarcos + " curacion de Herida");
        Atencion atencionMarcos = new Atencion(idMarcos, pacienteMarcos, "01:00");
        
        //gestión de insumos
        System.out.println("Gasas: " + insumoGasas.getStockActual());
        insumoGasas.usar(5);
        System.out.println("Se uso 5 " + insumoGasas.getNombre() + " Stock actual: " + insumoGasas.getStockActual());
        System.out.println("Clorhexidina: " + insumoClorhexidina.getStockActual());

        // insumo
        int cantidadAReponer = 10;
        String eventoReposicion = insumoClorhexidina.reponer(cantidadAReponer);
        System.out.println("Farmacia registra reposicion (02:00): " + eventoReposicion);
        System.out.println("Clorhexidina: " + insumoClorhexidina.getStockActual());
        atencionMarcos.cambiarEstado(EstadoAtencion.LISTA_PARA_ALTA, null, "02:30");
        atencionMarcos.cambiarEstado(EstadoAtencion.ALTA_EMITIDA, null, "02:30");
        System.out.println(" Atencion de Marcos finalizada  estado: " + atencionMarcos.getEstado());
    }

    private static void simularCasoClara() {
        String idClara = "AT-003";
        String pacienteClara = "Hijo de Clara";
        String motivoCancel = "Desistimiento de la familia"; 
        System.out.println("cancelacion"+pacienteClara);
        Atencion atencionClara = new Atencion(idClara, pacienteClara, "02:05");
        System.out.println("Paciente registrado estado: " + atencionClara.getEstado());
        atencionClara.cambiarEstado(EstadoAtencion.CANCELADA, motivoCancel, "02:05");
        System.out.println("Atencion cancelada Estado: " + atencionClara.getEstado());
        System.out.println("Motivo registrado " + atencionClara.getMotivoCancelacion());
        System.out.println("fallido");
        Atencion atencionFalla = new Atencion("AT-004", "Paciente Error", "02:10");
        atencionFalla.cambiarEstado(EstadoAtencion.ENTRIAJE, null, "02:15");
        atencionFalla.cambiarEstado(EstadoAtencion.EN_ATENCION, null, "02:20"); 
        System.out.println("Intento de cancelar " + atencionFalla.getEstado());
        //ecepcion 
        atencionFalla.cambiarEstado(EstadoAtencion.CANCELADA, "Motivo", "02:25"); 
    }
}