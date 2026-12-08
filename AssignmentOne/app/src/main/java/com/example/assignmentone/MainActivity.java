package com.example.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );
                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );
                    return insets;
                }
        );
    }

    public void facilitiesClicked(View view) {
        Toast.makeText(
                this,
                "Facilities clicked",
                Toast.LENGTH_SHORT
        ).show();

        openDetail(0, "Facilities");
    }

    public void eventsClicked(View view) {
        Toast.makeText(
                this,
                "Events clicked",
                Toast.LENGTH_SHORT
        ).show();

        openDetail(1, "Events");
    }

    public void clubsClicked(View view) {
        Toast.makeText(
                this,
                "Clubs clicked",
                Toast.LENGTH_SHORT
        ).show();

        openDetail(2, "Clubs");
    }

    public void supportClicked(View view) {
        Toast.makeText(
                this,
                "Support clicked",
                Toast.LENGTH_SHORT
        ).show();

        openDetail(3, "Support");
    }

    /** Opens DetailActivity with the selected topic's index and name. */
    private void openDetail(int topicIndex, String topicName) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC_INDEX, topicIndex);
        intent.putExtra(DetailActivity.EXTRA_TOPIC_NAME, topicName);
        startActivity(intent);
    }
}