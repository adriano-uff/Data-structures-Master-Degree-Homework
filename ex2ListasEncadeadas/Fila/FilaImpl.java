public class FilaImpl implements Fila {

    private Node head;

    public FilaImpl(){
        this.head = null;
    }

    @Override
    public void enfileirar(Conteudo conteudo){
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
    public Conteudo desenfileirar(){
        if(head == null){
            return null;
        }else{
            Conteudo conteudoHead = head.conteudo;   
            head = head.nextNode;
            return conteudoHead;
        } 
    }

    @Override
    public boolean contem(int valor){
        Node no = head;
        
        while(no != null){
            if(valor == no.conteudo.valor){
                return true;
            }
            no = no.nextNode;
        }

        return false;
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
