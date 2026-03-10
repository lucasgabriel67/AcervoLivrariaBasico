public class Livros {

    //Cria dos array arcevo e um boolean true ou falso disponivel
    String[] arcevo = {"Java Inciante", "Java Pleno", "java Avançado","Java Impressionador"};
    boolean[] disponiveis = {true, false, false,true};


    //função de pegar o livro com um parametro nome do livro para o executor
    public void pegarLivro(String nomelivro){

        //utilizando o for para percorrer a lista de livros
        for (int i = 0; i < arcevo.length; i++){

            //if acervo for igual nome do livro
            if (arcevo[i].equalsIgnoreCase(nomelivro)){

                //entra no array disponivel que diz se esta ou nao
                if(disponiveis[i]){
                    disponiveis[i] = false;

                    System.out.println("Livro " + nomelivro + " pegado com sucesso!" );

                } else {
                    System.out.println("O livro " + nomelivro + " já esta emprestado" );
                }

                //return para encerrar o loop
                return ;
            }

        }

        System.out.println("Livro não encontrado no acervo");

    }

}