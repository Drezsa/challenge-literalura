package br.com.alura.literalura.principal;

import br.com.alura.literalura.model.*;
import br.com.alura.literalura.service.AutorService;
import br.com.alura.literalura.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Principal {
    private final LivroService livroService;
    private final AutorService autorService;
    private final Scanner leitura = new Scanner(System.in);

    @Autowired
    public Principal(LivroService livroService, AutorService autorService) {
        this.livroService = livroService;
        this.autorService = autorService;
    }

    public  void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados\s
                    3 - Listar autores registrados\s
                    4 - Listar autores vivos em um determinado ano
                    5 - Listar livros em um determinado idioma\s
                    6 - Exibir estatísticas por idioma\s
                    
                    0 - sair
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    buscarLivroPorTitulo();
                    break;
                case 2:
                    listarLivrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosNoAno();
                    break;
                case 5:
                    listarLivrosPorIdioma();
                    break;
                case 6:
                    exibirEstatisticaPorIdioma();
                    break;
                case 0:
                    System.out.println("Saindo....");
                    break;
                default:
                    System.out.println("Opção inválida");

            }
        }
    }

        private void buscarLivroPorTitulo(){
            System.out.println("Digite o título do livro: ");
            var titulo = leitura.nextLine();

            livroService.buscarESalvarLivroPorTitulo(titulo);
        }

        private void listarLivrosRegistrados() {
            List<Livro> livros = livroService.listarTodosOsLivros();

            if (livros.isEmpty()) {
                System.out.println("Nenhum livro registrado ainda.");
                return;
            }

            System.out.println("\nLivros registrados:\n");
            livros.forEach(System.out::println);
        }

        private void listarAutoresRegistrados() {
            var autores = autorService.listarTodosOsAutores();

            if (autores.isEmpty()) {
                System.out.println("Nenhum autor resgistrado.");
                return;
            }

            autores.forEach(System.out::println);
        }

        private void listarAutoresVivosNoAno() {
            System.out.println("Digite o ano para ver o Autor vivo nesse ano");
            int ano = leitura.nextInt();
            leitura.nextLine();

            var autores = autorService.autoresVivosNoAno(ano);

            if (autores.isEmpty()) {
                System.out.println("Nenhum autor vivo nesse ano.");
                return;
            }

            autores.forEach(System.out::println);
        }

        private void listarLivrosPorIdioma() {
            System.out.println("Digite um Idioma (pt, en, es): ");
            String idioma = leitura.nextLine();

            var livros = livroService.buscarPorIdioma(idioma);

            if (livros.isEmpty()) {
                System.out.println("Nenhum livro encontrado com o Idioma Informado.");
                return;
            }

            System.out.println("\nLivros no idioma '" + idioma + "':\n");
            livros.forEach(System.out::println);
        }

        private void exibirEstatisticaPorIdioma() {
            livroService.exibirEstatisticasPorIdioma();
            System.out.println("\n------------------------------\n");

        }

}
