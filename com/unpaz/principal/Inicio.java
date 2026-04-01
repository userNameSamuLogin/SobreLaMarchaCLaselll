

package ar.com.unpaz.principal;

import ar.com.unpaz.model.CuentaPrincipal;
import java.util.List;
import java.util.ArrayList;

package ar.com.unpaz.model.*;

public class Inicio {


    public static void main(String[] args) {


        System.out.println("Hola mundo!!!");

        CuentaPrincipal cp = new CuentaCorrienteHoy("nro: 008091", "pepapig", 1000, 15000);
        CuentaPrincipal cp1 = new CuentaCorrienteHoy("nro: 008022", "santuchoo", 000, 5000000);
        

        CuentaPrincipal ca = new CajaAhorroHoy("nro cuenta: 008091", "pepapig", 10);
        CuentaPrincipal ca1 = new CajaAhorroHoy("nroCuenta: 00973", "santiago", 9088);

        List(CuentaPrincipal) cuentaPrincipal = new ArrayList<CuentaPrincipal>();
        cuentasPrincipal.add(cp);
        cuentaPrincipal.add(cp1);

        cuentaPrincipal.add(ca);



        for (CuentaPrincipal c: cuentaPrincipal) {
            System.out.println("Titular: " +  c.getTitular());

            System.out.println("Titular: " +  c.getTitular());


            Boolean pudo = c.extraer(1850);
            System.out.println("Pudo extraer si o no: " + pudo);
            
        }
    }





}
    /*
    https://meet.google.com/rop-xxix-fmq
    */



