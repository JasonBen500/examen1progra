
package com.mycompany.examenparcialprogra1;

import java.math.BigDecimal;


public class Revisor extends Empleado{
    private int noRevic;

    public Revisor(int noRevic, String nombre, String dpi, BigDecimal salaroBase) {
        super(nombre, dpi, salaroBase);
        this.noRevic = noRevic;
    }

    public Revisor() {
    }

    public int getNoRevic() {
        return noRevic;
    }

    public void setNoRevic(int noRevic) {
        this.noRevic = noRevic;
    }

    
    
    @Override
    public BigDecimal calcularSueldo() {
        return getSalaroBase();
    }
    
}
