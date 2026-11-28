package pkg1;

class Derived extends Protection {
    Derived() {
        System.out.println("same package, derived class");
        System.out.println("n      = " + n);
        // System.out.println("n_priv = " + n_priv);   // private: not visible
        System.out.println("n_prot = " + n_prot);
        System.out.println("n_publ = " + n_publ);
    }
}
