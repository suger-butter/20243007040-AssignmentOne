package edu.example.assignmentone;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.button_facilities).setOnClickListener(view -> openTopic(Topic.FACILITIES));
        findViewById(R.id.button_events).setOnClickListener(view -> openTopic(Topic.EVENTS));
        findViewById(R.id.button_clubs).setOnClickListener(view -> openTopic(Topic.CLUBS));
        findViewById(R.id.button_support).setOnClickListener(view -> openTopic(Topic.SUPPORT));
    }

    private void openTopic(Topic topic) {
        Toast.makeText(this, getString(R.string.topic_clicked, getString(topic.label)), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC, topic.ordinal());
        startActivity(intent);
    }

    // The order mirrors the image, title and content arrays supplied for the assignment.
    private enum Topic {
        FACILITIES(R.string.facilities),
        EVENTS(R.string.events),
        CLUBS(R.string.clubs),
        SUPPORT(R.string.support);

        final int label;

        Topic(int label) {
            this.label = label;
        }
    }
}