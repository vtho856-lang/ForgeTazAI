package com.forgetaz.ai;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private EditText xInput, yInput, intervalInput;
    private SharedPreferences prefs;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = getSharedPreferences("forgetaz", MODE_PRIVATE);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 28, 28, 28);
        root.setBackgroundColor(0xFFF5F5F5);

        TextView title = new TextView(this);
        title.setText("ForgeTazAI 0.1");
        title.setTextSize(26);
        title.setTextColor(0xFF202020);
        root.addView(title);

        TextView info = new TextView(this);
        info.setText("Auto-click cơ bản • Android 8.1+\nNhập tọa độ chạm trên màn hình (pixel).");
        info.setTextSize(15);
        info.setPadding(0, 12, 0, 18);
        root.addView(info);

        xInput = addField(root, "Tọa độ X", String.valueOf(prefs.getInt("x", 540)));
        yInput = addField(root, "Tọa độ Y", String.valueOf(prefs.getInt("y", 900)));
        intervalInput = addField(root, "Khoảng cách giữa hai lần chạm (ms)", String.valueOf(prefs.getInt("interval", 1000)));

        Button save = new Button(this);
        save.setText("LƯU CÀI ĐẶT");
        root.addView(save);
        save.setOnClickListener(v -> saveSettings());

        Button accessibility = new Button(this);
        accessibility.setText("1. MỞ CÀI ĐẶT TRỢ NĂNG");
        root.addView(accessibility);
        accessibility.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));

        Button start = new Button(this);
        start.setText("2. BẬT AUTO-CLICK");
        root.addView(start);
        start.setOnClickListener(v -> {
            saveSettings();
            prefs.edit().putBoolean("running", true).apply();
            Toast.makeText(this, "Đã bật chế độ. Hãy quay lại game.", Toast.LENGTH_LONG).show();
        });

        Button stop = new Button(this);
        stop.setText("TẮT AUTO-CLICK");
        root.addView(stop);
        stop.setOnClickListener(v -> {
            prefs.edit().putBoolean("running", false).apply();
            Toast.makeText(this, "Đã yêu cầu dừng.", Toast.LENGTH_SHORT).show();
        });

        TextView warning = new TextView(this);
        warning.setText("\nLưu ý: Bản thử nghiệm chưa có AI nhận diện game và chưa tự dùng vật phẩm. Cần bật dịch vụ Trợ năng cho ForgeTazAI trước khi sử dụng.");
        warning.setTextSize(13);
        warning.setTextColor(0xFF8A3B00);
        root.addView(warning);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);
    }

    private EditText addField(LinearLayout root, String label, String value) {
        TextView t = new TextView(this);
        t.setText(label);
        t.setTextSize(14);
        root.addView(t);
        EditText e = new EditText(this);
        e.setSingleLine(true);
        e.setInputType(2);
        e.setText(value);
        root.addView(e);
        return e;
    }

    private void saveSettings() {
        try {
            int x = Integer.parseInt(xInput.getText().toString().trim());
            int y = Integer.parseInt(yInput.getText().toString().trim());
            int interval = Integer.parseInt(intervalInput.getText().toString().trim());
            if (x < 0 || y < 0 || interval < 100) throw new NumberFormatException();
            prefs.edit().putInt("x", x).putInt("y", y)
                .putInt("interval", interval).apply();
            Toast.makeText(this, "Đã lưu cài đặt.", Toast.LENGTH_SHORT).show();
        } catch (Exception ex) {
            Toast.makeText(this, "Kiểm tra lại tọa độ và tốc độ (tối thiểu 100 ms).", Toast.LENGTH_LONG).show();
        }
    }
}
