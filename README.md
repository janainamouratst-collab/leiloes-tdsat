# Sistema de Casa de Leilões

## Sobre o projeto

Aplicação desktop desenvolvida em Java Swing para cadastrar e consultar produtos de uma casa de leilões. Os dados são armazenados no banco `uc11`, na tabela `produtos`.

## Funcionalidades

- Abre a tela de cadastro ao iniciar a aplicação.
- Cadastra produtos com nome, valor inteiro e status inicial `A Venda`.
- Valida campos obrigatórios e o formato numérico do valor.
- Informa o resultado do cadastro e limpa os campos após uma inserção bem-sucedida.
- Lista os produtos existentes com id, nome, valor e status, atualizando a tela após novos cadastros.

## Tecnologias

- Java e Java Swing
- MySQL/MariaDB
- JDBC (conector MySQL incluído em `lib/`)
- Apache NetBeans e Ant

## Banco de dados

O script SQL foi fornecido no material da atividade e está incluído e versionado no projeto em [`database/uc11.sql`](database/uc11.sql). Ele cria a tabela `produtos` no banco selecionado e inclui registros de exemplo.

Para configurar o banco local:

1. Inicie o serviço MySQL ou MariaDB.
2. Crie o banco `uc11`, caso ainda não exista.
3. Importe `database/uc11.sql` no banco `uc11` (por exemplo, pelo phpMyAdmin ou por uma ferramenta de linha de comando do MySQL).
4. A conexão mantém os padrões do projeto (`jdbc:mysql://localhost/uc11`, usuário `root` e senha vazia). Para outro ambiente, defina `UC11_DB_URL`, `UC11_DB_USER` e `UC11_DB_PASSWORD` no ambiente em que a aplicação será iniciada. Não grave senhas reais no código, no README ou no Git.

## Execução

Abra o projeto no Apache NetBeans e execute-o como projeto Java. A classe inicial configurada é `cadastroVIEW`. O MySQL/MariaDB deve estar ativo e acessível para cadastrar ou listar produtos.
