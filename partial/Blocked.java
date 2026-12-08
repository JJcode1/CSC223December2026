package theCRM;

import java.util.*;
import java.io.*;
import java.nio.file.*;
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
    
    //create newLing using the fields comma separated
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

class controlParser {
    
    public static void parseSystem(List<String> systemLines, ArrayList<CRMEntry> entries) {
        
    }
    
    public static void parseCreate(List<String> createLines, ArrayList<CRMEntry> entries) {
        //New entry has CRMid of 1 greater than the ammount of entries in array
        String CRMid = String.valueOf(entries.size() +1);
        //Other values default to NULL
        String givenName = "NULL";
        String surname = "NULL";
        String telephone = "NULL";
        String postCode = "NULL";
        //itterate through the lines
        for (int i = 0; i < createLines.size(); i++) {
            String line = createLines.get(i).trim();
            //get the line after the tag and update index past closing tag
            if (line.equals("<GivenName>")) {
                givenName = createLines.get(i + 1).trim();
                i += 2;
            }
            else if (line.equals("<Surname>")) {
                surname = createLines.get(i + 1).trim();
                i += 2;
            }
            
            else if (line.equals("<Telephone>")) {
                telephone = createLines.get(i + 1).trim();
                i += 2;
            } 
            
            else if (line.equals("<PostCode>")) {
                postCode = createLines.get(i + 1).trim();
                i += 2;
            }
            
            else if (line.equals("<Comment>")) {
                System.out.println(createLines.get(i + 1).trim());
                i += 2;
            }
        }
        
        //Add new entry to arraylist
        entries.add(new CRMEntry(CRMid, givenName, surname, telephone, postCode));
        
        
       
    }
    
    public static void parseRetrieve(List<String> retrieveLines, ArrayList<CRMEntry> entries) {
        
    }
    
    public static void parseUpdate(List<String> updateLines, ArrayList<CRMEntry> entries) {
        
    }
    
    public static void parseDelete(List<String> deleteLines, ArrayList<CRMEntry> entries) {
        
    }
    
    public static void parseBlocks(List<String> lines, ArrayList<CRMEntry> entries) {
        int startLine;
        int endLine;
        while (true) {
            //If there is both <System> and </System>
            if ((lines.indexOf("<System>") != -1) && (lines.indexOf("</System>") != -1)) {
                startLine = lines.indexOf("<System>");
                endLine = lines.indexOf("</System>")+1;
                //Pass sublist between them to parseSystem
                parseSystem(lines.subList(startLine, endLine), entries);
                lines.subList(startLine,endLine).clear();
            }
            
            //If there is both <Create> and </Create>
            else if ((lines.indexOf("<Create>") != -1) && (lines.indexOf("</Create>") != -1)) {
                startLine = lines.indexOf("<Create>");
                endLine = lines.indexOf("</Create>")+1;
                //Pass sublist between them to parseCreate
                parseCreate(lines.subList(startLine, endLine), entries);
                lines.subList(startLine,endLine).clear();
            }
            
            //If there is both <Retrieve> and </Retrieve>
            else if ((lines.indexOf("<Retrieve>") != -1) && (lines.indexOf("</Retrieve>") != -1)) {
                startLine = lines.indexOf("<Retrieve>");
                endLine = lines.indexOf("</Retrieve>")+1;
                //Pass sublist between them to parseRetrieve
                parseRetrieve(lines.subList(startLine, endLine), entries);
                lines.subList(startLine,endLine).clear();
            }
            
            //If there is both <Update> and </Update>
            else if ((lines.indexOf("<Update>") != -1) && (lines.indexOf("</Update>") != -1)) {
                startLine = lines.indexOf("<Update>");
                endLine = lines.indexOf("</Update>")+1;
                //Pass sublist between them to parseUpdate
                parseUpdate(lines.subList(startLine, endLine), entries);
                lines.subList(startLine,endLine).clear();
            }
            
            //If there is both <Delete> and </Delete>
            else if ((lines.indexOf("<Delete>") != -1) && (lines.indexOf("</Delete>") != -1)) {
                startLine = lines.indexOf("<Delete>");
                endLine = lines.indexOf("</Delete>")+1;
                //Pass sublist between them to parseCreate
                parseDelete(lines.subList(startLine, endLine), entries);
                lines.subList(startLine,endLine).clear();
            }
            
            else {
                break;
            }
        }
    }
}


public class Main
{
    //read from existing database file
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
    //write to database file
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
		System.out.print("Enter file to open: ");
		String fileName = scnr.next();
		scnr.close();
		//Arraylist of entries in the crm
		ArrayList<CRMEntry> CRMEntries = new ArrayList<>();
		//ArrayList of lines from controlfile trimmed and passed to parser
		try {
		    List<String> controlLines = Files.readAllLines(Path.of(fileName), StandardCharsets.UTF_8);
		    for (int i = 0; i < controlLines.size(); i++) {
                controlLines.set(i, controlLines.get(i).trim());
            }
		    controlParser.parseBlocks(controlLines, CRMEntries);
		    
		} catch (Exception exp) {
		    System.out.println("Error reading control file: " + fileName + 
		                        "... ensure that control file follows syntax");
		    exp.printStackTrace();
		}
		
		
	}
}
