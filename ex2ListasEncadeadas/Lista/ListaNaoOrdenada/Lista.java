public interface Lista {

    public void incluir(Conteudo conteudo);
    
    public Conteudo obter(int pos);
    
    public Conteudo obterPorChave(int chave);

    public float calcularMedia();

    public int[] calcularMinimoMaximo();

    public int[] listarNMaiores(int n);

}
