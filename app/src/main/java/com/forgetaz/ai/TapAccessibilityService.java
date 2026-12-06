package com.forgetaz.ai;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityEvent;

public class TapAccessibilityService extends AccessibilityService {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable tapLoop = new Runnable() {
        @Override public void run() {
            android.content.SharedPreferences p = getSharedPreferences("forgetaz", MODE_PRIVATE);
            if (!p.getBoolean("running", false)) { handler.postDelayed(this, 500); return; }

            float x = p.getInt("x", 540);
            float y = p.getInt("y", 900);
            int interval = Math.max(100, p.getInt("interval", 1000));

            Path path = new Path();
            path.moveTo(x, y);
            GestureDescription.StrokeDescription stroke =
                new GestureDescription.StrokeDescription(path, 0, 60);
            GestureDescription gesture = new GestureDescription.Builder()
                .addStroke(stroke).build();
            dispatchGesture(gesture, null, null);
            handler.postDelayed(this, interval);
        }
    };

    @Override protected void onServiceConnected() {
        super.onServiceConnected();
        handler.post(tapLoop);
    }

    @Override public void onAccessibilityEvent(AccessibilityEvent event) {
        // Không thu thập nội dung màn hình trong bản thử nghiệm này.
    }

    @Override public void onInterrupt() {
        handler.removeCallbacks(tapLoop);
    }

    @Override public void onDestroy() {
        handler.removeCallbacks(tapLoop);
        super.onDestroy();
    }
}
