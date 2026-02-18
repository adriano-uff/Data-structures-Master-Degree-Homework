public class Main {
    
    public static void main(String[] args){

        ListaNaoOrdenada lista = new ListaNaoOrdenada();

        System.out.println("Inserir valores:");
        lista.incluir(new Conteudo(30));
        lista.incluir(new Conteudo(50));
        lista.incluir(new Conteudo(70));
        lista.incluir(new Conteudo(40,"quarenta"));
        lista.incluir(new Conteudo(90));
        lista.incluir(new Conteudo(100));
        lista.incluir(new Conteudo(10));
        lista.incluir(new Conteudo(80));
        lista.incluir(new Conteudo(60));
        lista.incluir(new Conteudo(20));
        lista.printar();

        System.out.println("Obeter por posicao: " + lista.obter(0).valor);
        System.out.println("Obeter por posicao: " + lista.obter(8).valor);

        System.out.println("Obeter por chave: " + lista.obterPorChave(40).descricao);

        System.out.println("Media: " + lista.calcularMedia());
        
        System.out.println("Minimo: " + lista.calcularMinimoMaximo()[0]);
        System.out.println("Maximo: " + lista.calcularMinimoMaximo()[1]);

        int[] maioresValores = lista.listarNMaiores(3);
        System.out.println("Lista de maiories valores: " + maioresValores[0] + ", " + maioresValores[1] + ", " + maioresValores[2]);

    }
}
