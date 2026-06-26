# Diagrama de Classes - API REST

```mermaid
classDiagram
    class Autor {
        Long id
        String nome
        String nacionalidade
        LocalDate dataNascimento
    }

    class Categoria {
        Long id
        String nome
        String descricao
    }

    class Livro {
        Long id
        String titulo
        String isbn
        Integer anoPublicacao
        boolean disponivel
    }

    class Membro {
        Long id
        String nome
        String email
        String telefone
        LocalDate dataCadastro
    }

    class Emprestimo {
        Long id
        LocalDate dataEmprestimo
        LocalDate dataDevolucao
        StatusEmprestimo status
        devolver()
    }

    class StatusEmprestimo {
        <<enumeration>>
        ATIVO
        DEVOLVIDO
    }

    Autor "1" --> "0..*" Livro
    Categoria "1" --> "0..*" Livro
    Livro "1" --> "0..*" Emprestimo
    Membro "1" --> "0..*" Emprestimo
    Emprestimo --> StatusEmprestimo
```
