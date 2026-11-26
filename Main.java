public class Main {
    public static void main(String[] args) {
        Notas notas = new Notas();
        int[] examenes = {3, 5, 7};

        double media = notas.media(examenes);
        System.out.println("Nota media: " + media);
        System.out.println("¿Aprobado? " + notas.aprobado(media));
    }
}
