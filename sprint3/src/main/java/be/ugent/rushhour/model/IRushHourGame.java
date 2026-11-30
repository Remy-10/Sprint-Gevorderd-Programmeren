package be.ugent.rushhour.model;

public interface IRushHourGame {
    int getRowCount();
    int getColumnCount();
    String getColorOfVehicleAt(int column, int row);
    boolean[] getRoundedCornersAt(int column, int row);
    void moveVehicleAt(int column, int row, Direction direction, int steps);
    boolean isSolved();
}
