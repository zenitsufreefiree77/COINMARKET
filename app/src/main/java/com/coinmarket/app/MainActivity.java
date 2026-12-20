package com.coinmarket.app;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout root;
    int gold = Color.rgb(255,198,41);
    int dark = Color.rgb(12,12,14);

    public void onCreate(Bundle b) {
        super.onCreate(b);
        home();
    }

    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(12,12,12,12);
        return t;
    }

    void setup(String title) {
        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(18,16,18,16);
        root.setBackgroundColor(dark);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);

        TextView logo = text("👑 COINMARKET",25,gold);
        logo.setGravity(Gravity.CENTER);
        root.addView(logo);

        TextView heading = text(title,21,Color.WHITE);
        heading.setGravity(Gravity.CENTER);
        root.addView(heading);
    }

    void card(String name, String description, String emoji,
              Runnable action) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(1);
        box.setPadding(14,12,14,12);
        box.setBackground(bg(Color.rgb(30,30,34),22));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1,-2);
        params.setMargins(0,10,0,10);
        root.addView(box,params);

        TextView icon = text(emoji,30,gold);
        box.addView(icon);

        TextView title = text(name,19,Color.WHITE);
        box.addView(title);

        TextView desc = text(description,13,Color.LTGRAY);
        box.addView(desc);

        Button button = new Button(this);
        button.setText("ВЫБРАТЬ");
        button.setTextColor(Color.BLACK);
        button.setBackground(bg(gold,18));
        box.addView(button);

        button.setOnClickListener(v -> action.run());
    }

    void home() {
        setup("Твой цифровой магазин");

        TextView banner = text(
            "БЫСТРО • БЕЗОПАСНО • ВЫГОДНО\nДобро пожаловать!",
            17, gold);
        banner.setGravity(Gravity.CENTER);
        root.addView(banner);

        card("TikTok Coins",
            "Официальное пополнение TikTok",
            "🎵", () -> order("TikTok Coins"));

        card("Telegram Stars",
            "Покупка звёзд официальным способом",
            "⭐", () -> order("Telegram Stars"));

        card("Telegram Premium",
            "Официальное оформление подписки",
            "💎", () -> order("Telegram Premium"));

        TextView footer = text(
            "COINMARKET • Версия 1.0\nПоддержка пользователей",
            13, Color.GRAY);
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);
    }

    void order(String service) {
        setup(service);

        TextView info = text(
            "Оформление покупки\n\n"+
            "Укажите свой публичный username.\n"+
            "Никогда не вводите пароль от аккаунта.",
            15,Color.WHITE);
        root.addView(info);

        EditText username = new EditText(this);
        username.setHint("@username");
        username.setSingleLine(true);
        username.setTextColor(Color.WHITE);
        username.setHintTextColor(Color.GRAY);
        username.setBackground(bg(Color.rgb(35,35,40),18));
        root.addView(username);

        Button next = new Button(this);
        next.setText("ПРОДОЛЖИТЬ");
        next.setTextColor(Color.BLACK);
        next.setBackground(bg(gold,18));
        root.addView(next);

        next.setOnClickListener(v -> {
            String nick = username.getText().toString().trim();
            if(nick.isEmpty()) {
                username.setError("Введите username");
                return;
            }

            new AlertDialog.Builder(this)
                .setTitle("Заказ COINMARKET")
                .setMessage(
                    "Услуга: "+service+
                    "\nUsername: "+nick+
                    "\n\nЭто предварительная заявка. "+
                    "Оплата и доставка пока не подключены.")
                .setPositiveButton("Понятно",
                    (dialog,which) -> home())
                .show();
        });

        Button back = new Button(this);
        back.setText("НАЗАД");
        root.addView(back);
        back.setOnClickListener(v -> home());
    }
}
