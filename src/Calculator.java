public class Calculator {

    private int result = 0;

    public void add(int a) {
        this.result += a;
    }

    public void multiply(int a) {
        this.result *= a;
    }

    public void clear() {
        this.result = 0;
    }

    public int getResult() {
        return this.result;
    }

    public boolean untested(boolean someValue) {
        if(someValue) {
            return false;
        }

        return true;
    }
}
