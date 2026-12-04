
package Game2;
public class Laptop extends Item2 {

    public Laptop() {
        super("laptop", false);
    }

    @Override
    public void use() {
        Game2.print("You turn on the laptop.");
        Game2.print("You discover a saved video...");
        Game2.print("Someone has been secretly recording the house!");
    }
}
