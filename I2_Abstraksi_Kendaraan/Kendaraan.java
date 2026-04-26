package I2_Abstraksi_Kendaraan;

abstract class Kendaraan {
    abstract void bergerak();
}

class Mobil extends Kendaraan {
    @Override
    void bergerak() {
        System.out.println("Mobil bergerak dengan roda");
    }
}

class Sepeda extends Kendaraan {
    @Override
    void bergerak() {
        System.out.println("Sepeda bergerak dengan pedal");
    }
}