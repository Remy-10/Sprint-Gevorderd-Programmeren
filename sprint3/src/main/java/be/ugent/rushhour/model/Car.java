package be.ugent.rushhour.model;

public class Car {
    private final int length;
    private final String color;
    private Cell[] cells;
    private final Orientation orientation;
    private final Board board;

    public Car(Board board, String color, Orientation orientation, int length) {
        this.board = board;
        this.color = color;
        this.orientation = orientation;
        this.length = length;
    }

    public Orientation getOrientation() {
        return orientation;
    }

    public void setCells(Cell[] cells) {
        this.cells = cells;
        setRoundedCornersOfCells();
    }

    private void setRoundedCornersOfCells() {
        if (orientation == Orientation.HORIZONTAL) {
            cells[0].setRoundedCorners(true, false, true, false);
            for (int i = 1; i < cells.length - 1; i++) {
                cells[i].setRoundedCorners(false, false, false, false);
            }
            cells[cells.length - 1].setRoundedCorners(false, true, false, true);
        } else {
            cells[0].setRoundedCorners(true, true, false, false);
            for (int i = 1; i < cells.length - 1; i++) {
                cells[i].setRoundedCorners(false, false, false, false);
            }
            cells[cells.length - 1].setRoundedCorners(false, false, true, true);
        }
    }

    public String getColor() {
        return color;
    }

    public boolean canMove(Direction direction, int steps) {
        if (direction.orientation != this.orientation) {
            return false;
        }

        for (int i = 0; i < cells.length; i++) {
            int newX = cells[i].getColumn() + steps * direction.dx;
            int newY = cells[i].getRow() + steps * direction.dy;


            if (!board.cellIsFree(newX, newY)) {
                return false;
            }
        }
        return true;
    }

    public void move(Direction direction, int steps) {
        if (canMove(direction, steps)) {
            DPoint[] newPositions = new DPoint[cells.length];
            DPoint verschuiving = new DPoint(steps * direction.dx, steps * direction.dy);
            for (int i = 0; i < cells.length; i++) {
                newPositions[i] = cells[i].getPosition().plus(verschuiving);
            }

            // verwijder auto van vorige plaats
            for (Cell cell : cells) {
                cell.setCar(null);
                cell.setRoundedCorners(false, false, false, false);
            }

            // voeg auto toen aan nieuwe plaats
            board.placeCar(this, newPositions[0].x, newPositions[0].y);
        }
    }

    public int getLength() {
        return length;
    }

    public Cell getUpperLeftCell() {
        return cells[0];
    }
}
