package day18;
import java.util.LinkedList;
public class LLsum {
    public static void main(String[] args) {
       LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        int sum = 0;
        for (int i = 1; i < list.size(); i += 2) {
            sum += list.get(i);
        }

        System.out.println("Sum of even elements in the linked list: " + sum);
    }
}

//leetcode
/*
cur = head
while(cur != null){
if(count % 2 == 0){
    sum += cur.val
}
    cur = cur.next;
    count++;
}
*/
