package IciceSiniflar;

public class YaziciSinif {

    private int privateDegisken=1;
    int defaultDegisken=2;
    protected int protectedDegisken=3;
    public int publicDegisken=4;

    private void privateMetot(){};
    void defaultMetot(){};
    protected void protectedMetot(){};
    public void publicMetot(){};

     class stringDiziYazdir{

        private int privateDegiskenDahili=1;
        int defaultDegiskenDahili=2;
        protected int protectedDegiskenDahili=3;
        public int publicDegiskenDahili=4;

        protected void StringDiziYazdir(String[] dizi){
            System.out.println(privateDegisken);
            System.out.println(defaultDegisken);
            System.out.println(protectedDegisken);
            System.out.println(publicDegisken);

            privateMetot();
            defaultMetot();
            protectedMetot();
            publicMetot();

            for(String temp : dizi)
                System.out.println(temp);
        }
    }


}
class A{
    class B{
        class C{

            public void metotC(){
                System.out.println("asdmöaskdm");
            }

        }
    }
}
