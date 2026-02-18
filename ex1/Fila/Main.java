public class Main {
    
    public static void main(String[] args){

        Fila fila = new Fila(5);

        System.out.println("Enfileirar valores:");
        fila.enfileirar(10);
        fila.enfileirar(20);
        fila.enfileirar(30);
        fila.enfileirar(40);
        fila.printar();

        System.out.println("Desenfileir valor: " + fila.desenfileirar());
        fila.printar();

        System.out.println("Desenfileir valor: " + fila.desenfileirar());
        fila.printar();

        System.out.println("Tamanho: " + fila.getComprimento());

        return;
    }
}
