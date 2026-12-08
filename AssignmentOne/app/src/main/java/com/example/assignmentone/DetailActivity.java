package com.example.assignmentone;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_TOPIC_INDEX =
            "com.example.assignmentone.TOPIC_INDEX";

    public static final String EXTRA_TOPIC_NAME =
            "com.example.assignmentone.TOPIC_NAME";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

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

        ImageView headerImage = findViewById(R.id.detailHeaderImage);
        TextView headerTitle = findViewById(R.id.detailHeaderTitle);
        TextView detailTitle = findViewById(R.id.detailTitle);
        TextView detailContent = findViewById(R.id.detailContent);

        int topicIndex = getIntent().getIntExtra(EXTRA_TOPIC_INDEX, 0);
        String topicName = getIntent().getStringExtra(EXTRA_TOPIC_NAME);

        Resources resources = getResources();

        String[] imageNames = resources.getStringArray(
                R.array.string_array_images
        );
        String[] titles = resources.getStringArray(
                R.array.string_array_titles
        );
        String[] contents = resources.getStringArray(
                R.array.string_array_content
        );

        String imageName = imageNames[topicIndex].trim();

        int imageResourceId = resources.getIdentifier(
                imageName,
                "drawable",
                getPackageName()
        );

        headerImage.setImageResource(imageResourceId);
        headerTitle.setText(topicName);
        detailTitle.setText(titles[topicIndex].trim());
        detailContent.setText(contents[topicIndex].trim());
    }
}