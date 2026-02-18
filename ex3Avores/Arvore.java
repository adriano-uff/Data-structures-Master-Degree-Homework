public interface Arvore {

    public void setConteudo(Node node, Conteudo conteudo);

    public Conteudo getConteudo(Node node);

    public void setFilhoEsquerdo(Node pai, Node filho);

    public void setFilhoDireito(Node pai, Node filho);

    public Node getFilhoEsquerda(Node node);

    public Node getFilhoDireita(Node node);

    public Node pai(Node raiz, Node filho);

    public Node irmao(Node raiz, Node node);

    public boolean ehEsquerda(Node raiz, Node no);

    public boolean ehDireita(Node raiz, Node no);

    public int altura(Node node);

    public int nivel(Node raiz, Node node, int nivelAtual);

    public void caminharEmPreordem(Node node);

    public void caminharEmOrdem(Node node);

    public void caminharEmPosordem(Node node);

}
