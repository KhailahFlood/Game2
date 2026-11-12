package Game2;

public class KitchenDrawer extends Item2 {

    private boolean opened = false;

    public KitchenDrawer() {
        super("kitchen drawer", true);
    }

    @Override
    public void open(Game2 game) {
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