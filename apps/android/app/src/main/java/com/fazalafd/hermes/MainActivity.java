package com.fazalafd.hermes;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        int padding = (int) (24 * getResources().getDisplayMetrics().density);
        layout.setPadding(padding, padding, padding, padding);

        TextView title = new TextView(this);
        title.setText("Hermes Agent");
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView body = new TextView(this);
        body.setText("Android companion app for Hermes Agent v1.0.6.\n\nThe Hermes agent itself runs on your computer or server, or on Android via Termux. See the project page for setup instructions.");
        body.setTextSize(16);
        body.setGravity(Gravity.CENTER);
        layout.addView(body);

        Button button = new Button(this);
        button.setText("Open Hermes Agent on GitHub");
        button.setOnClickListener(v -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/fazalafd/hermes-agent"))));
        layout.addView(button);

        setContentView(layout);
    }
}
