package Game2;

public class ElectricityBox extends Item2 {

    private boolean opened = false;

    public ElectricityBox() {
        super("electricity box", true);
    }

    @Override
    public void open(Game2 game) {
        if (!opened) {
            Game2.print("You open the electricity box.");
            Game2.print("You see the switches controlling the house.");
            opened = true;
        } else {
            Game2.print("The electricity box is already open.");
        }
    }

    @Override
    public void close(Game2 game) {
        if (opened) {
            Game2.print("You close the electricity box.");
            opened = false;
        } else {
            Game2.print("The electricity box is already closed.");
        }
    }
}