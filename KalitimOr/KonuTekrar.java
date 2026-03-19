package KalitimOr;

public class KonuTekrar {
    public static void main(String[] args) {
    Hayvan hayvan = new Hayvan();
    hayvan.adiniSoyle();

    Hayvan hy = new Kartal();
    hy.adiniSoyle();
    ((Kartal)hy).uc();

    Panda panda = new Panda();
    panda.adiniSoyle();
    panda.oyna();

    }
}
class Hayvan {
    public void adiniSoyle(){
        System.out.println("Ben bir hayvan sınıfı nesnesiyim");
    }
}
class Kartal extends Hayvan{
    @Override
    public void adiniSoyle() {
        System.out.println("Ben kartal sınıf nesnesiyim");
    }
    public void uc(){
        System.out.println("Ben uçabilirim");
    }
}
class Panda extends Hayvan{
    @Override
    public void adiniSoyle() {
        System.out.println("Ben panda sınıf nesnesiyim ");
    }
    public void oyna(){
        System.out.println("Oyun oynamayı çok severim ");
    }
}