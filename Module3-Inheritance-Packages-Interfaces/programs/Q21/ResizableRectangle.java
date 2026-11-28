interface Resizable {
    void resizeWidth(int width);
    void resizeHeight(int height);
}

class Rectangle implements Resizable {
    private int width, height;

    Rectangle(int width, int height) { this.width = width; this.height = height; }

    public void resizeWidth(int width)  { this.width = width; }
    public void resizeHeight(int height) { this.height = height; }

    void show() { System.out.println("Width = " + width + ", Height = " + height + ", Area = " + (width * height)); }
}

public class ResizableRectangle {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 5);
        r.show();

        Resizable ref = r;
        ref.resizeWidth(20);
        ref.resizeHeight(8);
        r.show();
    }
}
