import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public abstract class GridTest<T extends Grid<T>> {

    protected abstract T createGrid(int rows, int cols);


    @Test
    void setBasic() {
        int width = 3;
        int height = 3;

        T empty = createGrid(width, height);
        Grid.GridPoint zeroZero = new Grid.GridPoint(0, 0);
        empty.set(zeroZero);
        assertTrue(empty.get(zeroZero), "Failed to have the center point stay the same.");
        RowMajorIterator rm = RowMajorIterator.ofGrid(empty);
        rm.forEachRemaining(gp -> {
            assertTrue(gp.equals(zeroZero) || (!empty.get(gp)),
                    "One of the other points were set.");
        });
    }

    @Test
    void setAllBasic() {
        int width = 3;
        int height = 3;
        T g = createGrid(width, height);
        RowMajorIterator.ofGrid(g).forEachRemaining(g::set);

        RowMajorIterator.ofGrid(g).forEachRemaining(gp -> {
            assertTrue(g.get(gp), "One of the points was not set.");
        });
    }

    @Test
    void setBasicManyDim() {
        RowMajorIterator.ofDimension(new Grid.GridPoint(10, 10)).forEachRemaining(
            gridDims -> {
                if (gridDims.x() < 1 || gridDims.y() < 1) {
                    return;
                }

                T empty = createGrid(gridDims.x(), gridDims.y());
                Grid.GridPoint zeroZero = new Grid.GridPoint(0, 0);
                empty.set(zeroZero);
                assertTrue(empty.get(zeroZero), "Failed to have the center point stay the same.");
                RowMajorIterator rm = RowMajorIterator.ofGrid(empty);
                rm.forEachRemaining(gp -> {
                    assertTrue(gp.equals(zeroZero) || (!empty.get(gp)),
                            "One of the other points were set.");
                });
            }
        );
    }

    @Test
    void setAllBasicManyDim() {
        RowMajorIterator.ofDimension(new Grid.GridPoint(10, 10)).forEachRemaining(
            gridDims -> {
                T g = createGrid(gridDims.x(), gridDims.y());
                RowMajorIterator.ofGrid(g).forEachRemaining(g::set);

                RowMajorIterator.ofGrid(g).forEachRemaining(gp -> {
                    assertTrue(g.get(gp), "One of the points was not set.");
                });
            }
        );
    }

    // Checking that repeated sets don't somehow break things
    @Test
    void repeatedSetAllBasicManyDim() {
        RowMajorIterator.ofDimension(new Grid.GridPoint(10, 10)).forEachRemaining(
                gridDims -> {
                    T g = createGrid(gridDims.x(), gridDims.y());
                    RowMajorIterator.ofGrid(g).forEachRemaining(g::set);
                    RowMajorIterator.ofGrid(g).forEachRemaining(g::set);
                    RowMajorIterator.ofGrid(g).forEachRemaining(g::set);

                    RowMajorIterator.ofGrid(g).forEachRemaining(gp -> {
                        assertTrue(g.get(gp), "One of the points was not set.");
                    });
                }
        );
    }

    @Test
    void unset() {

    }

    @Test
    void get() {
    }

    @Test
    void deepCopy() {
    }

    @Test
    void getSize() {
    }
}