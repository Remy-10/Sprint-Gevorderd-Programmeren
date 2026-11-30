package be.ugent.rushhour.view;

import be.ugent.rushhour.model.DPoint;
import be.ugent.rushhour.model.Direction;
import be.ugent.rushhour.model.RushHourGame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class RushHourView extends JFrame {

    private final RushHourGame game;

    private CellView[][] cells;

    private Map<String, Color> colorTranslation = Stream.of(new Object[][]{
            {"rood", Color.RED},
            {"oranje", Color.ORANGE},
            {"geel",Color.YELLOW},
            {"groen",Color.GREEN},
            {"blauw",Color.CYAN},
            {"indigo",Color.BLUE},
            {"violet",Color.MAGENTA},
            {"roze",Color.PINK},
            {"wit",Color.WHITE},
            {"grijs",Color.LIGHT_GRAY},
           // {"golddd",Color.RGBtoHSB(255,204,5)}
            {"goud",new Color(255,204,5)},
            {"red",Color.RED}
    }).collect(Collectors.toMap(data -> (String) data[0], data -> (Color) data[1]));

    /*

yellow HORIZONTAL 2 4 0
greenn VERTICAL 2 3 0
REDRED HORIZONTAL 2 3 2
purple VERTICAL 2 5 1
pinkkk VERTICAL 2 2 1
blueee HORIZONTAL 2 0 3
indigo HORIZONTAL 3 2 3
orange VERTICAL 2 5 3
     */
    public RushHourView(RushHourGame game) {

        this.game = game;

        createComponents();
        updateBoard();

        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void createComponents() {

        JPanel boardPanel = new JPanel(
                new GridLayout(
                        game.getRowCount(),
                        game.getColumnCount()));

        boardPanel.setBackground(Color.BLACK); // anders zijn er witte hoekjes aan de afgeronde autohoeken

        cells = new CellView[game.getColumnCount()][game.getRowCount()];

        for (int row = 0; row < game.getRowCount(); row++) {

            for (int column = 0; column < game.getColumnCount(); column++) {

                CellView cell = new CellView(this, game, column, row);

                cells[column][row] = cell;
                boardPanel.add(cell);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        JButton moveButton = new JButton("Move vehicle away from 5th column, 3rd row, to the right");

        moveButton.addActionListener(e -> {

            game.moveVehicleAt(4,2, Direction.RIGHT,1);

            updateBoard();

            if (game.isSolved()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Puzzle solved!");
            }
        });

        add(moveButton, BorderLayout.SOUTH);
    }

    public void updateBoard() {

        for (int row = 0; row < game.getRowCount(); row++) {

            for (int column = 0; column < game.getColumnCount(); column++) {

                String colorString = game.getColorOfVehicleAt(column, row);
                Color color;
                if (colorString.startsWith("#")){
                    color = Color.decode(colorString);
                }
                else{
                    color = colorTranslation.get(colorString);
                }

                boolean[] roundedCorners = game.getRoundedCornersAt(column,row);

                CellView cell = cells[column][row];

                cell.setColor(color);
                cell.setRoundedCorners(roundedCorners);

            }
        }
    }
}