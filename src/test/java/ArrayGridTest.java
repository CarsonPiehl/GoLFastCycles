import static org.junit.jupiter.api.Assertions.*;

class ArrayGridTest extends GridTest<ArrayGrid> {
    @Override
    protected ArrayGrid createGrid(int width, int height) {
        return ArrayGrid.makeEmptyGrid(new Grid.GridPoint(width, height));
    }


}