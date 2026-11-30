package be.ugent.rushhour.model;

public enum Direction {
    RIGHT(1,0,Orientation.HORIZONTAL), LEFT(-1,0, Orientation.HORIZONTAL), UP(0,-1,Orientation.VERTICAL), DOWN(0,1,Orientation.VERTICAL);

    public final int dx;
    public final int dy;
    public final Orientation orientation;

    Direction(int dx, int dy, Orientation orientation){
        this.dx = dx;
        this.dy = dy;
        this.orientation = orientation;
    }


}