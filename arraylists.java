import java.util.ArrayList;

public class arraylists {
    public static void main(String[] args) {
        ArrayList <Integer> al = new ArrayList<>();
        al.add(1);
        al.add(3);
        // System.out.println(al.get(0));
        al.set(0,4);
        al.add(5);
        al.add(7);
        // System.out.println(al);
        // al.remove(2);
        // System.out.println(al.contains(4));
        // System.out.println(al.size());
        // for(int i = al.size()-1; i>=0;i--){
        //     System.out.print(al.get(i) + " ");
        // }
        System.out.println(max(al));
    }
    public static int max(ArrayList <Integer> al){
        int max = Integer.MIN_VALUE;
        for(int i = 0;i<=al.size()-1;i++){
            if(al.get(i)>max){
                max = al.get(i);
            }
        }
        return max;
    }
}