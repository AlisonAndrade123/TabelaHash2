public class TabelaHash {

    private int tamanho = 7;
    private Aluno[] tabela = new Aluno[tamanho];
    private int quantidade = 0;

    private int funcaoHash(int matricula){
        return matricula % tamanho;
    }

    public void inserir(int matricula, String nome){
        if (quantidade >= tamanho) {
            System.out.println("ERRO: A tabela está cheia! Não é possível inserir " + nome);
            return;
        }

        int posicao = funcaoHash(matricula);
        Aluno novo = new Aluno(matricula, nome);

        while (tabela[posicao] != null){
            System.out.println("Colisão no índice " + posicao + ". Procurando próximo...");
            posicao = (posicao + 1) % tamanho;
        }

        System.out.println("Inserindo '" + nome + "' na posição " + posicao);
        tabela[posicao] = novo;
        quantidade++;
    }

    public void imprimirTabela() {
        System.out.println("\n--- Tabela Hash (Quantidade: " + quantidade + "/" + tamanho + ") ---");
        for (int i = 0; i < tamanho; i++) {
            if (tabela[i] != null) {
                System.out.println("Índice " + i + ": " + tabela[i]);
            } else {
                System.out.println("Índice " + i + ": [vazio]");
            }
        }
        System.out.println("------------------------------------");
    }
}