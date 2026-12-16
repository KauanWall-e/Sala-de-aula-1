public class Main {
    public static void main(String[] args) {
        ProdutoEletronico celular = new ProdutoEletronico("Celular", 1500.00, 12);
        ProdutoEletronico notebook = new ProdutoEletronico("Notebook", 3500.00, 24);
        ProdutoAlimenticio arroz = new ProdutoAlimenticio("Arroz 5kg", 25.00, "10/06/2027");
        ProdutoAlimenticio leite = new ProdutoAlimenticio("Leite 1L", 6.00, "20/01/2027");

        celular.exibirProduto();
        System.out.println();
        notebook.exibirProduto();
        System.out.println();
        arroz.exibirProduto();
        System.out.println();
        leite.exibirProduto();
    }
}
