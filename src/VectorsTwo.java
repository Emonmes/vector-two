import java.util.Scanner;

public class VectorsTwo {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o tamanho do vetor: ");

        int vetorTamanho = sc.nextInt();
        int[] vetorUsuario = new int [vetorTamanho];


        for (int i = 0; i < vetorTamanho; i++){
            System.out.println("Digite a posição " + i + " do seu vetor ");
            vetorUsuario[i] = sc.nextInt();

        }
        System.out.println(" Os valores do vetor são ");
        for (int exVetor : vetorUsuario){
            System.out.println(exVetor);
        }
        System.out.println("Os vetores alternado sao: ");

       for (int i = 0; i < vetorUsuario.length; i++){
           if (vetorUsuario[i] % 2 == 0){
               vetorUsuario[i] = (int) Math.pow(vetorUsuario[i], 2);
           }

           System.out.println(vetorUsuario[i]);
       }
       sc.nextLine();


        System.out.println(" Digite um nome: ");
        String nome = sc.nextLine();
        char[] vetorNome = nome.toCharArray();

        System.out.println(" Nome invertido: ");
        for (int i = vetorNome.length - 1; i >= 0; i--){
            System.out.print(vetorNome[i]);
        }

       sc.close();







    }
}
