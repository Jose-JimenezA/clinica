package ec.edu.espoch.clinica.Clases;

import ec.edu.espoch.clinica.Enumeraciones.TipoProcedimiento;

public class Procedimiento {
    private TipoProcedimiento tipo;
    private String codigo;
    private double costo;
    private String resultados;

    public Procedimiento(TipoProcedimiento tipo, String codigo, double costo)
    {
        this.tipo = tipo;
        this.codigo = codigo;
        this.costo = costo;
    }

    public void cargarResultados(String resultados) {
        this.resultados = resultados;
    }

    public double getCosto()
    { 
        return costo; 
    }
    public TipoProcedimiento getTipo() 
    { 
        return tipo;
    }
    public String getCodigo()
    { 
        return codigo; 
    }
}