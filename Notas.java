public class Notas {
    public double media(int[] notas) {
        int suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        return (double) suma / notas.length;
    }

    public boolean aprobado(double nota) {
        return nota >= 5;
    }
}
