# Estrutura da Documentação APS (LPOO) — Reciclador Urbano

Formatação exigida pelo manual: **Arial 12**, espaçamento **1,5**, A4, margens esquerda/direita **2,5 cm**, padrão ABNT.

## Sumário sugerido

1. Capa (curso, tema, nome/RA dos integrantes)
2. Índice
3. Objetivo do trabalho
4. Introdução
5. Plano de Desenvolvimento do Projeto (IDE, softwares, divisão de tarefas)
6. Referencial Teórico
   - Parte 1: educação ambiental / coleta seletiva em metrópoles
   - Parte 2: conceitos de OO (Java, classes, encapsulamento, construtores, herança, modificadores, polimorfismo, interfaces, exceções)
7. Regras e Funcionamento do jogo
8. Projeto / Estrutura do programa (pacotes e classes + diagrama)
9. Relatório com as linhas de código (colar classe a classe; **não** print de tela)
10. O Programa em Funcionamento (prints do console Eclipse/IntelliJ)
11. Referencial Bibliográfico (ABNT)
12. Fichas de APS (uma por integrante)

## Pacotes do programa (para o item 8)

| Pacote | Classes |
|--------|---------|
| `(default)` | `Main` |
| `modelo` | `Personagem`, `Jogador`, `Inimigo`, `Npc`, `Habilidade`, `Inventario` |
| `item` | `Item`, `ItemEquipavel`, `Arma`, `Armadura`, `Consumivel` |
| `combate` | `Combate` |
| `dialogo` | `TipoFala`, `Dialogo` |
| `mundo` | `Cena`, `MotorJogo` |
| `util` | `ConsoleIO`, `EntradaInvalidaException` |

## Conceitos OO a citar no código e no referencial

Marcações já presentes nos fontes como comentários `// (Conceito)`:

- Classe Abstrata / Método Abstrato
- Herança / Sobrescrita / Sobrecarga
- Polimorfismo de Classe
- Interface
- Encapsulamento
- Método Construtor
- Atributo Estático / Atributo Final / Classe Final
- Tratamento de Exceções
- Modificadores de Acesso

## Pendências do grupo

- [ ] Preencher nomes/RAs na capa
- [ ] Dividir tarefas no Plano de Desenvolvimento
- [ ] Escrever referencial teórico com citações ABNT
- [ ] Colar o código integral no relatório
- [ ] Capturar screenshots do console em execução
- [ ] Anexar fichas APS individuais
