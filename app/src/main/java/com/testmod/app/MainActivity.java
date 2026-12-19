
package com.testmod.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private LinearLayout root;
    private LinearLayout menu;
    private boolean menuVisible = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.rgb(15, 17, 25));

        TextView title = new TextView(this);
        title.setText("TEST MOD");
        title.setTextColor(Color.WHITE);
        title.setTextSize(27);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        Button toggle = new Button(this);
        toggle.setText("M — ОТКРЫТЬ МЕНЮ");

        menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        menu.setPadding(24, 20, 24, 20);
        menu.setBackgroundColor(Color.rgb(35, 38, 50));

        addOption("Скорость игрока");
        addOption("Гравитация");
        addOption("Сила прыжка");
        addOption("Размер персонажа");
        addOption("Сила отталкивания");
        addOption("Восстановить HP");

        toggle.setOnClickListener(v -> {
            menuVisible = !menuVisible;
            menu.setVisibility(menuVisible ? View.VISIBLE : View.GONE);
            toggle.setText(menuVisible ? "M — СКРЫТЬ МЕНЮ" : "M — ОТКРЫТЬ МЕНЮ");
        });

        root.addView(title);
        root.addView(toggle);
        root.addView(menu);

        setContentView(root);
    }

    private void addOption(String name) {
        TextView option = new TextView(this);
        option.setText(name);
        option.setTextColor(Color.WHITE);
        option.setTextSize(16);
        option.setPadding(12, 14, 12, 14);
        menu.addView(option);
    }
}
