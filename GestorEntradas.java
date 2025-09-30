package Exp_S6_Camila_Reid.servicio;

import java.util.ArrayList;
import java.util.List;
import Exp_S6_Camila_Reid.modelo.Entrada;

public class GestorEntradas {

    private final List<Entrada> entradasVendidas = new ArrayList<>();
    private int contadorEntradas = 1;

    public void venderEntrada(Entrada e) {
        entradasVendidas.add(e);
    }

    public int generarNumero() {
        return contadorEntradas++;
    }

    public List<Entrada> getEntradasVendidas() {
        return entradasVendidas;
    }

    public double getIngresosTotales() {
        double total = 0;
        for (Entrada e : entradasVendidas) {
            total += e.getPrecioFinal();
        }
        return total;
    }

    public boolean asientoOcupado(char fila, int numAsiento) {
        for (Entrada e : entradasVendidas) {
            if (e.getFila() == fila && e.getNumAsiento() == numAsiento) {
                return true;
            }
        }
        return false;
    }
}
