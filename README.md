# GymManager

Sistema de gestão de academia em Java, executado pelo console. Projeto de prática para estudar orientação a objetos e o Collections Framework.

## Funcionalidades

- **Alunos:** cadastro e matrícula (nome, CPF e plano), busca por CPF, listagem ordenada (por nome, mensalidade ou plano), renovação e cancelamento de plano.
- **Planos:** Mensal, Trimestral e Anual, com duração em dias e valor de mensalidade.
- **Instrutores:** cadastro, busca por CPF, remoção e montagem de treino para um aluno (objetivo e lista de exercícios com séries e repetições).
- **Check-in / Check-out:** entrada e saída de alunos, com listagem dos presentes. O check-in exige plano em dia e não permite entrada duplicada.
- **Inadimplência:** listagem e remoção dos alunos com plano vencido; quem renova o plano sai da lista.

### Regras de cadastro

- O CPF pode ser digitado com ou sem pontuação e é guardado só com os 11 dígitos (os dígitos verificadores não são validados).
- O CPF é único na academia: não pode haver dois alunos, dois instrutores, nem um aluno e um instrutor com o mesmo CPF.
- Nome em branco, CPF vazio ou com tamanho diferente de 11 dígitos são recusados.

## Persistência

Os dados são salvos em arquivos CSV na pasta `data/`:

| Arquivo | Conteúdo | Quando é salvo |
|---|---|---|
| `academia.csv` | Nome da academia | No primeiro cadastro |
| `instrutores.csv` | Nome, CPF e especialidade (separados por `;`) | Ao cadastrar ou remover um instrutor, e ao sair |
| `alunos.csv` | Nome, CPF, plano, data de vencimento e se o aluno tem treino (`true`/`false`), separados por `;` | Ao matricular, renovar, trocar plano, cancelar, remover inadimplentes, e ao sair |
| `treino/<CPF>.csv` | Treino do aluno (um arquivo por aluno, nomeado pelo CPF) | Junto com o `alunos.csv`, para cada aluno que tem treino |
| `alunos_ignorados.csv`, `instrutores_ignorados.csv` | Linhas inválidas encontradas ao carregar | Ao carregar, se houver linhas inválidas |

Os caminhos são relativos: execute o programa a partir da raiz do projeto. O caractere `;` é removido de nomes e especialidades. Linhas inválidas são avisadas no console e ignoradas, sem impedir a carga das demais, e ficam guardadas nos arquivos `*_ignorados.csv`. A gravação passa por um arquivo temporário, para não corromper os dados se algo falhar no meio.

### Formato do treino

Cada arquivo em `data/treino/` tem um cabeçalho com o objetivo e a quantidade de exercícios, seguido de uma linha por exercício (nome, séries e repetições):

```
Hipertrofia;2;
Supino reto;4;10;
Agachamento;4;12;
```

O `;` é removido do objetivo e dos dados dos exercícios. Ao carregar, o treino é validado: arquivo vazio, cabeçalho inválido, quantidade negativa, exercício com dados incompletos e quantidade de exercícios diferente da informada no cabeçalho tornam o treino inválido. Nesse caso, o aluno é avisado no console e a linha dele vai para `alunos_ignorados.csv`, sem impedir a carga dos demais.

## Conceitos praticados

- Classes, encapsulamento e membros estáticos
- Herança, reescrita de métodos e polimorfismo (`Pessoa` → `Aluno` / `Instrutor`, `Plano` → `PlanoMensal` / `PlanoTrimestral` / `PlanoAnual`)
- Classe abstrata (`Plano`) e interface (`Pagavel`)
- Exceções personalizadas (pacote `exceptions`)
- Collections: `List`, `Set`, `Map` e ordenação com `Comparator`
- `equals` / `hashCode` baseados no CPF
- Leitura e escrita de arquivos (`BufferedReader`, `FileWriter`, `BufferedWriter`)

## Estrutura

```
src/br/com/gymmanager/
├── Main.java          # menus de console
├── model/             # Academia, Pessoa, Aluno, Instrutor, Plano (e filhos), Treino, Exercicio
├── repository/        # leitura e escrita dos arquivos CSV
├── interfaces/        # Pagavel
└── exceptions/        # exceções do domínio
```

A `Academia` é a dona dos registros de alunos e instrutores (mapas por CPF e listas). `Pessoa` guarda apenas nome e CPF validados.

## Como executar

Requisito: JDK 21.

**Pelo IntelliJ IDEA:** abra a pasta do projeto e execute a classe `br.com.gymmanager.Main`.

**Pelo terminal** (na raiz do projeto, em Linux/macOS ou Git Bash):

```bash
javac -d out $(find src -name "*.java")
java -cp out br.com.gymmanager.Main
```

Na primeira execução, o programa pede o nome da academia; nas seguintes, carrega o nome salvo e abre o menu principal.

## Menu

```
Menu principal
├── 1. Alunos
│   ├── 1. Cadastrar e matricular
│   ├── 2. Buscar por CPF
│   ├── 3. Listar (nome / mensalidade / plano)
│   ├── 4. Renovar plano
│   └── 5. Cancelar plano
├── 2. Instrutores
│   ├── 1. Cadastrar
│   ├── 2. Buscar por CPF
│   ├── 3. Remover
│   └── 4. Montar treino para aluno
├── 3. Check-in / Check-out
│   ├── 1. Fazer check-in
│   ├── 2. Fazer check-out
│   └── 3. Listar alunos presentes
├── 4. Inadimplência
│   ├── 1. Listar inadimplentes
│   └── 2. Remover inadimplentes
└── 0. Sair
```

## Autor

Desenvolvido por João ([@joaolightz](https://github.com/joaolightz)).
 
