package stackOrnek;

import java.util.ArrayList;

public class YiginYapisi {
    public static void main(String[] args) {

        StackExample s1 = new StackExample();

    }
}
class StackExample{

    ArrayList<Object> st= new ArrayList<>();

    public StackExample() {
        st = new ArrayList<>();
    }

    public boolean bosMu(){
        if (st.isEmpty())
            return false;
        else
            return true;
    }

    public int kacElemanVar(){
        int eleman = st.size();
        return eleman;
    }

    public Object elemanAl(){
       return st.get(kacElemanVar()-1);
    }

    public Object pop(){
        Object geriDonecekEleman = st.get(kacElemanVar()-1);
        st.remove(kacElemanVar()-1);
        return geriDonecekEleman;
    }

    public void push(Object eklenecekEleman){
        st.add(eklenecekEleman);

    }

    public void yazdir(){
        for (int i = 0; i <st.size() ; i++) {
            System.out.println(st.get(i));
        }
    }

}
