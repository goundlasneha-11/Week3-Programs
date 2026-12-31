public class IntegerReplacement {
    public int integerReplacement(int n) {
        long num = n;
        int steps = 0;

        while (num != 1) {
            if ((num & 1) == 0) {
                num >>= 1;
            } else if (num == 3 || (num & 3) == 1) {
                num -= 1;
            } else {
                num += 1;
            }
            steps++;
        }

        return steps;
    }

    public static void main(String[] args) {
        IntegerReplacement obj = new IntegerReplacement();
        System.out.println(obj.integerReplacement(8)); // 3
        System.out.println(obj.integerReplacement(7)); // 4
        System.out.println(obj.integerReplacement(4)); // 2
    }
}