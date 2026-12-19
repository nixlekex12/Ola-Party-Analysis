package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pj {
    protected final com.applovin.impl.sdk.k a;
    protected final Context b;
    protected final SharedPreferences c;
    private final Map d;
    private final Object e;

    public pj(com.applovin.impl.sdk.k r3) {
        this.d = new HashMap();
        this.e = new Object();
        this.a = r3;
        Context r4 = com.applovin.impl.sdk.k.k();
        this.b = r4;
        this.c = r4.getSharedPreferences("com.applovin.sdk.1", 0);
        Class.forName(oj.class.getName());     // Catch: Throwable -> L6
        Class.forName(qe.class.getName());     // Catch: Throwable -> L6
    L4:
        d();
    }

    private static Object a(String r1, JSONObject r2, Object r3) {
        if ((r3 instanceof Boolean) == false) goto L7;
        return Boolean.valueOf(r2.getBoolean(r1));
    L7:
        if ((r3 instanceof Float) == false) goto L11;
        return Float.valueOf((float) r2.getDouble(r1));
    L11:
        if ((r3 instanceof Integer) == false) goto L15;
        return Integer.valueOf(r2.getInt(r1));
    L15:
        if ((r3 instanceof Long) == false) goto L19;
        return Long.valueOf(r2.getLong(r1));
    L19:
        if ((r3 instanceof String) == false) goto L23;
        return r2.getString(r1);
    L23:
        throw new RuntimeException("SDK Error: unknown value type: " + r3.getClass());
    }

    private String b() {
        return "com.applovin.sdk." + zp.e(this.a.d0()) + ".";
    }

    public oj a(String r5, oj r6) {
        Object r0 = this.e;
        monitor-enter(r0);
        Iterator r1 = oj.c().iterator();     // Catch: Throwable -> L13
    L6:
        if (r1.hasNext() == false) goto L11;
        oj r2 = (oj) r1.next();     // Catch: Throwable -> L13
        if (r2.b().equals(r5) == false) goto L6;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r2;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r6;
    L13:
        th = move-exception;
        throw th;
    }

    public Object a(oj r4) {
        if (r4 == null) goto L17;
        Object r0 = this.e;
        monitor-enter(r0);
        Object r1 = this.d.get(r4.b());     // Catch: Throwable -> L13
        if (r1 != null) goto L10;
        Object r5 = r4.a();     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r5;
    L10:
        Object r6 = r4.a(r1);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r6;
    L13:
        th = move-exception;
        throw th;
    L17:
        throw new IllegalArgumentException("No setting type specified");
    }

    public void a() {
        Object r0 = this.e;
        monitor-enter(r0);
        this.d.clear();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.a.a(this.c);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void a(oj r3, Object r4) {
        if (r3 == null) goto L15;
        if (r4 == null) goto L13;
        Object r0 = this.e;
        monitor-enter(r0);
        this.d.put(r3.b(), r4);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new IllegalArgumentException("No new value specified");
    L15:
        throw new IllegalArgumentException("No setting type specified");
    }

    public void a(JSONObject r13) {
        Object r0 = this.e;
        monitor-enter(r0);
        boolean r1 = JsonUtils.getBoolean(r13, oj.K.b(), Boolean.FALSE).booleanValue();     // Catch: Throwable -> L45
        if (r1 == false) goto L7;
        HashMap r3 = new HashMap();     // Catch: Throwable -> L45
    L8:
        Iterator<String> r4 = r13.keys();     // Catch: Throwable -> L45
    L10:
        if (r4.hasNext() == false) goto L33;
        String r5 = r4.next();     // Catch: Throwable -> L45
        if (r5 == null) goto L10;
        if (r5.length() <= 0) goto L10;
        oj r6 = a(r5, null);     // Catch: Throwable -> L28 JSONException -> L31
    L16:
        if (r6 == null) goto L10;
        if (r1 == false) goto L19;
        Object r7 = a(r6);     // Catch: Throwable -> L28 JSONException -> L31
    L20:
        Object r8 = a(r5, r13, r6.a());     // Catch: Throwable -> L28 JSONException -> L31
        this.d.put(r6.b(), r8);     // Catch: Throwable -> L28 JSONException -> L31
        if (r6 != oj.E5) goto L23;
        this.d.put(oj.F5.b(), Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L28 JSONException -> L31
    L23:
        if (r1 == false) goto L10;
        if (r8.equals(r7) == true) goto L10;
        r3.put(r6, r7);     // Catch: Throwable -> L28 JSONException -> L31
        goto L10
    L19:
        r7 = null;
    L28:
        th = th;
        com.applovin.impl.sdk.t.c("SettingsManager", "Unable to convert setting object ", th);     // Catch: Throwable -> L45
        com.applovin.impl.sdk.o r9 = this.a.B();     // Catch: Throwable -> L45
        String r10 = "SettingsManager";
        String r11 = "loadSettingsThrowable";
    L30:
        r9.a(r10, r11, th);     // Catch: Throwable -> L45
    L31:
        th = e;
        com.applovin.impl.sdk.t.c("SettingsManager", "Unable to parse JSON settingsValues array", th);     // Catch: Throwable -> L45
        r9 = this.a.B();     // Catch: Throwable -> L45
        r10 = "SettingsManager";
        r11 = "loadSettingsException";
        goto L30
    L33:
        if (r1 == true) goto L35;
    L43:
        monitor-exit(r0);     // Catch: Throwable -> L45
        return;
    L35:
        if (r3.size() <= 0) goto L43;
        lc r14 = new lc();     // Catch: Throwable -> L45
        r14.a("========== UPDATED SETTINGS ==========");     // Catch: Throwable -> L45
        Iterator r2 = r3.keySet().iterator();     // Catch: Throwable -> L45
    L38:
        if (r2.hasNext() == false) goto L40;
        oj r12 = (oj) r2.next();     // Catch: Throwable -> L45
        r14.a(r12.b(), a(r12) + " (" + r3.get(r12) + ")");     // Catch: Throwable -> L45
        goto L38
    L40:
        r14.a("========== END ==========");     // Catch: Throwable -> L45
        this.a.L();     // Catch: Throwable -> L45
        if (com.applovin.impl.sdk.t.a() == false) goto L43;
        this.a.L().a("SettingsManager", r14.toString());     // Catch: Throwable -> L45
        goto L43
    L7:
        r3 = null;
    L45:
        th = move-exception;
        throw th;
    }

    public List b(oj r3) {
        ArrayList r0 = new ArrayList(6);
        Iterator r4 = c(r3).iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(MaxAdFormat.formatFromString((String) r4.next()));
        goto L4
    L6:
        return r0;
    }

    public List c(oj r1) {
        return CollectionUtils.explode((String) a(r1));
    }

    public boolean c() {
        if (this.a.g0().isVerboseLoggingEnabled() == false) goto L5;
    L8:
        return true;
    L5:
        if (((Boolean) a(oj.l)).booleanValue() == true) goto L8;
        return false;
    }

    public void d() {
        String r0 = b();
        Object r1 = this.e;
        monitor-enter(r1);
        Iterator r2 = oj.c().iterator();     // Catch: Throwable -> L16
    L6:
        if (r2.hasNext() == false) goto L14;
        oj r3 = (oj) r2.next();     // Catch: Throwable -> L16
        Object r4 = this.a.a(r0 + r3.b(), null, r3.a().getClass(), this.c);     // Catch: Throwable -> L12
        if (r4 == null) goto L6;
        this.d.put(r3.b(), r4);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        com.applovin.impl.sdk.t.c("SettingsManager", "Unable to load \"" + r3.b() + "\"", th);     // Catch: Throwable -> L16
        this.a.B().a("SettingsManager", "initSettings", th);     // Catch: Throwable -> L16
        goto L6
    L14:
        monitor-exit(r1);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public void e() {
        String r0 = b();
        Object r1 = this.e;
        monitor-enter(r1);
        SharedPreferences.Editor r2 = this.c.edit();     // Catch: Throwable -> L13
        Iterator r3 = oj.c().iterator();     // Catch: Throwable -> L13
    L6:
        if (r3.hasNext() == false) goto L10;
        oj r4 = (oj) r3.next();     // Catch: Throwable -> L13
        Object r5 = this.d.get(r4.b());     // Catch: Throwable -> L13
        if (r5 == null) goto L6;
        this.a.a(r0 + r4.b(), r5, r2);     // Catch: Throwable -> L13
        goto L6
    L10:
        r2.apply();     // Catch: Throwable -> L13
        monitor-exit(r1);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }
}
