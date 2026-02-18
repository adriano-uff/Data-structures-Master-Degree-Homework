public class Main {
    
    public static void main(String[] args) {

        /* Ilustracao da arvore:

                   10 (raiz)
                 /     \
                20      30
               /   \    /  \
             40     50 60   70
            /   \   /
           80   90 100
        */

        Node raiz = new Node(new Conteudo(10));
        Node n1 = new Node(new Conteudo(20));
        Node n2 = new Node(new Conteudo(30));
        Node n3 = new Node(new Conteudo(40));
        Node n4 = new Node(new Conteudo(50));
        Node n5 = new Node(new Conteudo(60));
        Node n6 = new Node(new Conteudo(70));
        Node n7 = new Node(new Conteudo(80));
        Node n8 = new Node(new Conteudo(90));
        Node n9 = new Node(new Conteudo(100));

        ArvoreImpl arvore = new ArvoreImpl(raiz);

        arvore.setFilhoEsquerdo(raiz, n1);
        arvore.setFilhoDireito(raiz, n2);

        arvore.setFilhoEsquerdo(n1, n3);
        arvore.setFilhoDireito(n1, n4);

        arvore.setFilhoEsquerdo(n2, n5);
        arvore.setFilhoDireito(n2, n6);

        arvore.setFilhoEsquerdo(n3, n7);
        arvore.setFilhoDireito(n3, n8);

        arvore.setFilhoEsquerdo(n4, n9);

        System.out.println("Pre Ordem:");
        arvore.caminharEmPreordem(arvore.raiz);
        System.out.println();

        System.out.println("Em Ordem:");
        arvore.caminharEmOrdem(arvore.raiz);
        System.out.println();

        System.out.println("Pos Ordem:");
        arvore.caminharEmPosordem(arvore.raiz);
        System.out.println();

        System.out.println("Nivel: " + arvore.nivel(raiz, n3, 0));

        System.out.println("Pai: " + arvore.pai(raiz,n1).conteudo.valor);

        System.out.println("Irmao: " + arvore.irmao(raiz,n6).conteudo.valor);

        System.out.println("Eh Direita ?: " + arvore.ehDireita(raiz,n1));

        System.out.println("Eh Esquerda ?: " + arvore.ehEsquerda(raiz,n1));

        System.out.println("Altura da arvore: " + arvore.altura(raiz));

        Main.montar();
    }

    public static Arvore montar(){
        
        // Montar árvore da expressao a*b - f+g * e
        
        Node a = new Node(new Conteudo("a"));
        Node b = new Node(new Conteudo("b"));
        Node f = new Node(new Conteudo("f"));
        Node g = new Node(new Conteudo("g"));
        Node e = new Node(new Conteudo("e"));
        
        Node mult1 = new Node(new Conteudo("*"));
        Node mult2 = new Node(new Conteudo("*"));
        Node soma = new Node(new Conteudo("+"));
        Node sub = new Node(new Conteudo("-"));
        
        ArvoreImpl root = new ArvoreImpl(soma);

        root.setFilhoEsquerdo(mult1, a);
        root.setFilhoDireito(mult1, b);

        root.setFilhoEsquerdo(sub, mult1);
        root.setFilhoDireito(sub, f);

        root.setFilhoEsquerdo(mult2, g);
        root.setFilhoDireito(mult2, e);
        
        root.setFilhoEsquerdo(soma, sub);
        root.setFilhoDireito(soma, mult2);

        System.out.println("Pre ordem da arvore de expressao: ");
        root.caminharEmPreordemExpressao(root.raiz);

        return root;
    }
}
