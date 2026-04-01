

package ar.com.unpaz.principal;


import java.util.List;
import ar.com.unpaz.model.*;
import ar.com.unpaz.repositorio.*;

public class Main {
    public static void main(String[] args) {


        LecturaArchivo repo = new LecturaArchivo();
        // esto le digo que va a ser mi objeto de la clase LecturaArchivo. Me refiero a repo
        List<CuentaCorriente> listaDeArchivo = repo.leerArchivo();

        for (CuentaCorriente cc : listaDeArchivo) {
            System.out.println("----DATOS DEL ARCHIVO----");
            System.out.println("Cliente: " + cc.getTitular() +
            "-Numero de Cuenta: " + cc.getNumeroCuenta() +
            "-Saldo: " + cc.getSaldo() + 
            "-Limite Descubierto: " + cc.getDescubierto());

        }

}

}