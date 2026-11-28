package pkg2;

class OtherPackage {
    OtherPackage() {
        pkg1.Protection pro = new pkg1.Protection();
        System.out.println("other package, non subclass");
        // System.out.println("n      = " + pro.n);      // default: not visible
        // System.out.println("n_priv = " + pro.n_priv); // private: not visible
        // System.out.println("n_prot = " + pro.n_prot); // protected: not visible
        System.out.println("n_publ = " + pro.n_publ);
    }
}
