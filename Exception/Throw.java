package Exception;

public class Throw {

    public static void main(String[] args) {

        System.out.println(degerDondurenMetot());
        tryIcindeHata();


    }

    private static String tryIcindeHata() {

        String selam = "Merhaba";

        try {
            selam = selam + " try ";
            Exception e = new Exception();
            throw e;

        }
        catch (Exception e)
        {
            selam = selam + " catch ";
            return selam;

        }
        finally {
            selam = selam + " finally ";
            return selam;

        }
    }

    private static String degerDondurenMetot() {
        String selam = "Merhaba";

        try {
             selam = selam + " try ";
             return  selam ;
        }
        catch (Exception e)
        {
           selam = selam + " catch ";
           return selam;

        }
        finally {
           selam = selam + " finally ";
           return selam;

        }

    }
}
