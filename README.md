# GymManager
 
Sistema de gestão de academia em Java, executado pelo console. Projeto de prática para estudar orientação a objetos e o Collections Framework.
 
## Funcionalidades
 
- **Alunos:** cadastro e matrícula (nome, CPF e plano), busca por CPF, listagem ordenada (por nome, matrícula, mensalidade ou plano), renovação e cancelamento de plano.
- **Planos:** Mensal, Trimestral e Anual, com duração em dias e valor de mensalidade.
- **Instrutores:** cadastro, busca por CPF, remoção e montagem de treino para um aluno (objetivo e lista de exercícios com séries e repetições).
- **Inadimplência:** listagem e remoção dos alunos com plano vencido; quem renova o plano sai da lista.
- **Check-in / Check-out:** em desenvolvimento.
## Conceitos praticados
 
- Classes, encapsulamento e membros estáticos
- Herança, reescrita de métodos e polimorfismo (`Pessoa` → `Aluno` / `Instrutor`, `Plano` → `PlanoMensal` / `PlanoTrimestral` / `PlanoAnual`)
- Classe abstrata (`Plano`) e interface (`Pagavel`)
- Exceções personalizadas (pacote `exceptions`)
- Collections: `List`, `Set`, `Map` e ordenação com `Comparator`
- `equals` / `hashCode` baseados no CPF
## Estrutura
 
```
src/br/com/gymmanager/
├── Main.java          # menus de console
├── model/             # Academia, Pessoa, Aluno, Instrutor, Plano (e filhos), Treino, Exercicio
├── interfaces/        # Pagavel
└── exceptions/        # exceções do domínio
```
 
## Como executar
 
Requisito: JDK 21.
 
**Pelo IntelliJ IDEA:** abra a pasta do projeto e execute a classe `br.com.gymmanager.Main`.
 
**Pelo terminal** (na raiz do projeto, em Linux/macOS ou Git Bash):
 
```bash
javac -d out $(find src -name "*.java")
java -cp out br.com.gymmanager.Main
```
 
Ao iniciar, o programa pede o nome da academia e abre o menu principal.
 
## Menu
 
```
Menu principal
├── 1. Alunos
├── 2. Instrutores
├── 3. Check-in / Check-out
├── 4. Inadimplência
└── 0. Sair
```
 
## Autor
 
Desenvolvido por João ([@joaolightz](https://github.com/joaolightz)).
 
