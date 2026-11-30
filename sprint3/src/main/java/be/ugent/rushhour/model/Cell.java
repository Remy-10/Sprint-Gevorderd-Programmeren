package be.ugent.rushhour.model;

public class Cell {
    private int column;
    private int row;
    private boolean[] roundedCorners;
    private Car car;

    public Cell(int column, int row) {
        this.column = column;
        this.row = row;
        this.roundedCorners = new boolean[4];
        this.car = null;
    }

    public int getColumn() {
        return column;
    }
    public int getRow() {
        return row;
    }
    public DPoint getPosition(){
        return new DPoint(column, row);
    }
    public String getColor() {
        if(car == null){
            return "grijs";
        }
        return car.getColor();
    }


    // Car zal deze setter gebruiken
    public void setRoundedCorners(boolean topLeft,
                                  boolean topRight,
                                  boolean bottomLeft,
                                  boolean bottomRight) {
        roundedCorners = new boolean[]{topLeft, topRight, bottomLeft, bottomRight};
    }

    public boolean[] getRoundedCorners() {
        return roundedCorners;
    }

    public Car getCar() {
        return car;
    }
    public void setCar(Car car){
        this.car = car;
    }
}

