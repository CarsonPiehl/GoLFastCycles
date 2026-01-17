

void main() {
    IO.println(String.format("Hello and welcome!"));

    IO.println();

    TestClass tc = new TestClass(42);

    IO.println(
            String.format("Made a TestClass with name %d and secret %d",
                    tc.getMyName(), tc.getMySecret()
            )
    );


    for (int i = 1; i <= 5; i++) {
        IO.println("i = " + i);
    }
}
