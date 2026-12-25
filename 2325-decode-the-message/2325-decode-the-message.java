class Solution {
    public String decodeMessage(String key, String message) {
        char[] key_array = new char[26];
        char[] ref_array = new char[26];
        int count = 0;

        // 1. Fill ref_array with 'a' through 'z'
        for (int i = 0; i < 26; i++) {
            ref_array[i] = (char) ('a' + i); 
        }

        // 2. Fill key_array with the first appearance of each letter in key
        for (int i = 0; i < key.length(); i++) {
            char temp = key.charAt(i);

            if (temp != ' ' && !isPresent(key_array, count, temp)) {
                key_array[count] = temp;
                count++;
                if (count == 26) break;
            }
        }

        // 3. Decode the message using StringBuilder
        StringBuilder decoded = new StringBuilder();

        for (int i = 0; i < message.length(); i++) {
            char ch = message.charAt(i);

            if (ch == ' ') {
                // Keep spaces as they are
                decoded.append(' ');
            } else {
                // Find the index of 'ch' in key_array and get the letter from ref_array
                int index = getIndex(key_array, ch);
                decoded.append(ref_array[index]);
            }
        }

        return decoded.toString();
    }

    // Helper 1: Check if character is already in key_array
    public boolean isPresent(char[] arr, int count, char target) {
        for (int i = 0; i < count; i++) {
            if (arr[i] == target) {
                return true;
            }
        }
        return false;
    }

    // Helper 2: Find the position of the character in key_array
    public int getIndex(char[] arr, char target) {
        for (int i = 0; i < 26; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
