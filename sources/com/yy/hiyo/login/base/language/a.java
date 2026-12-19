package com.yy.hiyo.login.base.language;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.appcompat.app.d;
import androidx.browser.customtabs.f;
import androidx.browser.customtabs.g;
import com.yy.base.logger.m;
import com.yy.base.utils.g0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static String a = null;
    private static SharedPreferences b = null;
    private static boolean c = false;
    private static String d = "";

    static {
    }

    public static boolean a(Context r0) {
        if (b(r0) == false) goto L5;
    L8:
        return true;
    L5:
        if (g0.a() == true) goto L8;
        return false;
    }

    public static boolean b(Context r0) {
        c(r0);
        return !r.e(a);
    }

    private static void c(Context r4) {
        if (c == true) goto L6;
        c = true;
        SharedPreferences r5 = r4.getSharedPreferences("locale_language_config", 0);
        b = r5;
        String r6 = r5.getString("language", null);
        a = r6;
        m.l("LanguageLocaleHelper", "init mSelectedLanguage: %s", new Object[]{r6});
        return;
    }

    @SuppressLint({"ApplySharedPref"})
    public static boolean d(String r5) {
        m.l("LanguageLocaleHelper", "saveLanguage from %s, to %s", new Object[]{a, r5});
        if (p1.k(a, r5) == false) goto L5;
        return false;
    L5:
        Locale.setDefault(new Locale(r5, Locale.getDefault().getCountry(), Locale.getDefault().getVariant()));
        b.edit().putString("language", r5).commit();
        return true;
    }

    public static void e(String r2) {
        if (p1.m(r2, d) == false) goto L5;
        return;
    L5:
        d = r2;
        SharedPreferences r3 = b;
        if (r3 == null) goto L9;
        r3.edit().putString("user_real_country", d).apply();
        return;
    }

    private static Context f(Context r5, String r6) {
        Locale r0 = new Locale(r6, Locale.getDefault().getCountry(), Locale.getDefault().getVariant());
        Locale.setDefault(r0);
        Configuration r7 = r5.getResources().getConfiguration();
        ArrayList r1 = new ArrayList();
        if (Build.VERSION.SDK_INT < 24) goto L12;
        int r3 = 0;
    L6:
        if (r3 >= f.a(d.a(r7))) goto L9;
        r1.add(g.a(d.a(r7), r3));
        r3 = r3 + 1;
        goto L6
    L9:
        if (r1.indexOf(r0) == 0) goto L11;
        r1.remove(r0);
        r1.add(0, r0);
    L11:
        androidx.appcompat.app.f.a(r7, new LocaleList(new Locale[]{(Locale) r1.get(0)}));
    L14:
        return r5.createConfigurationContext(r7);
    L12:
        r7.setLocale(r0);
        goto L14
    }

    public static Context g(Context r1) {
        c(r1);
        if (b(r1) == true) goto L5;
        return r1;
    L5:
        return f(r1, a);
    }
}
