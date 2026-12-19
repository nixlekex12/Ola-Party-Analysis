package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class sj {
    private static com.applovin.impl.sdk.k b;
    private static SharedPreferences c;
    private final SharedPreferences a;

    public sj(com.applovin.impl.sdk.k r4) {
        this.a = com.applovin.impl.sdk.k.k().getSharedPreferences("com.applovin.sdk.preferences." + r4.d0(), 0);
        b = r4;
    }

    private static SharedPreferences a(Context r2) {
        if (c != null) goto L6;
        c = r2.getSharedPreferences("com.applovin.sdk.shared", 0);
    L6:
        return c;
    }

    public static Object a(qj r1, Object r2, Context r3) {
        return a(r1.a(), r2, r1.b(), a(r3));
    }

    public static Object a(qj r1, Object r2, SharedPreferences r3, boolean r4) {
        return a(r1.a(), r2, r1.b(), r3, r4);
    }

    public static Object a(String r1, Object r2, Class r3, SharedPreferences r4) {
        return a(r1, r2, r3, r4, true);
    }

    public static Object a(String r5, Object r6, Class r7, SharedPreferences r8, boolean r9) {
        StrictMode.ThreadPolicy r2 = StrictMode.allowThreadDiskReads();
    L58:
        th = move-exception;
        if (r9 == true) goto L67;
    L65:
        StrictMode.setThreadPolicy(r2);
        return r6;
    L67:
        com.applovin.impl.sdk.t.c("SharedPreferencesManager", "Error getting value for key: " + r5, th);     // Catch: Throwable -> L62
    L62:
        th = move-exception;
        StrictMode.setThreadPolicy(r2);
        throw th;
    L4:
        if (r8.contains(r5) == true) goto L6;
        StrictMode.setThreadPolicy(r2);
        return r6;
    L6:
        if (Boolean.class.equals(r7) == false) goto L12;
        if (r6 == null) goto L10;
        boolean r10 = r8.getBoolean(r5, ((Boolean) r6).booleanValue());     // Catch: Throwable -> L58
    L9:
        Object r11 = Boolean.valueOf(r10);     // Catch: Throwable -> L58
    L50:
        if (r11 == null) goto L54;
        Object r12 = r7.cast(r11);     // Catch: Throwable -> L58
        StrictMode.setThreadPolicy(r2);
        return r12;
    L54:
        StrictMode.setThreadPolicy(r2);
        return r6;
    L10:
        r10 = r8.getBoolean(r5, false);     // Catch: Throwable -> L58
        goto L9
    L12:
        if (Float.class.equals(r7) == false) goto L18;
        if (r6 == null) goto L16;
        float r13 = r8.getFloat(r5, ((Float) r6).floatValue());     // Catch: Throwable -> L58
    L15:
        r11 = Float.valueOf(r13);     // Catch: Throwable -> L58
        goto L50
    L16:
        r13 = r8.getFloat(r5, 0.0f);     // Catch: Throwable -> L58
        goto L15
    L18:
        if (Integer.class.equals(r7) == false) goto L28;
        if (r6 != null) goto L21;
        int r14 = r8.getInt(r5, 0);     // Catch: Throwable -> L58
    L25:
        r11 = Integer.valueOf(r14);     // Catch: Throwable -> L58
        goto L50
    L21:
        if (r6.getClass().equals(Long.class) == false) goto L23;
        int r0 = ((Long) r6).intValue();     // Catch: Throwable -> L58
    L24:
        r14 = r8.getInt(r5, r0);     // Catch: Throwable -> L58
        goto L25
    L23:
        r0 = ((Integer) r6).intValue();     // Catch: Throwable -> L58
        goto L24
    L28:
        if (Long.class.equals(r7) == false) goto L38;
        if (r6 != null) goto L31;
        long r1 = r8.getLong(r5, 0);     // Catch: Throwable -> L58
    L35:
        r11 = Long.valueOf(r1);     // Catch: Throwable -> L58
        goto L50
    L31:
        if (r6.getClass().equals(Integer.class) == false) goto L33;
        long r3 = ((Integer) r6).longValue();     // Catch: Throwable -> L58
    L34:
        r1 = r8.getLong(r5, r3);     // Catch: Throwable -> L58
        goto L35
    L33:
        r3 = ((Long) r6).longValue();     // Catch: Throwable -> L58
        goto L34
    L38:
        if (Double.class.equals(r7) == false) goto L44;
        if (r6 == null) goto L42;
        double r4 = Double.longBitsToDouble(r8.getLong(r5, Double.doubleToRawLongBits(((Double) r6).doubleValue())));     // Catch: Throwable -> L58
    L41:
        r11 = Double.valueOf(r4);     // Catch: Throwable -> L58
        goto L50
    L42:
        r4 = Double.longBitsToDouble(r8.getLong(r5, 0));     // Catch: Throwable -> L58
        goto L41
    L44:
        if (String.class.equals(r7) == false) goto L47;
        r11 = r8.getString(r5, (String) r6);     // Catch: Throwable -> L58
        goto L50
    L47:
        if (Set.class.isAssignableFrom(r7) == false) goto L49;
        r11 = r8.getStringSet(r5, (Set) r6);     // Catch: Throwable -> L58
        goto L50
    L49:
        r11 = r6;
        goto L50
    }

    private static void a(final SharedPreferences.Editor r6) {
    L12:
        th = move-exception;
        com.applovin.impl.sdk.t.c("SharedPreferencesManager", "Unable to apply changes", th);
        return;
    L3:
        if (zp.h() == false) goto L10;
        com.applovin.impl.sdk.k r0 = b;     // Catch: Throwable -> L12
        if (r0 != null) goto L7;
    L9:
        r6.apply();     // Catch: Throwable -> L12
    L15:
        return;
    L7:
        if (r0.l0() == null) goto L9;
        sm r1 = b.l0();     // Catch: Throwable -> L12
        com.applovin.impl.sdk.k r2 = b;     // Catch: Throwable -> L12
        Objects.requireNonNull(r6);     // Catch: Throwable -> L12
        r1.a(new kn(r2, true, "commitSharedPreferencesChanges", new a70(r6)), sm.b.f);     // Catch: Throwable -> L12
        goto L15
    L10:
        r6.commit();     // Catch: Throwable -> L12
        goto L15
    }

    public static void a(String r1, Object r2, SharedPreferences r3, SharedPreferences.Editor r4) {
        if (r4 == null) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == true) goto L8;
        r4 = r3.edit();
    L8:
        if (r2 != null) goto L10;
        r4.remove(r1);
    L33:
        if (r0 == true) goto L37;
        a(r4);
        return;
    L37:
        return;
    L10:
        if ((r2 instanceof Boolean) == false) goto L13;
        r4.putBoolean(r1, ((Boolean) r2).booleanValue());
        goto L33
    L13:
        if ((r2 instanceof Float) == false) goto L16;
        r4.putFloat(r1, ((Float) r2).floatValue());
        goto L33
    L16:
        if ((r2 instanceof Integer) == false) goto L19;
        r4.putInt(r1, ((Integer) r2).intValue());
        goto L33
    L19:
        if ((r2 instanceof Long) == false) goto L23;
        long r5 = ((Long) r2).longValue();
    L21:
        r4.putLong(r1, r5);
        goto L33
    L23:
        if ((r2 instanceof Double) == false) goto L26;
        r5 = Double.doubleToRawLongBits(((Double) r2).doubleValue());
        goto L21
    L26:
        if ((r2 instanceof String) == false) goto L29;
        r4.putString(r1, (String) r2);
        goto L33
    L29:
        if ((r2 instanceof Set) == false) goto L31;
        r4.putStringSet(r1, (Set) r2);
        goto L33
    L31:
        com.applovin.impl.sdk.t.h("SharedPreferencesManager", "Unable to put default value of invalid type: " + r2);
        return;
    L4:
        r0 = false;
        goto L5
    }

    public static void b(qj r1, Object r2, Context r3) {
        a(r1.a(), r2, a(r3), null);
    }

    public Object a(qj r2) {
        Object r0 = a(r2, null);
        b(r2);
        return r0;
    }

    public Object a(qj r2, Object r3) {
        return a(r2, r3, this.a);
    }

    public Object a(qj r2, Object r3, SharedPreferences r4) {
        return a(r2.a(), r3, r2.b(), r4);
    }

    public void a(SharedPreferences r1) {
        a(r1.edit().clear());
    }

    public void a(String r2, Object r3, SharedPreferences.Editor r4) {
        a(r2, r3, null, r4);
    }

    public void a(String r2, Object r3, SharedPreferences r4) {
        a(r2, r3, r4, null);
    }

    public void b(qj r2) {
        a(this.a.edit().remove(r2.a()));
    }

    public void b(qj r2, Object r3) {
        b(r2, r3, this.a);
    }

    public void b(qj r1, Object r2, SharedPreferences r3) {
        a(r1.a(), r2, r3);
    }
}
