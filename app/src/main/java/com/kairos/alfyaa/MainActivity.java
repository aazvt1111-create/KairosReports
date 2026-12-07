
package com.kairos.alfyaa;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.app.AlertDialog;

public class MainActivity extends Activity {

    int blue = Color.rgb(49, 87, 213);
    int dark = Color.rgb(38, 51, 77);
    int gray = Color.rgb(120, 130, 150);

    EditText recipient, appName, title, description, evidence;
    Spinner reportType;

    LinearLayout mainLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        );

        buildScreen();
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.RIGHT);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(0, 12, 0, 12);
        return t;
    }

    private EditText input(String hint, boolean multiline) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextSize(14);
        e.setTextColor(dark);
        e.setHintTextColor(gray);
        e.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        e.setPadding(15, 12, 15, 12);
        e.setSingleLine(!multiline);

        if (multiline) {
            e.setMinLines(4);
            e.setGravity(Gravity.RIGHT | Gravity.TOP);
        }

        e.setBackgroundColor(Color.rgb(245, 247, 251));
        return e;
    }

    private Button button(String value, int color) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(Color.WHITE);
        b.setTextSize(14);
        b.setAllCaps(false);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(color)
        );

        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
            -1, -2
        );
        p.setMargins(0, 12, 0, 8);
        b.setLayoutParams(p);

        return b;
    }

    private void addField(String label, EditText field) {
        mainLayout.addView(text(label, 14, dark));

        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
            -1, -2
        );
        p.setMargins(0, 0, 0, 8);
        field.setLayoutParams(p);

        mainLayout.addView(field);
    }

    private void buildScreen() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.rgb(244, 246, 251));

        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(22, 20, 22, 25);

        scroll.addView(mainLayout);
        setContentView(scroll);

        TextView header = text(
            "شد خارجي كايروس الاطياف",
            23,
            blue
        );
        header.setGravity(Gravity.CENTER);
        mainLayout.addView(header);

        TextView subtitle = text(
            "منصة استقبال ومراجعة البلاغات",
            13,
            gray
        );
        subtitle.setGravity(Gravity.CENTER);
        mainLayout.addView(subtitle);

        mainLayout.addView(text("حسابك", 19, dark));

        TextView loginInfo = text(
            "سيتم ربط تسجيل الدخول باستخدام Google في الخطوة التالية.",
            13,
            gray
        );
        mainLayout.addView(loginInfo);

        Button googleButton = button(
            "تسجيل الدخول باستخدام Google",
            blue
        );
        mainLayout.addView(googleButton);

        mainLayout.addView(text("ربط حساب Gmail", 19, dark));

        TextView gmailInfo = text(
            "اربط حساب Gmail لإرسال البلاغات من بريدك الشخصي.",
            13,
            gray
        );
        mainLayout.addView(gmailInfo);

        Button gmailButton = button(
            "ربط حساب Gmail",
            Color.rgb(22, 131, 74)
        );
        mainLayout.addView(gmailButton);

        mainLayout.addView(text("إرسال بلاغ جديد", 19, dark));

        recipient = input("example@company.com", false);
        addField("إيميل الشركة المستقبِلة", recipient);

        appName = input("اسم التطبيق أو الشركة", false);
        addField("اسم التطبيق أو الشركة", appName);

        mainLayout.addView(text("نوع البلاغ", 14, dark));

        reportType = new Spinner(this);

        String[] types = {
            "اختر نوع البلاغ",
            "اشتباه احتيال",
            "مشكلة تقنية",
            "إساءة استخدام",
            "مشكلة أمنية",
            "أخرى"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_item,
            types
        );

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        );

        reportType.setAdapter(adapter);
        mainLayout.addView(reportType);

        title = input("اكتب عنواناً واضحاً", false);
        addField("عنوان البلاغ", title);

        description = input(
            "اشرح المشكلة بالتفصيل وبمعلومات صحيحة...",
            true
        );
        addField("تفاصيل البلاغ", description);

        evidence = input("رابط دليل أو صورة (اختياري)", false);
        addField("رابط الدليل", evidence);

        Button sendButton = button(
            "مراجعة وإرسال البلاغ",
            blue
        );
        mainLayout.addView(sendButton);

        sendButton.setOnClickListener(v -> reviewReport());

        mainLayout.addView(text("سجل بلاغاتي", 19, dark));

        TextView history = text(
            "سيظهر سجل البلاغات هنا بعد ربط قاعدة البيانات.",
            13,
            gray
        );
        mainLayout.addView(history);

        googleButton.setOnClickListener(v ->
            showMessage("سيتم تفعيل تسجيل الدخول Google في مرحلة الربط.")
        );

        gmailButton.setOnClickListener(v ->
            showMessage("سيتم تفعيل ربط Gmail في مرحلة الربط.")
        );
    }

    private void reviewReport() {

        String email = recipient.getText().toString().trim();
        String app = appName.getText().toString().trim();
        String subject = title.getText().toString().trim();
        String message = description.getText().toString().trim();

        if (email.isEmpty() || app.isEmpty() ||
            subject.isEmpty() || message.isEmpty() ||
            reportType.getSelectedItemPosition() == 0) {

            showMessage("يرجى إكمال جميع الحقول المطلوبة.");
            return;
        }

        new AlertDialog.Builder(this)
            .setTitle("مراجعة البلاغ")
            .setMessage(
                "الشركة: " + app +
                "\nالبريد المستلم: " + email +
                "\nالعنوان: " + subject +
                "\n\nهل تريد متابعة مراجعة البلاغ؟"
            )
            .setNegativeButton("إلغاء", null)
            .setPositiveButton("موافق", (dialog, which) ->
                showMessage(
                    "تم تجهيز واجهة مراجعة البلاغ. سيتم تفعيل الإرسال والاتصال بالإنترنت في الخطوات التالية."
                )
            )
            .show();
    }

    private void showMessage(String message) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_LONG
        ).show();
    }
}
