import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static int CAPACIDADE = 5;

    public static void main(String[] args) {
        List<Pet> listaPet = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("===================================");
        System.out.println("Seja Bem Vindo ao PetShop do Povo");
        System.out.println("===================================");
        System.out.println("Quem está acessando?");
        System.out.println("1 - Adm");
        System.out.println("2 - Usuario");

        int perfil = sc.nextInt();
        sc.nextLine();

        if (perfil == 1) {
            menuAdmin(listaPet, sc);
        } else if (perfil == 2) {
            menuUsuario(sc);
        } else {
            System.out.println("Opção inválida!");
        }
    }

    // ========================
    // MENU ADMIN
    // ========================
    static void menuAdmin(List<Pet> listaPet, Scanner sc) {
        boolean ativo = true;

        while (ativo) {
            System.out.println();
            System.out.println("=== MENU ADMIN ===");
            System.out.println("1 - Adicionar novo pet");
            System.out.println("2 - Consultar pets");
            System.out.println("3 - Excluir pet");
            System.out.println("4 - Sair");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    // Verifica capacidade
                    if (listaPet.size() >= CAPACIDADE) {
                        System.out.println("Capacidade maxima atingida! (" + CAPACIDADE + " pets)");
                        break;
                    }
                    Pet pet = new Pet();
                    System.out.println("Digite o nome do pet: ");
                    pet.nome = sc.nextLine();
                    System.out.println("Digite a idade do pet: ");
                    pet.idade = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Digite a raca do pet: ");
                    pet.raca = sc.nextLine();
                    System.out.println("Digite o peso do pet: ");
                    pet.peso = Double.parseDouble(sc.nextLine().replace(",", "."));
                    pet.id = listaPet.size() + 1;
                    listaPet.add(pet);
                    System.out.println("Pet cadastrado com ID: " + pet.id);
                    break;

                case 2:
                    if (listaPet.isEmpty()) {
                        System.out.println("Nenhum pet cadastrado.");
                        break;
                    }
                    for (Pet p : listaPet) {
                        System.out.println("======================================");
                        System.out.println("ID: " + p.id);
                        System.out.println("Nome: " + p.nome);
                        System.out.println("Idade: " + p.idade);
                        System.out.println("Raca: " + p.raca);
                        System.out.println("Peso: " + p.peso);
                        System.out.println("======================================");
                    }
                    break;

                case 3:
                    if (listaPet.isEmpty()) {
                        System.out.println("Nenhum pet cadastrado.");
                        break;
                    }
                    for (Pet p : listaPet) {
                        System.out.println("ID: " + p.id + " | Nome: " + p.nome);
                    }
                    System.out.println("Digite o ID do pet para excluir: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Pet encontrado = null;
                    for (Pet p : listaPet) {
                        if (p.id == id) {
                            encontrado = p;
                            break;
                        }
                    }
                    if (encontrado != null) {
                        listaPet.remove(encontrado);
                        System.out.println("Pet removido!");
                    } else {
                        System.out.println("ID nao encontrado.");
                    }
                    break;

                case 4:
                    ativo = false;
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    // ========================
    // MENU USUARIO
    // ========================
    static void menuUsuario(Scanner sc) {
        boolean ativo = true;

        while (ativo) {
            System.out.println();
            System.out.println("=== MENU USUARIO ===");
            System.out.println("1 - Consultar preco de servico");
            System.out.println("2 - Sair");

            int opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {

                System.out.println("Idade do pet: ");
                int idadePet = sc.nextInt();
                sc.nextLine();

                System.out.println("Peso do pet (kg): ");
                double pesoPet = Double.parseDouble(sc.nextLine().replace(",", "."));

                // taxas por peso e idade (seu código original)
                double taxaIdade = 0, taxaPeso = 0;
                if (idadePet <= 1) taxaIdade = 10.0;
                else if (idadePet >= 8) taxaIdade = 15.0;

                if (pesoPet > 25) taxaPeso = 20.0;
                else if (pesoPet > 15) taxaPeso = 15.0;
                else if (pesoPet > 7) taxaPeso = 10.0;

                System.out.println("=== MENU DE SERVICOS ===");
                System.out.println("1 - Banho        (R$ 40,00)");
                System.out.println("2 - Tosa         (R$ 50,00)");
                System.out.println("3 - Banho e Tosa (R$ 80,00)");
                System.out.println("4 - Tosa Higienica (R$ 35,00)");

                int servico = sc.nextInt();
                sc.nextLine();

                double precoBase = 0;
                String nomeServico = "";
                if (servico == 1) { precoBase = 40.0; nomeServico = "Banho"; }
                else if (servico == 2) { precoBase = 50.0; nomeServico = "Tosa"; }
                else if (servico == 3) { precoBase = 80.0; nomeServico = "Banho e Tosa"; }
                else if (servico == 4) { precoBase = 35.0; nomeServico = "Tosa Higienica"; }

                System.out.println("1 - Dono traz e busca");
                System.out.println("2 - PetShop busca e entrega (+ R$ 20,00)");
                int entrega = sc.nextInt();
                sc.nextLine();

                double taxaEntrega = (entrega == 2) ? 20.0 : 0.0;
                double totalFinal = precoBase + taxaIdade + taxaPeso + taxaEntrega;

                System.out.println("==============================");
                System.out.println("Servico: " + nomeServico);
                System.out.println("Preco base: R$ " + precoBase);
                System.out.println("Taxa extra: R$ " + (taxaIdade + taxaPeso));
                System.out.println("Taxa entrega: R$ " + taxaEntrega);
                System.out.println("TOTAL FINAL: R$ " + totalFinal);
                System.out.println("==============================");

            } else if (opcao == 2) {
                ativo = false;
            } else {
                System.out.println("Opção inválida!");
            }
        }
    }
}