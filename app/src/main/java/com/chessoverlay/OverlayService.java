package com.chessoverlay;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.LinearLayout;

public class OverlayService extends Service {

    private WindowManager manager;
    private LinearLayout panel;

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();

        manager = (WindowManager) getSystemService(WINDOW_SERVICE);

        panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(25, 20, 25, 20);
        panel.setBackgroundColor(Color.rgb(25, 28, 36));

        TextView title = new TextView(this);
        title.setText("CHESS OVERLAY");
        title.setTextColor(Color.WHITE);
        title.setTextSize(18);

        TextView info = new TextView(this);
        info.setText("Analysis panel ready");
        info.setTextColor(Color.WHITE);
        info.setTextSize(14);

        panel.addView(title);
        panel.addView(info);

        WindowManager.LayoutParams params =
            new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
            );

        params.gravity = Gravity.TOP | Gravity.END;
        params.x = 20;
        params.y = 150;

        manager.addView(panel, params);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (panel != null) manager.removeView(panel);
    }
}
