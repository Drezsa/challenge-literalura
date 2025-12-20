package br.com.alura.literalura.service;

import br.com.alura.literalura.model.Autor;
import br.com.alura.literalura.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    @Autowired
    private AutorRepository repositorio;

    public Autor salvarOuBuscar(Autor autor) {
        return repositorio
                .findByNomeIgnoreCase(autor.getNome())
                .orElseGet(() -> repositorio.save(autor));
    }

    public List<Autor> listarTodosOsAutores() {
        return repositorio.findAll();
    }

    public List<Autor> autoresVivosNoAno(Integer ano) {
        List<Autor> autoresFalecidosDepois =  repositorio.findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(ano, ano);

        List<Autor> autoresAindaVivos = repositorio.findByAnoNascimentoLessThanEqualAndAnoFalecimentoIsNull(ano);

        autoresFalecidosDepois.addAll(autoresAindaVivos);

        return autoresFalecidosDepois;
    }


}
