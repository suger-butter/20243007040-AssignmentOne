package edu.example.assignmentone;

import android.app.Activity;
import android.os.Bundle;

public final class DetailActivity extends Activity {
    static final String EXTRA_TOPIC = "edu.example.assignmentone.TOPIC_INDEX";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
    }
}