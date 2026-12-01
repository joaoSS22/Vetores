import java.util.Scanner;

public class vetor {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros;
        numeros = CriarVetor(scanner);
        ordenador(numeros);
        imprimirLista(numeros);

        System.out.println("Digite seu nome");
        String nome = scanner.nextLine();
        Vogais(nome);

        numeros = CriarVetor(scanner);
        MultiplicarVetor(numeros);
        imprimirLista(numeros);

        System.out.println("Digite seu nome novamente");
        nome = scanner.nextLine();
        InverterString(nome);


    }

    public static int[] CriarVetor(Scanner scanner){


        System.out.println("Por favor digite o tamanho da sua lista");
        int TamanhoDoVetor = scanner.nextInt();

        int[] numeros = new int[TamanhoDoVetor];
        System.out.println("Sua lista contem " +(numeros.length) + " itens");


        for (int i = 0; i < TamanhoDoVetor; i++){
            System.out.println("Por favor digite o numero de posição " + (i) + " da sua lista");
            numeros [i] = scanner.nextInt();}

        scanner.nextLine();
        return numeros;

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

    public static void Vogais(String ContadorDeVogais){
        int numeroDeVoagais = 0;
        String vogais = "aeiou";

        for (int i = 0; i < ContadorDeVogais.length(); i++){

            String letra = String.valueOf(ContadorDeVogais.charAt(i)).toLowerCase();
            if (vogais.contains(letra)){
                numeroDeVoagais++;
            }
        }
        System.out.println("Seu nome tem " + numeroDeVoagais + " vogais");
    }

    public static void MultiplicarVetor(int[] vetor){
        for (int i = 0; i < vetor.length; i++){
            if (vetor[i] % 2 == 0){
                vetor[i] = vetor[i]*2;
            }else {
                vetor[i] = (int)Math.pow(vetor[i] , 2);
            }
;
        }

    }

    public static void InverterString(String palavra){
        String palavraContrario = "";
        for (int i = 0; i < palavra.length(); i++){
            String letra = String.valueOf(palavra.charAt(palavra.length() - 1 - i)).toLowerCase();
            palavraContrario = palavraContrario + letra;
        }

        System.out.println(palavraContrario);
    }


}
