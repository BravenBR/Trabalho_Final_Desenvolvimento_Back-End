# DER - Banco de Dados

```mermaid
erDiagram
    AUTOR ||--o{ LIVRO : escreve
    CATEGORIA ||--o{ LIVRO : classifica
    LIVRO ||--o{ EMPRESTIMO : participa
    MEMBRO ||--o{ EMPRESTIMO : realiza

    AUTOR {
        bigint id PK
        varchar nome
        varchar nacionalidade
        date data_nascimento
    }

    CATEGORIA {
        bigint id PK
        varchar nome UK
        varchar descricao
    }

    LIVRO {
        bigint id PK
        varchar titulo
        varchar isbn UK
        int ano_publicacao
        boolean disponivel
        bigint autor_id FK
        bigint categoria_id FK
    }

    MEMBRO {
        bigint id PK
        varchar nome
        varchar email UK
        varchar telefone
        date data_cadastro
    }

    EMPRESTIMO {
        bigint id PK
        bigint livro_id FK
        bigint membro_id FK
        date data_emprestimo
        date data_devolucao
        varchar status
    }
```
