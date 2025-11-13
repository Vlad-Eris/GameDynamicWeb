package game;

public class House {
    private int x, y;
    private int width, length;
    private String material;
    private String roofType;

    public House(int x, int y, int width, int length, String material, String roofType) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.length = length;
        this.material = material;
        this.roofType = roofType;
    }

    public boolean occupies(int x, int y, int width, int length) {
        return !(x + width <= this.x || this.x + this.width <= x
                || y + length <= this.y || this.y + this.length <= y);
    }

    public String describe() {
        return "House (" + material + ", " + roofType + ") at (" + x + "," + y + "), size: " + width + "x" + length;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getLength() { return length; }
}