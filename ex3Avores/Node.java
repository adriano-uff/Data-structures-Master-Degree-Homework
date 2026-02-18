public class Node {
    
    public Conteudo conteudo;
    public Node left;
    public Node right;

    public Node(Conteudo conteudo){
        this.conteudo = conteudo;
        this.left = null;
        this.right = null;
    }
}
