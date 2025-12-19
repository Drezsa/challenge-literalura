package br.com.alura.literalura.service;

import br.com.alura.literalura.model.Livro;
import br.com.alura.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    @Autowired
    private LivroRepository repositorio;

    public Livro salvar(Livro livro) {
        return repositorio.save(livro);
    }

    public List<Livro> listarTodosOsLivros() {
        return repositorio.findAll();
    }


    public List<Livro> buscarPorIdioma(String idioma) {
        return repositorio.findByIdiomaIgnoreCase(idioma);
    }
}


