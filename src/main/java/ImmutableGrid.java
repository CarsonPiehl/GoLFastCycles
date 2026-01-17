import java.util.stream.Stream;

public class ImmutableGrid<G extends Grid<G>> {
    private final G grid;

    private ImmutableGrid (G g) {
        grid = g.deepCopy();
    }

    public static <IG extends Grid<IG>> ImmutableGrid<IG> immutableOf(IG g) {
        return new ImmutableGrid<>(g);
    }

    public <IG extends Grid<IG>> G getMutableCopy() {
        return grid.deepCopy();
    }

    public boolean get(Grid.GridPoint gp) {
        return grid.get(gp);
    }

    public Stream<Boolean> toRowMajorStream() {
        return grid.toRowMajorStream();
    }
}
