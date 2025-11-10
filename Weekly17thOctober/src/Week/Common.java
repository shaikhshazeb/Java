package Week;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.List; 

public class Common {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);      
        ArrayList<Integer> al1 = new ArrayList<>();
        for(int i = 0; i < 5; i++) {
            al1.add(sc.nextInt());
        }
        
        ArrayList<Integer> al2 = new ArrayList<>();
        for(int i = 0; i < 5; i++) {
            al2.add(sc.nextInt());
        }
        
        List<Integer> common = new ArrayList<>(); 

        for(int i = 0; i < al1.size(); i++) {
            for(int j = 0; j < al2.size(); j++) {
                if(al1.get(i) == al2.get(j)) { 
                    common.add(al1.get(i));
                }
            }
        }
        System.out.println("Common elements are: " + common);
        
        sc.close(); 
    }
}
