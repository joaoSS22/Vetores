import java.util.Scanner;

public class vetor {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Por favor digite o tamanho da sua lista");
        int TamanhoDoVetor = scanner.nextInt();

        int[] numeros = new int[TamanhoDoVetor];
        System.out.println("Sua lista contem " +(numeros.length) + " itens");


        for (int i = 0; i < TamanhoDoVetor; i++){
            System.out.println("Por favor digite o numero de posição " + (i) + " da sua lista");
            numeros [i] = scanner.nextInt();

        }

        ordenador(numeros);
        imprimirLista(numeros);

        System.out.println("Digite seu nome");
        String nome = scanner.nextLine();
        Vogais(nome);


    }

    public static void ordenador( int[] lista){


        for (int i = 0; i < lista.length; i++){
            for (int j = i; j < lista.length; j++){
                if (lista[j] < lista[i]){
                    int aux = lista[i];
                    lista[i] = lista[j];
                    lista[j] = aux;
                }
            }
        }

    }

    public static void imprimirLista(int[] imprimir){
        for (int i = 0; i < imprimir.length; i++){
            System.out.println(imprimir[i]);

        }
    }

    public static void Vogais(char[] vogais){
        int numeroDeVoagais = 0;

        for (int i = 0; i < vogais.length; i++){
            System.out.println(vogais[i]);

        }

}
