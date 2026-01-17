import java.util.Iterator;
import java.util.NoSuchElementException;

// Iterator that returns the coordinates of the grid in row major order, all
// coordinates are zero indexed.
public class RowMajorIterator implements Iterator<Grid.GridPoint> {

    // @field Cursor is a row-major index of the
    // provided grid.
    private int cursor;
    private final Grid.GridPoint dimensions;

    private RowMajorIterator(Grid.GridPoint d) {
        dimensions = d;
        cursor = 0;
    }

    public static RowMajorIterator ofGrid(Grid<?> g) {
        return new RowMajorIterator(g.getSize());
    }

    public static RowMajorIterator ofDimension(Grid.GridPoint dim) {
        return new RowMajorIterator(dim);
    }

    public boolean hasNext() {
        final int size = dimensions.x() * dimensions.y();
        return cursor < size;
    }

    public Grid.GridPoint next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }

        int y = cursor / dimensions.x();
        int x = cursor % dimensions.x();

        cursor++;
        return new Grid.GridPoint(x, y);
    }
}
