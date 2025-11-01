public class TabelaHash {

    private Aluno[] tabela;
    private int capacidade;
    private int quantidade;

    private static final int CAPACIDADE_INICIAL = 7;
    private static final double FATOR_DE_CARGA_MAXIMO = 0.7;

    private static final Aluno APAGADO = new Aluno(-1, "APAGADO");

    public TabelaHash() {
        this.capacidade = CAPACIDADE_INICIAL;
        this.tabela = new Aluno[capacidade];
        this.quantidade = 0;
    }

    private int funcaoHash(int matricula) {
        return Math.abs(matricula % this.capacidade);
    }

    public void inserir(int matricula, String nome) {
        if ((double) (quantidade + 1) / capacidade > FATOR_DE_CARGA_MAXIMO) {
            redimensionar();
        }

        int posicao = funcaoHash(matricula);
        Aluno novo = new Aluno(matricula, nome);

        while (tabela[posicao] != null && tabela[posicao] != APAGADO) {
            posicao = (posicao + 1) % capacidade;
        }

        tabela[posicao] = novo;
        quantidade++;
    }

    public String pegarValor(int matricula) {
        int posicao = funcaoHash(matricula);
        int tentativas = 0;

        while (tabela[posicao] != null && tentativas < capacidade) {
            if (tabela[posicao] != APAGADO && tabela[posicao].getMatricula() == matricula) {
                return tabela[posicao].getNome();
            }
            posicao = (posicao + 1) % capacidade;
            tentativas++;
        }

        return null;
    }

    public boolean removerValor(int matricula) {
        int posicao = funcaoHash(matricula);
        int tentativas = 0;

        while (tabela[posicao] != null && tentativas < capacidade) {
            if (tabela[posicao] != APAGADO && tabela[posicao].getMatricula() == matricula) {
                tabela[posicao] = APAGADO;
                quantidade--;
                return true;
            }
            posicao = (posicao + 1) % capacidade;
            tentativas++;
        }

        return false;
    }

    private void redimensionar() {
        System.out.println("\n!!! REDIMENSIONANDO TABELA. Capacidade anterior: " + capacidade + " !!!\n");

        Aluno[] tabelaAntiga = this.tabela;

        this.capacidade *= 2;
        this.tabela = new Aluno[this.capacidade];
        this.quantidade = 0;

        for (Aluno alunoAntigo : tabelaAntiga) {
            if (alunoAntigo != null && alunoAntigo != APAGADO) {
                inserir(alunoAntigo.getMatricula(), alunoAntigo.getNome());
            }
        }
    }

    public void imprimirTabela() {
        System.out.println("\n--- Tabela (Cap: " + capacidade + ", Qtd: " + quantidade + ") ---");
        for (int i = 0; i < capacidade; i++) {
            if (tabela[i] == null) {
                System.out.println("Índice " + i + ": [vazio]");
            } else {
                System.out.println("Índice " + i + ": " + tabela[i]);
            }
        }
        System.out.println("---------------------------------");
    }
}