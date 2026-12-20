package com.coinmarket.app;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.res.ColorStateList;
import android.text.InputType;
import android.view.*;
import android.widget.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends Activity {

    LinearLayout root;
    ScrollView scroll;

    final int gold = Color.rgb(255,198,41);
    final int dark = Color.rgb(12,12,15);
    final int panel = Color.rgb(29,29,35);
    final int white = Color.WHITE;
    final int gray = Color.rgb(175,175,185);

    int dp(float n) {
        return (int)(n * getResources().getDisplayMetrics().density);
    }

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(dark);
        getWindow().setNavigationBarColor(dark);
        home();
    }

    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(dp(5),dp(6),dp(5),dp(6));
        return t;
    }

    Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextSize(15);
        b.setTextColor(Color.BLACK);
        b.setAllCaps(false);
        b.setTypeface(null, Typeface.BOLD);
        b.setBackground(bg(gold,16));
        return b;
    }

    void setup(String title) {
        scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(dark);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16),dp(12),dp(16),dp(24));
        root.setBackgroundColor(dark);

        scroll.addView(root);
        setContentView(scroll);

        TextView logo = text("👑 COINMARKET",27,gold);
        logo.setGravity(Gravity.CENTER);
        root.addView(logo);

        TextView heading = text(title,23,white);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(0,dp(12),0,dp(14));
        root.addView(heading);
    }

    void addSpace(int height) {
        View v = new View(this);
        root.addView(v,new LinearLayout.LayoutParams(1,dp(height)));
    }

    void addCard(String emoji, String name, String desc,
                 String tag, Runnable action) {

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16),dp(14),dp(16),dp(16));
        box.setBackground(bg(panel,20));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,dp(8),0,dp(9));
        root.addView(box,p);

        TextView icon = text(emoji,34,gold);
        box.addView(icon);

        TextView title = text(name,21,white);
        box.addView(title);

        TextView description = text(desc,14,gray);
        box.addView(description);

        TextView badge = text(tag,12,gold);
        box.addView(badge);

        Button choose = button("Выбрать услугу  →");
        box.addView(choose,new LinearLayout.LayoutParams(-1,dp(52)));
        choose.setOnClickListener(v -> action.run());
    }

    void navigation() {
        addSpace(14);

        LinearLayout nav = new LinearLayout(this);
        nav.setOrientation(LinearLayout.HORIZONTAL);
        nav.setGravity(Gravity.CENTER);
        nav.setBackground(bg(panel,18));

        String[] names = {"⌂ Главная","▤ Заказы","● Профиль"};

        for(int i=0;i<names.length;i++) {
            final int index=i;
            Button b = new Button(this);
            b.setText(names[i]);
            b.setTextSize(11);
            b.setAllCaps(false);
            b.setTextColor(i==0?gold:white);
            b.setBackgroundColor(Color.TRANSPARENT);
            nav.addView(b,new LinearLayout.LayoutParams(0,dp(54),1));
            b.setOnClickListener(v -> {
                if(index==0) home();
                if(index==1) history();
                if(index==2) profile();
            });
        }

        root.addView(nav);
    }

    void home() {
        setup("Твой цифровой магазин");

        LinearLayout banner = new LinearLayout(this);
        banner.setOrientation(LinearLayout.VERTICAL);
        banner.setGravity(Gravity.CENTER);
        banner.setPadding(dp(14),dp(22),dp(14),dp(22));
        banner.setBackground(bg(Color.rgb(38,32,19),20));

        TextView welcome = text("БЫСТРО  •  БЕЗОПАСНО  •  ВЫГОДНО",16,gold);
        welcome.setGravity(Gravity.CENTER);
        banner.addView(welcome);

        TextView subtitle = text("Цифровые товары в одном месте",13,gray);
        subtitle.setGravity(Gravity.CENTER);
        banner.addView(subtitle);
        root.addView(banner);

        addSpace(12);

        TextView section = text("ПОПУЛЯРНЫЕ УСЛУГИ",14,gold);
        root.addView(section);

        addCard("🎵","TikTok Coins",
            "Пополнение баланса TikTok",
            "БЫСТРОЕ ОФОРМЛЕНИЕ",
            () -> order("TikTok Coins"));

        addCard("⭐","Telegram Stars",
            "Звёзды для Telegram",
            "ПОПУЛЯРНЫЙ ВЫБОР",
            () -> order("Telegram Stars"));

        addCard("💎","Telegram Premium",
            "Подписка Telegram Premium",
            "ЦИФРОВАЯ ПОДПИСКА",
            () -> order("Telegram Premium"));

        TextView footer = text(
            "COINMARKET  •  VERSION 2.0\nПлатежи доступны после подключения банков.",
            12,gray);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0,dp(18),0,dp(12));
        root.addView(footer);

        navigation();
    }

    EditText field(String hint, int type) {
        EditText e = new EditText(this);
        e.setSingleLine(true);
        e.setTextSize(15);
        e.setTextColor(white);
        e.setHintTextColor(gray);
        e.setHint(hint);
        e.setInputType(type);
        e.setPadding(dp(15),dp(12),dp(15),dp(12));
        e.setBackground(bg(panel,15));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,dp(54));
        p.setMargins(0,dp(7),0,dp(12));
        root.addView(e,p);
        return e;
    }


    void order(String service) {
        setup("Оформление заказа");

        TextView product = text("✨  " + service, 21, gold);
        root.addView(product);

        root.addView(text(
            "Введите публичный username.\nПароль от аккаунта не требуется.",
            14, gray
        ));

        root.addView(text("USERNAME", 12, gold));

        EditText username = field("@username",
            InputType.TYPE_CLASS_TEXT);

        root.addView(text("КОЛИЧЕСТВО", 12, gold));

        EditText amount = field("Например: 100",
            InputType.TYPE_CLASS_NUMBER);
        amount.setText("1");

        root.addView(text("СПОСОБ ОПЛАТЫ", 14, gold));

        RadioGroup payments = new RadioGroup(this);
        payments.setOrientation(RadioGroup.VERTICAL);
        payments.setPadding(dp(12), dp(8), dp(12), dp(8));
        payments.setBackground(bg(panel, 16));

        RadioButton alif = new RadioButton(this);
        alif.setText("Alif");
        alif.setTextColor(white);
        alif.setButtonTintList(ColorStateList.valueOf(gold));
        payments.addView(alif);

        RadioButton dushanbe = new RadioButton(this);
        dushanbe.setText("Dushanbe City");
        dushanbe.setTextColor(white);
        dushanbe.setButtonTintList(ColorStateList.valueOf(gold));
        payments.addView(dushanbe);

        alif.setChecked(true);
        root.addView(payments);

        root.addView(text(
            "Платёжные интеграции ещё не подключены. " +
            "Сохранение заявки не означает оплату или выдачу товара.",
            12, gray
        ));

        Button submit = button("СОЗДАТЬ ЗАКАЗ");
        root.addView(submit,
            new LinearLayout.LayoutParams(-1, dp(54)));

        submit.setOnClickListener(v -> {
            String nick = username.getText().toString()
                .trim().replace("@", "");

            String countText = amount.getText().toString().trim();

            if (!nick.matches("[a-zA-Z0-9_]{5,32}")) {
                username.setError("Проверьте Telegram username");
                return;
            }

            int quantity;

            try {
                quantity = Integer.parseInt(countText);
            } catch (Exception e) {
                amount.setError("Введите количество");
                return;
            }

            if (quantity < 1 || quantity > 1000000) {
                amount.setError("Допустимо от 1 до 1000000");
                return;
            }

            String bank = alif.isChecked()
                ? "Alif" : "Dushanbe City";

            PurchaseManager manager = new PurchaseManager(this);

            String id = manager.createOrder(
                service, nick, quantity, bank
            );

            if (id == null) {
                new AlertDialog.Builder(this)
                    .setTitle("Ошибка")
                    .setMessage("Не удалось сохранить заказ.")
                    .setPositiveButton("OK", null)
                    .show();
                return;
            }

            new AlertDialog.Builder(this)
                .setTitle("Заказ создан")
                .setMessage(
                    "Товар: " + service +
                    "\nUsername: @" + nick +
                    "\nКоличество: " + quantity +
                    "\nОплата: " + bank +
                    "\nНомер заказа:\n" + id +
                    "\n\nСтатус: Ожидает оплаты." +
                    "\nОплата и выдача пока не выполнены."
                )
                .setPositiveButton("Отлично",
                    (dialog, which) -> home())
                .show();
        });

        Button back = button("← Назад");
        root.addView(back);
        back.setOnClickListener(v -> home());
    }

    void history() {
        setup("Мои заказы");

        PurchaseManager manager = new PurchaseManager(this);
        JSONArray orders = manager.getOrders();

        if (orders.length() == 0) {
            TextView empty = text(
                "📦\n\nУ вас пока нет заказов.",
                16, gray
            );
            empty.setGravity(Gravity.CENTER);
            root.addView(empty);
        } else {
            for (int i = orders.length() - 1; i >= 0; i--) {
                JSONObject order = orders.optJSONObject(i);

                if (order == null) continue;

                String id = order.optString("id", "");
                String product = order.optString("product", "");
                String nick = order.optString("username", "");
                int quantity = order.optInt("quantity", 0);
                String payment = order.optString("payment", "");
                String status = order.optString("status", "UNKNOWN");

                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(dp(14), dp(12), dp(14), dp(12));
                card.setBackground(bg(panel, 16));

                card.addView(text("📦 " + product, 17, gold));
                card.addView(text("Username: @" + nick, 13, white));
                card.addView(text("Количество: " + quantity, 13, white));
                card.addView(text("Оплата: " + payment, 13, gray));
                card.addView(text("Статус: " + status, 13, gold));
                card.addView(text("ID: " + id, 10, gray));

                LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(-1, -2);
                params.setMargins(0, 0, 0, dp(10));
                root.addView(card, params);
            }
        }

        navigation();
    }

    void profile() {
        setup("Мой профиль");

        TextView info = text(
            "👑 COINMARKET\n\n"+
            "Цифровой магазин\n"+
            "Версия приложения: 2.0\n\n"+
            "Поддержка пользователей\n"+
            "Платёжные интеграции: в разработке",
            16,white);
        info.setBackground(bg(panel,20));
        root.addView(info);

        Button back = button("На главную");
        root.addView(back);
        back.setOnClickListener(v -> home());

        navigation();
    }
}
