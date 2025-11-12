package com.example.habitationandroid;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Déclaration des éléments de l'interface
    private EditText surfaceInput, piecesInput;
    private CheckBox piscineCheckbox;
    private TextView resultView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison XML <-> Java
        surfaceInput = findViewById(R.id.input_surface);
        piecesInput = findViewById(R.id.input_pieces);
        piscineCheckbox = findViewById(R.id.checkbox_piscine);
        resultView = findViewById(R.id.result);

        // Écouteur du bouton "Calculer"
        Button buttonCalcul = findViewById(R.id.button_calcul);
        buttonCalcul.setOnClickListener(v -> calculer());
    }

    private void calculer() {
        try {
            // Lecture des valeurs saisies
            String surfaceText = surfaceInput.getText().toString();
            String piecesText = piecesInput.getText().toString();

            // Vérification que les champs ne sont pas vides
            if (surfaceText.isEmpty() || piecesText.isEmpty()) {
                resultView.setText("Veuillez remplir tous les champs");
                return;
            }

            double surface = Double.parseDouble(surfaceText);
            int pieces = Integer.parseInt(piecesText);
            boolean piscine = piscineCheckbox.isChecked();

            // Calcul des impôts
            double impotBase = surface * 2;
            double supplement = pieces * 50 + (piscine ? 100 : 0);
            double total = impotBase + supplement;

            // Affichage du résultat
            resultView.setText("Impôt total : " + String.format("%.2f", total) + " DH");
        } catch (NumberFormatException e) {
            resultView.setText("Erreur : valeurs invalides");
        }
    }
}

