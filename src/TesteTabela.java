public class TesteTabela {
    public static void main(String[] args) {
        TabelaHash tabelaAlunos = new TabelaHash();

        tabelaAlunos.inserir(10, "Ana");
        tabelaAlunos.inserir(20, "Beto");
        tabelaAlunos.imprimirTabela();

        System.out.println("\n--- Inserindo com Colisão ---");
        tabelaAlunos.inserir(17, "Carla");
        tabelaAlunos.imprimirTabela();

        System.out.println("\n--- Mais Colisões ---");
        tabelaAlunos.inserir(24, "Daniel");
        tabelaAlunos.inserir(31, "Edu");
        tabelaAlunos.inserir(40, "Fernanda");
        tabelaAlunos.inserir(49, "Gabriel");
        tabelaAlunos.imprimirTabela();

        System.out.println("\n--- Tentando Inserir com Tabela Cheia ---");
        tabelaAlunos.inserir(100, "Heloisa");
    }
}