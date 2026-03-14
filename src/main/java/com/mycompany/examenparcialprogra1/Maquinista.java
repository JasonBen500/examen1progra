
package com.mycompany.examenparcialprogra1;

import java.math.BigDecimal;


public class Maquinista extends Empleado{
    private String rango;

    public Maquinista(String nombre, String dpi, BigDecimal salaroBase, String rango) {
        super(nombre, dpi, salaroBase);
        this.rango=rango;
    }

    public Maquinista() {
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }

   
    @Override
    public BigDecimal calcularSueldo() {
    return getSalaroBase().add(new BigDecimal("500"));
    }
    
    
}
