public class Fila implements InterfaceFila {

    private int[] fila;
    private int tamanho;
    private int index;

    public Fila(int tamanho){
        this.tamanho = tamanho;
        this.fila = new int[tamanho];
        this.index = 0;
    }

    @Override
    public void enfileirar(int valor) {
        if(index < tamanho){
            this.fila[index] = valor;
            this.index++;
        }
    }

    @Override
    public int desenfileirar() {
        int valor = 0;
        if(index > 0){
            valor = this.fila[0];
            this.index--;

            for(int i=0;i<this.index;i++){
                this.fila[i] = this.fila[i + 1];
            }
            
            this.fila[index] = 0;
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
            System.out.print(this.fila[i] + " | ");
        }
        System.out.println("\n");
    }
}
