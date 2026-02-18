public class ListaOrdenada implements Lista {

    private Node head;

    public ListaOrdenada(){
        this.head = null;
    }

    @Override
    public void incluir(Conteudo conteudo){
        Node novo = new Node(conteudo);

        if(this.head == null){
            head = novo;
        }
        else{
            Node atual = head;

            if(novo.conteudo.valor < atual.conteudo.valor) {
                novo.nextNode = head;
                head = novo;
            }else{
                while(atual.nextNode != null && atual.nextNode.conteudo.valor < novo.conteudo.valor){
                    atual = atual.nextNode;
                }

                novo.nextNode = atual.nextNode;
                atual.nextNode = novo;
            }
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
        
        if(head == null){
            return null;
        }

        int[] MinimoMaximo = new int[2];
        MinimoMaximo[0] = head.conteudo.valor;

        Node no = head;
        while(no.nextNode != null) {
            no = no.nextNode;
        }
        MinimoMaximo[1] = no.conteudo.valor;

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
            no = head;
            int[] maiores = new int[n];
            
            for(int i=0;i<count-n;i++){
                no = no.nextNode;
            }

            int i = n - 1;
            while(no != null){
                maiores[i] = no.conteudo.valor;
                no = no.nextNode;
                i--;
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
