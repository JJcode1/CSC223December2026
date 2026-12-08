import java.util.*;
import java.io.*;
import java.nio.charset.StandardCharsets;


class CRMEntry
{
    String CRMid; //kept as plaintext (may be the special "All" or "NULL")
    String givenName; //base64 en/decoded
    String surname; //base64 en/decoded
    String telephone; //base64 en/decoded
    String postCode; //base64 en/decoded
    
    //Object to hold the data fields for each entry
    public CRMEntry(String CRMid, String givenName, String surname, String telephone, String postCode) {
        this.CRMid = CRMid;
        this.givenName = givenName;
        this.surname = surname;
        this.telephone = telephone;
        this.postCode = postCode;
    }
    //this method returns a CRMEntry object
    public static CRMEntry parseLine(String line) {
        //Split the input line by commas and put it at the end of the list
        String[] field = line.split(",", -1);
        //create CRMEntry object using the fields
        return new CRMEntry(field[0], decode(field[1]), decode(field[2]),
                            decode(field[3]), decode(field[4]));
    }
    //base64 decoder
    private static String decode(String based) {
        return new String(Base64.getDecoder().decode(based), StandardCharsets.UTF_8);
    }
    
    //create newLing using the fields comma seperated
    public String createLine() {
        String newLine = CRMid + "," + 
                         encode(givenName) + "," +
                         encode(surname) + "," +
                         encode(telephone) + "," +
                         encode(postCode);
                         
        return newLine;
    }
    //base64 encoder
    public static String encode(String based) {
        return (Base64.getEncoder().encodeToString(based.getBytes(StandardCharsets.UTF_8)));
    }
}



public class Main
{
    
    public static void readDatabase(String databaseName, ArrayList<CRMEntry> entries) {
        
        try (BufferedReader daReader = new BufferedReader(new FileReader(databaseName))) {
            String line;
            while ((line = daReader.readLine()) != null) {
                //parse the line and add to entries ArrayList
                entries.add(CRMEntry.parseLine(line));
            }
            
        } catch (IOException exp) {
            System.out.println("Couldn't read file");
            exp.printStackTrace();
        }
        
    }
    
    public static void writeDatabase(String databaseName, ArrayList<CRMEntry> entries) {
        //try-with-resources writing to file databaseName
        try (BufferedWriter daWriter = new BufferedWriter(new FileWriter(databaseName))){
            //enhanced for loop 
            for (CRMEntry entry : entries) {
                //write the line
                daWriter.write(entry.createLine());
                daWriter.newLine();
                                    
            }
            
        } catch (IOException exp) {
            System.out.println("Couldn't write to file");
            exp.printStackTrace();
        }
        
    }
    
    
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		System.out.print("Enter filename: ");
		String fileName = scnr.nextLine();
		
		ArrayList<CRMEntry> CRMEntries = new ArrayList<>();
		//Lines used for testing
        readDatabase(fileName, CRMEntries);
        writeDatabase("tested.txt", CRMEntries);
	}
}
