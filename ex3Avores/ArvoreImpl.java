public class ArvoreImpl implements Arvore {

    public Node raiz;

    public ArvoreImpl(Node node){
        this.raiz = node;
    }

    @Override
    public void setConteudo(Node node, Conteudo conteudo){
        node.conteudo = conteudo;
    }

    @Override
    public Conteudo getConteudo(Node node){
        return node.conteudo;    
    }

    @Override
    public Node pai(Node raiz, Node filho){
        if(raiz == null){
            return null;
        }
        if((raiz.left == filho) || (raiz.right == filho)){
            return raiz;
        }
        Node paiEsquerdo = pai(raiz.left, filho);
        if(paiEsquerdo != null){
            return paiEsquerdo;
        }
        return pai(raiz.right, filho);   
    }

    @Override
    public Node irmao(Node raiz, Node node){
        if(raiz == null){
            return null;
        }
        if(raiz.left == node){
            return raiz.right;
        }else{
            if(raiz.right == node){
                return raiz.left;
            }
        }
        Node irmaoEsquerdo = irmao(raiz.left, node);
        if(irmaoEsquerdo != null){
            return irmaoEsquerdo;
        }
        return irmao(raiz.right, node);
    }

    @Override
    public boolean ehEsquerda(Node raiz, Node no){
        if(raiz == null){
            return false;
        }    
        if(raiz.left == no){
            return true;
        }
        if(raiz.right == no){
            return false;
        }
        boolean esquerda = ehEsquerda(raiz.left, no);
        if(esquerda){
            return true;
        }
        return ehEsquerda(raiz.right, no);
    }

    @Override
    public boolean ehDireita(Node raiz, Node no){
        if(raiz == null){
            return false;
        }
        if(raiz.right == no){
            return true;
        }
        if(raiz.left == no){
            return false;
        }
        boolean direita = ehDireita(raiz.left, no);
        if(direita){
            return true;
        }
        return ehDireita(raiz.right, no);
    }

    @Override
    public void setFilhoEsquerdo(Node pai, Node filho){
        pai.left = filho;
    }

    @Override
    public void setFilhoDireito(Node pai, Node filho){
        pai.right = filho;    
    }

    @Override
    public Node getFilhoEsquerda(Node node){
        return node.left;    
    }

    @Override
    public Node getFilhoDireita(Node node){
        return node.right;    
    }

    @Override
    public int altura(Node node){
        if(node == null){
            return 0;
        }
        int alturaEsq = altura(node.left);
        int alturaDir = altura(node.right);
        if(alturaEsq > alturaDir){
            return 1 + alturaEsq;
        }else{
            return 1 + alturaDir;
        }
    }

    @Override
    public int nivel(Node raiz, Node node, int nivelAtual){
        if(raiz == null){
            return -1;
        }
        if(raiz.conteudo.valor == node.conteudo.valor){
            return nivelAtual;
        }
        int nivelEsquerdo = nivel(raiz.left, node, nivelAtual + 1);
        if(nivelEsquerdo != -1){
            return nivelEsquerdo;
        }
        return nivel(raiz.right, node, nivelAtual + 1);
    }

    @Override
    public void caminharEmPreordem(Node node){
        if(node == null){
            return;
        }
        System.out.print(node.conteudo.valor + "->");
        caminharEmPreordem(node.left);
        caminharEmPreordem(node.right);   
    }

    @Override
    public void caminharEmOrdem(Node node){
        if(node == null){
            return;
        }
        caminharEmOrdem(node.left);
        System.out.print(node.conteudo.valor + "->");
        caminharEmOrdem(node.right); 
    }

    @Override
    public void caminharEmPosordem(Node node){
        if(node == null){
            return;
        }
        caminharEmPosordem(node.left);
        caminharEmPosordem(node.right);
        System.out.print(node.conteudo.valor + "->");
    }

    public void caminharEmPreordemExpressao(Node node){
        if(node == null){
            return;
        }
        System.out.print(node.conteudo.descricao + " -> ");
        caminharEmPreordemExpressao(node.left);
        caminharEmPreordemExpressao(node.right);   
    }
}
