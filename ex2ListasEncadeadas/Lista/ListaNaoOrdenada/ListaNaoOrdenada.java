import java.util.Arrays;

public class ListaNaoOrdenada implements Lista {

    private Node head;

    public ListaNaoOrdenada(){
        this.head = null;
    }

    @Override
    public void incluir(Conteudo conteudo){
        Node novo = new Node(conteudo);
        
        if(head == null){
            head = novo;
        }else{
            Node atual = head;
            while(atual.nextNode != null){
                atual = atual.nextNode;
            }
            atual.nextNode = novo;
        }
    }

    @Override
    public Conteudo obter(int pos){
        Node no = head;
        int index = 0;

        while(no != null && index < pos){
            no = no.nextNode;
            index++;
        }

        if(no != null){
            return no.conteudo;
        }
        else{
            return null;
        }
    }

    @Override
    public Conteudo obterPorChave(int chave){
        Node no = head;

        while(no != null && no.conteudo.valor != chave){
            no = no.nextNode;
        }

        if(no != null){
            return no.conteudo;
        }
        else{
            return null;
        }
    }

    @Override
    public float calcularMedia(){

        if(head == null){
            return 0;
        }
        
        int soma = 0, tamanho = 0;
        Node atual = head;

        while(atual != null){
            soma += atual.conteudo.valor;
            tamanho++;
            
            atual = atual.nextNode;
        }
        return (float) soma / tamanho;
    }

    @Override
    public int[] calcularMinimoMaximo(){
    
        Node no = head;
        int[] MinimoMaximo = new int[2];

        if(no != null){
            MinimoMaximo[0] = no.conteudo.valor;
            MinimoMaximo[1] = no.conteudo.valor;

            while(no.nextNode != null){
                if(no.nextNode.conteudo.valor > MinimoMaximo[1]){
                    MinimoMaximo[1] = no.nextNode.conteudo.valor;
                }
                if(no.nextNode.conteudo.valor < MinimoMaximo[0]){
                    MinimoMaximo[0] = no.nextNode.conteudo.valor;
                }
                no = no.nextNode;
            }
        }
        return MinimoMaximo;
    }

    @Override
    public int[] listarNMaiores(int n){

        int count = 0;
        Node no = head;

        while(no != null) {
            count++;
            no = no.nextNode;
        }

        if(count >= n){
            int[] valores = new int[count];
            no = head;
            
            int i = 0;
            while(no != null) {
                valores[i] = no.conteudo.valor;
                i++;

                no = no.nextNode;
            }

            Arrays.sort(valores);

            int[] maiores = new int[n];
            for (int j=0;j<n;j++) {
                maiores[j] = valores[count - 1 - j];
            }
            return maiores;    
        }
        return null;
    }

    public void printar(){
        Node no = head;
        
        System.out.print("| ");
        while(no != null){
            System.out.print(no.conteudo.valor + " | ");
            no = no.nextNode;
        }
        System.out.println();
    }
}
