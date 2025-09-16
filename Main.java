public class Main {
    public static void main(String[] args) {
        // Criando o primeiro objeto Livro
        // Aqui, passamos os valores "O Alquimista", "Paulo Coelho" e 1988 para o construtor.
        Livro livro1 = new Livro("O Alquimista", "Paulo Coelho", 1988);

        // Chamamos o metodo para imprimir as informações do livro1
        livro1.exibirInformacoes();

        System.out.println("---"); // Linha divisória para organizar a saída

        // Criando um segundo objeto Livro com dados diferentes
        Livro livro2 = new Livro("Cem Anos de Solidão", "Gabriel García Márquez", 1967);

        // Chamamos o método para imprimir as informações do livro2
        livro2.exibirInformacoes();

        Livro livro3 = new Livro( "bruna surfistinha", "vini",  1987);
        livro3.exibirInformacoes();
    }
}