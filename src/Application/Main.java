package Application;

import Model.Materiais;
import Service.EstoqueService;
import exception.NegocioException;

public class Main {
    public static void main(String[] args) {

        EstoqueService estoque = new EstoqueService();

        // Criando materiais
        Materiais m1 = new Materiais(1, "Luva P", 10, "Medicina");
        Materiais m2 = new Materiais(2, "Luva M", 10, "Medicina");
        Materiais m3 = new Materiais(3, "Luva G", 10, "Medicina");
        Materiais m4 = new Materiais(4, "Espéculo", 10, "Medicina");
        Materiais m5 = new Materiais(5, "Breketch", 10, "Odontologia");
        Materiais m6 = new Materiais(6, "Sugador", 10, "Odontologia");
        Materiais m7 = new Materiais(7, "Touca", 10, "Odontologia");
        Materiais m8 = new Materiais(8, "Clareador", 10, "Odontologia");
        Materiais m9 = new Materiais(9, "Teclado", 10, "Informatica");
        Materiais m10 = new Materiais(10, "Mouse", 10, "Informatica");

        // Cadastrando no estoque
        estoque.cadastrarMaterial(m1);
        estoque.cadastrarMaterial(m2);
        estoque.cadastrarMaterial(m3);
        estoque.cadastrarMaterial(m4);
        estoque.cadastrarMaterial(m5);
        estoque.cadastrarMaterial(m6);
        estoque.cadastrarMaterial(m7);
        estoque.cadastrarMaterial(m8);
        estoque.cadastrarMaterial(m9);
        estoque.cadastrarMaterial(m10);


        // Listagem
        System.out.println("=== LISTAGEM ===");
        System.out.println(estoque.listagemDeMateriais());

        try {
            // Entrada de material
            estoque.entradaDeMaterial(1, 5);

            // Saída de material
            estoque.saidaDeMaterial(2, 20);

            estoque.saidaDeMaterial(3, 3);

            estoque.entradaDeMaterial(4, 6);

            estoque.entradaDeMaterial(5, 9);

            estoque.entradaDeMaterial(6, 55);

            estoque.entradaDeMaterial(7, 2);

            estoque.entradaDeMaterial(8, 25);

            estoque.entradaDeMaterial(9, 100);

            estoque.saidaDeMaterial(10, 10);

            // Filtro por ID
            System.out.println("=== FILTRO POR ID ===");
            System.out.println(estoque.filtrarPorId(10));
            System.out.println(estoque.filtrarPorId(5));
            System.out.println(estoque.filtrarPorId(1));
            System.out.println(estoque.filtrarPorId(4));
            System.out.println(estoque.filtrarPorId(8));
            System.out.println(estoque.filtrarPorId(6));
            System.out.println(estoque.filtrarPorId(3));
            System.out.println(estoque.filtrarPorId(7));
            System.out.println(estoque.filtrarPorId(9));
            System.out.println(estoque.filtrarPorId(2));

            // Filtro por setor
            System.out.println("=== FILTRO POR SETOR SÓ MEDICINA ===");
            System.out.println(estoque.filtrarPorSetor("Medicina"));

            // Filtro por setor
            System.out.println("=== FILTRO POR SETOR SÓ ODONTO ===");
            System.out.println(estoque.filtrarPorSetor("Odontologia"));

        } catch (NegocioException e) {
            System.out.println("Erro de negócio: " + e.getMessage());
        }
    }
}
