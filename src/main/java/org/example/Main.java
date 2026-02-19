package org.example;

import org.example.Model.Client;

import java.io.IOException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Client client = new Client();
        try{
            client.startConnection("127.0.0.1", 5555);
            System.out.println("Connected to server.");

            Scanner sc = new Scanner(System.in);
            String input;
            String response;

            System.out.println("Buna ziua!");
            System.out.println("1. Login");
            System.out.println("2. Inregistrare");
            System.out.println("3. Iesire");
            while (true) {
                input = sc.nextLine();
                if(input.equalsIgnoreCase("1")) {
                    while(true) {
                        response = client.sendMessage(input);
                        System.out.println("Server: " + response);
                        input = sc.nextLine();
                        if (input.equalsIgnoreCase("pacient")) {
                            response = client.sendMessage(input);
                            System.out.println("Server: " + response);
                            input = sc.nextLine();
                            if (input.contains("@gmail.com") || input.contains("@yahoo.com")) {
                                response = client.sendMessage(input);
                                System.out.println("Server: " + response);
                                System.out.println("Comenzi:");
                                System.out.println("1.1. Vizualizare pacient");
                                System.out.println("1.2. Vizualizare programari");
                                System.out.println("1.3. Programare noua");
                                System.out.println("1.4. Modificare detalii personale");
                                System.out.println("1.5. Iesire");
                                break;
                            }
                        }
                        else if (input.equalsIgnoreCase("doctor")) {
                            response = client.sendMessage(input);
                            System.out.println("Server: " + response);
                            input = sc.nextLine();
                            if (input.contains("@gmail.com") || input.contains("@yahoo.com")) {
                                response = client.sendMessage(input);
                                System.out.println("Server: " + response);
                                System.out.println("Comenzi:");
                                System.out.println("2.1. Pacienti/Tratamente");
                                System.out.println("2.2. Vizualizare programari");
                                System.out.println("2.3. Modificare detalii pacient");
                                System.out.println("2.4. Stergere pacient");
                                System.out.println("2.5. Iesire");
                                break;
                            }
                        }
                    }
                }
                else if (input.equalsIgnoreCase("3") || input.equalsIgnoreCase("1.5")
                        || input.equalsIgnoreCase("2.5")) {
                    response = client.sendMessage(input);
                    System.out.println(response);
                    client.stopConnection();
                    break;
                }
                else {
                    response = client.sendMessage(input);
                    System.out.println("Server: " + response);
                }
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }

    }
}