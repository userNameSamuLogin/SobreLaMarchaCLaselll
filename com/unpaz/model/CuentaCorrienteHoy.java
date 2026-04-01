

package ar.com.unpaz.model;

import ar.com.unpaz.model.CuentaPrincipal;

public class CuentaCorrienteHoy extends CuentaPrincipal {

    private double descubierto;

    public CuentaCorrienteHoy(String nroCuenta, String Titular, double saldo) {
        super(nroCuenta, titular, saldo);
    }


    public double getDescubierto() {
        return descubierto;
    }

    public void setDescubierto() {
        this.descubierto = desubierto;
    }


    @Override
    public boolean extraer(double monto) {
        if (monto > 0 && monto <= super.saldo()) {
            return true;
        }
        return false;
    }
}