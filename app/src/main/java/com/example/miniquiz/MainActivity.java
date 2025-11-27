package com.example.miniquiz;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    TextView tekstPytania, tekstWyniku;
    Button przyciskStart, przyciskReset, przyciskA, przyciskB, przyciskC;

    int wynik = 0;
    int numerPytania = 0;

    // Tablica 5 pytan
    Pytanie[] pytania = {
            new Pytanie("Stolica Włoch to:", "Rzym", "Paryż", "Madryt", "Rzym"),
            new Pytanie("2 + 2 =", "3", "4", "5", "4"),
            new Pytanie("Kolor trawy:", "Czerwony", "Niebieski", "Zielony", "Zielony"),
            new Pytanie("Największy ocean:", "Spokojny", "Atlantycki", "Arktyczny", "Spokojny"),
            new Pytanie("Ile nóg ma pies?", "4", "6", "8", "4")
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tekstPytania = findViewById(R.id.questionText);
        tekstWyniku = findViewById(R.id.scoreText);

        przyciskStart = findViewById(R.id.startButton);
        przyciskReset = findViewById(R.id.resetButton);

        przyciskA = findViewById(R.id.buttonA);
        przyciskB = findViewById(R.id.buttonB);
        przyciskC = findViewById(R.id.buttonC);

        ukryjQuiz();

        przyciskStart.setOnClickListener(v -> rozpocznijQuiz());
        przyciskReset.setOnClickListener(v -> resetujQuiz());

        przyciskA.setOnClickListener(v -> sprawdzOdpowiedz(przyciskA.getText().toString()));
        przyciskB.setOnClickListener(v -> sprawdzOdpowiedz(przyciskB.getText().toString()));
        przyciskC.setOnClickListener(v -> sprawdzOdpowiedz(przyciskC.getText().toString()));
    }

    private void rozpocznijQuiz() {
        numerPytania = 0;
        wynik = 0;
        tekstWyniku.setText("Wynik: 0");
        przyciskStart.setVisibility(View.GONE);
        pokazQuiz();
        wyswietlPytanie();
    }

    private void wyswietlPytanie() {
        Pytanie p = pytania[numerPytania];
        tekstPytania.setText(p.tresc);
        przyciskA.setText(p.odpA);
        przyciskB.setText(p.odpB);
        przyciskC.setText(p.odpC);
    }

    private void sprawdzOdpowiedz(String odpowiedz) {
        if (odpowiedz.equals(pytania[numerPytania].poprawna)) {
            wynik++;
            tekstWyniku.setText("Wynik: " + wynik);
        }

        numerPytania++;

        if (numerPytania < pytania.length) {
            wyswietlPytanie();
        } else {
            zakonczQuiz();
        }
    }

    private void zakonczQuiz() {
        ukryjQuiz();
        przyciskStart.setVisibility(View.VISIBLE);

        new AlertDialog.Builder(this)
                .setTitle("Koniec quizu!")
                .setMessage("Twój wynik: " + wynik + " / " + pytania.length)
                .setPositiveButton("OK", null)
                .show();
    }

    private void resetujQuiz() {
        ukryjQuiz();
        wynik = 0;
        numerPytania = 0;
        tekstWyniku.setText("Wynik: 0");
        przyciskStart.setVisibility(View.VISIBLE);
    }

    private void ukryjQuiz() {
        tekstPytania.setVisibility(View.GONE);
        przyciskA.setVisibility(View.GONE);
        przyciskB.setVisibility(View.GONE);
        przyciskC.setVisibility(View.GONE);
    }

    private void pokazQuiz() {
        tekstPytania.setVisibility(View.VISIBLE);
        przyciskA.setVisibility(View.VISIBLE);
        przyciskB.setVisibility(View.VISIBLE);
        przyciskC.setVisibility(View.VISIBLE);
    }
}
