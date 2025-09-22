public class App {
    public static void main(String[] args) throws Exception {
         Biblioteca biblioteca = new Biblioteca(5);
        
        // Adicione pelo menos 3 livros
        System.out.println("Cota de Livros");
        biblioteca.adicionarLivro(new Livro("Dom Casmurro", "Machado de Assis"));
        biblioteca.adicionarLivro(new Livro("O Cortiço", "Aluísio Azevedo"));
        biblioteca.adicionarLivro(new Livro("Iracema", "José de Alencar"));
        biblioteca.adicionarLivro(new Livro("Memórias Póstumas", "Machado de Assis"));

        biblioteca.mostrarLivros();

        System.out.println("Realizando um empréstimo!");
        biblioteca.emprestarLivro("Dom Casmurro");
        biblioteca.emprestarLivro("Iracema");

         System.out.println("O livro foi devolvido!");
        biblioteca.devolverLivro("Dom Casmurro");

        biblioteca.mostrarLivros();
    }
}
