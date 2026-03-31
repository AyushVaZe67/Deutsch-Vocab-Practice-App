package com.example.deutschvocab;

import java.util.*;

public class VocabData {

    public static class Word {
        public String word, meaning;
        public int level;
        public List<String> fields;

        public Word(String w, String m, int l, List<String> f) {
            word = w;
            meaning = m;
            level = l;
            fields = f;
        }
    }

    public static ArrayList<Word> getWords() {
        ArrayList<Word> list = new ArrayList<>();

        list.add(new Word("Haus","house",1, Arrays.asList("home")));
        list.add(new Word("Auto","car",1, Arrays.asList("transport")));
        list.add(new Word("Buch","book",1, Arrays.asList("college")));
        list.add(new Word("Wasser","water",1, Arrays.asList("daily")));
        list.add(new Word("Freund","friend",1, Arrays.asList("social")));

        list.add(new Word("Bahnhof","train station",2, Arrays.asList("travel")));
        list.add(new Word("Zug","train",2, Arrays.asList("travel","transport")));
        list.add(new Word("Flughafen","airport",2, Arrays.asList("travel")));

        list.add(new Word("Fußball","football",2, Arrays.asList("sports")));
        list.add(new Word("laufen","to run",2, Arrays.asList("sports")));

        list.add(new Word("Universität","university",3, Arrays.asList("college")));
        list.add(new Word("Prüfung","exam",3, Arrays.asList("college")));

        // 👉 Extend to 100 easily using same format

        return list;
    }
}