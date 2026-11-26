
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner valor = new Scanner(System.in);

        ArrayList<Double> notas = new ArrayList<>();

        System.out.print("Quantas notas deseja inserir? ");
        int quantidade = valor.nextInt();

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas.add(valor.nextDouble());
        }

        // Selection Sort
        for (int i = 0; i < notas.size() - 1; i++) {

            int menor = i;

            for (int j = i + 1; j < notas.size(); j++) {

                if (notas.get(j) < notas.get(menor)) {
                    menor = j;
                }
            }

            double temp = notas.get(i);
            notas.set(i, notas.get(menor));
            notas.set(menor, temp);
        }

        System.out.println("\nNotas em ordem crescente:");

        for (int i = 0; i < notas.size(); i++) {
            System.out.println(notas.get(i));
        }

        valor.close();
    }
}
