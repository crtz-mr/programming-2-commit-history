package part03;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws IOException {
        Path logFile = Path.of("pizza-commits.txt");
        String fileContents = Files.readString(logFile, StandardCharsets.UTF_8);

        // TODO: implement the logic described in the readme file

        // `fileContents` variable should contain the contents of the pizza log file
        // as in the previous parts. You can check the contents by uncommenting the
        // following line:

        // System.out.println(fileContents);
        String[] commitsList = fileContents.split("\\n\\s*\\n");

        Map<String, String> commits = new HashMap<>();

        for (String commit : commitsList) {

            String[] words = commit.split("\\s+");

            if (words.length > 5 && words[0].equals("Commit")) {

                String parent = words[5].replace(")", "");

                commits.put(parent, commit);

            }
        }

        String parent = "None";

        while (commits.containsKey(parent)) {

            String commit = commits.get(parent);

            System.out.println(commit);
            System.out.println();

            String[] words = commit.split("\\s+");

            parent = words[1];
        }

    }

}
