package Interfacee;

public class IntefaceOrnek {
    public static void main(String[] args) {

    }
}
abstract class Sarkici{
    abstract void sarkiSöyle();
}
class Arabesk extends Sarkici{
    @Override
    void sarkiSöyle() {
        System.out.println("Arabesk şarkısı söylüyor ");
    }
    void sahnedeSigaraIc(){
        System.out.println("Sahnede sigara içilir");
    }
}
class Pop extends Sarkici{

    @Override
    void sarkiSöyle() {
        System.out.println("POp şarkısı söylüyor");
    }
    void dansEt(){
        System.out.println("Sahnede dans et");
    }
}
