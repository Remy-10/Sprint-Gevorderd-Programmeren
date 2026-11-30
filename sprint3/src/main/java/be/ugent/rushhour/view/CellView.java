package be.ugent.rushhour.view;

import be.ugent.rushhour.model.Direction;
import be.ugent.rushhour.model.IRushHourGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CellView extends JPanel {

    public static final int CELL_WIDTH = 80;
    public static final int CELL_HEIGHT = 80;

    public static Point dragStart;
    public static Point dragEnd;

    private Color color;

    private boolean topLeftRounded;
    private boolean topRightRounded;
    private boolean bottomLeftRounded;
    private boolean bottomRightRounded;


    private IRushHourGame game;
    private RushHourView view;
    private int column;
    private int row;

    public CellView(RushHourView view, IRushHourGame game, int column, int row) {

        final class DirectionStepPair{
            public Direction direction;
            public int step;
            public DirectionStepPair(Direction direction, int step){
                this.direction = direction;
                this.step = step;
            }
        }

        this.view = view;
        this.game = game;
        this.column = column;
        this.row = row;


        color = Color.WHITE;

        setPreferredSize(
                new Dimension(
                        CELL_WIDTH,
                        CELL_HEIGHT));

        setOpaque(false);

        // mouselistener
        addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {
                dragStart = e.getPoint();
                System.out.println("dragStart is " + dragStart);
            }

            private DirectionStepPair computeDirection(Point dragEnd){
                int delta = 0;
                Direction direction = null;
                int x = dragEnd.x;
                int y = dragEnd.y;
                if(0<=x && x<=CELL_WIDTH){
                    if(y<0){
                        delta = (1-y/CELL_HEIGHT);
                        direction = Direction.UP;
                    }
                    else if(y>CELL_HEIGHT){
                        delta = y/CELL_HEIGHT;
                        direction = Direction.DOWN;
                    }
                }
                if(0<=y && y<=CELL_HEIGHT){
                    if(x<0){
                        delta = (1-x/CELL_WIDTH);
                        direction = Direction.LEFT;
                    }
                    else if(x>CELL_WIDTH){
                        delta = x/CELL_WIDTH;
                        direction = Direction.RIGHT;
                    }
                }
                return new DirectionStepPair(direction, delta);
            }

            @Override
            public void mouseReleased(MouseEvent e) {

                Point dragEnd = e.getPoint();
                System.out.println("dragEnd is " + dragEnd);

                System.out.println("col,row is " + column + " " + row);
                //+/Direction direction = game.getDirection(column, row);
                //+/System.out.println("direction is " + direction);

                DirectionStepPair directionStep = computeDirection(dragEnd);
                Direction direction = directionStep.direction;
                int step = directionStep.step;

                if (direction != null) {

                    game.moveVehicleAt(column, row, direction, step);
                    view.updateBoard();

                    if(game.isSolved()){
                        JOptionPane.showMessageDialog(
                                view,
                                "Puzzle solved!");
                    }

                }
            }
        });
    }

    /*
    public int getNumberOfSteps(int dx, int dy) {
        int dz = Math.max(Math.abs(dx), Math.abs(dy));
        return 1 + dz / ((CELL_HEIGHT + CELL_WIDTH) / 2);
    }*/

    //+/ niet meer nodig
    /*
    public Direction getDirection(int dx, int dy) {
        if (Math.abs(dx) > Math.abs(dy) * 2) {
            if (dx > 0) {
                return Direction.RIGHT;
            } else {
                return Direction.LEFT;
            }
        } else if (Math.abs(dy) > Math.abs(dx) * 2) {
            if (dy > 0) {
                return Direction.DOWN;
            } else {
                return Direction.UP;
            }
        }
        return null;
    }
    */


    public void setColor(Color color) {
        this.color = color;
        repaint();
    }

    public void setRoundedCorners(
            boolean topLeft,
            boolean topRight,
            boolean bottomLeft,
            boolean bottomRight) {

        this.topLeftRounded = topLeft;
        this.topRightRounded = topRight;
        this.bottomLeftRounded = bottomLeft;
        this.bottomRightRounded = bottomRight;

        repaint();
    }

    public void setRoundedCorners(boolean[] corners) {
        this.topLeftRounded = corners[0];
        this.topRightRounded = corners[1];
        this.bottomLeftRounded = corners[2];
        this.bottomRightRounded = corners[3];
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);


        Shape shape = createCellShape();


        g2.setColor(color);
        g2.fill(shape);

        //g2.setColor(Color.GRAY); // de randen van de shape, die soms vierkant is en soms afgerond
        //g2.draw(shape);

        g2.dispose();
    }

    private Shape createCellShape() {

        int radius = 30;

        int w = getWidth();
        int h = getHeight();

        return new RoundedCornerRectangle(
                0,
                0,
                w - 1,
                h - 1,
                radius,
                topLeftRounded,
                topRightRounded,
                bottomLeftRounded,
                bottomRightRounded);
    }


}
