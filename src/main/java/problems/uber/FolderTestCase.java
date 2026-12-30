package problems.uber;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/* Reads test cases from a file and verifies outputs. See folderPathInput.txt for the format. */
class FolderTestCase {

    private static int passed = 0;
    private static int total = 0;

    String label;
    Folder[] folders;
    String targetName;
    List<String> expected;

    static List<FolderTestCase> readAll(String file) throws IOException {
        List<FolderTestCase> tests = new ArrayList<>();
        List<Folder> folders = new ArrayList<>();
        FolderTestCase current = null;

        for (String raw : Files.readAllLines(Path.of(file))) {
            String line = raw.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            if (line.startsWith("test:")) {
                current = new FolderTestCase();
                current.label = valueOf(line);
                folders.clear();
            } else if (line.startsWith("target:")) {
                current.targetName = valueOf(line);
            } else if (line.startsWith("expected:")) {
                current.expected = split(valueOf(line));
                current.folders = folders.toArray(new Folder[0]);
                tests.add(current);
            } else {
                String[] parts = line.split("\\|", -1);
                List<Integer> subFolders = new ArrayList<>();
                for (String id : split(parts[2])) subFolders.add(Integer.parseInt(id));
                folders.add(new Folder(Integer.parseInt(parts[0].trim()), subFolders, parts[1].trim()));
            }
        }
        return tests;
    }

    void verify(List<String> actual) {
        total++;
        boolean ok = expected.equals(actual);
        if (ok) passed++;
        System.out.println((ok ? "PASS" : "FAIL") + " | " + label + " | target=" + targetName);
        if (!ok) {
            System.out.println("       expected: " + expected);
            System.out.println("       actual:   " + actual);
        }
    }

    static void printSummary() {
        System.out.println("\n" + passed + "/" + total + " passed");
    }

    private static String valueOf(String line) {
        return line.substring(line.indexOf(':') + 1).trim();
    }

    private static List<String> split(String csv) {
        List<String> values = new ArrayList<>();
        for (String value : csv.split(",")) {
            if (!value.isBlank()) values.add(value.trim());
        }
        return values;
    }
}
