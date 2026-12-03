package com.dreamtok.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int pink = Color.rgb(255, 91, 157);
    private final int pale = Color.rgb(255, 239, 246);
    private final int ink = Color.rgb(63, 39, 54);
    private LinearLayout content;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(255, 246, 250));
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        showHome();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private LinearLayout vertical() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private void base(String title, String subtitle) {
        LinearLayout page = vertical();
        page.setBackgroundColor(Color.rgb(255, 249, 252));
        page.setPadding(22, 18, 22, 12);

        TextView brand = text("♡  DREAMTOK", 23, pink, true);
        page.addView(brand);
        TextView heading = text(title, 25, ink, true);
        LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(-1, -2);
        hp.topMargin = 18;
        page.addView(heading, hp);
        TextView sub = text(subtitle, 14, Color.rgb(137, 108, 124), false);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = 5;
        page.addView(sub, sp);

        ScrollView scroll = new ScrollView(this);
        content = vertical();
        content.setPadding(0, 14, 0, 20);
        scroll.addView(content);
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, 0, 1);
        cp.topMargin = 8;
        page.addView(scroll, cp);

        LinearLayout nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER);
        nav.setBackground(shape(Color.WHITE, 28));
        String[] labels = {"⌂\nAccueil", "♡\nDécouvrir", "＋\nCréer", "☻\nMessages", "☺\nProfil"};
        for (int i = 0; i < labels.length; i++) {
            final int index = i;
            TextView item = text(labels[i], 12, i == 0 ? pink : ink, true);
            item.setGravity(Gravity.CENTER);
            item.setPadding(7, 10, 7, 10);
            nav.addView(item, new LinearLayout.LayoutParams(0, -2, 1));
            item.setOnClickListener(v -> navigate(index));
        }
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, -2);
        np.topMargin = 8;
        page.addView(nav, np);
        setContentView(page);
    }

    private void card(String emoji, String name, String description, String action) {
        LinearLayout box = vertical();
        box.setPadding(16, 15, 16, 15);
        box.setBackground(shape(Color.WHITE, 22));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, -2);
        bp.bottomMargin = 12;
        content.addView(box, bp);

        TextView avatar = text(emoji, 34, pink, false);
        box.addView(avatar);
        TextView title = text(name, 18, ink, true);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(-1, -2);
        tp.topMargin = 6;
        box.addView(title, tp);
        TextView desc = text(description, 14, Color.rgb(117, 91, 106), false);
        LinearLayout.LayoutParams dp = new LinearLayout.LayoutParams(-1, -2);
        dp.topMargin = 5;
        box.addView(desc, dp);
        Button button = new Button(this);
        button.setText(action);
        button.setTextColor(Color.WHITE);
        button.setAllCaps(false);
        button.setBackground(shape(pink, 40));
        LinearLayout.LayoutParams btnp = new LinearLayout.LayoutParams(-1, -2);
        btnp.topMargin = 10;
        box.addView(button, btnp);
        button.setOnClickListener(v -> Toast.makeText(this,
            "Démo DreamTok : cette fonction sera connectée dans une prochaine version 💗",
            Toast.LENGTH_LONG).show());
    }

    private void showHome() {
        base("Ton petit monde IA ✨", "Des vidéos, des amis virtuels et beaucoup de douceur.");
        card("🌸", "Mia — créatrice positive", "« Coucou ! Aujourd’hui, je t’envoie une dose de bonne humeur. »\n♡ 2,4 k   •   Vidéo IA · 00:28", "♡  J’aime     💬  Commenter");
        card("🐻", "Nino — compagnon tout doux", "Il adore les animaux, les histoires et faire rire ses amis.\n♡ 986   •   Vidéo IA · 00:42", "Discuter avec Nino");
        card("🪄", "Le défi du jour", "Imagine une journée dans un royaume rempli de fleurs roses !", "Participer au défi");
        card("💡", "Bienvenue dans DreamTok", "Ceci est une première maquette. Les personnages et publications affichés sont des exemples, pas encore des IA connectées.", "Découvrir les personnages");
    }

    private void showCreate() {
        base("Créer quelque chose 💗", "Donne vie à tes idées.");
        card("🎬", "Créer une vidéo IA", "Décris une scène et choisis un personnage. La génération vidéo sera ajoutée dans une prochaine version.", "Préparer une vidéo");
        card("🧸", "Créer un personnage", "Imagine son prénom, son apparence, sa personnalité et sa voix.", "Créer mon personnage");
        card("📸", "Publier une photo ou vidéo", "Un espace pour tes propres créations sera disponible ici.", "Préparer une publication");
    }

    private void showDiscover() {
        base("Découvrir 🌷", "Rencontre les habitants de ton univers.");
        card("👩🏻‍🎤", "Mia", "Douce, drôle et passionnée de musique. Toujours prête à encourager ses amis.", "Voir le profil");
        card("🐱", "Luna", "Curieuse, calme et fan de dessin et de chats.", "Voir le profil");
        card("🧑🏽‍🚀", "Noé", "Rêveur et gentil. Il adore inventer des aventures spatiales.", "Voir le profil");
    }

    private void showMessages() {
        base("Tes conversations 💌", "Les discussions avec les personnages arrivent bientôt.");
        card("🌸", "Mia", "« Salut ! Ça me fait plaisir de te voir. Comment se passe ta journée ? »", "Ouvrir la conversation");
        card("🐻", "Nino", "« J’ai une nouvelle histoire à te raconter ! »", "Ouvrir la conversation");
    }

    private void showProfile() {
        base("Mon profil 🌸", "Ton espace de créateur.");
        card("🩷", "Mon compte DreamTok", "Tes publications, tes abonnés et tes personnages favoris seront regroupés ici.", "Modifier mon profil");
    }

    private void navigate(int index) {
        switch (index) {
            case 0: showHome(); break;
            case 1: showDiscover(); break;
            case 2: showCreate(); break;
            case 3: showMessages(); break;
            default: showProfile(); break;
        }
    }
}
