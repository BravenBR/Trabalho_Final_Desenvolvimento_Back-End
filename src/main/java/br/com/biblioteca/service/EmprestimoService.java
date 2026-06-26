package br.com.biblioteca.service;

import br.com.biblioteca.dto.request.EmprestimoRequest;
import br.com.biblioteca.dto.response.EmprestimoResponse;
import br.com.biblioteca.exception.ConflitoException;
import br.com.biblioteca.exception.RecursoNaoEncontradoException;
import br.com.biblioteca.exception.RegraNegocioException;
import br.com.biblioteca.mapper.EmprestimoMapper;
import br.com.biblioteca.model.Emprestimo;
import br.com.biblioteca.model.Livro;
import br.com.biblioteca.model.Membro;
import br.com.biblioteca.model.StatusEmprestimo;
import br.com.biblioteca.repository.EmprestimoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmprestimoService {

    private static final int LIMITE_EMPRESTIMOS_ATIVOS = 3;

    private final EmprestimoRepository emprestimoRepository;
    private final LivroService livroService;
    private final MembroService membroService;

    public EmprestimoService(
            EmprestimoRepository emprestimoRepository,
            LivroService livroService,
            MembroService membroService
    ) {
        this.emprestimoRepository = emprestimoRepository;
        this.livroService = livroService;
        this.membroService = membroService;
    }

    @Transactional(readOnly = true)
    public List<EmprestimoResponse> listar() {
        return emprestimoRepository.findAll()
                .stream()
                .map(EmprestimoMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<EmprestimoResponse> listarAtivos() {
        return emprestimoRepository.findByStatus(StatusEmprestimo.ATIVO)
                .stream()
                .map(EmprestimoMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public EmprestimoResponse buscarPorId(Long id) {
        return EmprestimoMapper.toResponse(buscarEntidade(id));
    }

    @Transactional
    public EmprestimoResponse realizar(EmprestimoRequest request) {
        Livro livro = livroService.buscarEntidade(request.livroId());
        Membro membro = membroService.buscarEntidade(request.membroId());

        long emprestimosAtivos = emprestimoRepository.countByMembroIdAndStatus(
                membro.getId(),
                StatusEmprestimo.ATIVO
        );

        if (emprestimosAtivos >= LIMITE_EMPRESTIMOS_ATIVOS) {
            throw new RegraNegocioException("Um membro nao pode ter mais de 3 emprestimos ativos");
        }

        if (!livro.isDisponivel() || emprestimoRepository.existsByLivroIdAndStatus(livro.getId(), StatusEmprestimo.ATIVO)) {
            throw new ConflitoException("Livro indisponivel para emprestimo");
        }

        livro.setDisponivel(false);
        Emprestimo emprestimo = new Emprestimo(livro, membro);

        return EmprestimoMapper.toResponse(emprestimoRepository.save(emprestimo));
    }

    @Transactional
    public void devolver(Long id) {
        Emprestimo emprestimo = buscarEntidade(id);
        if (emprestimo.getStatus() == StatusEmprestimo.DEVOLVIDO) {
            throw new RegraNegocioException("Emprestimo ja devolvido");
        }

        emprestimo.devolver();
    }

    @Transactional(readOnly = true)
    public Emprestimo buscarEntidade(Long id) {
        return emprestimoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Emprestimo nao encontrado com id " + id));
    }
}
