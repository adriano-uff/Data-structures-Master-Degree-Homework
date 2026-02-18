public interface InterfaceListaNaoOrdenada {
    
    void adicionar(int valor);

    void inserir(int posicao, int valor);
    
    void remover(int valor);

    int pop(int posicao);

    int buscar(int valor);

    void printar();

}
