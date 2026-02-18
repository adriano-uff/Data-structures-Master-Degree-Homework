public class Main {
    
    public static void main(String[] args){
        
        ListaOrdenada lista = new ListaOrdenada(10);

        System.out.println("Inserir na Lista Ordenada:");
        lista.inserir(20);
        lista.inserir(50);
        lista.inserir(10);
        lista.inserir(40);
        lista.inserir(90);
        lista.inserir(55);
        lista.inserir(58);
        lista.printar();
       
        System.out.println("Remover da Lista Ordenada:");
        lista.remover(55);
        lista.remover(10);
        lista.printar();

        System.out.println("Alterar:");
        lista.alterar(50, 555);
        lista.printar();

        lista.inserir(10);
        lista.inserir(20);
        lista.inserir(30);

        System.out.println("Obter: " + lista.obter(5));
        lista.printar();

        System.out.println("Buscar: " + lista.buscar(40));
        lista.printar();

        System.out.println("Combinar: ");
        lista.combinar(new int[] {1, 2});
        lista.printar();

        System.out.println("Tamanho: " + lista.getComprimento());
    }
}
