package com.example.coinflip;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView coinImage;
    TextView resultText;
    Button flipButton;
    Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        coinImage = findViewById(R.id.coin_image);
        resultText = findViewById(R.id.resultText);
        flipButton = findViewById(R.id.flipButton);
        random = new Random();

        flipButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                flipCoin();
            }
        });
    }

    private void flipCoin() {
        boolean isHeads = random.nextBoolean();

        if (isHeads) {
            coinImage.setImageResource(R.drawable.head); // Add heads.png in res/drawable
            resultText.setText("Heads");
        } else {
            coinImage.setImageResource(R.drawable.tail2);
            resultText.setText("Tails");
        }
    }
}

