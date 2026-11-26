public class NotasTest {
    public static void main(String[] args) {
        Notas notas = new Notas();

        assert notas.media(new int[] {4, 6, 8}) == 6 : "Error en media()";
        assert notas.aprobado(7) : "Error en aprobado()";
        assert notas.aprobado(5) : "Error en aprobado()";
        assert !notas.aprobado(4) : "Error en aprobado()";

        System.out.println("Todos los tests pasaron correctamente.");
    }
}
