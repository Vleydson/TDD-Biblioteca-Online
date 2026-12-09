# Sistema de Gerenciamento de Biblioteca Online — Grupo 1

## Cadastro de usuários com TDD

Projeto desenvolvido em Java 17, Maven e JUnit 5, aplicando o ciclo TDD:
**Red → Green → Refactor**.

### Funcionalidades
- Cadastrar usuário com nome, endereço e e-mail.
- Validar campos obrigatórios.
- Validar o formato básico do e-mail.
- Impedir o cadastro de e-mails duplicados (sem diferenciar maiúsculas/minúsculas).
- Listar usuários cadastrados.

### Estrutura
```text
BibliotecaOnline/
├── pom.xml
├── README.md
└── src/
    ├── main/java/br/com/biblioteca/
    │   ├── model/Usuario.java
    │   └── service/UsuarioService.java
    └── test/java/br/com/biblioteca/service/
        └── UsuarioServiceTest.java
```

### Como executar os testes
É necessário ter Java 17 e Maven instalados. No terminal, dentro da pasta do projeto, execute:

```bash
mvn clean test
```

### Testes automatizados
A classe `UsuarioServiceTest` cobre:
1. Cadastro válido.
2. E-mail inválido.
3. E-mail duplicado.
4. Campos obrigatórios vazios.
5. Nome nulo.
6. Endereço nulo.
7. E-mail nulo.

### Observação
Os usuários ficam armazenados em memória. Os dados são perdidos quando a aplicação é encerrada. A expressão regular realiza uma validação básica de formato de e-mail, não uma verificação de existência do endereço.
