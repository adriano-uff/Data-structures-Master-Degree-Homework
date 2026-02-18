import java.util.NoSuchElementException;

public class ListaNaoOrdenada implements InterfaceListaNaoOrdenada {

    private int[] lista;
    private int tamanho;
    private int index;

    public ListaNaoOrdenada(int tamanho){
        this.tamanho = tamanho;
        this.lista = new int[tamanho];
        this.index = 0;
    }

    @Override
    public void adicionar(int valor){
        if(index < tamanho){
            this.lista[index] = valor;
            this.index++;
        }
    }

    @Override
    public void inserir(int posicao, int valor){
        if(posicao >= 0 && posicao < tamanho){
            this.lista[posicao] = valor;
        }
    }

    @Override
    public void remover(int valor){
        if(index > 0){
            for(int i=0;i<tamanho;i++){
                if(lista[i] == valor){
                    lista[i] = 0;
                    this.index--;
                }
            }
        }
    }

    @Override
    public int pop(int posicao){
        int valor = 0;
        if(posicao >= 0 && posicao < tamanho){
            valor = lista[posicao];
            lista[posicao] = 0;
        }
        return valor;
    }

    @Override
    public int buscar(int valor) throws NoSuchElementException{
        for(int i=0;i<tamanho;i++){
            if(lista[i] == valor){
                return i;
            }
        }
        throw new NoSuchElementException("Valor nao encontrado");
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
