
package com.tiktokbubs;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private int purple = Color.rgb(160, 90, 255);
    private int background = Color.rgb(17, 12, 28);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(background);
        getWindow().setNavigationBarColor(background);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 28, 28, 28);
        root.setBackgroundColor(background);

        TextView title = new TextView(this);
        title.setText("TIKTOK BUBS");
        title.setTextColor(purple);
        title.setTextSize(30);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("YOUR VR CHAT OVERLAY");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("\n● SYSTEM READY\n");
        status.setTextColor(Color.GREEN);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);

        TextView platforms = new TextView(this);
        platforms.setText(
            "TIKTOK LIVE  •  TWITCH  •  DISCORD"
        );
        platforms.setTextColor(Color.WHITE);
        platforms.setTextSize(14);
        platforms.setGravity(Gravity.CENTER);

        root.addView(title);
        root.addView(subtitle);
        root.addView(status);
        root.addView(platforms);

        setContentView(root);
    }
}
