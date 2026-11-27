package com.xiangcai.fontpreview;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.EditText;
import android.text.InputType;

public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView text(String s, float size, int color, Typeface face) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (face != null) t.setTypeface(face); t.setGravity(Gravity.CENTER);
        t.setPadding(dp(12), dp(10), dp(12), dp(10)); return t;
    }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        Typeface font;
        try { font = Typeface.createFromAsset(getAssets(), "fonts/xiangcai.ttf"); }
        catch (Exception e) { font = Typeface.DEFAULT; }
        ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true);
        LinearLayout page = new LinearLayout(this); page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(24), dp(20), dp(24)); page.setBackgroundColor(Color.rgb(245,247,242));
        scroll.addView(page); setContentView(scroll);
        page.addView(text("香菜體", 30, Color.rgb(43,67,52), font));
        page.addView(text("字型預覽", 16, Color.rgb(95,112,99), Typeface.DEFAULT));
        page.addView(text("繁體中文測試：春風又綠江南岸", 23, Color.rgb(35,45,38), font));
        page.addView(text("數學公式：𝑥² + 𝑦² = 𝑧²   1234567890", 19, Color.rgb(35,45,38), font));
        page.addView(text("The quick brown fox jumps over the lazy dog.", 17, Color.rgb(35,45,38), font));
        TextView label = text("輸入文字試試看", 17, Color.rgb(43,67,52), Typeface.DEFAULT_BOLD);
        page.addView(label);
        EditText input = new EditText(this); input.setText("今天也要保持好心情！"); input.setTextSize(22);
        input.setTypeface(font); input.setTextColor(Color.rgb(35,45,38)); input.setMinLines(3);
        input.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL); input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        input.setBackgroundColor(Color.WHITE); input.setPadding(dp(12),dp(12),dp(12),dp(12));
        page.addView(input, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(150)));
        page.addView(text("注意：此 App 只在 App 內預覽字型，不會變更手機系統字型。", 13, Color.DKGRAY, Typeface.DEFAULT));
    }
}
