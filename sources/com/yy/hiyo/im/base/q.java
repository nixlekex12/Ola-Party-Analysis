package com.yy.hiyo.im.base;

import android.text.TextUtils;
import com.yy.base.utils.VersionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public final class q {
    private static final List<String> a = null;
    private static final AtomicBoolean b = null;

    static {
        a = Collections.synchronizedList(new ArrayList());
        b = new AtomicBoolean(false);
    }

    public static void a(String... r5) {
        a.clear();
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        String r2 = r5[r1];
        List<String> r3 = a;
        if (r3.contains(r2) == true) goto L7;
        r3.add(r2);
    L7:
        r1 = r1 + 1;
        goto L3
    }

    public static void b() {
        b.compareAndSet(true, false);
    }

    public static List<String> c() {
        return new ArrayList(a);
    }

    public static void d() {
        if (b.compareAndSet(false, true) == false) goto L6;
        f();
        return;
    }

    public static boolean e() {
        return b.get();
    }

    public static void f() {
        if (b.get() == false) goto L23;
        String r0 = com.yy.appbase.account.b.w();
        String r1 = "";
        if (r0 != null) goto L7;
        r0 = "";
    L7:
        String r2 = com.yy.appbase.account.b.v();
        if (r2 != null) goto L10;
        r2 = "";
    L10:
        String r3 = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(r0) == true) goto L13;
        String r4 = "country_" + r0;
    L15:
        if (TextUtils.isEmpty(r3) == true) goto L17;
        String r5 = "lang_" + r3;
    L19:
        if (TextUtils.isEmpty(r2) == true) goto L21;
        r1 = "real_country_" + r2;
    L21:
        a(new String[]{"country", r4, "rcountry", r1, "version", VersionUtils.g(), "os", "android", "lang", r5});
        return;
    L17:
        r5 = "";
        goto L19
    L13:
        r4 = "";
        goto L15
    }
}
