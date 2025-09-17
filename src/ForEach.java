import java.util.HashMap;

public class ForEach {
    public static void main(String[] args) {
        
        String[] words = {"hola","mundo","hola","java"};
        HashMap<String, Integer> wordCount = new HashMap<>();

        for(String word: words){
            String currentWord = word.toLowerCase();
            if(wordCount.containsKey(currentWord)){
                wordCount.put(currentWord, wordCount.get(currentWord)+1);
            } else {
                wordCount.put(currentWord, 1);
            }
        }

        for(String key: wordCount.keySet()){
            System.out.println(key + ": " + wordCount.get(key));
        }
    }
}
