public class Main {

    public static void main(String[] args) {
      //  get_num(1,1,1,1,1);

        String[] name = {"muhamad", "aydana", "arslan"};

        for (String s:name){
            System.out.println("is java developer: "+s);
        }
    }

    public static void get_num(int...a){
        int s = 0;
        for (int i = 0; i<a.length; i++){
              s += a[i];
        }
        System.out.println(s);

        System.out.println();
    }


}