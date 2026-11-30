package be.ugent.rushhour.model;

public class DPoint {

    public int x;
    public int y;

    public DPoint(int x, int y){
        this.x = x;
        this.y = y;
    }

    public DPoint plus(DPoint ander){
        return new DPoint(this.x+ander.x, this.y+ander.y);
    }

    @Override
    public String toString(){
        return "("+x+","+y+")";
    }
}
