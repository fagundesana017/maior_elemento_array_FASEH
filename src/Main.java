//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] meusNumeros = {42, 7, 12, 99, 1, 55, 88};

        MaiorMenor buscador = new MaiorMenor(meusNumeros);

        buscador.calcularMaior();

        System.out.println("O maior valor encontrado no array é: " + buscador.getMaior());
    }
}