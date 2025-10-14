import java.util.ArrayList;
import java.util.Arrays;

public class Ordenacao {

    public static void main(String[] args) {

        // criando um array de numeros bagunçados
        int numeros[] = {8, 3, 1, 6, 4};

        System.out.println("Array original: " + Arrays.toString(numeros));

        // tentando ordenar os numeros (bubble sort)
        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros.length - 1; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
            System.out.println("Depois da rodada " + i + ": " + Arrays.toString(numeros));
        }

        System.out.println("\nArray ordenado: " + Arrays.toString(numeros));

        // criando uma lista para guardar os mesmos números
        ArrayList<Integer> lista = new ArrayList<Integer>();

        int x = 0;
        while (x < numeros.length) {
            lista.add(numeros[x]);
            x++;
        }

        System.out.println("Lista com os mesmos numeros: " + lista);

        // comparando se o array e a lista são iguais
        boolean iguais = true;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] != lista.get(i)) {
                iguais = false;
            }
        }

        if (iguais == true) {
            System.out.println("\nO array e a lista são iguais!");
        } else {
            System.out.println("\nO array e a lista não são iguais!");
        }

        // finalizando
        System.out.println("\nPrograma terminou!!");
    }
}
