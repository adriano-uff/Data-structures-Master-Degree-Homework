public class Main {
 
    public static void main(String[] args){

        PilhaImpl pilha = new PilhaImpl();

        System.out.println("Empilhar valores:");
        pilha.push(new Conteudo(10));
        pilha.push(new Conteudo(20));
        pilha.push(new Conteudo(30));
        pilha.push(new Conteudo(40));
        pilha.push(new Conteudo(50));
        pilha.printar();

        System.out.println("Desempilhar valor:" + pilha.pop().valor);
        pilha.printar();

        System.out.println("Desempilhar valor:" + pilha.pop().valor);
        pilha.printar();

        System.out.println("Contem valor: " + pilha.contem(50));
        System.out.println("Contem valor: " + pilha.contem(10));

    }
}
