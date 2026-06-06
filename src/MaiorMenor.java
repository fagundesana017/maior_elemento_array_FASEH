public class MaiorMenor {

    private int maior;
    private int menor;
    private int[] numeros;


    public MaiorMenor(int[] numeros) {
        this.numeros = numeros;
    }
    public void calcularMaior() {
        if (numeros == null || numeros.length == 0) {
            System.out.println("O array está vazio.");
            return;
        }

        this.maior = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > this.maior) {
                this.maior = numeros[i];
            }
        }
    }

    public int getMaior() {
        return this.maior;
    }


}
