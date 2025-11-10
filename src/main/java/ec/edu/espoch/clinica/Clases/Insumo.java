package ec.edu.espoch.clinica.Clases;
public class Insumo {
    private String nombre;
    private int stockActual;
    private int stockMinimoOperativo;
    private String unidadMedida;
    
    public Insumo(String nombre, int stockInicial, int stockMinimoOperativo, String unidadMedida)
    {
        this.nombre = nombre;
        this.stockActual = stockInicial;
        this.stockMinimoOperativo = stockMinimoOperativo;
        this.unidadMedida = unidadMedida;
    }

    //insumo
    public boolean usar(int cantidad)
    {
        if (this.stockActual >= cantidad) {
            this.stockActual =this.stockActual-cantidad;
            return true;
        } else {
            System.out.println("insuficiente de " + nombre );
            return false;
        }
    }
    public String reponer(int cantidad)
    {
        this.stockActual =this.stockActual+ cantidad;
        String evento = "Reposicion de " + nombre + ". Nuevo stock: " + stockActual + " " + unidadMedida;
        
        if (this.stockActual < this.stockMinimoOperativo) 
        {
            System.out.println(" Stock bajo el mínimo operativo");
            evento = evento + stockMinimoOperativo ;
        }
        return evento;
    }

    public int getStockActual() 
    {
        return stockActual; 
    }
    public String getUnidadMedida()
    { 
        return unidadMedida;
    }
    public String getNombre() 
    { 
        return nombre;
    }
}