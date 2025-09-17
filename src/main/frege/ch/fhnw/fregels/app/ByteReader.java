package ch.fhnw.fregels.app;

import java.io.BufferedReader;
import java.io.IOException;

public class ByteReader {
    
    public static String readToString(BufferedReader bufferedReader, int maxBytes) throws IOException {
        StringBuilder result = new StringBuilder();
        int totalBytes = 0;
        int ch;
        
        while (totalBytes < maxBytes && (ch = bufferedReader.read()) != -1) {
            char character = (char) ch;
            String charAsString = String.valueOf(character);
            byte[] charBytes = charAsString.getBytes("UTF-8");
            
            if (totalBytes + charBytes.length <= maxBytes) {
                result.append(character);
                totalBytes += charBytes.length;
            } else {
                break;
            }
        }
        
        return result.toString();
    }
}
