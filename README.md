# Reciclador Urbano — RPG textual (APS LPOO)

Jogo Java no estilo JavaQuest (RPG de interação textual) com tema de **educação ambiental** em uma grande metrópole: coleta seletiva, cooperativas e enfrentamento de ameaças como o **Rio Contaminado** e o **Aterro Ilegal**.

**Disciplina vinculada:** Linguagem de Programação Orientada a Objetos (LPOO)

## Requisitos

- JDK 8 ou superior
- Terminal / console (sem interface gráfica)

## Estrutura

```text
reciclador-urbano/
  src/
    Main.java
    modelo/     Personagem, Jogador, Inimigo, Npc, Habilidade, Inventario
    item/       Item, ItemEquipavel, Arma, Armadura, Consumivel
    combate/    Combate
    dialogo/    TipoFala, Dialogo
    mundo/      Cena, MotorJogo
    util/       ConsoleIO, EntradaInvalidaException
  docs/         Esqueleto da documentação APS
  README.md
```

## Compilar

No PowerShell, a partir da pasta do projeto:

```powershell
mkdir out -Force
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
```

Ou no CMD / bash:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java src/modelo/*.java src/item/*.java src/combate/*.java src/dialogo/*.java src/mundo/*.java src/util/*.java
```

## Executar

```powershell
java -cp out Main
```

No Eclipse/IntelliJ: importe a pasta `src` como source root e execute a classe `Main`.

## Como jogar (resumo)

1. Crie o personagem (Catador Ágil, Educador Ambiental ou Operário da Triagem).
2. Fale com Dona Rosa na Cooperativa e compre itens.
3. Combata no Bairro Residencial.
4. Enfrente o chefe **Rio Contaminado**.
5. Enfrente o chefe final **Aterro Ilegal**.
6. Chegue vivo ao fim para vencer.

Entre as cenas use o menu para ver status, inventário, equipar e curar.

## Conceitos de OO marcados no código

Comentários no formato `// (Nome do conceito)` indicam:

- Classe abstrata / método abstrato
- Herança, sobrescrita, sobrecarga
- Polimorfismo de classe
- Interface
- Encapsulamento
- Construtores
- Atributo estático / atributo final / classe final
- Tratamento de exceções
- Modificadores de acesso

## Documentação APS

Rascunho da estrutura em `docs/` (capa, regras, pacotes, referencial). Completar com dados do grupo, citações ABNT, screenshots do console e fichas individuais.
