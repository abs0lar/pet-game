import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

/**
 * @author Gabriel Rovis-Palmer
 * @date March 27, 2025
 * @description This class will implement the loading to and saving from csv files
 */

public class loadSave{

    /**
     * Constructor
     */
    public static HashMap<String,String> loadGame(String filename){
        String seperater = ",";  
        HashMap<String, String> petStats = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            String[] keys = null;
            String[] values = null;

            if ((line = br.readLine()) != null) {
                keys = line.split(seperater);
            }

            if ((line = br.readLine()) != null) {
                values = line.split(seperater);
            }

            if (keys != null && values != null) {
                for (int i = 0; i < 8; i++) {
                    petStats.put(keys[i], values[i]);
                }
            }
        } catch (IOException e) {
        }
        return petStats;
    }


    public static void saveGame(Pet pet, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            String[] keys = {"petName", "petFullness", "petSleep", "petHappiness", "petSpecialStat", "petHealth", "petImage", "petType"};
            StringBuilder header = new StringBuilder();
            for (String key : keys) {
                header.append(key).append(",");
            }
            if (header.length() > 0) {
                header.deleteCharAt(header.length()-1);
            }
            writer.write(header.toString());
            writer.newLine();
    
            StringBuilder values = new StringBuilder();
            values.append(pet.getName()).append(",");
            values.append(pet.getFullness()).append(",");
            values.append(pet.getSleep()).append(",");
            values.append(pet.getHappiness()).append(",");
            //values.append(pet.getPlayTime()).append(",");
            values.append(pet.getSpecialStat()).append(",");
            values.append(pet.getHealth()).append(",");
            values.append(pet.getSprite()).append(",");
            values.append(pet.getType());

            writer.write(values.toString());
            writer.newLine();
    
        } catch (IOException e) {
            System.out.println("Error writing to file");
        }
    }

}

