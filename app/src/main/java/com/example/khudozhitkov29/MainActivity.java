package com.example.khudozhitkov29;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private GridView gridView;
    private GridAdapter adapter;
    private TextView tvMoves;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridView = findViewById(R.id.field);
        tvMoves = findViewById(R.id.tvMoves);

        adapter = new GridAdapter(this, 6, 6);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (adapter.isCellDeleted(position) || adapter.isCellOpen(position)) {
                    return; // игнорируем удалённые или уже открытые
                }

                adapter.openCell(position);
                adapter.checkAndProcessOpenCells();

                // Обновляем счётчик ходов
                tvMoves.setText("Ходы: " + adapter.getMoves());

                if (adapter.isGameOver()) {
                    Toast.makeText(MainActivity.this, "Победа! Ходов: " + adapter.getMoves(), Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}