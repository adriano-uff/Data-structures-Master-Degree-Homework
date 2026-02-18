public class ColecaoNumeros {
    
    private int[] vetor;
    private int size, initialSize;
    private int index;

    public ColecaoNumeros(int tamanhoColecao){
        this.size = this.initialSize = tamanhoColecao;
        this.vetor = new int[tamanhoColecao];
        this.index = 0;
    }

    public void printar(){

        for(int i=0;i<this.index;i++){
            System.out.print(this.vetor[i] + " ");
        }

        System.out.println();
    }

    public int consultarTamanho(){
        return this.size;
    }

    public int consultarQtdItems(){
        return this.index;
    }

    public void add(int value){

        checarExpansao();

        this.vetor[index] = value;
        this.index++;
    }

    private void checarExpansao(){
        if(this.index >= this.initialSize){
            aumentarColecao();
        }
        else{
            return;
        }
    }

    private void aumentarColecao(){

        int[] novaColecao = new int[size + 1];

        for(int i=0;i<this.size;i++){
            novaColecao[i] = this.vetor[i];
        }

        this.vetor = novaColecao;
        this.size++;
    }

    public void remove(){
        if(this.index == 0){
            throw new IndexOutOfBoundsException("Nao e possivel remover pois ColecaoNumeros esta vazia.");
        }
        else{
            checarReducao();
            this.index--;
        }
    }

    private void checarReducao(){
        if(this.index > this.initialSize){
            diminuirColecao();
        }
        else{
            return;
        }
    }

    private void diminuirColecao(){
        int[] novaColecao = new int[size - 1];

        for(int i=0;i<this.size-1;i++){
            novaColecao[i] = this.vetor[i];
        }

        this.vetor = novaColecao;
        this.size--;
    }
}
