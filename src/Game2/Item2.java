
package Game2;

public class Item2 {

    private String name;
    private boolean heavy;

    public Item2(String n) {
        name = n;
        heavy = false;
    }

    public Item2(String n, boolean h) {
        name = n;
        heavy = h;
    }

    public String getName() {
        return name;
    }

    public void setName(String n) {
        name = n;
    }

    public boolean isHeavy() {
        return heavy;
    }

    @Override
    public String toString() {
        return name;
    }

    public void use() {
        Game2.print("You can't use this item.");
    }

    public void open(Game2 game) {
        Game2.print("You can't open this item.");
    }

    public void close(Game2 game) {
        Game2.print("You can't close this item.");
    }

    public void read(Game2 game) {


if (name.equalsIgnoreCase("secret note")) {

    Game2.print("You unfold the mysterious note you need to start the stream!!, go in the basement "
  		+ "find the electricity box and open it with the key, then turn on the electricy !!");


        } else {

            Game2.print("You can't read this item.");
        }
    }
    
    
}
