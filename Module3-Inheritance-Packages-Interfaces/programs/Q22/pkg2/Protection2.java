package pkg2;

class Protection2 extends pkg1.Protection {
    Protection2() {
        System.out.println("other package, derived class");
        // System.out.println("n      = " + n);        // default: not visible
        // System.out.println("n_priv = " + n_priv);   // private: not visible
        System.out.println("n_prot = " + n_prot);
        System.out.println("n_publ = " + n_publ);
    }
}
