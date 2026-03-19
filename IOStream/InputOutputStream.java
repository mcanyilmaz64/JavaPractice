package IOStream;

import java.io.*;

public class InputOutputStream {

    public static void main(String[] args) {
        dosyayaYaz();
        dosyadanOku();
    }

    private static void dosyayaYaz() {


        Ogrenci ogrenci1 =new Ogrenci(1,false,"mcy");
        Ogrenci ogrenci2 =new Ogrenci(2,true,"mcy2");
        try(    DataOutputStream        dataOutputStream=new DataOutputStream(new BufferedOutputStream(new FileOutputStream("ogrenciler.dat")));
) {
            dataOutputStream.writeInt(ogrenci1.id);
            dataOutputStream.writeBoolean(ogrenci1.aktif);
            dataOutputStream.writeUTF(ogrenci1.isim);
            dataOutputStream.writeInt(ogrenci2.id);
            dataOutputStream.writeBoolean(ogrenci2.aktif);
            dataOutputStream.writeUTF(ogrenci2.isim);// sıralama önemli
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private static void dosyadanOku() {
        DataInputStream dataInputStream= null;
        boolean dosyaSonu = false;
        try {
            dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream("ogrenciler.dat")));
            Ogrenci okunan1;
            while (!dosyaSonu)
            {
                try {
                    Integer id = dataInputStream.readInt();
                    Boolean aktif = dataInputStream.readBoolean();
                    String isim = dataInputStream.readUTF();
                    okunan1 = new Ogrenci(id,aktif,isim);
                    System.out.println("Ogrenci : " + okunan1);
                }
                catch (EOFException E){
                    dosyaSonu=true;
                }

            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
class Ogrenci{
    int id;
    String isim;
    boolean aktif;

    public Ogrenci(int id, boolean aktif, String isim) {
        this.id = id;
        this.aktif = aktif;
        this.isim = isim;
    }

    @Override
    public String toString() {
        return "Ogrenci{" +
                "id=" + id +
                ", isim='" + isim + '\'' +
                ", aktif=" + aktif +
                '}';
    }
}
