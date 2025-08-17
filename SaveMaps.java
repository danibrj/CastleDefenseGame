import java.io.*;

public class SaveMaps {

    public static void saveMap(String[][] map,String fileName) throws IOException{
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))){
            oos.writeObject(map);
        }
    }

    public static String[][] LoadMap(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream  ois = new ObjectInputStream (new FileInputStream(fileName))){
            return (String[][]) ois.readObject();
        }
    }
}
