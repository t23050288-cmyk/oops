package pkg1;

public class Protection {
    int n = 1;                 // default: package only
    private int n_priv = 2;    // class only
    protected int n_prot = 3;  // package + subclass
    public int n_publ = 4;     // everywhere

    public Protection() {
        System.out.println("base constructor of pkg1.Protection");
        System.out.println("n      = " + n);
        System.out.println("n_priv = " + n_priv);
        System.out.println("n_prot = " + n_prot);
        System.out.println("n_publ = " + n_publ);
    }
}
