package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

import services.PetsService;
import ui.MenuUI;

public class Main {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        String path = "formulario.txt";

        try(BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line = br.readLine();

            while (line != null) {
                System.out.println(line);
                line = br.readLine();
            }
        } catch (IOException e){
            System.out.println("Error: " + e.getMessage());
        }

        
        PetsService petService = new PetsService();
        MenuUI menu = new MenuUI(petService);
        petService.carregarPetsdoArquivo();
        menu.iniciarMenu(sc, path);

        sc.close();
    }
}
