
package Game2;

public class KitchenDrawer extends Item2 {

    private boolean opened = false;
    private boolean unlocked = false;

    public KitchenDrawer() {
        super("kitchen drawer", true);
    }

    public void unlock() {
        if (!unlocked) {
            unlocked = true;
            Game2.print("The MagicSeal glows brightly!");
            Game2.print("The kitchen drawer has been unlocked!");
        } else {
            Game2.print("The drawer is already unlocked.");
        }
    }

    @Override
    public void open(Game2 game) {

        if (!unlocked) {
            Game2.print("The kitchen drawer is locked.");
            Game2.print("You need the MagicSeal to unlock it.");
            return;
        }

        if (!opened) {
            Game2.print("You open the kitchen drawer.");
            Game2.print("You find a mysterious note!");

            Item2 note = new Item2("secret note");
            Game2.addInventoryItem(note);

            opened = true;
        } else {
            Game2.print("The drawer is already open.");
        }
    }

    @Override
    public void close(Game2 game) {
        Game2.print("You close the kitchen drawer.");
        opened = false;
    }
}
