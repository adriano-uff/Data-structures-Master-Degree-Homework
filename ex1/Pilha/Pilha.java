public class Pilha implements InterfacePilha {

    private int[] pilha;
    private int tamanho;
    private int index;

    public Pilha(int tamanho){
        this.tamanho = tamanho;
        this.pilha = new int[tamanho];
        this.index = 0;
    }

    @Override
    public void push(int valor) {
        if(index < tamanho){
            this.pilha[index] = valor;
            this.index++;
        }
    }

    @Override
    public int pop() {
        int valor = 0;
        if(index > 0){
            valor = this.pilha[index-1];
            this.pilha[index-1] = 0;
            this.index--;
        }
        return valor;
    }

    @Override
    public int getComprimento() {
        return this.index;    
    }

    @Override
    public void printar(){
        
        System.out.print("| ");
        for(int i=0;i<this.tamanho;i++){
            System.out.print(this.pilha[i] + " | ");
        }
        System.out.println("\n");
    }
}
