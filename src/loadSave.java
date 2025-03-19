import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

public class loadSave{
    public int petHappiness;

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
                for (int i = 0; i < 7; i++) {
                    petStats.put(keys[i], values[i]);
                }
            }
        } catch (IOException e) {
            System.out.println("File Not Found");
        }
        return petStats;
    }


    public static void saveGame(statsMenu pet, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            String[] keys = {"petName", "petFullness", "petSleepiness", "petHapiness", "playtime", "petSpecialStat", "petHealth"};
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
            values.append(pet.getPetName()).append(",");
            values.append(pet.getPetFullness()).append(",");
            values.append(pet.getPetSleepiness()).append(",");
            values.append(pet.getPetHappiness()).append(",");
            values.append(pet.getPlayTime()).append(",");
            values.append(pet.getPetSpecialStat()).append(",");
            values.append(pet.getPetHealth()).append(",");

            writer.write(values.toString());
            writer.newLine();
    
        } catch (IOException e) {
            System.out.println("Error writing to file");
        }
    }
    

    public static void main(String[] args){
        System.out.println(loadGame("stats.csv"));
        HashMap<String, String> petStats = loadSave.loadGame("stats.csv");
        petStats.put("petHappiness", "0");
    }
}

    
