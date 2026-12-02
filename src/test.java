
public class test {

    public static void main(String[] args) {

        if (calculator.add(3, 2) != 4) {
            throw new RuntimeException("Test Failed");
        }

        System.out.println("All tests passed!");
        System.out.println("great job!");
    }
}

