package br.com.alura.literalura.service;

import br.com.alura.literalura.model.Autor;
import br.com.alura.literalura.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    @Autowired
    private AutorRepository repository;

    public Autor salvarOuBuscar(Autor autor) {
        return repository
                .findByNomeIgnoreCase(autor.getNome())
                .orElseGet(() -> repository.save(autor));
    }

    public List<Autor> listarTodosOsAutores() {
        return repository.findAll();
    }

    public List<Autor> autoresVivosNoAno(Integer ano) {
        return repository.findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(
                ano, ano
        );
    }
}
