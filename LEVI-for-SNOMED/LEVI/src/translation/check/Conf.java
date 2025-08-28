package translation.check;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map; 
//import java.nio.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Conf {
	
	public Conf() {
		// Default constructor
	}
	
	// Paths to the files and directories
	private static Path filePathCurrentPath; 
	private static Path filePathPreviousPath;
	private static Path filePathDestinationPath; 
	private static String filePathCurrent = "/Users/sabinekilchherr/Downloads/BearbeiteteCSVDateiTranslationOverview_20240729.propcsv.csv"; // Path to the CSV/Excel file with the terms to be compared
	private static String filePathPrevious = "/Users/sabinekilchherr/Downloads/BearbeiteteCSVDateiTranslationOverview_20240729.propcsv.csv"; // Path to the previous CSV/Excel file with the terms to be compared
	private static String destination = "/Users/sabinekilchherr/Downloads"; // Path where to create the three files	
	
	
	// Database connection variables
	private static String SERVER_URL = "jdbc:mysql://localhost/name?useUnicode=true&characterEncoding=UTF-8";
	private static String USERNAME = "root";
	private static String PASSWORD = "1234";
	
	private static String countryCode = "CH";
	private static boolean transformEszett = true; // ture = Eszeet should be changed to "ss" in the translations
		
	
	
	
	
	
	
	
	
	
	//// Language reference sets for different countries
    private static final Map<String, Map<String, String>> countryToLanguageRefSets = new HashMap<>();

    static {
    	
    	//operating system independent path
    	
    	filePathCurrentPath = Paths.get(filePathCurrent); 
    	filePathPreviousPath = Paths.get(filePathPrevious); 
    	filePathDestinationPath = Paths.get(destination);

    	
        countryToLanguageRefSets.put("AT", Map.of(
                "de", "21000234103"
        ));
        countryToLanguageRefSets.put("AU", Map.of(
                "en", "32570271000036106"
        ));
        countryToLanguageRefSets.put("BE", Map.of(
                "fr", "21000172104",
                "nl", "31000172101"
        ));
        countryToLanguageRefSets.put("GB", Map.of(
                "en", "900000000000508004"
        ));
        countryToLanguageRefSets.put("US", Map.of(
                "en", "900000000000509007"
        ));
        countryToLanguageRefSets.put("NZ", Map.of(
                "en", "271000210107"
        ));
        countryToLanguageRefSets.put("IE", Map.of(
                "en", "21000220103"
        ));
        countryToLanguageRefSets.put("DK", Map.of(
                "da", "554461000005103"
        ));
        countryToLanguageRefSets.put("FR", Map.of(
                "fr", "10031000315102"
        ));
        countryToLanguageRefSets.put("CH", Map.of(
                "de", "2041000195100",
                "fr", "2021000195106",
                "it", "2031000195108"
        ));
        countryToLanguageRefSets.put("NO", Map.of(
                "no", "61000202103"
        ));
        countryToLanguageRefSets.put("EE", Map.of(
                "et", "71000181105"
        ));
        countryToLanguageRefSets.put("KR", Map.of(
                "kr", "21000267104"
        ));
        countryToLanguageRefSets.put("NL", Map.of(
                "nl", "31000146106"
        ));
        countryToLanguageRefSets.put("SE", Map.of(
                "sv", "46011000052107"
        ));
    }

    private Map<String, String> getLanguageRefSets(String countryCode) {
        return countryToLanguageRefSets.getOrDefault(countryCode.toUpperCase(), Collections.emptyMap());
    }

    public String getLanguageRefSetId(String languageCode) {
        return getLanguageRefSets(countryCode).get(languageCode.toLowerCase());
    }
    
    public static String getSERVER_URL() {
    	return SERVER_URL;
    }
    
    public static String getUSERNAME() {
    	return USERNAME;
    }
    
    public static String getPASSWORD() {
		return PASSWORD;
	}
    
    public String getFilePathCurrent() {
		return filePathCurrentPath.toString();
	}
    
    public String getFilePathPrevious() {
		return filePathPreviousPath.toString();
	}
	
	public String getDestination() {
		return filePathDestinationPath.toString();
	}
	
	public boolean isTransformEszett() {
		return transformEszett;
	}
	
	public static String getCountryCode() {
		return countryCode;
	}

}
