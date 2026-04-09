package com.hotel.util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * File I/O Manager demonstrating Week 5 and Week 6 concepts:
 * - Byte streams (InputStream, OutputStream)
 * - Character streams (Reader, Writer)
 * - RandomAccessFile
 * - Serialization and Deserialization
 */
public class FileIOManager {
    
    /**
     * Method demonstrating byte stream operations
     */
    public static void writeWithByteStream(String filePath, String data) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            // Convert string to bytes and write using byte stream
            byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
            fos.write(bytes);
            System.out.println("Data written using byte stream: " + bytes.length + " bytes");
        }
    }
    
    /**
     * Method demonstrating byte stream reading
     */
    public static String readWithByteStream(String filePath) throws IOException {
        try (FileInputStream fis = new FileInputStream(filePath);
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            
            byte[] buffer = new byte[1024];
            int bytesRead;
            
            // Read using byte stream
            while ((bytesRead = fis.read(buffer)) != -1) {
                baos.write(buffer, 0, bytesRead);
            }
            
            String result = baos.toString(StandardCharsets.UTF_8.name());
            System.out.println("Data read using byte stream: " + result.length() + " characters");
            return result;
        }
    }
    
    /**
     * Method demonstrating character stream operations
     */
    public static void writeWithCharacterStream(String filePath, String data) throws IOException {
        try (FileWriter writer = new FileWriter(filePath, StandardCharsets.UTF_8)) {
            // Write using character stream
            writer.write(data);
            System.out.println("Data written using character stream");
        }
    }
    
    /**
     * Method demonstrating character stream reading
     */
    public static String readWithCharacterStream(String filePath) throws IOException {
        try (FileReader reader = new FileReader(filePath, StandardCharsets.UTF_8);
             BufferedReader bufferedReader = new BufferedReader(reader)) {
            
            StringBuilder content = new StringBuilder();
            String line;
            
            // Read using buffered character stream
            while ((line = bufferedReader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
            
            String result = content.toString();
            System.out.println("Data read using character stream: " + result.length() + " characters");
            return result;
        }
    }
    
    /**
     * Method demonstrating RandomAccessFile
     */
    public static void demonstrateRandomAccessFile(String filePath, String data) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(filePath, "rw")) {
            // Write data
            raf.writeBytes(data);
            System.out.println("Data written at position: " + raf.getFilePointer());
            
            // Move to beginning and read
            raf.seek(0);
            byte[] buffer = new byte[(int) raf.length()];
            raf.read(buffer);
            
            String readData = new String(buffer);
            System.out.println("Data read from position 0: " + readData);
            
            // Demonstrate seeking to middle
            if (raf.length() > 10) {
                raf.seek(raf.length() / 2);
                System.out.println("File pointer moved to position: " + raf.getFilePointer());
            }
        }
    }
    
    /**
     * Method demonstrating serialization
     */
    public static <T extends Serializable> void serializeObject(String filePath, T object) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            // Serialize object to file
            oos.writeObject(object);
            System.out.println("Object serialized to: " + filePath);
        }
    }
    
    /**
     * Method demonstrating deserialization
     */
    @SuppressWarnings("unchecked")
    public static <T extends Serializable> T deserializeObject(String filePath) throws IOException, ClassNotFoundException {
        try (FileInputStream fis = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            
            // Deserialize object from file
            T object = (T) ois.readObject();
            System.out.println("Object deserialized from: " + filePath);
            return object;
        }
    }
    
    /**
     * Method demonstrating list serialization
     */
    public static void serializeList(String filePath, List<? extends Serializable> list) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            // Serialize list to file
            oos.writeObject(list);
            System.out.println("List serialized with " + list.size() + " items to: " + filePath);
        }
    }
    
    /**
     * Method demonstrating list deserialization
     */
    @SuppressWarnings("unchecked")
    public static List<Serializable> deserializeList(String filePath) throws IOException, ClassNotFoundException {
        try (FileInputStream fis = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            
            // Deserialize list from file
            List<Serializable> list = (List<Serializable>) ois.readObject();
            System.out.println("List deserialized with " + list.size() + " items from: " + filePath);
            return list;
        }
    }
    
    /**
     * Method demonstrating buffered copy operation
     */
    public static void copyFile(String sourcePath, String destinationPath) throws IOException {
        try (FileInputStream fis = new FileInputStream(sourcePath);
             FileOutputStream fos = new FileOutputStream(destinationPath)) {
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            
            // Copy file using buffered byte streams
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
            
            System.out.println("File copied from " + sourcePath + " to " + destinationPath);
        }
    }
    
    /**
     * Method demonstrating text file processing
     */
    public static List<String> processTextFile(String filePath) throws IOException {
        List<String> lines = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
            String line;
            int lineNumber = 0;
            
            // Process file line by line
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                lines.add("Line " + lineNumber + ": " + line);
            }
            
            System.out.println("Processed " + lineNumber + " lines from file");
        }
        
        return lines;
    }
    
    /**
     * Method demonstrating binary file operations
     */
    public static void writeBinaryData(String filePath, double[] data) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(filePath))) {
            // Write binary data
            dos.writeInt(data.length); // Write array length
            for (double value : data) {
                dos.writeDouble(value); // Write each double
            }
            System.out.println("Binary data written: " + data.length + " double values");
        }
    }
    
    /**
     * Method demonstrating binary file reading
     */
    public static double[] readBinaryData(String filePath) throws IOException {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(filePath))) {
            // Read binary data
            int length = dis.readInt(); // Read array length
            double[] data = new double[length];
            
            for (int i = 0; i < length; i++) {
                data[i] = dis.readDouble(); // Read each double
            }
            
            System.out.println("Binary data read: " + length + " double values");
            return data;
        }
    }
    
    /**
     * Utility method to check if file exists
     */
    public static boolean fileExists(String filePath) {
        return new File(filePath).exists();
    }
    
    /**
     * Utility method to create directory if not exists
     */
    public static boolean createDirectoryIfNotExists(String dirPath) {
        File dir = new File(dirPath);
        if (!dir.exists()) {
            return dir.mkdirs();
        }
        return true;
    }
}
