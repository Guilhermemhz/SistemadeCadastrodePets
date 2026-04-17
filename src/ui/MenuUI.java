package ui;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import entities.Pet;
import enums.Sexo;
import enums.Tipo;
import exceptions.ValidationException;
import services.PetsService;
import util.Constantes;

public class MenuUI {

    private PetsService petService;

    public MenuUI(PetsService petsService) {
        this.petService = petsService;
    }

    public void iniciarMenu(Scanner sc, String path) {
        int number = 0;
        do {
            System.out.println();
            System.out.println("===== SISTEMA DE PETS =====");
            System.out.println("1.Cadastrar um novo pet");
            System.out.println("2.Alterar os dados do pet cadastrado");
            System.out.println("3.Deletar um pet cadastrado");
            System.out.println("4.Listar todos os pets cadastrados");
            System.out.println("5.Buscar um pet");
            System.out.println("6.Sair");

            try {
                System.out.print("Escolha o numero correspondente a sua opcao: ");
                number = sc.nextInt();
                sc.nextLine();

                if (number <= 0) {
                    System.out.println("Digite um número válido maior que zero.");
                    continue;
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Entrada inválida! Digite apenas números.");
                sc.nextLine();
                continue;
            }

            switch (number) {
                case 1:
                    cadastrarPet(sc, path);
                    break;
                case 2:
                    alterarPet(sc);
                    break;
                case 3:
                    removerPet(sc);
                    break;
                case 4:
                    mostrarPets();
                    break;
                case 5:
                    buscarPet(sc);
                    break;
                case 6:
                    System.out.println("Finalizando Sistema...");
                    break;
                default:
                    System.out.println("Número Inválido.");
                    break;
            }
        } while (number != 6);
    }

    public void cadastrarPet(Scanner sc, String path) {
        List<String> respostas = new ArrayList<>();
        int contador = 0;
        String resposta;
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line = br.readLine();

            while (line != null) {
                System.out.println(line);
                if (contador == 3) {
                    System.out.println("Rua?");
                    resposta = sc.nextLine();
                    System.out.println("Numero da casa?");
                    String numeroCasa = sc.nextLine();
                    if (numeroCasa.trim().isEmpty()) {
                        resposta += ", " + Constantes.NAO_INFORMADO;
                    } else {
                        resposta += ", " + numeroCasa;
                    }
                    System.out.println("Cidade?");
                    resposta += " - " + sc.nextLine();
                } else {
                    resposta = sc.nextLine();
                }
                if (resposta.trim().isEmpty()) {
                    resposta = Constantes.NAO_INFORMADO;
                }

                respostas.add(resposta);
                line = br.readLine();
                contador++;
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            String name = (respostas.get(0).equals(Constantes.NAO_INFORMADO)) ? null : respostas.get(0);
            Tipo tipo = Tipo.valueOf(respostas.get(1).toUpperCase());
            Sexo sexo = Sexo.valueOf(respostas.get(2).toUpperCase());
            String endereco = respostas.get(3);
            Double idade = (respostas.get(4).equals(Constantes.NAO_INFORMADO)) ? null
                    : Double.parseDouble(respostas.get(4).replace(",", "."));
            Double peso = (respostas.get(5).equals(Constantes.NAO_INFORMADO)) ? null
                    : Double.parseDouble(respostas.get(5).replace(",", "."));
            String raca = respostas.get(6);

            Pet pet = new Pet(name, tipo, sexo, endereco, idade, peso, raca);
            petService.addPet(pet);
            petService.salvarEmArquivo(pet);
            System.out.println();
            System.out.println("===== Pet cadastrado com sucesso! =====");

        } catch (ValidationException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Tipo ou sexo invalido.");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public void buscarPet(Scanner sc) {

        List<Pet> resultado = petService.filtrarPet(sc);
        System.out.println();
        if (resultado.isEmpty()) {
            System.out.println("Nenhum pet encontrado.");
            return;
        } else {
            int i = 1;
            for (Pet pet : resultado) {
                System.out.println(i + ". " + pet);
                i++;
            }
        }
    }

    public void alterarPet(Scanner sc) {

        try {
            List<Pet> resultado = petService.filtrarPet(sc);
            System.out.println();
            char ch;
            if (resultado.isEmpty()) {
                System.out.println("Nenhum pet encontrado.");
                return;
            } else {
                int i = 1;
                for (Pet pet : resultado) {
                    System.out.println(i + ". " + pet);
                    i++;
                }
            }
            System.out.println();
            System.out.println("Escolha o numero do Pet que vai ser alterado: ");
            int x = sc.nextInt();
            Pet pet = resultado.get(x - 1);
            System.out.println();
            System.out.println("Esse e o pet que sera alterado: " + pet);

            do {
                System.out.println("ESCOLHA O CAMPO A SER ALTERADO:");
                System.out.println("1 - Nome");
                System.out.println("2 - idade");
                System.out.println("3 - Peso");
                System.out.println("4 - Raca");
                System.out.println("5 - Endereco");

                x = sc.nextInt();
                sc.nextLine();

                switch (x) {
                    case 1:
                        System.out.println("Digite o novo nome:");
                        String name = sc.nextLine();
                        if (name.trim().isEmpty()) {
                            name = null;
                        }
                        pet.setName(name);
                        break;
                    case 2:
                        System.out.println("Digite a nova idade:");
                        String idadeStr = sc.nextLine();
                        Double idade = (idadeStr.trim().isEmpty()) ? null : Double.parseDouble(idadeStr);
                        pet.setIdade(idade);
                        break;
                    case 3:
                        System.out.println("Digite o novo peso: ");
                        String pesoStr = sc.nextLine();
                        Double peso = (pesoStr.trim().isEmpty()) ? null : Double.parseDouble(pesoStr);
                        pet.setPeso(peso);
                        break;
                    case 4:
                        System.out.println("Digite a nova raca:");
                        String raca = sc.nextLine();
                        if (raca.trim().isEmpty()) {
                            raca = Constantes.NAO_INFORMADO;
                        }
                        pet.setRaca(raca);
                        break;
                    case 5:
                        System.out.println("Digite o novo endereco:");
                        System.out.println("Rua?");
                        String endereco = sc.nextLine();
                        System.out.println("Numero da casa?");
                        String numeroCasa = sc.nextLine();
                        if (numeroCasa.trim().isEmpty()) {
                            endereco += ", " + Constantes.NAO_INFORMADO;
                        } else {
                            endereco += ", " + numeroCasa;
                        }
                        System.out.println("Cidade?");
                        endereco += " - " + sc.nextLine();
                        pet.setEndereco(endereco);
                        break;
                    default:
                        System.out.println("Opcao Invalida!.");
                }
                petService.deletarArquivo(pet);
                petService.salvarEmArquivo(pet);
                do{
                    System.out.println("Quer alterar outro campo? (S/N)");
                    ch = Character.toUpperCase(sc.next().charAt(0));
                
                    if (ch != 'S' && ch != 'N') {
                        System.out.println("Entrada invalida!");
                    }
                } while (ch != 'S' && ch != 'N');
            } while (ch == 'S');

            System.out.println("Pet alterado com sucesso!");
        } catch (ValidationException e) {
            System.out.println("Error: " + e);
        }
    }

    public void removerPet(Scanner sc){
        List<Pet> resultado = petService.filtrarPet(sc);
        System.out.println();
        int i = 1;
        char ch;

        if (resultado.isEmpty()) {
            System.out.println("Nenhum pet encontrado.");
            return;
        }

        for(Pet pet : resultado){
            System.out.println(i + ". " + pet);
            i++;
        }

        System.out.println();
        System.out.println("Escolha o pet que sera deletado: ");
        i = sc.nextInt();
        Pet pet = resultado.get(i - 1);
        System.out.println();
        
        System.out.println(pet);
        System.out.println("Esse e o animal que voce quer deletar? (S/N)");
        ch = Character.toUpperCase(sc.next().charAt(0));

        while (ch != 'S' && ch != 'N') {
            System.out.println("Entrada Invalida.");
            ch = Character.toUpperCase(sc.next().charAt(0));
        }

        if (ch == 'N') {
            return;
        }

        petService.deletarPet(pet);
    }

    public void mostrarPets(){
        System.out.println();
        List<Pet> pets = petService.getList();
        if (pets.isEmpty()) {
            System.out.println("Nao existe nenhum pet cadastrado.");
        } else {
            for(Pet pet : pets) {
                System.out.println(pet);
            }
        }
    }
}
