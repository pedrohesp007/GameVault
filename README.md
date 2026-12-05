# NextLevel — Gerenciador de Biblioteca de Jogos

O NextLevel é um projeto acadêmico desenvolvido em Java para a disciplina de Programação Orientada a Objetos (POO), com foco no gerenciamento de jogos e coleções pessoais.

A aplicação permite cadastrar jogos, acompanhar o progresso do usuário e consultar estatísticas, utilizando MySQL para persistência dos dados e serviços externos para pesquisa, comparação de preços e importação de jogos.

## 1. Funcionalidades

### 1.1. Gerenciamento de coleções

- Criar coleções personalizadas.
- Listar coleções cadastradas.
- Atualizar nomes e descrições.
- Excluir coleções.
- Impedir a exclusão de coleções que possuem jogos associados.

### 1.2. Gerenciamento de jogos

- Cadastrar, listar, atualizar e excluir jogos.
- Associar jogos a coleções.
- Registrar gênero e plataforma.
- Atribuir avaliações pessoais de 0 a 10.
- Registrar horas jogadas.
- Acompanhar o status de cada jogo.

### 1.3. Status dos jogos

| Status | Descrição |
|---|---|
| JOGANDO | Jogos em andamento |
| ZERADO | Jogos finalizados |
| ABANDONADO | Jogos interrompidos |
| DESEJADO | Jogos que o usuário pretende jogar |

### 1.4. Integração externa

- Pesquisa de jogos pelo título através da CheapShark.
- Consulta do menor preço retornado pela CheapShark em dólares (USD).
- Conversão estimada para reais (BRL) com a cotação da Frankfurter.
- Consulta do preço regional na Steam Brasil, quando disponível.
- Importação do título para a biblioteca pessoal, com complementação dos dados pelo usuário.
- Consultas sem necessidade de cadastro ou chave de API.

### 1.5. Estatísticas

- Total de coleções cadastradas.
- Total de jogos cadastrados.
- Total de horas jogadas.
- Média das avaliações pessoais.
- Quantidade de jogos por status.
- Jogo mais jogado.
- Jogo mais bem avaliado.

### 1.6. Pesquisa e filtros

- Pesquisa por título.
- Filtro por gênero, plataforma, status e coleção.
- Correspondência parcial e sem distinção entre maiúsculas e minúsculas para título, gênero e plataforma.
- Contagem dos jogos encontrados.

Os filtros utilizam `stream()` e `filter()` sobre os registros recuperados do MySQL, sem alterar os dados armazenados.

## 2. Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Desenvolvimento da aplicação |
| MySQL | Banco de dados relacional |
| JDBC | Comunicação com o banco de dados |
| Maven | Gerenciamento de dependências |
| MySQL Connector/J 9.3.0 | Driver de conexão |
| Gson 2.13.1 | Processamento de dados JSON |
| dotenv-java 3.2.0 | Gerenciamento de variáveis de ambiente |
| Java HttpClient | Requisições HTTP |
| CheapShark | Pesquisa de jogos e preços em USD |
| Frankfurter | Cotação USD/BRL |
| Steam Store | Consulta complementar de preços regionais |
| IntelliJ IDEA | Ambiente de desenvolvimento |
| Git e GitHub | Controle de versão |

## 3. Instalação e configuração

### 3.1. Pré-requisitos

- Java JDK 21.
- MySQL Server.
- Maven.
- IntelliJ IDEA ou outra IDE compatível.
- Conexão com a internet para consultas aos serviços externos.

### 3.2. Obtenção do projeto

Clone ou baixe o repositório pelo GitHub.

Abra a pasta do projeto no IntelliJ IDEA e aguarde o carregamento das dependências do Maven.

### 3.3. Configuração do banco de dados

Execute o arquivo `database.sql`, localizado na raiz do projeto, utilizando o MySQL Workbench ou outro cliente MySQL.

Para verificar a criação das tabelas, execute:

```sql
USE gamevault;

SHOW TABLES;
```

O banco de dados possui duas tabelas principais:

- `colecoes`
- `jogos`

### 3.4. Configuração das variáveis de ambiente

Crie uma cópia do arquivo `.env.example` com o nome `.env` na raiz do projeto.

No Windows (CMD):

```cmd
copy .env.example .env
```

No Linux ou macOS:

```bash
cp .env.example .env
```

Configure as seguintes variáveis:

```env
DB_URL=jdbc:mysql://localhost:3306/gamevault
DB_USER=root
DB_PASSWORD=
```

| Variável | Descrição |
|---|---|
| DB_URL | Endereço de conexão com o MySQL |
| DB_USER | Usuário do banco de dados |
| DB_PASSWORD | Senha do banco de dados |

Preencha `DB_PASSWORD` com a senha do seu MySQL (deixe vazia somente se o usuário não possuir senha). Ajuste `DB_USER` e `DB_URL` conforme o ambiente local. Nenhuma chave de API é necessária.

O nome do banco permanece `gamevault` para manter a compatibilidade com o script SQL e as configurações existentes.

O arquivo `.env` contém informações sensíveis e não deve ser compartilhado ou enviado ao GitHub.

### 3.5. Compilação

Execute o seguinte comando na raiz do projeto:

```bash
mvn clean compile
```

A compilação também pode ser realizada diretamente pelo IntelliJ IDEA.

### 3.6. Execução

Localize a classe principal:

```text
src/main/java/br/edu/poo/m0035/Main.java
```

Execute o método `main()` pelo IntelliJ IDEA.

O diretório de trabalho da aplicação deve ser a raiz do projeto, permitindo a leitura das variáveis de ambiente.

## 4. Utilização do sistema

A interação com o usuário ocorre através de menus no terminal, utilizando a classe Scanner para entrada de dados.

O menu principal disponibiliza as seguintes opções:

```text
========================================
              NEXTLEVEL
     Sua jornada gamer comeca aqui
========================================
1 - Gerenciar colecoes
2 - Gerenciar minha biblioteca
3 - Pesquisar jogos e comparar precos
4 - Estatisticas de desempenho
0 - Sair
========================================
```

| Opção | Funcionalidade |
|---|---|
| 1 | Gerenciamento de coleções |
| 2 | Gerenciamento de jogos |
| 3 | Pesquisa, comparação de preços e importação de jogos |
| 4 | Visualização de estatísticas |
| 0 | Encerramento da aplicação |

### 4.1. Filtros da biblioteca

No menu principal, selecione a opção 2 e, em seguida, a opção 5.

```text
1 - Pesquisar por titulo
2 - Filtrar por genero
3 - Filtrar por plataforma
4 - Filtrar por status
5 - Filtrar por colecao
0 - Voltar
```

Por exemplo, uma pesquisa por `elden` pode localizar `Elden Ring`, caso esteja cadastrado. O sistema apresenta os registros correspondentes e a quantidade de resultados.

## 5. Modelagem do banco de dados

O sistema possui duas entidades principais: Colecao e Jogo.

O relacionamento entre as entidades é de um para muitos (1:N), permitindo que uma coleção possua vários jogos, enquanto cada jogo pertence a uma coleção.

### 5.1. Modelo entidade-relacionamento

O diagrama representa a estrutura lógica das entidades. Os tipos SQL e as restrições efetivas são definidos em `database.sql`.

```mermaid
erDiagram
    COLECOES ||--o{ JOGOS : possui

    COLECOES {
        int id PK
        string nome
        string descricao
        date data_criacao
    }

    JOGOS {
        int id PK
        string titulo
        string genero
        string plataforma
        double nota
        double horas_jogadas
        string status
        int colecao_id FK
    }
```

### 5.2. Integridade referencial

A associação entre as tabelas é realizada através de uma chave estrangeira.

O sistema impede a exclusão de coleções que possuem jogos vinculados, preservando a consistência dos dados armazenados.

## 6. Integração com serviços externos

A aplicação utiliza Java HttpClient para realizar requisições HTTP e Gson para interpretar respostas JSON. As consultas implementadas não exigem chaves de API.

### 6.1. CheapShark

Responsável pela pesquisa de jogos e consulta de preços em dólares.

```text
GET https://www.cheapshark.com/api/1.0/games?title={titulo}&limit=10
```

O sistema utiliza o título (`external`), o menor preço informado (`cheapest`) e, quando disponível, o identificador `steamAppID`.

Documentação: https://apidocs.cheapshark.com/

### 6.2. Frankfurter

Responsável pela consulta da taxa de câmbio entre dólar e real.

```text
GET https://api.frankfurter.dev/v2/rate/usd/brl
```

O preço estimado em reais é calculado multiplicando o preço em dólares pela taxa retornada. A conversão não representa necessariamente o preço praticado no Brasil e não inclui impostos ou tarifas de pagamento.

Documentação: https://frankfurter.dev/

### 6.3. Steam Store

Consulta complementar do preço regional do jogo selecionado, utilizando seu identificador Steam.

```text
GET https://store.steampowered.com/api/appdetails?appids={id}&cc=br&l=brazilian
```

O serviço verifica a disponibilidade do preço em BRL e identifica jogos gratuitos quando essa informação é retornada. O endpoint é não oficial e pode apresentar indisponibilidade ou alterações. A ausência de preço regional não impede a importação do jogo.

### 6.4. Comparação de preços

Exemplo ilustrativo:

| Informação | Valor |
|---|---:|
| Preço informado pela CheapShark | US$ 50,00 |
| Cotação utilizada | R$ 5,60 por USD |
| Conversão estimada | R$ 280,00 |
| Preço na Steam Brasil | R$ 249,90 |

Os preços e a cotação dependem das respostas dos serviços externos. O preço da Steam Brasil não representa necessariamente a menor oferta disponível no mercado brasileiro.

### 6.5. Processo de importação

```mermaid
flowchart TD
    A[Pesquisar jogo] --> B[Consultar CheapShark]
    B --> C[Consultar cotacao Frankfurter]
    C --> D[Exibir resultados e conversao estimada]
    D --> E[Selecionar jogo]
    E --> F[Consultar preco Steam Brasil quando disponivel]
    F --> G{Importar jogo?}
    G -->|Sim| H[Informar genero e plataforma]
    H --> I[Escolher colecao]
    I --> J[Informar nota, horas e status]
    J --> K[Salvar no MySQL]
    G -->|Nao| L[Voltar]
```

O título é recuperado da CheapShark. O gênero, a plataforma, a coleção, a nota pessoal, as horas jogadas e o status são informados pelo usuário.

### 6.6. Tratamento de indisponibilidade

As requisições possuem limites de tempo e tratamento de falhas. Caso a cotação ou o preço regional não esteja disponível, a aplicação pode continuar a consulta com as informações disponíveis da CheapShark. Se a pesquisa principal falhar, o sistema informa o erro. As operações locais de CRUD não dependem das APIs.

## 7. Estatísticas da biblioteca

O sistema utiliza os dados cadastrados para calcular indicadores relacionados à biblioteca do usuário.

Exemplo demonstrativo:

```text
====================================
      ESTATISTICAS DA BIBLIOTECA
====================================
Total de colecoes: 3
Total de jogos: 10
Total de horas jogadas: 350.0 h
Media das notas: 8.70/10

--- STATUS DOS JOGOS ---
Jogando: 3
Zerados: 5
Abandonados: 1
Desejados: 1

--- DESTAQUES ---
Jogo mais jogado:
Red Dead Redemption 2 - 150 horas

Jogo mais bem avaliado:
Elden Ring - Nota 9.5
====================================
```

Os valores apresentados são ilustrativos. As estatísticas são calculadas de acordo com os registros existentes no banco de dados.

## 8. Estrutura do projeto

O projeto está organizado em pacotes com responsabilidades distintas, facilitando a compreensão e manutenção do código.

```text
NextLevel/
├── src/
│   └── main/
│       └── java/
│           └── br/edu/poo/m0035/
│               ├── config/
│               │   └── Conexao.java
│               ├── dao/
│               │   ├── ColecaoDAO.java
│               │   └── JogoDAO.java
│               ├── model/
│               │   ├── Colecao.java
│               │   └── Jogo.java
│               ├── service/
│               │   ├── CheapSharkService.java
│               │   ├── CotacaoService.java
│               │   └── SteamService.java
│               ├── util/
│               │   └── Entrada.java
│               ├── view/
│               │   ├── MenuPrincipal.java
│               │   ├── MenuColecao.java
│               │   ├── MenuJogo.java
│               │   ├── MenuAPI.java
│               │   └── MenuEstatisticas.java
│               └── Main.java
├── database.sql
├── .env.example
├── .gitignore
├── pom.xml
└── README.md
```

### 8.1. Responsabilidades dos pacotes

| Pacote | Responsabilidade |
|---|---|
| config | Configuração da conexão com o banco |
| dao | Operações de persistência e CRUD |
| model | Representação das entidades |
| service | Comunicação com os serviços externos |
| util | Leitura e validação de entradas |
| view | Menus e interação com o usuário |

### 8.2. Arquitetura da aplicação

```mermaid
flowchart TD
    U[Usuario] --> M[Menu Principal]
    M --> V[Menus Interativos]
    V --> D[DAO]
    D --> C[Conexao JDBC]
    C --> B[(MySQL)]
    V --> S[Servicos externos]
    S --> A[CheapSharkService]
    S --> F[CotacaoService]
    S --> T[SteamService]
    A --> AA[CheapShark]
    F --> FF[Frankfurter]
    T --> TT[Steam Store]
```

### 8.3. Padrão DAO

As classes `ColecaoDAO` e `JogoDAO` são responsáveis pelas operações de acesso ao banco de dados, separando os comandos SQL da interface com o usuário.

| Operação | Comando SQL | Finalidade |
|---|---|---|
| Create | INSERT | Cadastrar registros |
| Read | SELECT | Consultar registros |
| Update | UPDATE | Atualizar registros |
| Delete | DELETE | Excluir registros |

## 9. Validações e segurança

O sistema possui mecanismos de validação para evitar entradas inválidas e preservar a integridade dos dados.

- Validação de campos obrigatórios.
- Tratamento de entradas não numéricas.
- Avaliações limitadas ao intervalo de 0 a 10.
- Impedimento de horas jogadas negativas.
- Validação dos status disponíveis.
- Verificação da existência de coleções.
- Proteção da integridade referencial.
- Utilização de PreparedStatement em consultas parametrizadas.
- Gerenciamento de conexões com o banco de dados.
- Armazenamento de credenciais em variáveis de ambiente.
- Utilização do `.gitignore` para proteção de arquivos sensíveis.
- Tratamento de exceções.

## 10. Conceitos de Programação Orientada a Objetos

Durante o desenvolvimento foram aplicados os seguintes conceitos:

- **Encapsulamento:** controle de acesso aos atributos das entidades através de métodos.
- **Associação:** relacionamento entre as classes Colecao e Jogo.
- **Abstração:** representação dos elementos e comportamentos de uma biblioteca de jogos.
- **Modularização:** organização do código em pacotes com responsabilidades específicas.
- **Separação de responsabilidades:** divisão entre interface, persistência, entidades e serviços.
- **Tratamento de exceções:** gerenciamento de erros durante a execução da aplicação.

## 11. Requisitos acadêmicos

| Requisito | Implementação |
|---|---|
| CRUD completo de duas entidades | Colecao e Jogo |
| Relacionamento entre entidades | Associação 1:N |
| Integração com banco de dados | MySQL e JDBC |
| Entrada de dados pelo usuário | Scanner |
| Menu interativo | Interface via terminal |
| Consumo de API externa | CheapShark, Frankfurter e Steam Store |
| Processamento de JSON | Gson |
| Validação de dados | Classe Entrada e menus |
| Variáveis de ambiente | .env e .env.example |
| Gerenciamento de dependências | Maven |
| Documentação | README.md |

## 12. Considerações finais

O desenvolvimento do NextLevel possibilitou a aplicação prática dos conhecimentos adquiridos na disciplina de Programação Orientada a Objetos, envolvendo desenvolvimento Java, banco de dados, integração com serviços externos e organização de código.

O projeto possui finalidade acadêmica e educacional.

Os dados externos de jogos, preços e câmbio são fornecidos pelos serviços CheapShark, Steam Store e Frankfurter, sujeitos à disponibilidade de cada serviço.
