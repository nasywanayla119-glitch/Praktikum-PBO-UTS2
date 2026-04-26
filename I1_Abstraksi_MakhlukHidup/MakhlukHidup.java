package I1_Abstraksi_MakhlukHidup;

abstract class MakhlukHidup {
    abstract void bernapas();
}

class Manusia extends MakhlukHidup {
    @Override
    void bernapas() {
        System.out.println("Manusia bernapas dengan paru-paru");
    }
}

class Hewan extends MakhlukHidup {
    @Override
    void bernapas() {
        System.out.println("Hewan bernapas dengan berbagai cara");
    }
}