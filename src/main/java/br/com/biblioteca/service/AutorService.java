package br.com.biblioteca.service;

import br.com.biblioteca.dto.request.AutorRequest;
import br.com.biblioteca.dto.response.AutorResponse;
import br.com.biblioteca.exception.RecursoNaoEncontradoException;
import br.com.biblioteca.mapper.AutorMapper;
import br.com.biblioteca.model.Autor;
import br.com.biblioteca.repository.AutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    @Transactional(readOnly = true)
    public List<AutorResponse> listar() {
        return autorRepository.findAll()
                .stream()
                .map(AutorMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public AutorResponse buscarPorId(Long id) {
        return AutorMapper.toResponse(buscarEntidade(id));
    }

    @Transactional
    public AutorResponse criar(AutorRequest request) {
        Autor autor = new Autor(request.nome(), request.nacionalidade(), request.dataNascimento());
        return AutorMapper.toResponse(autorRepository.save(autor));
    }

    @Transactional
    public AutorResponse atualizar(Long id, AutorRequest request) {
        Autor autor = buscarEntidade(id);
        autor.setNome(request.nome());
        autor.setNacionalidade(request.nacionalidade());
        autor.setDataNascimento(request.dataNascimento());
        return AutorMapper.toResponse(autor);
    }

    @Transactional
    public void remover(Long id) {
        Autor autor = buscarEntidade(id);
        autorRepository.delete(autor);
    }

    @Transactional(readOnly = true)
    public Autor buscarEntidade(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Autor nao encontrado com id " + id));
    }
}
