public class Main {

    public static void main(String[] args) {
       
        Pilha pilha = new Pilha(5);

        System.out.println("Empilhar:");
        pilha.push(10);
        pilha.push(20);
        pilha.push(30);
        pilha.push(40);
        pilha.push(50);
        pilha.push(60);
        pilha.printar();

        System.out.println("Desempilhar: " + pilha.pop());
        pilha.printar();

        System.out.println("Desempilhar: " + pilha.pop());
        pilha.printar();

        System.out.println("Desempilhar: " + pilha.pop());
        pilha.printar();

        System.out.println("Tamanho: " + pilha.getComprimento());
    }
}
