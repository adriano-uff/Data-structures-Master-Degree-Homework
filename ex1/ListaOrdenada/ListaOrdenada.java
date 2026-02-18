public class ListaOrdenada implements InterfaceListaOrdenada{

    private int[] lista;
    private int tamanho;
    private int index;

    public ListaOrdenada(int tamanho){
        this.tamanho = tamanho;
        this.lista = new int[tamanho];
        this.index = 0;
    }

    @Override
    public void inserir(int valor){
        if(index < tamanho){

            int pos = index;
            boolean inserido = false;

            for(int i=0;i<index;i++){
                if(!inserido && lista[i] > valor){

                    pos = i;

                    for(int j=index;j>i;j--){
                        lista[j] = lista[j-1];
                    }
                    inserido = true;
                }
            }
            lista[pos] = valor;
            this.index++;
        }
    }
    
    @Override
    public void remover(int valor){
        if(index > 0){        
            
            boolean removido = false;

            for(int i=0;i<index;i++){

                if(!removido && lista[i] == valor){
                    
                    this.index--;

                    for(int j=i;j<index;j++){
                        lista[j] = lista[j + 1];
                    }

                    lista[index] = 0;
                    removido = true;
                }
            }
        }
    }
    
    @Override
    public void alterar(int valor, int valorNovo) {
        remover(valor);
        inserir(valorNovo);
    }
    
    @Override
    public int obter(int i) {
        return this.lista[i];
    }
    
    @Override
    public int getComprimento(){
        return this.index;
    }
    
    @Override
    public int buscar(int valor) {

        int inicio = 0, fim = index-1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;

            if (lista[meio] == valor){
                return meio;
            }
            if (lista[meio] < valor){
                inicio = meio + 1;
            }
            else {
                fim = meio - 1;
            }
        }
        return -1;
    }
    
    @Override
    public void combinar(int[] lista) {
        for(int i=0;i<lista.length;i++){
            inserir(lista[i]);
        }
    }

    @Override
    public void printar(){
        
        System.out.print("| ");
        for(int i=0;i<this.tamanho;i++){
            System.out.print(this.lista[i] + " | ");
        }
        System.out.println("\n");
    }
}
