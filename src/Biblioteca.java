public class Biblioteca {
    private Livro[] livros;
    private int contador;
    
    
    public Biblioteca(int capacidade) {
        livros = new Livro[capacidade];
        contador = 0;
    }
    
    
    public void adicionarLivro(Livro livro) {
        if (contador < livros.length) {
            livros[contador] = livro;
            contador++;
            System.out.println("Livro '" + livro.getTitulo() + "' adicionado à biblioteca!");
        } else {
            System.out.println("Biblioteca cheia! Não foi possível adicionar '" + livro.getTitulo() + "'");
        }
    }
    
    
    public void emprestarLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                livros[i].emprestar();
                return;
            }
        }
        System.out.println("Livro '" + titulo + "' não encontrado na biblioteca!");
    }
    
    
    public void devolverLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                livros[i].devolver();
                return;
            }
        }
        System.out.println("Livro '" + titulo + "' não encontrado na biblioteca!");
    }
    
    
    public void mostrarLivros() {
        System.out.println("Livros na Biblioteca");
        if (contador == 0) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        
        for (int i = 0; i < contador; i++) {
            System.out.println((i + 1) + ". " + livros[i].getInfo());
        }
        System.out.println("Total: " + contador + " livros\n");
    }
}
