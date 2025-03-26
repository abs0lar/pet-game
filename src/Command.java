/**
 * Command interface for the game actions
 * @author Dorty Makaloni
 */
public interface Command {
    
    /**
     * Method to execute commands
     */
    void execute();

    /**
     * Method to undo commands
     */
    void undo();
}