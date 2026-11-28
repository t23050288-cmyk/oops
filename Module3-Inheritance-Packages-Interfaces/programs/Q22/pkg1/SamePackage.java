package pkg1;

class SamePackage {
    SamePackage() {
        Protection pro = new Protection();
        System.out.println("same package, non subclass");
        System.out.println("n      = " + pro.n);
        // System.out.println("n_priv = " + pro.n_priv);   // private: not visible
        System.out.println("n_prot = " + pro.n_prot);
        System.out.println("n_publ = " + pro.n_publ);
    }
}
