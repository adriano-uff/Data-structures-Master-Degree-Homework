public class Main {

    public static void main(String[] args){

        FilaImpl fila = new FilaImpl();

        System.out.println("Enfileirar valores:");
        fila.enfileirar(new Conteudo(10));
        fila.enfileirar(new Conteudo(20));
        fila.enfileirar(new Conteudo(30));
        fila.enfileirar(new Conteudo(40));
        fila.enfileirar(new Conteudo(50));
        fila.printar();

        System.out.println("Desenfileirar valor:" + fila.desenfileirar().valor);
        fila.printar();

        System.out.println("Desenfileirar valor:" + fila.desenfileirar().valor);
        fila.printar();

        System.out.println("Contem valor: " + fila.contem(500));
        System.out.println("Contem valor: " + fila.contem(50));
    
    }
}
