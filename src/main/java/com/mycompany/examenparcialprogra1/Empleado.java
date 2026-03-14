
package com.mycompany.examenparcialprogra1;

import java.math.BigDecimal;


public abstract class Empleado {
    private String nombre;
    private String dpi;
    private BigDecimal salaroBase;

    public Empleado(String nombre, String dpi, BigDecimal salaroBase) {
        this.nombre = nombre;
        this.dpi = dpi;
        this.salaroBase = salaroBase;
    }

    public Empleado() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDpi() {
        return dpi;
    }

    public void setDpi(String dpi) {
        this.dpi = dpi;
    }

    public BigDecimal getSalaroBase() {
        return salaroBase;
    }

    public void setSalaroBase(BigDecimal salaroBase) {
        this.salaroBase = salaroBase;
    }
    
    public abstract BigDecimal calcularSueldo();
}
