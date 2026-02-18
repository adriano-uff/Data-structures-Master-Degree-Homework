/* ColecaoNumeros e uma colecao de valores inteiros. 

* Ao criar a colecao, deve-se especificar o tamanho da colecao.
* A colecao mantera o mesmo tamanho, enquanto o tamanho declarado for suficiente para guardar os valores. 

* Caso a colecao fique lotada, ela sera expandida para guardar os novos valores.
* Caso a colecao fique com espaco ocioso, e estiver maior que o tamanho definido, ela sera encolhida.

* Operacoes de expansao/encolhimento so acontecem se o tamanho da colecao for maior que o defindo na instanciacao.
*/

public class Main {

    public static void main(String[] argumentos){

        System.out.println("add e remover valores - sem expandir/retrair:");
        ColecaoNumeros colecao = new ColecaoNumeros(5);
        colecao.add(10);
        colecao.add(20);
        colecao.remove();
        colecao.add(30);
        colecao.printar();
        
        System.out.println("add valores - com expansao:");
        colecao = new ColecaoNumeros(2);
        colecao.add(10);
        colecao.add(20);
        colecao.printar();
        System.out.println("Tam colecao: " + colecao.consultarTamanho());
        colecao.add(30);
        colecao.add(40);
        colecao.add(50);
        colecao.printar();
        System.out.println("Tam colecao: " + colecao.consultarTamanho());

        System.out.println("remover valores - com retracao:");
        colecao = new ColecaoNumeros(2);
        colecao.add(10);
        colecao.add(20);
        colecao.add(30);
        colecao.add(40);
        System.out.println("Tam colecao: " + colecao.consultarTamanho());
        colecao.remove();
        colecao.remove();
        System.out.println("Tam colecao: " + colecao.consultarTamanho());
        colecao.printar();

        return;
    }
    
}
