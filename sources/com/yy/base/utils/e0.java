package com.yy.base.utils;

import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class e0 {
    private static Boolean a;

    static {
    }

    public static String a(Map<String, String> r3) {
        if (r3 != null) goto L5;
    L14:
        return "";
    L5:
        if (r3.isEmpty() == true) goto L14;
        String r1 = SystemUtils.f();
        if (r3.containsKey(r1) == true) goto L10;
        r1 = "en";
        if (r3.containsKey("en") == false) goto L14;
    L10:
        return r3.get(r1);
    }

    public static boolean b() {
        return new Locale("ar").getLanguage().equals(SystemUtils.f());
    }

    public static boolean c() {
        return Locale.ENGLISH.getLanguage().equals(SystemUtils.f());
    }

    public static boolean d() {
        return new Locale("hi").getLanguage().equals(SystemUtils.f());
    }

    public static boolean e() {
        return new Locale("in").getLanguage().equals(SystemUtils.f());
    }

    public static boolean f() {
        if (a != null) goto L10;
        if (com.yy.base.b.a().getResources().getConfiguration().getLayoutDirection() != 0) goto L7;
        boolean r0 = true;
    L8:
        a = Boolean.valueOf(r0);
        goto L10
    L7:
        r0 = false;
    L10:
        return a.booleanValue();
    }

    public static boolean g() {
        return new Locale("ms").getLanguage().equals(SystemUtils.f());
    }

    public static boolean h() {
        if (b() == false) goto L5;
        return true;
    L5:
        String r0 = SystemUtils.e();
        if ("EG".equalsIgnoreCase(r0) == false) goto L8;
        return true;
    L8:
        if ("SA".equalsIgnoreCase(r0) == false) goto L10;
        return true;
    L10:
        if ("AE".equalsIgnoreCase(r0) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public static boolean i() {
        return !f();
    }

    public static boolean j() {
        return new Locale("ru").getLanguage().equals(SystemUtils.f());
    }

    public static boolean k() {
        return new Locale("vi").getLanguage().equals(SystemUtils.f());
    }
}
