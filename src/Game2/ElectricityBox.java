
package Game2;

public class ElectricityBox extends Item2 {

    private boolean unlocked = false;

    public ElectricityBox() {
        super("electrical box", false);
    }

    @Override
    public void open(Game2 game) {

        if (unlocked) {
            Game2.print("The electrical box is already unlocked!");
            return;
        }

        if (Game2.hasItem("key")) {

            unlocked = true;

            Game2.print("You use the key to unlock the electrical box!");
            Game2.print("You open the electrical box.");
            Game2.print("Inside, you see a power switch.");

        } else {

            Game2.print("The electrical box is locked!");
            Game2.print("You need to find a key to open it.");
        }
    }

    @Override
    public void use() {

        if (!unlocked) {
            Game2.print("The electrical box is locked!");
            Game2.print("Find a key and unlock it first.");
            return;
        }

        if (Game2.powerOn) {
            Game2.print("The electricity is already on!");
            return;
        }

        Game2.powerOn = true;

        Game2.print("You flip the power switch!");
        Game2.print("The electricity turns on throughout the house!");
        Game2.print("The soundboard in the Stream Room lights up!");
        Game2.print("You can now start your stream go to your stream room and turn on your camera"
        		+ "!");
    }
}
