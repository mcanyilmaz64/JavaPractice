package SiniflarSorular;

public class Soru2 {
    public static void main(String[] args) {

    Student arr[] = new Student[100];

        for (int i = 0; i < arr.length ; i++) {
            int random = (int)(Math.random()*100);
            int random2 = (int)(Math.random()*1000);
            Student yeni = new Student(random,random2);
            arr[i]=yeni;
        }
       /* for (int i = 0; i < 100; i++) {
            System.out.println("ID : " + arr[i].id + " Not : " + arr[i].not);
        }*/
        Sirala(arr);

    }
    public static void Sirala(Student stud[]){
        int max = stud[0].not;
        Student temp ;
        for (int i = 0; i <stud.length-1 ; i++) {
            for (int j = i+1; j < stud.length ; j++) {
                if (stud[i].not<stud[j].not){
                    temp = stud[i];
                    stud[i] =stud[j];
                    stud[j] = temp;
                }
            }

        }
        for (int i = 0; i < 100; i++) {
            System.out.println("ID : " + stud[i].id + " Not : " + stud[i].not);
        }


    }

    static class Student{
    public int id;
    public int not;

        public Student(int not, int id) {
            this.not = not;
            this.id = id;
        }
    }

}
