package problems.uber;

import java.util.ArrayList;
import java.util.List;

public class Folder {
    int id;
    List<Integer> ids;
    String name;

    Folder(int id, List<Integer> ids, String name) {
        this.id = id;
        this.ids = new ArrayList<>(ids);
        this.name = name;
    }
}
