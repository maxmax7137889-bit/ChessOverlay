package com.chessoverlay;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(20, 22, 28));

        TextView title = new TextView(this);
        title.setText("CHESS OVERLAY");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);

        TextView info = new TextView(this);
        info.setText("Chess analysis overlay");
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(16);

        Button start = new Button(this);
        start.setText("START OVERLAY");

        start.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent intent = new Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName())
                );
                startActivity(intent);
            } else {
                startService(new Intent(this, OverlayService.class));
            }
        });

        Button stop = new Button(this);
        stop.setText("STOP OVERLAY");

        stop.setOnClickListener(v ->
            stopService(new Intent(this, OverlayService.class))
        );

        layout.addView(title);
        layout.addView(info);
        layout.addView(start);
        layout.addView(stop);

        setContentView(layout);
    }
}
