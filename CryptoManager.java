/**
 * This is a utility class that encrypts and decrypts a phrase using three
 * different approaches. 
 * 
 * The first approach is called the Vigenere Cipher.Vigenere encryption 
 * is a method of encrypting alphabetic text based on the letters of a keyword.
 * 
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph) 
 * at a time instead of just one.
 * 
 * The third approach is Caesar Cipher. It is a simple replacement cypher. 
 * 
 * @author Huseyin Aygun
 * @version 8/3/2025
 */

public class CryptoManager 
{ 

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!\"#$%&'()*+,-./:;<=>?@[\\]^_";

    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

	/**
	 * Vigenere Cipher is a method of encrypting alphabetic text 
	 * based on the letters of a keyword. It works as below:
	 * 		Choose a keyword (e.g., KEY).
	 * 		Repeat the keyword to match the length of the plaintext.
	 * 		Each letter in the plaintext is shifted by the position of the 
	 * 		corresponding letter in the keyword (A = 0, B = 1, ..., Z = 25).
	 */   

    public static String vigenereEncryption(String plainText, String key) {
         if(!isStringInBounds(plainText))
         {
        	 return "The selected string is not in bounds, Try again.";
         }
         if(key == null || key.length()==0)
         {
        	 return "";
         }
         StringBuilder encrypted = new StringBuilder();
         key = key.toUpperCase();
         for(int i = 0; i<plainText.length(); i++)
         {
        	 char p = plainText.charAt(i);
        	 char k = key.charAt(i % key.length());
        	 int shift = (k-LOWER_RANGE)% RANGE;
        	 int newChar = (((p-LOWER_RANGE)+shift)%RANGE + LOWER_RANGE);
        	 encrypted.append((char)newChar);
         }
         return encrypted.toString();
    }

    // Vigenere Decryption
    public static String vigenereDecryption(String encryptedText, String key) {
    	 if(!isStringInBounds(encryptedText))
         {
        	 return "The selected string is not in bounds, Try again.";
         }
    	 if(key == null || key.length()==0)
         {
        	 return "";
         }
    	 StringBuilder decrypted = new StringBuilder();
    	 int index = 0;
    	 
    	 for(int i = 0; i<encryptedText.length(); i++)
         {
        	 char p = encryptedText.charAt(i);
        	 char k = key.charAt(index);
        	 int shift = ( k - LOWER_RANGE)%RANGE;
        	 int newChar = (((p-LOWER_RANGE)-shift+RANGE)%RANGE + LOWER_RANGE);
        	 decrypted.append((char)newChar);
        	 
        	 index =(index +1)% key.length();
         }
         return decrypted.toString();
    }


	/**
	 * Playfair Cipher encrypts two letters at a time instead of just one.
	 * It works as follows:
	 * A matrix (8X8 in our case) is built using a keyword
	 * Plaintext is split into letter pairs (e.g., ME ET YO UR).
	 * Encryption rules depend on the positions of the letters in the matrix:
	 *     Same row: replace each letter with the one to its right.
	 *     Same column: replace each with the one below.
	 *     Rectangle: replace each letter with the one in its own row but in the column of the other letter in the pair.
	 */    

    private static char[][] buildMatrix(String key)
    {
    	key = key.toUpperCase();
    	StringBuilder matrix = new StringBuilder();
    	
    	for (char c : key.toCharArray()) {
            if (ALPHABET64.indexOf(c) != -1 && matrix.indexOf(String.valueOf(c)) == -1) {
                matrix.append(c);
            }
        }
    	for (char c : ALPHABET64.toCharArray()) {
            if (matrix.indexOf(String.valueOf(c)) == -1) {
                matrix.append(c);
            }
        }
    	while(matrix.length()<64)
    	{
    		matrix.append(' ');
    	}
    	
    	 char[][] matrixLayout = new char[8][8];
         int index = 0;
         for (int r = 0; r < 8; r++) {
             for (int c = 0; c < 8; c++) {
                 matrixLayout[r][c] = matrix.charAt(index++);
             }
         }
         return matrixLayout;
    }
    private static int[] findPosition(char[][] matrix, char c) 
    {
             for (int r = 0; r < 8; r++) {
                 for (int col = 0; col < 8; col++) {
                     if (matrix[r][col] == c) {
                         return new int[]{r, col};
                     }
                 }
             }
             return null;
    }
    public static String playfairEncryption(String plainText, String key) {
    	if(!isStringInBounds(plainText))
        {
       	 return "The selected string is not in bounds, Try again.";
        }
    	char[][] matrix = buildMatrix(key);
    	plainText = plainText.toUpperCase();
        StringBuilder encrypted = new StringBuilder();

        for (int i = 0; i < plainText.length(); i += 2) {
            char a = plainText.charAt(i);
            char b;

            if(i+1< plainText.length())
            {
            	b = plainText.charAt(i + 1);
            	if(a==b)
            	{
            		b= 'X';
            		i--;
            	}
            }
            else
            {
            	b='X';
            }

            int [] posA = findPosition(matrix, a);
            int [] posB = findPosition(matrix, b);
            
            if (posA[0] == posB[0]) { 
                encrypted.append(matrix[posA[0]][(posA[1] + 1) % 8]);
                encrypted.append(matrix[posB[0]][(posB[1] + 1) % 8]);
            } else if (posA[1] == posB[1]) { 
                encrypted.append(matrix[(posA[0] + 1) % 8][posA[1]]);
                encrypted.append(matrix[(posB[0] + 1) % 8][posB[1]]);
            } else { 
                encrypted.append(matrix[posA[0]][posB[1]]);
                encrypted.append(matrix[posB[0]][posA[1]]);
            }
        }
        return encrypted.toString();
    }

    // Vigenere Decryption
    public static String playfairDecryption(String encryptedText, String key) {
    	if(!isStringInBounds(encryptedText))
        {
       	 return "The selected string is not in bounds, Try again.";
        }
    	char[][] matrix = buildMatrix(key);
        StringBuilder decrypted = new StringBuilder();

        for (int i = 0; i < encryptedText.length(); i += 2) {
            char a = encryptedText.charAt(i);
            char b = encryptedText.charAt(i+1);
            int[] posA = findPosition(matrix, a);
            int[] posB = findPosition(matrix, b);

            if (posA[0] == posB[0]) { 
                decrypted.append(matrix[posA[0]][(posA[1] + 7) % 8]);
                decrypted.append(matrix[posB[0]][(posB[1] + 7) % 8]);
            } else if (posA[1] == posB[1]) { 
                decrypted.append(matrix[(posA[0] + 7) % 8][posA[1]]);
                decrypted.append(matrix[(posB[0] + 7) % 8][posB[1]]);
            } else { 
                decrypted.append(matrix[posA[0]][posB[1]]);
                decrypted.append(matrix[posB[0]][posA[1]]);
            }
        }
        return decrypted.toString();
    }

    /**
     * Caesar Cipher is a simple substitution cipher that replaces each letter in a message 
     * with a letter some fixed number of positions down the alphabet. 
     * For example, with a shift of 3, 'A' would become 'D', 'B' would become 'E', and so on.
     */    
 
    public static String caesarEncryption(String plainText, int key) {
    	if(!isStringInBounds(plainText))
        {
       	 return "The selected string is not in bounds, Try again.";
        }
    	StringBuilder encrypted = new StringBuilder();
    	for(int i = 0; i< plainText.length(); i++)
    	{
    		char c = plainText.charAt(i);
    		int newChar = ((c-LOWER_RANGE)+key)% RANGE +LOWER_RANGE;
    		encrypted.append((char)newChar);
    	}
    	return encrypted.toString();
    }

    // Caesar Decryption
    public static String caesarDecryption(String encryptedText, int key) 
    {
	StringBuilder decrypt = new StringBuilder(encryptedText.length());
	int k = key % RANGE;
	for(int i=0; i < encryptedText.length();i++)
	{
		int shift =(encryptedText.charAt(i)-LOWER_RANGE - k);
		while(shift<0)
		{
			shift=shift+RANGE;
		}
		char p = (char)((shift%RANGE)+LOWER_RANGE);
	
		decrypt.append(p);
    }   
	return decrypt.toString();
}
    }
