public class TesteTabela {
    public static void main(String[] args) {
        TabelaHash tabela = new TabelaHash();

        tabela.inserir(10, "Ana");
        tabela.inserir(17, "Beto");
        tabela.inserir(24, "Carla");
        tabela.inserir(5, "Daniel");

        System.out.println("--- Tabela antes da remoção ---");
        tabela.imprimirTabela();

        System.out.println("\n--- Testando pegarValor ---");
        System.out.println("Buscando Beto (17): " + tabela.pegarValor(17));
        System.out.println("Buscando Carla (24): " + tabela.pegarValor(24));

        System.out.println("\n--- Testando removerValor ---");
        System.out.println("Removendo Beto (17), que está no meio da 'corrente' de colisões...");
        boolean removeu = tabela.removerValor(17);
        System.out.println("Removeu? " + removeu);

        System.out.println("\n--- Tabela após remover Beto ---");
        tabela.imprimirTabela();

        System.out.println("\n--- Verificando se a busca ainda funciona ---");
        System.out.println("Buscando Carla (24) DEPOIS de remover Beto: " + tabela.pegarValor(24));

        System.out.println("\n--- Forçando redimensionamento ---");
        System.out.println("Inserindo o 5º aluno para disparar o redimensionamento...");
        tabela.inserir(31, "Eduardo");

        System.out.println("\n--- Tabela final após redimensionar ---");
        tabela.imprimirTabela();
    }
}