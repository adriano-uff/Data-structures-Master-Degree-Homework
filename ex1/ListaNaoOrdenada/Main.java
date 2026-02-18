public class Main {

    public static void main(String[] args) {
        
        ListaNaoOrdenada lista = new ListaNaoOrdenada(10);

        System.out.println("Inserir na lista");
        lista.adicionar(10);
        lista.adicionar(20);
        lista.adicionar(30);
        lista.printar();

        System.out.println("Inserir com posicao:");
        lista.inserir(9, 90);
        lista.printar();

        System.out.println("Inserir com posicao:");
        lista.inserir(7, 70);
        lista.printar();

        System.out.println("Remover da lista:");
        lista.remover(30);
        lista.printar();

        System.out.println("Remover por posicao:");
        lista.pop(7);
        lista.printar();

        System.out.println("Buscar na lista: " + lista.buscar(20));
    }
}
