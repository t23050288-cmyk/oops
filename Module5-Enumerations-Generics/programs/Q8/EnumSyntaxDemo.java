enum Direction { NORTH, EAST, SOUTH, WEST }

public class EnumSyntaxDemo {
    public static void main(String[] args) {
        // general form: enum-type[] array = enum-type.values();
        Direction[] dirs = Direction.values();
        System.out.println("values() length = " + dirs.length);

        // general form: enum-type constant = enum-type.valueOf("NAME");
        Direction d = Direction.valueOf("SOUTH");
        System.out.println("valueOf gives " + d + " at index " + d.ordinal());

        System.out.println("First constant = " + dirs[0]);
        System.out.println("Last constant  = " + dirs[dirs.length - 1]);
    }
}
