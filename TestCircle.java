package Lessons.Constructor.Circle6;

public class TestCircle
{
    public static void main(String[]args)
    {
        Circle myCircle = new Circle(100,"red");
        Circle yourCircle = new Circle(100,"red");

        System.out.println(myCircle.equals(yourCircle));

        System.out.println(myCircle); //calling .toString() method to compare with next lesson
    }
}
//comparing multiple properties' value between 2 objects
