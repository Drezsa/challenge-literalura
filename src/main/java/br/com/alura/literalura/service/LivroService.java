package br.com.alura.literalura.service;

import br.com.alura.literalura.model.*;
import br.com.alura.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    @Autowired
    private LivroRepository repositorio;

    @Autowired
    private AutorService autorService;

    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books/?search=";

    public void buscarESalvarLivroPorTitulo(String tituloBuscado) {
        String endereco = ENDERECO + tituloBuscado.replace(" ", "%20");

        String json = consumo.obterDados(endereco);

        DadosResposta resposta = conversor.obterDados(json, DadosResposta.class);


        if (resposta.livros().isEmpty()){
            System.out.println("Livro não encontrado.");
            return;
        }

        DadosLivro dadosLivro = resposta.livros().get(0);

        if (repositorio.findByTituloIgnoreCase(dadosLivro.titulo()).isPresent()) {
            System.out.println("Livro já cadastrado.");
            return;
        }

        DadosAutor dadosAutor = dadosLivro.autores().get(0);

        Autor autor = autorService.salvarOuBuscar(new Autor(dadosAutor.nome(), dadosAutor.anoNascimento(), dadosAutor.anoFalecimento()));

        String idioma = dadosLivro.idiomas().isEmpty()
                ? "Idioma desconhecido"
                : dadosLivro.idiomas().get(0);

        Livro livro = new Livro(dadosLivro.titulo(), autor, idioma, dadosLivro.totalDownloads());

        repositorio.save(livro);

        System.out.println("\nLivro encontrado:\n");
        System.out.println(livro);
    }

    public List<Livro> listarTodosOsLivros() {
        return repositorio.findAll();
    }

    public void exibirEstatisticasPorIdioma() {
        List<Livro> livros = repositorio.findAll();

        long livrosPt = repositorio.countByIdiomaIgnoreCase("pt");

        long livrosEn = repositorio.countByIdiomaIgnoreCase("en");

//        long livrosPt = livros.stream()
//                .filter(l -> l.getIdioma().equalsIgnoreCase("pt"))
//                .count();

//        long livrosEn = livros.stream()
//                .filter(l -> l.getIdioma().equalsIgnoreCase("en"))
//                .count();

        System.out.println("\nEstatísticas por idioma (Streams):");
        System.out.println("Português (pt): " + livrosPt + " livro(s)");
        System.out.println("Inglês (en): " + livrosEn + " livros(s)");

    }

    public List<Livro> buscarPorIdioma(String idioma) {
        return repositorio.findByIdiomaIgnoreCase(idioma);
    }
}


