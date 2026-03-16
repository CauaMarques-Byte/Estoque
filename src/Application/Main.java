package Application;

import Model.Materiais;
import Service.EstoqueService;
import exception.NegocioException;
import java.sql.ResultSet;
import dao.MaterialDAO;
import java.util.Scanner;
import dao.ListarMateriais;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListarMateriais daoListar = new ListarMateriais();
        MaterialDAO dao = new MaterialDAO();
        int opcao;

        do {

            System.out.println("\n===== SISTEMA DE ESTOQUE =====");
            System.out.println("1 - Cadastrar material");
            System.out.println("2 - Listar materiais");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){

                case 1:

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Quantidade: ");
                    int quantidade = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Setor: ");
                    String setor = sc.nextLine();

                    Materiais material = new Materiais(nome, quantidade, setor);

                    dao.salvar(material);

                    break;

                case 2:

                    daoListar.listar();

                    break;

                case 3:

                    System.out.println("Saindo...");

                    break;

                default:

                    System.out.println("Opção inválida!");

            }

        } while(opcao != 3);
    }
}
