import java.util.stream.Stream;

public interface Grid<T extends Grid<T>> {
    record GridPoint (int x, int y) {}

    void set(GridPoint gp);
    void unset(GridPoint gp);
    boolean get(GridPoint gp);
    T deepCopy();
    GridPoint getSize();
    Stream<Boolean> toRowMajorStream();
}
