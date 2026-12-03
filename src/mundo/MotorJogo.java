package mundo;

import combate.Combate;
import dialogo.Dialogo;
import item.Arma;
import item.Armadura;
import item.Consumivel;
import item.Item;
import modelo.Inimigo;
import modelo.Jogador;
import modelo.Npc;
import util.ConsoleIO;
import util.EntradaInvalidaException;

/**
 * Orquestra o fluxo linear do RPG Reciclador Urbano.
 * (Encapsulamento)
 */
public class MotorJogo {

    // (Atributo Final) - preco base da loja
    private static final int CREDITO_BASE_LOJA = 10;

    // (Atributo Estatico)
    private static int cenasConcluidas = 0;

    private Jogador jogador;

    public void iniciar() {
        ConsoleIO.titulo("RECICLADOR URBANO");
        ConsoleIO.println("RPG textual de educacao ambiental na metropole.");
        ConsoleIO.println("Objetivo: ajudar a cooperativa e chegar vivo ao fim.");
        ConsoleIO.println("");

        jogador = criarPersonagem();
        darItensIniciais();

        if (!cenaCooperativa()) {
            return;
        }
        if (!menuEntreCenas()) {
            return;
        }
        if (!cenaBairro()) {
            return;
        }
        if (!menuEntreCenas()) {
            return;
        }
        if (!cenaRio()) {
            return;
        }
        if (!menuEntreCenas()) {
            return;
        }
        if (!cenaAterro()) {
            return;
        }

        ConsoleIO.titulo("FIM - VITORIA");
        ConsoleIO.println("Com sua ajuda, a cooperativa fortaleceu a coleta seletiva.");
        ConsoleIO.println("O Rio foi despoluido em parte e o Aterro Ilegal foi denunciado.");
        ConsoleIO.println("Status final: " + jogador.statusResumo());
        ConsoleIO.println("Combates realizados: " + Combate.getTotalCombates());
        ConsoleIO.println("Cenas concluidas: " + cenasConcluidas);
        ConsoleIO.println("Parabens, reciclador!");
    }

    private Jogador criarPersonagem() {
        ConsoleIO.titulo("Criacao de Personagem");
        String nome = ConsoleIO.lerLinha("Digite o nome do seu reciclador: ");
        if (nome.isEmpty()) {
            nome = "Reciclador";
        }

        ConsoleIO.println("Escolha sua classe:");
        ConsoleIO.println("1) Catador Agil     (mais destreza)");
        ConsoleIO.println("2) Educador Ambiental (mais inteligencia)");
        ConsoleIO.println("3) Operario da Triagem (mais forca)");
        int classe = ConsoleIO.lerOpcao("Classe: ", 1, 3);

        Jogador criado;
        switch (classe) {
            case 1:
                criado = new Jogador(nome, "Catador Agil", 100, 8, 7, 14);
                break;
            case 2:
                criado = new Jogador(nome, "Educador Ambiental", 100, 7, 14, 8);
                break;
            default:
                // (Sobrecarga) - usa construtor com creditos extras
                criado = new Jogador(nome, "Operario da Triagem", 100, 14, 7, 8, 35);
                break;
        }

        ConsoleIO.println("Personagem criado: " + criado.statusResumo());
        ConsoleIO.println("Total de jogadores criados nesta sessao: "
                + Jogador.getTotalJogadoresCriados());
        return criado;
    }

    private void darItensIniciais() {
        jogador.pegarItem(new Arma("Luva de Coleta", "Protege as maos e ajuda na triagem", 0, 2));
        jogador.pegarItem(new Consumivel("Kit Primeiros Socorros", "Cura basica", 0, 25));
        try {
            jogador.getInventario().equipar(0);
        } catch (EntradaInvalidaException e) {
            ConsoleIO.println("Falha ao equipar item inicial: " + e.getMessage());
        }
    }

    private boolean cenaCooperativa() {
        Cena cena = new Cena("Cooperativa Central",
                "Centro de triagem da metropole. Sacos, esteiras e voluntarios.");
        ConsoleIO.titulo(cena.getNome());
        ConsoleIO.println(cena.getDescricao());

        Npc lider = new Npc("Dona Rosa", "Lider da cooperativa", 12);
        Dialogo dialogo = new Dialogo(lider,
                "Voce chega a cooperativa. Dona Rosa te recebe na entrada.");
        dialogo.executar(jogador);

        abrirLoja();
        cenasConcluidas++;
        return jogador.estaVivo();
    }

    private void abrirLoja() {
        ConsoleIO.titulo("Loja da Cooperativa");
        ConsoleIO.println("Creditos disponiveis: " + jogador.getCreditos());
        ConsoleIO.println("Preco base de referencia: " + CREDITO_BASE_LOJA);

        Item[] vitrine = new Item[] {
                new Arma("Gancho Separador", "Aumenta o dano na triagem", 15, 5),
                new Armadura("Uniforme EPI", "Colete e botas de protecao", 18, 4),
                new Consumivel("Agua Mineral", "Recupera energia", 8, 20)
        };

        // (Polimorfismo de Classe) - Item[] com subclasses diferentes
        for (int i = 0; i < vitrine.length; i++) {
            ConsoleIO.println((i + 1) + ") " + vitrine[i] + " | " + vitrine[i].descreverUso());
        }
        ConsoleIO.println("4) Sair da loja");

        int opcao = ConsoleIO.lerOpcao("Comprar: ", 1, 4);
        if (opcao == 4) {
            return;
        }
        Item escolhido = vitrine[opcao - 1];
        if (jogador.gastarCreditos(escolhido.getPreco())) {
            // Recria instancia para o inventario (evita compartilhar referencia da vitrine)
            Item comprado = clonarItemLoja(escolhido);
            jogador.pegarItem(comprado);
            ConsoleIO.println("Comprado: " + comprado.getNome());
            tryAutoEquipar(comprado);
        } else {
            ConsoleIO.println("Creditos insuficientes.");
        }
    }

    private Item clonarItemLoja(Item base) {
        if (base instanceof Arma) {
            Arma a = (Arma) base;
            return new Arma(a.getNome(), a.getDescricao(), a.getPreco(), a.getBonusDano());
        }
        if (base instanceof Armadura) {
            Armadura ar = (Armadura) base;
            return new Armadura(ar.getNome(), ar.getDescricao(), ar.getPreco(), ar.getBonusDefesa());
        }
        Consumivel c = (Consumivel) base;
        return new Consumivel(c.getNome(), c.getDescricao(), c.getPreco(), c.getCura());
    }

    private void tryAutoEquipar(Item item) {
        if (!(item instanceof Arma) && !(item instanceof Armadura)) {
            return;
        }
        ConsoleIO.println("Deseja equipar agora? 1=Sim 2=Nao");
        int op = ConsoleIO.lerOpcao("Opcao: ", 1, 2);
        if (op == 1) {
            int indice = jogador.getInventario().getItens().size() - 1;
            try {
                jogador.getInventario().equipar(indice);
                ConsoleIO.println("Item equipado!");
            } catch (EntradaInvalidaException e) {
                ConsoleIO.println(e.getMessage());
            }
        }
    }

    private boolean cenaBairro() {
        Cena cena = new Cena("Bairro Residencial",
                "Ruas com lixo misturado nas calcadas. Um Descartador Irregular aparece.");
        ConsoleIO.titulo(cena.getNome());
        ConsoleIO.println(cena.getDescricao());

        Inimigo inimigo = new Inimigo("Descartador Irregular", 40, 8, 4, 6, 1, false, 12, 20);
        Combate combate = new Combate(jogador, inimigo);
        boolean venceu = combate.executar();
        if (!venceu) {
            return false;
        }

        Consumivel drop = Combate.criarDropPadrao();
        jogador.pegarItem(drop);
        ConsoleIO.println("Voce encontrou: " + drop.getNome() + "!");
        recuperarAposCombate(15);
        cenasConcluidas++;
        return true;
    }

    private boolean cenaRio() {
        Cena cena = new Cena("Margem do Rio",
                "O rio escuro libera vapores. O chefe Rio Contaminado emerge.");
        ConsoleIO.titulo(cena.getNome());
        ConsoleIO.println(cena.getDescricao());

        Inimigo chefe = new Inimigo("Rio Contaminado", 80, 11, 8, 9, 3, true, 25, 40);
        Combate combate = new Combate(jogador, chefe);
        boolean venceu = combate.executar();
        if (!venceu) {
            return false;
        }
        Armadura capa = new Armadura("Capa Impermeavel", "Protecao contra respingos toxicos", 0, 3);
        jogador.pegarItem(capa);
        ConsoleIO.println("Recompensa extra: Capa Impermeavel adicionada ao inventario.");
        try {
            jogador.getInventario().equipar(jogador.getInventario().getItens().size() - 1);
            ConsoleIO.println("Capa Impermeavel equipada automaticamente.");
        } catch (EntradaInvalidaException e) {
            ConsoleIO.println(e.getMessage());
        }
        recuperarAposCombate(25);
        cenasConcluidas++;
        return true;
    }

    private boolean cenaAterro() {
        Cena cena = new Cena("Aterro Ilegal",
                "Montanhas de residuos irregulares. O chefe final aguarda.");
        ConsoleIO.titulo(cena.getNome());
        ConsoleIO.println(cena.getDescricao());

        Inimigo chefe = new Inimigo("Aterro Ilegal", 100, 12, 8, 9, 3, true, 40, 60);
        Combate combate = new Combate(jogador, chefe);
        boolean venceu = combate.executar();
        if (!venceu) {
            return false;
        }
        cenasConcluidas++;
        return true;
    }

    private void recuperarAposCombate(int quantidade) {
        jogador.curar(quantidade);
        ConsoleIO.println("Voce descansa um pouco e recupera " + quantidade + " de vida.");
        ConsoleIO.println("Status: " + jogador.statusResumo());
    }

    /**
     * Menu entre cenas: status, inventario, equipar, seguir.
     */
    private boolean menuEntreCenas() {
        while (true) {
            ConsoleIO.titulo("Menu");
            ConsoleIO.println("1) Ver status");
            ConsoleIO.println("2) Ver inventario");
            ConsoleIO.println("3) Equipar item");
            ConsoleIO.println("4) Usar consumivel");
            ConsoleIO.println("5) Seguir para a proxima cena");
            int op = ConsoleIO.lerOpcao("Opcao: ", 1, 5);

            switch (op) {
                case 1:
                    ConsoleIO.println(jogador.statusResumo());
                    break;
                case 2:
                    jogador.getInventario().listar();
                    break;
                case 3:
                    equiparDoMenu();
                    break;
                case 4:
                    usarConsumivelDoMenu();
                    break;
                case 5:
                    return jogador.estaVivo();
                default:
                    break;
            }
        }
    }

    private void equiparDoMenu() {
        jogador.getInventario().listar();
        if (jogador.getInventario().getItens().isEmpty()) {
            return;
        }
        try {
            int idx = ConsoleIO.lerOpcao("Numero do item para equipar: ", 1,
                    jogador.getInventario().getItens().size());
            jogador.getInventario().equipar(idx - 1);
            ConsoleIO.println("Equipado com sucesso.");
        } catch (EntradaInvalidaException e) {
            // (Tratamento de Excecoes)
            ConsoleIO.println("Erro: " + e.getMessage());
        }
    }

    private void usarConsumivelDoMenu() {
        jogador.getInventario().listar();
        if (jogador.getInventario().getItens().isEmpty()) {
            return;
        }
        try {
            int idx = ConsoleIO.lerOpcao("Numero do consumivel: ", 1,
                    jogador.getInventario().getItens().size());
            int cura = jogador.getInventario().usarConsumivel(idx - 1);
            jogador.curar(cura);
            ConsoleIO.println("Vida recuperada: +" + cura);
        } catch (EntradaInvalidaException e) {
            ConsoleIO.println("Erro: " + e.getMessage());
        }
    }
}
