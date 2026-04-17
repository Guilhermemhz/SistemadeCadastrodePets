package services;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import entities.Pet;
import enums.Sexo;
import enums.Tipo;
import util.Constantes;

public class PetsService {

    private static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmm");
    private List<Pet> lista = new ArrayList<>();
    File dir = new File("petsCadastrados");

    public void addPet(Pet pet) {
        lista.add(pet);
    }

    public void removePet(Pet pet){
        lista.remove(pet);
    }

    public List<Pet> getList(){
        return this.lista;
    }

    public void salvarEmArquivo(Pet pet) {
        if (!dir.exists()) {
            dir.mkdir();
        }

        LocalDateTime now = LocalDateTime.now();
        String nomeFile = pet.getName().replace(" ", "").toUpperCase();

        String petPath = "petsCadastrados//" + now.format(fmt) + "-" + nomeFile + ".txt";
        pet.setCaminhoArquivo(petPath);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(petPath))) {
            bw.write(pet.getName());
            bw.newLine();
            bw.write(pet.getTipo().toString());
            bw.newLine();
            bw.write(pet.getSexo());
            bw.newLine();
            bw.write(pet.getEndereco());
            bw.newLine();
            bw.write(pet.getIdade() == null ? Constantes.NAO_INFORMADO : String.format("%.2f anos", pet.getIdade()));
            bw.newLine();
            bw.write(pet.getPeso() == null ? Constantes.NAO_INFORMADO : String.format("%.2fkg", pet.getPeso()));
            bw.newLine();
            bw.write(pet.getRaca());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public List<Pet> filtrarPet(Scanner sc) {
        List<Pet> busca = new ArrayList<>();

        int contador = 0;
        String name = null;
        Double peso = null;
        Double idade = null;
        String raca = null;
        String endereco = null;
        String sexo = null;
        Tipo tipo = null;
        try {
            System.out.println("===== BUSCAR PET =====");
            System.out.println("Qual o Tipo de animal? (Cachorro/Gato)");
            tipo = Tipo.valueOf(sc.next().toUpperCase());
            sc.nextLine();

            while (contador < 2) {

                System.out.println("ESCOLHA O FILTRO:");
                System.out.println("1 - Nome");
                System.out.println("2 - Sexo");
                System.out.println("3 - idade");
                System.out.println("4 - Peso");
                System.out.println("5 - Raca");
                System.out.println("6 - Endereco");

                int x = sc.nextInt();
                sc.nextLine();

                switch (x) {
                    case 1:
                        System.out.println("Digite o nome:");
                        name = sc.nextLine();
                        break;
                    case 2:
                        System.out.println("Digite o sexo(Macho/Femea):");
                        sexo = sc.nextLine();
                        break;
                    case 3:
                        System.out.println("Digite a idade:");
                        idade = sc.nextDouble();
                        sc.nextLine();
                        break;
                    case 4:
                        System.out.println("Digite o peso: ");
                        peso = sc.nextDouble();
                        sc.nextLine();
                        break;
                    case 5:
                        System.out.println("Digite a raca:");
                        raca = sc.nextLine();
                        break;
                    case 6:
                        System.out.println("Digite o endereco:");
                        endereco = sc.nextLine();
                        break;
                    default:
                        System.out.println("Opcao Invalida!.");
                }

                if (x > 0 && x < 7) {
                    if (contador < 2) {
                        System.out.println("Quer adicionar outro filtro: (S/N)");
                        char ch = Character.toUpperCase(sc.next().charAt(0));
                        contador++;
                        if (ch != 'S') {
                            break;
                        }
                    }
                }
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: " + e.getMessage());
            
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: Digite Cachorro ou Gato.");
        }

        for (Pet pet : lista) {
            if (name != null && !pet.getName().toLowerCase().contains(name.toLowerCase())) {
                continue;
            }
            if (!pet.getTipo().equals(tipo)) {
                continue;
            }
            if (sexo != null && !pet.getSexo().toLowerCase().contains(sexo.toLowerCase())) {
                continue;
            }
            if (endereco != null && !pet.getEndereco().toLowerCase().contains(endereco.toLowerCase())) {
                continue;
            }
            if (idade != null && pet.getIdade().equals(idade)) {
                continue;
            }
            if (peso != null && pet.getPeso().equals(peso)) {
                continue;
            }
            if (raca != null && !pet.getRaca().toLowerCase().contains(raca.toLowerCase())) {
                continue;
            }
            busca.add(pet);
        }
        return busca;
    }

    public void carregarPetsdoArquivo() {
        if (!dir.exists()) {
            return;
        }

        File[] files = dir.listFiles();

        for (File file : files) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {

                String name = br.readLine();
                Tipo tipo = Tipo.valueOf(br.readLine().toUpperCase());
                Sexo sexo = (br.readLine().equals("Macho")) ? Sexo.M : Sexo.F;
                String endereco = br.readLine();
                String idadestr = br.readLine();
                Double idade = (idadestr.equals(Constantes.NAO_INFORMADO)) ? null
                        : Double.parseDouble(idadestr.replace(" anos", ""));
                String pesostr = br.readLine();
                Double peso = (pesostr.equals(Constantes.NAO_INFORMADO)) ? null
                        : Double.parseDouble(pesostr.replace("kg", ""));
                String raca = br.readLine();

                Pet pet = new Pet(name, tipo, sexo, endereco, idade, peso, raca);
                pet.setCaminhoArquivo(file.getPath());
                lista.add(pet);
                
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public void deletarArquivo(Pet pet){
        File file = new File(pet.getCaminhoArquivo());

        if(file.exists()){
            file.delete();
            System.out.println("Pet deletado com sucesso!");
        }
    }

    public void deletarPet(Pet pet){
        removePet(pet);
        deletarArquivo(pet);
    }
}
