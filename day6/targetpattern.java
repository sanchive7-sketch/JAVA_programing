package day6;

public class targetpattern {
    public static void main(String[] args) {
        String str="ababef";
        String pattern="ba";
        
        for(int i=0;i<str.length()-pattern.length()+1;i++){
            if(str.substring(i,i+pattern.length()).equals(pattern)){
               System.out.println("Pattern found at index: "+i);
            }
        }
        
    }
}
