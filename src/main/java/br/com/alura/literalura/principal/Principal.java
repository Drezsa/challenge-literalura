package br.com.alura.literalura.principal;

import br.com.alura.literalura.model.DadosLivro;
import br.com.alura.literalura.model.DadosResposta;
import br.com.alura.literalura.model.Livro;
import br.com.alura.literalura.service.ConsumoApi;
import br.com.alura.literalura.service.ConverteDados;
import br.com.alura.literalura.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component
public class Principal {
    @Autowired
    private LivroService livroService;

    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books/?search=";

    private List<Livro> catalogo = new  ArrayList<>();

    public  void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    1 - buscar livro pelo título
                    2 - listar livros registrados\s
                    3 - listar autores registrados\s
                    4 - listar autores vivos em um determinado ano
                    5 - listar livros em um determinado idioma\s
                    
                    0 - sair
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    buscarLivroPorTitulo();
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
            var tituloBuscado = leitura.nextLine().toLowerCase();

            String endereco = ENDERECO + tituloBuscado.replace(" ", "%20");

            String json = consumo.obterDados(endereco);

            DadosResposta resposta = conversor.obterDados(json, DadosResposta.class);

            if (resposta.livros().isEmpty()){
                System.out.println("Livro não encontrado.");
                return;
            }

            DadosLivro dadosLivro = resposta.livros().get(0);
            String titulo = dadosLivro.titulo();
            String autor = dadosLivro.autores().isEmpty()
                    ? "Autor desconhecido"
                    : dadosLivro.autores().get(0).nome();

            String idioma = dadosLivro.idiomas().isEmpty()
                    ? "Idioma desconhecido"
                    : dadosLivro.idiomas().get(0);

            Integer dawnloads = dadosLivro.totalDownloads();

            Livro livro = new Livro(titulo, autor, idioma, dawnloads);

            livroService.salvar(livro);

            System.out.println("\nLivro encontrado:\n");
            System.out.println(livro);
        }





}
