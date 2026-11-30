package be.ugent.rushhour.model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Board {
    private Cell[][] cells;
    private List<Car> cars;
    private Car specialCar;
    private final int WIDTH;
    private final int HEIGHT;

    public Board(String filename) throws FileNotFoundException {
        cars = new ArrayList<>();
        try (Scanner scFile = new Scanner(new File(filename))) {
            int width = scFile.nextInt();
            int height = scFile.nextInt();
            cells = new Cell[width][height];
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    cells[x][y] = new Cell(x, y);
                }
            }

            scFile.nextLine(); // om klaar te staan aan het begin van de tweede regel
            while (scFile.hasNext()) {
                Scanner sc = new Scanner(scFile.nextLine());
                sc.useDelimiter(" ");
                Car car = new Car(this, sc.next(), Orientation.valueOf(sc.next()), sc.nextInt());
                placeCar(car, sc.nextInt(), sc.nextInt());
                cars.add(car);

                if(    car.getColor().equalsIgnoreCase("red")
                    || car.getColor().equalsIgnoreCase("rood")){
                    specialCar = car;
                }
            }
            WIDTH = width;
            HEIGHT = height;
            if(specialCar == null){
                throw new RuntimeException("Er werd geen rode auto gevonden...");
            }
        }
    }

    public void placeCar(Car car, int column, int row) {
        int dx = 1;
        int dy = 0;
        if (car.getOrientation() == Orientation.VERTICAL) {
            dx = 0;
            dy = 1;
        }

        Cell[] cellsForCar = new Cell[car.getLength()];
        for (int i = 0; i < car.getLength(); i++) {
            cellsForCar[i] = cells[column + i*dx][row+i*dy];
            cellsForCar[i].setCar(car);
        }

        car.setCells(cellsForCar); // en de auto zal dan zelf de ronde hoeken zetten
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int y = 0; y < cells[0].length; y++) {
            for (int x = 0; x < cells.length; x++) {
                builder.append("\t").append(cells[x][y].getColor());
            }
            builder.append("\n");
        }
        return builder.toString();
    }

    public Cell getCell(int column, int row) {
        return cells[column][row];
    }

    public List<Car> getCars() {
        return cars;
    }

    public int getRowCount() {
        return cells[0].length;
    }

    public int getColumnCount() {
        return cells.length;
    }

    public boolean cellIsFree(int column, int row) {
        if (!partOfBoard(column, row)) {
            return false;
        }
        return cells[column][row].getCar() == null;
    }

    public boolean partOfBoard(int column, int row) {
        return column >= 0 && column < WIDTH && row >= 0 && row < HEIGHT;
    }

    public Car getSpecialCar(){
        return specialCar;
    }
}
