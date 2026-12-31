import java.time.Instant;
import java.util.*;


public class Repository {
    private Commit head;
    private final Map<String, Commit> commits = new HashMap<>();
    private final Map<String, Commit> branches = new HashMap<>();
    private String currentBranch = "main";
    private final StagingArea stagingArea = new StagingArea();



    public void commit(String message) {

        Commit neu = new Commit(message, head);
        commits.put(neu.getId(), neu);
        branches.put(currentBranch, neu);
        this.head = neu;

    }

    public void log() {
        Commit curr = head;
        System.out.println("Branch: " + currentBranch);
        while (curr != null) {
            System.out.println(curr.getId());
            curr = curr.getParent();

        }
        System.out.println();
    }

    public Commit findCommit(String id) {

        return commits.get(id);
    }


    public Commit getHead() {
        return head;
    }

    public void createBranch(String name) {

        branches.put(name, head);

    }

    public void checkout(String name) {

        if (!branches.containsKey(name)) {

            System.out.println("Branch gibt es nicht: " + name);
            return;

        }
        this.currentBranch = name;
        this.head = branches.get(name);


    }
    public void add(String dateiname) {
        stagingArea.add(dateiname);
    }


}
