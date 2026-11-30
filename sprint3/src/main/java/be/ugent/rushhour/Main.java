package be.ugent.rushhour;

import be.ugent.rushhour.model.*;
import be.ugent.rushhour.view.RushHourView;

import java.io.FileNotFoundException;
import java.util.List;

public class Main {

    private static String pathToTextFiles = System.getProperty("user.dir") + "/src/main/resources/be/ugent/rushhour/games/";
    private static String GAMEFILE = "carsFlying.txt";
    //private static String GAMEFILE = "carsMossyHollow_level05.txt";

    public static void main(String[] args){
        allerlaatsteVraag();
        opConsole();
        GUI();
    }

    // VOOR DE ALLERLAATSTE VRAAG
    public static void allerlaatsteVraag(){
        System.out.println("Hier komt code om het effect van bitoperatoren visueel na te gaan.");

    }

    // SPEL OP CONSOLE UITSCHRIJVEN
    public static void opConsole() {
        IRushHourGame game = null;
        try {
            game = new RushHourGame(pathToTextFiles + GAMEFILE);
            System.out.println(game.toString());

            List<Car> cars = ((RushHourGame) game).getCars();
            System.out.println(cars);

        } catch (FileNotFoundException e) {
            System.out.println("bestand niet gevonden" + e.getMessage());
        }

    }

    // GUI
    public static void GUI() {
        RushHourGame game = null;
        try {
            game = new RushHourGame(pathToTextFiles + GAMEFILE);
            RushHourView view = new RushHourView(game);
            view.setVisible(true);

            for(Car car : game.getCars()){
                for(Direction dir : Direction.values()){
                    for(int i=1; i<5;i++){
                        if(car.canMove(dir,i)) {
                            System.out.println(car.getColor()+" kan bewegen naar "+dir+" over "+i+" stappen");
                        }
                    }
                }
            }

            for(int i=2; i<4;i++){
                for(int k=2;k<4;k++){
                    //System.out.println(game.);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("bestand niet gevonden" + e.getMessage());
        }
    }

}
