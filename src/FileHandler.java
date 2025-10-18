import java.io.*;

public class FileHandler {
    public static String read (String path) {
        StringBuilder output = new StringBuilder();
        try {
            // read an mhc file
            if (path.substring(path.length()-4).equals(".mhc")) {
                InputStream input = new FileInputStream(new File(path));
                byte[] bytes = input.readAllBytes();
                input.close();
                for (byte currentByte : bytes) {
                    for (int i = 7; i >= 0; i--) {
                        output.append((currentByte >> i) & 1);
                    }
                }
            } else { // read a txt or bin file
                BufferedReader reader = new BufferedReader(new FileReader(path));
                String temp;
                while ((temp = reader.readLine()) != null) {
                    output.append(temp);
                    output.append("\n");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to open file.");
            System.exit(1);
        }

        // return
        return output.toString();
    }

    public static void write (String data, String path) {
        try {
            if (path.substring(path.length() - 4).equals(".mhc")) { // write bytes
                OutputStream output = new FileOutputStream(new File(path));
                for (int i = 0; i < data.length() / 8; i++) {
                    String currByteString = data.substring(i * 8, (i + 1) * 8);
                    byte currByte = (byte) Integer.parseInt(currByteString, 2);
                    output.write(currByte);
                }
                output.flush();
                output.close();
            } else { // write text
                BufferedWriter writer = new BufferedWriter(new FileWriter(path));
                writer.write(data);
                writer.flush();
                writer.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to write file.");
            System.exit(1);
        }
    }
}
