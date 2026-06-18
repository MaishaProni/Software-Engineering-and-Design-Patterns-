
public class WoodenDoor implements IDoor {

    private int height;
    private int width;

    public WoodenDoor(int height, int width) {
        this.height = height;
        this.width = width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public int getWidth() {
        return width;
    }
}