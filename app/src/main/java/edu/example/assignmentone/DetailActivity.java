package edu.example.assignmentone;

import android.app.Activity;
import android.os.Bundle;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;

public final class DetailActivity extends Activity {
    static final String EXTRA_TOPIC = "edu.example.assignmentone.TOPIC_INDEX";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Resources resources = getResources();
        String[] titles = resources.getStringArray(R.array.string_array_titles);
        String[] content = resources.getStringArray(R.array.string_array_content);
        String[] images = resources.getStringArray(R.array.string_array_images);

        // The same index selects the title, description and drawable name.
        int requested = getIntent().getIntExtra(EXTRA_TOPIC, 0);
        int topic = Math.max(0, Math.min(requested, titles.length - 1));
        TextView titleView = findViewById(R.id.topic_title);
        TextView contentView = findViewById(R.id.topic_content);
        ImageView imageView = findViewById(R.id.topic_image);

        titleView.setText(titles[topic].trim());
        contentView.setText(content[topic].trim());
        int drawable = resources.getIdentifier(images[topic].trim(), "drawable", getPackageName());
        imageView.setImageResource(drawable);
    }
}