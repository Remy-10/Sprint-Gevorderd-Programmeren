package be.ugent.rushhour.model;

import java.io.FileNotFoundException;
import java.util.List;

public class RushHourGame implements IRushHourGame {

    private Board board;

    public RushHourGame(String filename) throws FileNotFoundException {
        board = new Board(filename);
    }


    @Override
    public int getRowCount() {
        return board.getRowCount();
    }

    @Override
    public int getColumnCount() {
        return board.getColumnCount();
    }

    @Override
    public String getColorOfVehicleAt(int column, int row) {
        Car car = board.getCell(column, row).getCar();
        if (car == null) {
            return "";
        }
        return car.getColor();
    }

    @Override
    public boolean[] getRoundedCornersAt(int column, int row) {
        return board.getCell(column, row).getRoundedCorners();
    }

    // enkel ter controle; mag later weg
    public List<Car> getCars() {
        return board.getCars();
    }

    @Override
    public void moveVehicleAt(int column, int row, Direction direction, int steps) {
        Car car = board.getCell(column, row).getCar();
        if(car!=null){
            car.move(direction, steps);
        }
    }

    @Override
    public boolean isSolved() {
        int columnOfSpecialCarRightEnd = board.getSpecialCar().getUpperLeftCell().getColumn() + (board.getSpecialCar().getLength() - 1);
        return columnOfSpecialCarRightEnd == board.getColumnCount() - 1;
    }

    @Override
    public String toString() {
        return board.toString();
    }
}
