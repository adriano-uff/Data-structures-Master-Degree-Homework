public class PilhaImpl implements Pilha {

    private Node top;

    public PilhaImpl(){
        this.top = null;
    }

    @Override
    public void push(Conteudo conteudo){
        Node no = new Node(conteudo);
    
        no.nextNode = top;
        top = no;   
    }

    @Override
    public Conteudo pop(){
        if(top == null){
            return null;
        }
        else{
            Node no = top;
            top = top.nextNode;
            
            return no.conteudo;
        }
    }

    @Override
    public boolean contem(int valor){
        Node no = top;
        
        while(no != null){
            if(valor == no.conteudo.valor){
                return true;
            }
            no = no.nextNode;
        }
        return false;    
    }

    public void printar(){
        Node no = top;
        
        System.out.print("| ");
        while(no != null){
            System.out.print(no.conteudo.valor + " | ");
            no = no.nextNode;
        }
        System.out.println();
    }
}
