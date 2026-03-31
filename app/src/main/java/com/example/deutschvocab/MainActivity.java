package com.example.deutschvocab;

import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import java.util.*;

public class MainActivity extends AppCompatActivity {

    TextView wordText, meaningText;
    Button showMeaningBtn, knownBtn;
    LinearLayout card;

    ArrayList<VocabData.Word> allWords, filteredWords;
    int currentIndex = 0;

    boolean isMeaningVisible = false;

    Set<String> selectedFields = new HashSet<>();
    int minLevel = 1, maxLevel = 10;

    int knownCount = 0;

    float x1, x2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        wordText = findViewById(R.id.wordText);
        meaningText = findViewById(R.id.meaningText);
        showMeaningBtn = findViewById(R.id.showMeaningBtn);
        knownBtn = findViewById(R.id.knownBtn);
        card = findViewById(R.id.card);

        allWords = VocabData.getWords();
        filteredWords = new ArrayList<>(allWords);
        Collections.shuffle(filteredWords);

        showWord();

        showMeaningBtn.setOnClickListener(v -> {
            isMeaningVisible = !isMeaningVisible;
            meaningText.setVisibility(isMeaningVisible ? View.VISIBLE : View.GONE);
        });

        knownBtn.setOnClickListener(v -> {
            knownCount++;
            nextWord();
        });

        // Swipe gesture
        card.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    x1 = event.getX();
                    return true;

                case MotionEvent.ACTION_UP:
                    x2 = event.getX();
                    float delta = x2 - x1;

                    if (delta > 150) prevWord();   // swipe right
                    else if (delta < -150) nextWord(); // swipe left
                    return true;
            }
            return false;
        });
    }

    private void showWord() {
        if (filteredWords.isEmpty()) {
            wordText.setText("No words found");
            meaningText.setVisibility(View.GONE);
            return;
        }

        VocabData.Word w = filteredWords.get(currentIndex);
        wordText.setText(w.word);
        meaningText.setText(w.meaning);
        meaningText.setVisibility(View.GONE);
        isMeaningVisible = false;
    }

    private void nextWord() {
        if (currentIndex < filteredWords.size() - 1) {
            currentIndex++;
        } else {
            currentIndex = 0;
        }
        showWord();
    }

    private void prevWord() {
        if (currentIndex > 0) {
            currentIndex--;
        } else {
            currentIndex = filteredWords.size() - 1;
        }
        showWord();
    }

    // 🔍 FILTER LOGIC (OR)
    private void applyFilters() {
        filteredWords.clear();

        for (VocabData.Word w : allWords) {
            if (w.level < minLevel || w.level > maxLevel) continue;

            if (selectedFields.isEmpty()) {
                filteredWords.add(w);
            } else {
                for (String f : w.fields) {
                    if (selectedFields.contains(f)) {
                        filteredWords.add(w);
                        break;
                    }
                }
            }
        }

        Collections.shuffle(filteredWords);
        currentIndex = 0;
        showWord();
    }

    // ⋮ MENU
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add("Filter Level");
        menu.add("Select Fields");
        menu.add("Shuffle");
        menu.add("Reset");
        menu.add("Dark Mode");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getTitle().toString()) {

            case "Shuffle":
                Collections.shuffle(filteredWords);
                currentIndex = 0;
                showWord();
                break;

            case "Reset":
                selectedFields.clear();
                minLevel = 1;
                maxLevel = 10;
                applyFilters();
                break;

            case "Dark Mode":
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.getDefaultNightMode() ==
                                AppCompatDelegate.MODE_NIGHT_YES ?
                                AppCompatDelegate.MODE_NIGHT_NO :
                                AppCompatDelegate.MODE_NIGHT_YES
                );
                break;

            case "Filter Level":
                showLevelDialog();
                break;

            case "Select Fields":
                showFieldDialog();
                break;
        }

        return true;
    }

    // 🎯 LEVEL DIALOG
    private void showLevelDialog() {
        String[] levels = {"1-3", "4-6", "7-10"};

        new android.app.AlertDialog.Builder(this)
                .setTitle("Select Level Range")
                .setItems(levels, (dialog, which) -> {
                    if (which == 0) { minLevel = 1; maxLevel = 3; }
                    if (which == 1) { minLevel = 4; maxLevel = 6; }
                    if (which == 2) { minLevel = 7; maxLevel = 10; }
                    applyFilters();
                })
                .show();
    }

    // 🏷 FIELD DIALOG (MULTI SELECT)
    private void showFieldDialog() {

        String[] allFields = {"home", "travel", "sports", "college", "daily", "transport"};

        boolean[] checked = new boolean[allFields.length];

        for (int i = 0; i < allFields.length; i++) {
            checked[i] = selectedFields.contains(allFields[i]);
        }

        new android.app.AlertDialog.Builder(this)
                .setTitle("Select Fields")
                .setMultiChoiceItems(allFields, checked, (dialog, which, isChecked) -> {
                    if (isChecked) selectedFields.add(allFields[which]);
                    else selectedFields.remove(allFields[which]);
                })
                .setPositiveButton("Apply", (d, w) -> applyFilters())
                .show();
    }
}