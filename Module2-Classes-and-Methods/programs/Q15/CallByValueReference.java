class Number {
    int value;

    Number(int value) {
        this.value = value;
    }
}

public class CallByValueReference {
    static void changePrimitive(int x) {      // copy of value is passed
        x = x + 100;
        System.out.println("Inside method, x = " + x);
    }

    static void changeObject(Number n) {      // copy of reference is passed
        n.value = n.value + 100;
    }

    static void reassign(Number n) {          // new object, caller is not affected
        n = new Number(999);
    }

    public static void main(String[] args) {
        int a = 10;
        changePrimitive(a);
        System.out.println("After method, a = " + a);

        Number num = new Number(10);
        changeObject(num);
        System.out.println("After changeObject, value = " + num.value);

        reassign(num);
        System.out.println("After reassign, value = " + num.value);
    }
}
