package controller;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import model.Wizard;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class APIController {

    public List<Wizard> getPersonaje(String casa){
        String URL="https://hp-api.onrender.com/api";
        String urlCompleta= URL+"/characters/house/"+casa;
        List<Wizard> listaWizards=new ArrayList<>();
        try {
            HttpClient client=HttpClient.newHttpClient();
            HttpRequest request= HttpRequest.newBuilder().uri(URI.create(urlCompleta)).GET().build();
            HttpResponse<String> response= client.send(request, HttpResponse.BodyHandlers.ofString());
            Gson gson=new Gson();//esto es para convertir el json en objeto
            JSONArray hpArray=new JSONArray(response.body());
            //System.out.println(response.body());
            //lo recorro
            for (int i = 0; i < hpArray.length(); i++) {
                //creo un objeto wizard por cada objeto dentro del array
                //JSONObject wizard=hpArray.getJSONObject(i);
                //System.out.println(wizard.getString("name"));
                Wizard wizard=gson.fromJson(hpArray.get(i).toString(),Wizard.class);
                listaWizards.add(wizard);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return listaWizards;
    }

    public void asignarCasa(){
        int puntosGryffindor = 0;
        int puntosRavenclaw = 0;
        int puntosHufflepuff = 0;
        int puntosSlytherin = 0;
        int maxPuntos=0;
        Scanner lector=new Scanner(System.in);
        System.out.println("Bienvenido a Hogwarts, Soy el sombrero Seleccionador");
        System.out.println("AH! Lleno de valor lo veo... Tampoco la mente es mala, hay talento, oh si! Y muchas ganas de probarse a si mismo");
        System.out.println("Qué debo hacer contigo?");
        System.out.println("Como te llamas?");
        String nombre=lector.nextLine();
        System.out.println("Si tuvieses que elegir un postre, cual seria?");
        System.out.println("1- rana de chocolate");
        System.out.println("2- grajeas Bertie Bott de todos los sabores");
        System.out.println("3- sorbete de limon");
        System.out.println("4- no me gustan los postres, la vida es amarga");
        int opcionp1= lector.nextInt();
        switch (opcionp1){
            case 1->{puntosRavenclaw++;}
            case 2->{puntosGryffindor++;}
            case 3->{puntosHufflepuff++;}
            case 4->{puntosSlytherin++;}
            default -> {
                System.out.println("no eres muy listo no? Probablemente no deberias ir a Ravenclaw...");
                puntosRavenclaw--;
            }
        }
        System.out.println("¿Qué asignatura de Hogwarts te atrae más?");
        System.out.println("1- Defensa Contra las Artes Oscuras");
        System.out.println("2- Pociones");
        System.out.println("3- Cuidado de Criaturas Mágicas");
        System.out.println("4- Aritmancia / Runas Antiguas");
        int opcionp2= lector.nextInt();
        switch (opcionp2) {
            case 1 -> {
                puntosGryffindor++;
            }
            case 2 -> {
                puntosSlytherin++;
            }
            case 3 -> {
                puntosHufflepuff++;
            }
            case 4 -> {
                puntosRavenclaw++;
            }
            default -> {
                System.out.println("no eres muy listo no? Probablemente no deberias ir a Ravenclaw...");
                puntosRavenclaw--;
            }
        }
        System.out.println("Un viernes por la noche, ¿qué prefieres?");
        System.out.println("1- Ir de aventura por el castillo con amigos");
        System.out.println("2- Quedarte estudiando para sacar la mejor nota");
        System.out.println("3- Charlar tranquilamente en la sala común");
        System.out.println("4- Planear cómo ganar el próximo torneo de Quidditch");
        int opcionp3= lector.nextInt();
        switch (opcionp3){
            case 1->{puntosGryffindor++;}
            case 2->{puntosRavenclaw++;}
            case 3->{puntosHufflepuff++;}
            case 4->{puntosSlytherin++;}
            default -> {
                System.out.println("no eres muy listo no? Probablemente no deberias ir a Ravenclaw...");
                puntosRavenclaw--;
            }
        }
        System.out.println("Si hay un problema gordo en Hogwarts, tú...");
        System.out.println("1- Te lanzas a solucionarlo aunque dé miedo");
        System.out.println("2- Buscas toda la información posible antes de actuar");
        System.out.println("3- Intentas que todos estén bien");
        System.out.println("4- Piensas cómo usar la situación a tu favor");
        int opcionp4= lector.nextInt();
        switch (opcionp4){
            case 1->{puntosGryffindor++;}
            case 2->{puntosRavenclaw++;}
            case 3->{puntosHufflepuff++;}
            case 4->{puntosSlytherin++;}
            default -> {
                System.out.println("no eres muy listo no? Probablemente no deberias ir a Ravenclaw...");
                puntosRavenclaw--;
            }
        }
        System.out.println("¿Qué cualidad valoras más?");
        System.out.println("1- Valentía");
        System.out.println("2- Inteligencia");
        System.out.println("3- Lealtad");
        System.out.println("4- Ambición");
        int opcionp5= lector.nextInt();
        switch (opcionp5){
            case 1->{puntosGryffindor++;}
            case 2->{puntosRavenclaw++;}
            case 3->{puntosHufflepuff++;}
            case 4->{puntosSlytherin++;}
            default -> {
                System.out.println("no eres muy listo no? Probablemente no deberias ir a Ravenclaw...");
                puntosRavenclaw--;
            }
        }
        System.out.println("¿Cuál de estos lugares de Hogwarts te atrae más?");
        System.out.println("1- La Torre de Gryffindor");
        System.out.println("2- La biblioteca");
        System.out.println("3- Las cocinas");
        System.out.println("4- Las mazmorras");
        int opcionp6= lector.nextInt();
        switch (opcionp6){
            case 1->{puntosGryffindor++;}
            case 2->{puntosRavenclaw++;}
            case 3->{puntosHufflepuff++;}
            case 4->{puntosSlytherin++;}
            default -> {
                System.out.println("no eres muy listo no? Probablemente no deberias ir a Ravenclaw...");
                puntosRavenclaw--;
            }
        }
        System.out.println("¿Qué tipo de magia te interesa más?");
        System.out.println("1- Hechizos de ataque y defensa");
        System.out.println("2- Encantamientos y magia teórica");
        System.out.println("3- Magia curativa y de apoyo");
        System.out.println("4- Maldiciones y magia oscura (controlada, claro)");
        int opcionp7= lector.nextInt();
        switch (opcionp7){
            case 1->{puntosGryffindor++;}
            case 2->{puntosRavenclaw++;}
            case 3->{puntosHufflepuff++;}
            case 4->{puntosSlytherin++;}
            default -> {
                System.out.println("no eres muy listo no? Probablemente no deberias ir a Ravenclaw...");
                puntosRavenclaw--;
            }
        }
        System.out.println("En un trabajo en grupo tú sueles ser...");
        System.out.println("1- El que se arriesga y toma decisiones rápidas");
        System.out.println("2- El que organiza y aporta ideas originales");
        System.out.println("3- El que anima, escucha y ayuda a todos");
        System.out.println("4- El que se asegura de que el grupo gane sí o sí");
        int opcionp8= lector.nextInt();
        switch (opcionp8){
            case 1->{puntosGryffindor++;}
            case 2->{puntosRavenclaw++;}
            case 3->{puntosHufflepuff++;}
            case 4->{puntosSlytherin++;}
            default -> {
                System.out.println("no eres muy listo no? Probablemente no deberias ir a Ravenclaw...");
                puntosRavenclaw--;
            }
        }
        System.out.println("¿Con qué animal te identificas más?");
        System.out.println("1- León");
        System.out.println("2- Águila");
        System.out.println("3- Tejón");
        System.out.println("4- Serpiente");
        int opcionp9= lector.nextInt();
        switch (opcionp9){
            case 1->{puntosGryffindor++;}
            case 2->{puntosRavenclaw++;}
            case 3->{puntosHufflepuff++;}
            case 4->{puntosSlytherin++;}
            default -> {
                System.out.println("no eres muy listo no? Probablemente no deberias ir a Ravenclaw...");
                puntosRavenclaw--;
            }
        }
        System.out.println("¿Qué prefieres ganar?");
        System.out.println("1- Gloria y reconocimiento");
        System.out.println("2- Sabiduría y conocimientos");
        System.out.println("3- Amigos y estabilidad");
        System.out.println("4- Poder e influencia");
        int opcionp10= lector.nextInt();
        switch (opcionp10){
            case 1->{puntosGryffindor++;}
            case 2->{puntosRavenclaw++;}
            case 3->{puntosHufflepuff++;}
            case 4->{puntosSlytherin++;}
            default -> {
                System.out.println("no eres muy listo no? Probablemente no deberias ir a Ravenclaw...");
                puntosRavenclaw--;
            }
        }
        maxPuntos=puntosGryffindor;
        String casa="GRYFFINDOR";

        if (puntosRavenclaw>=maxPuntos){
            maxPuntos=puntosRavenclaw;
            casa="RAVENCLAW";
        }

        if (puntosHufflepuff>= maxPuntos){
            maxPuntos=puntosHufflepuff;
            casa="HUFFLEPUFF";
        }

        if (puntosSlytherin>=maxPuntos){//se que la gestion de desempates hace que haya mas probabilidades de que seas slytherin
            maxPuntos=puntosSlytherin;
            casa="SLYTHERIN";
        }
        System.out.printf("Vaya, vaya, vaya... %s, sera mejor que seas... %s!!!!\n",nombre, casa);
        System.out.println("Quieres conocer a otras personas de tu casa?");
        System.out.println("Aqui tienes tres ejemplos: ");
        List<Wizard> listaPersonajes=getPersonaje(casa.toLowerCase());
        for (int i = 0; i < 3; i++) {
            listaPersonajes.get(i).mostrarDatos();
        }
    }
}
