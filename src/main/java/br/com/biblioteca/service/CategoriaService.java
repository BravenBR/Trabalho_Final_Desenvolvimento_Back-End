package br.com.biblioteca.service;

import br.com.biblioteca.dto.request.CategoriaRequest;
import br.com.biblioteca.dto.response.CategoriaResponse;
import br.com.biblioteca.exception.ConflitoException;
import br.com.biblioteca.exception.RecursoNaoEncontradoException;
import br.com.biblioteca.mapper.CategoriaMapper;
import br.com.biblioteca.model.Categoria;
import br.com.biblioteca.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponse> listar() {
        return categoriaRepository.findAll()
                .stream()
                .map(CategoriaMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CategoriaResponse buscarPorId(Long id) {
        return CategoriaMapper.toResponse(buscarEntidade(id));
    }

    @Transactional
    public CategoriaResponse criar(CategoriaRequest request) {
        validarNomeDuplicado(request.nome());
        Categoria categoria = new Categoria(request.nome(), request.descricao());
        return CategoriaMapper.toResponse(categoriaRepository.save(categoria));
    }

    @Transactional
    public CategoriaResponse atualizar(Long id, CategoriaRequest request) {
        Categoria categoria = buscarEntidade(id);
        if (!categoria.getNome().equalsIgnoreCase(request.nome())) {
            validarNomeDuplicado(request.nome());
        }
        categoria.setNome(request.nome());
        categoria.setDescricao(request.descricao());
        return CategoriaMapper.toResponse(categoria);
    }

    @Transactional
    public void remover(Long id) {
        Categoria categoria = buscarEntidade(id);
        categoriaRepository.delete(categoria);
    }

    @Transactional(readOnly = true)
    public Categoria buscarEntidade(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria nao encontrada com id " + id));
    }

    private void validarNomeDuplicado(String nome) {
        if (categoriaRepository.existsByNomeIgnoreCase(nome)) {
            throw new ConflitoException("Ja existe categoria cadastrada com este nome");
        }
    }
}
