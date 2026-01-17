public class TestClass {
    private final int mySecret = 5;
    private final int myName;

    public int getMySecret() {
        return mySecret;
    }

    public int getMyName() {
        return myName;
    }

    public TestClass(int myName) {
        this.myName = myName;
    }
}
