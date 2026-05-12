package com.example.formularzocen;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private int gradeWeightInt;
    private RadioButton odpRadio;
    private RadioButton sprRadio;
    private RadioButton aktRadio;
    private TextView gradeWeight;
    private SeekBar seekBar;
    private ArrayList<Grade> gradeArray;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        gradeArray = new ArrayList<>();
        ArrayAdapter<Grade> gradeArrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, gradeArray);
        ListView listView = findViewById(R.id.listView);

        listView.setAdapter(gradeArrayAdapter);

        Spinner spinner = findViewById(R.id.spinner);

        CheckBox avgCheckBox = findViewById(R.id.avgCheckBox);

        TextView gradeWeight = findViewById(R.id.gradeWeightText);
        SeekBar seekBar = findViewById(R.id.seekBar);
        avgCheckBox.setOnClickListener(
                v -> {
                    if(!avgCheckBox.isChecked()){
                        seekBar.setVisibility(View.INVISIBLE);
                        gradeWeight.setVisibility(View.INVISIBLE);
                    }
                    else{
                        seekBar.setVisibility(View.VISIBLE);
                        gradeWeight.setVisibility(View.VISIBLE);
                    }
                }
        );

        odpRadio = findViewById(R.id.odpRadio);
        sprRadio = findViewById(R.id.sprRadio);
        aktRadio = findViewById(R.id.aktRadio);


        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                        gradeWeightInt = i;
                        gradeWeight.setText("Waga: " + i);
                    }
                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }
                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );

        TextView avgText = findViewById(R.id.avgTextView);
        Button addBtn = findViewById(R.id.button);
        addBtn.setOnClickListener(
                v -> {
                    Grade tempGrade = new Grade(
                            Integer.parseInt(spinner.getSelectedItem().toString()),
                            avgCheckBox.isChecked(),
                            gradeWeightInt,
                            checkCheckBoxes()
                            );
                    gradeArray.add(tempGrade);
                    gradeArrayAdapter.notifyDataSetChanged();
                    avgText.setText("Średnia ocen: " + countAvg());
                }
        );
    }
    private String checkCheckBoxes() {
        if (odpRadio.isChecked()) return "Odpowiedź";
        if (sprRadio.isChecked()) return "Sprawdzian";
        if (aktRadio.isChecked()) return "Aktywność";
        return "";
    }
    private float countAvg(){
        int gradesCombine = 0;
        int count = 0;
        for (Grade tempGrade: gradeArray) {
            if(tempGrade.isValuable()){
                count += tempGrade.getWeight();
                gradesCombine += (tempGrade.getGradeNumber() * tempGrade.getWeight());
            }
        }
        if(count == 0) return 0;
        return (float) gradesCombine/count;
    }
}