import java.util.Stack;

/**
 * This class is a command manager that keeps track
 * of the command history and allows undoing actions.
 * @author Dorty Makaloni
 */
public class CommandInvoker {
    private final Stack<Command> history = new Stack<>();

    public void execute(Command command) {
        command.execute();
        history.push(command);
    }

    public void undo() {
        if (!history.isEmpty()) {
            Command command = history.pop();
            command.undo();
        } else {
            System.out.println("No actions to undo.");
        }
    }
}