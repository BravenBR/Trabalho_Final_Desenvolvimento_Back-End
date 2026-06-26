package br.com.biblioteca.controller;

import br.com.biblioteca.dto.request.MembroRequest;
import br.com.biblioteca.dto.response.MembroResponse;
import br.com.biblioteca.service.MembroService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/membros")
public class MembroController {

    private final MembroService membroService;

    public MembroController(MembroService membroService) {
        this.membroService = membroService;
    }

    @GetMapping
    public List<MembroResponse> listar() {
        return membroService.listar();
    }

    @GetMapping("/{id}")
    public MembroResponse buscarPorId(@PathVariable Long id) {
        return membroService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<MembroResponse> criar(@Valid @RequestBody MembroRequest request) {
        MembroResponse response = membroService.criar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @PutMapping("/{id}")
    public MembroResponse atualizar(@PathVariable Long id, @Valid @RequestBody MembroRequest request) {
        return membroService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        membroService.remover(id);
        return ResponseEntity.noContent().build();
    }
}
