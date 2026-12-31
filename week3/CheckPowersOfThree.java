public class CheckPowersOfThree {
    public boolean checkPowersOfThree(int n) {
        while (n > 0) {
            if (n % 3 == 2) {
                return false;
            }
            n /= 3;
        }
        return true;
    }

    public static void main(String[] args) {
        CheckPowersOfThree obj = new CheckPowersOfThree();
        System.out.println(obj.checkPowersOfThree(12)); // true
        System.out.println(obj.checkPowersOfThree(91)); // true
        System.out.println(obj.checkPowersOfThree(21)); // false
    }
}