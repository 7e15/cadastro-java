import java.util.Scanner;
import java.util.ArrayList;

public class Cadastro {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> phones = new ArrayList<>();
        ArrayList<String> addresses = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Seja bem vindo ao ecossistema de cadastro da Localiza!");

        System.out.println("Por favor, digite seu nome:");
        String name = scanner.nextLine();
        names.add(name);
        System.out.println("Olá, " + name + "!");

        String phone;
        do {
            System.out.println("Por favor, digite seu telefone (11 dígitos, sem espaços, ex: 31993169898):");
            phone = scanner.nextLine();
        } while (phone.length() != 11 || phone.contains(" "));

        System.out.println("Telefone válido!");
        phones.add(phone);

        System.out.println("Por favor, digite seu endereço:");
        String address = scanner.nextLine();
        addresses.add(address);

        System.out.println("=== Resumo do cadastro ===");
        System.out.println("Nome: " + names.get(0));
        System.out.println("Telefone: " + phones.get(0));
        System.out.println("Endereço: " + addresses.get(0));

        System.out.println("Cadastro realizado com sucesso! Fique atento em breve retornaremos contato!");
    }

}