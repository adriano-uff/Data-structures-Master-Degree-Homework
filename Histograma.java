import java.util.Random;

public class Histograma {
    
    public static int gerar_numero(int limite) {
        Random random = new Random();
        return random.nextInt(limite);
    }
    
    public static void printar(int[] array){

        for(int i=0;i<array.length;i++){
            System.out.print(array[i] + " ");
        }

        System.out.println();

        return;
    }

    public static int[] gerar_histograma(int limite, int[] vetor){

        int[] histograma = new int[limite];
        
        for(int num : vetor){
            histograma[num]++;
        }
        
        System.out.println("Histograma: ");

        for(int i=0;i<histograma.length;i++){
            System.out.println(i + " foi sorteado " + histograma[i] + " vez(es)");
        }

        System.out.println();

        return histograma;
    }
        
    public static void gerar_stats(int[] histograma, int tam){

        System.out.println("Estatisticas: ");
        
        for(int i=0;i<histograma.length;i++){
            if(histograma[i] != 0){
                float porcentagem = (float) histograma[i] / tam * 100;
                System.out.println(i + " foi sorteado " + String.format("%.1f", porcentagem) + "% das vezes");
            }
        }

        return;
    }

    public static void main(String[] args) {
        
        //tam: tamanho do vetor. limite: teto dos valores a serem sorteados
        int tam = 1000, limite = 100;

        int[] vetor = new int[tam];
        
        for(int i=0;i<tam;i++){
            vetor[i] = gerar_numero(limite);
        }
        
        System.out.println("Vetor:");
        printar(vetor);

        int[] histograma = gerar_histograma(limite, vetor);

        gerar_stats(histograma, tam);

    }
}
