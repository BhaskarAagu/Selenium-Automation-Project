package main.java.Intro;


public class MethodsPractice {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        MethodsPractice obj = new MethodsPractice();
//		obj.getdata();
        String name = obj.getdata();
        System.out.println(name);

    }

    public String getdata()
    {
        System.out.println("writing method demo2");
        return "bhaskar";
    }

}

