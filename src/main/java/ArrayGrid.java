import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ArrayGrid implements Grid<ArrayGrid> {
    // Intention of this class is to implement Grid as lists
    // being backed by arrays. This should give a few benefits:

    // 1. Illegal to change the size of the grid by changing
    // the size of either the large array or the sublists.
    // 2. Legal to modify the elements of the sublist.

    private final List<List<Boolean>> grid;
    private final GridPoint size;

    private ArrayGrid(GridPoint gp) {
        // The backing array here
        Boolean[][] backingArray = new Boolean[gp.x()][gp.y()];

        // Filling the backing array with initial false state
        for (Boolean[] col : backingArray) {
            Arrays.fill(col, Boolean.FALSE);
        }
        grid = Arrays.stream(backingArray)
                .map(Arrays::asList).toList();

        size = gp;
    }

    public static ArrayGrid makeEmptyGrid(GridPoint size) {
        return new ArrayGrid(size);
    }

    public void set(GridPoint gp) {
        grid.get(gp.x()).set(gp.y(), Boolean.TRUE);
    }

    public void unset(GridPoint gp) {
        grid.get(gp.x()).set(gp.y(), Boolean.FALSE);
    }

    public boolean get(GridPoint gp) {
        return grid.get(gp.x()).get(gp.y());
    }

    public GridPoint getSize() {
        return size;
    }

    public ArrayGrid deepCopy() {
        ArrayGrid newArrGrid = new ArrayGrid(size);
        for (int i = 0; i < size.x(); i++) {
            for (int j = 0; j < size.y(); j++) {
                GridPoint gp = new GridPoint(i, j);
                if (this.get(gp)) {
                    newArrGrid.set(gp);
                }
            }
        }
        return newArrGrid;
    }

    public Stream<Boolean> toRowMajorStream() {
        Optional<Stream<Boolean>> rowMajorStream = grid.stream()
                        .map(Collection::stream).reduce(Stream::concat);
        return rowMajorStream.orElse(Stream.empty());
    }
}
