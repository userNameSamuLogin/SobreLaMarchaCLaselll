
package ar.com.unpaz.model;

public abstract class CuentaPrincipal {
    private String nroCuenta;
    private String titular;
    protected double saldo;

    public CuentaPrincipal(Strimg mroCuenta, String titular, double saldo) {
        this.nroCuenta = mrpCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    @Override
    public boolean extraer(double monto) {
        return false;
    }
    //override es para sobreescribir

    @override
    public Srtring tipoCuenta() {
        return "Cuenta Sueldo";
    }
    
    public String getNroCuenta() {
        return nroCuenta;
    }
    public void setNroCuenta(String nroCuenta) {
        this.nroCuenta = nroCuenta;
    }

    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public String getSaldo() {
        return saldo;
    }
    public void setSaldo( double saldo) {
        this.saldo = saldo;
    }


    
}
