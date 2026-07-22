package day7;
class frist{
    public void display() {
        System.out.println("This is the first class");
    }

}
class second extends frist{
    public void display() {
        System.out.println("This is the second class");
    }
}
class third extends second{
    public void display() {
        System.out.println("This is the third class");
    }
}
public class hybridclass {
    public static void main(String[] args) {
        third obj = new third();
        obj.display();
    }

}
