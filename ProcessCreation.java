import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ProcessCreation {
    public static void main(String[] args) throws Exception {

        //Child
        if (args.length > 0 && args[0].equals("child")) {
            long pid = ProcessHandle.current().pid();
            System.out.println("[Child] PID: " + pid + "- Started");

            int sleepTime = new Random().nextInt(5)+1;
            Thread.sleep(sleepTime * 1000);
            System.out.println("[Child] PID: " + pid + "- Finished");
            return;
        }

        //Parent
        long parentPid = ProcessHandle.current().pid();
        System.out.println("[Parent] PID: " + parentPid + " - Process Started");
        System.out.println("[Parent] Spawning Child Processes...");

        List<Process> children = new ArrayList<>();

        String classPath = "C:\\Users\\myada\\OneDrive\\Documents\\GitHub\\cs310-process-creation";

        for (int i = 0; i < 3; i++){
            ProcessBuilder pb = new ProcessBuilder("java", "-cp", classPath,"ProcessCreation", "child");
            pb.inheritIO();
            children.add(pb.start());
        }

        for (Process child : children){
            child.waitFor();
        }

        System.out.println("[Parent] All Child Processes are completed. now exiting");

    }
}