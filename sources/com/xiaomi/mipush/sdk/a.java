package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static volatile a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f33a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private C0702a f34a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f35a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, C0702a> f36a;

    /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.a$a, reason: collision with other inner class name */
    public static class C0702a {
        public int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Context f37a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f38a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f39a;
        public String b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public boolean f40b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;

        public C0702a(Context r2) {
            this.f39a = true;
            this.a = 1;
            this.f37a = r2;
        }

        public static C0702a a(Context r1, String r2) {
            JSONObject r0 = new JSONObject(r2);     // Catch: Throwable -> L4
            C0702a r3 = new C0702a(r1);     // Catch: Throwable -> L4
            r3.f38a = r0.getString("appId");     // Catch: Throwable -> L4
            r3.b = r0.getString("appToken");     // Catch: Throwable -> L4
            r3.c = r0.getString("regId");     // Catch: Throwable -> L4
            r3.d = r0.getString("regSec");     // Catch: Throwable -> L4
            r3.f = r0.getString("devId");     // Catch: Throwable -> L4
            r3.e = r0.getString("vName");     // Catch: Throwable -> L4
            r3.f39a = r0.getBoolean("valid");     // Catch: Throwable -> L4
            r3.f40b = r0.getBoolean("paused");     // Catch: Throwable -> L4
            r3.a = r0.getInt("envType");     // Catch: Throwable -> L4
            r3.g = r0.getString("regResource");     // Catch: Throwable -> L4
            return r3;
        L4:
            th = move-exception;
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }

        private String a() {
            Context r0 = this.f37a;
            return com.xiaomi.channel.commonutils.android.a.m167a(r0, r0.getPackageName());
        }

        public static String a(C0702a r3) {
            JSONObject r0 = new JSONObject();     // Catch: Throwable -> L4
            r0.put("appId", r3.f38a);     // Catch: Throwable -> L4
            r0.put("appToken", r3.b);     // Catch: Throwable -> L4
            r0.put("regId", r3.c);     // Catch: Throwable -> L4
            r0.put("regSec", r3.d);     // Catch: Throwable -> L4
            r0.put("devId", r3.f);     // Catch: Throwable -> L4
            r0.put("vName", r3.e);     // Catch: Throwable -> L4
            r0.put("valid", r3.f39a);     // Catch: Throwable -> L4
            r0.put("paused", r3.f40b);     // Catch: Throwable -> L4
            r0.put("envType", r3.a);     // Catch: Throwable -> L4
            r0.put("regResource", r3.g);     // Catch: Throwable -> L4
            return r0.toString();
        L4:
            th = move-exception;
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public void m208a() {
            a.a(this.f37a).edit().clear().commit();
            this.f38a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.f = null;
            this.e = null;
            this.f39a = false;
            this.f40b = false;
            this.h = null;
            this.a = 1;
        }

        public void a(int r1) {
            this.a = r1;
        }

        public void a(String r1, String r2) {
            this.c = r1;
            this.d = r2;
            this.f = com.xiaomi.channel.commonutils.android.c.e(this.f37a);
            this.e = a();
            this.f39a = true;
        }

        public void a(String r3, String r4, String r5) {
            this.f38a = r3;
            this.b = r4;
            this.g = r5;
            SharedPreferences.Editor r6 = a.a(this.f37a).edit();
            r6.putString("appId", this.f38a);
            r6.putString("appToken", r4);
            r6.putString("regResource", r5);
            r6.commit();
        }

        public void a(boolean r1) {
            this.f40b = r1;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m209a() {
            return m210a(this.f38a, this.b);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m210a(String r8, String r9) {
            boolean r10 = TextUtils.equals(this.f38a, r8);
            boolean r11 = TextUtils.equals(this.b, r9);
            boolean r0 = !TextUtils.isEmpty(this.c);
            boolean r2 = !TextUtils.isEmpty(this.d);
            if (TextUtils.equals(this.f, com.xiaomi.channel.commonutils.android.c.e(this.f37a)) == false) goto L5;
        L8:
            boolean r3 = true;
        L9:
            if (r10 == false) goto L15;
            if (r11 == false) goto L15;
            if (r0 == false) goto L15;
            if (r2 == false) goto L15;
            if (r3 == false) goto L15;
            boolean r5 = true;
        L16:
            if (r5 == true) goto L18;
            com.xiaomi.channel.commonutils.logger.b.e(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s;did=%s", new Object[]{Boolean.valueOf(r10), Boolean.valueOf(r11), Boolean.valueOf(r0), Boolean.valueOf(r2), Boolean.valueOf(r3)}));
        L18:
            return r5;
        L15:
            r5 = false;
            goto L16
        L5:
            if (TextUtils.equals(this.f, com.xiaomi.channel.commonutils.android.c.d(this.f37a)) == true) goto L8;
            r3 = false;
            goto L9
        }

        public void b() {
            this.f39a = false;
            a.a(this.f37a).edit().putBoolean("valid", this.f39a).commit();
        }

        public void b(String r4, String r5, String r6) {
            this.c = r4;
            this.d = r5;
            this.f = com.xiaomi.channel.commonutils.android.c.e(this.f37a);
            this.e = a();
            this.f39a = true;
            this.h = r6;
            SharedPreferences.Editor r1 = a.a(this.f37a).edit();
            r1.putString("regId", r4);
            r1.putString("regSec", r5);
            r1.putString("devId", this.f);
            r1.putString("vName", a());
            r1.putBoolean("valid", true);
            r1.putString("appRegion", r6);
            r1.commit();
        }

        public void c(String r1, String r2, String r3) {
            this.f38a = r1;
            this.b = r2;
            this.g = r3;
        }
    }

    private a(Context r1) {
        this.f33a = r1;
        c();
    }

    public static SharedPreferences a(Context r2) {
        return r2.getSharedPreferences("mipush", 0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static a m195a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new a(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    private void c() {
        this.f34a = new C0702a(this.f33a);
        this.f36a = new HashMap();
        SharedPreferences r0 = a(this.f33a);
        C0702a r1 = this.f34a;
        r1.f38a = r0.getString("appId", null);
        C0702a r2 = this.f34a;
        r2.b = r0.getString("appToken", null);
        C0702a r3 = this.f34a;
        r3.c = r0.getString("regId", null);
        C0702a r4 = this.f34a;
        r4.d = r0.getString("regSec", null);
        C0702a r5 = this.f34a;
        r5.f = r0.getString("devId", null);
        if (TextUtils.isEmpty(this.f34a.f) == false) goto L5;
    L7:
        C0702a r6 = this.f34a;
        r6.e = r0.getString("vName", null);
        C0702a r7 = this.f34a;
        r7.f39a = r0.getBoolean("valid", true);
        C0702a r8 = this.f34a;
        r8.f40b = r0.getBoolean("paused", false);
        C0702a r9 = this.f34a;
        r9.a = r0.getInt("envType", 1);
        C0702a r10 = this.f34a;
        r10.g = r0.getString("regResource", null);
        C0702a r11 = this.f34a;
        r11.h = r0.getString("appRegion", null);
        return;
    L5:
        if (com.xiaomi.channel.commonutils.android.c.a(this.f34a.f) == false) goto L7;
        C0702a r12 = this.f34a;
        r12.f = com.xiaomi.channel.commonutils.android.c.e(this.f33a);
        r0.edit().putString("devId", this.f34a.f).commit();
        goto L7
    }

    public int a() {
        return this.f34a.a;
    }

    public C0702a a(String r3) {
        if (this.f36a.containsKey(r3) == true) goto L5;
        String r4 = "hybrid_app_info_" + r3;
        SharedPreferences r0 = a(this.f33a);
        if (r0.contains(r4) == true) goto L10;
        return null;
    L10:
        C0702a r1 = C0702a.a(this.f33a, r0.getString(r4, ""));
        this.f36a.put(r4, r1);
        return r1;
    L5:
        return this.f36a.get(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m196a() {
        return this.f34a.f38a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m197a() {
        this.f34a.m208a();
    }

    public void a(int r3) {
        this.f34a.a(r3);
        a(this.f33a).edit().putInt("envType", r3).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m198a(String r3) {
        SharedPreferences.Editor r0 = a(this.f33a).edit();
        r0.putString("vName", r3);
        r0.commit();
        this.f34a.e = r3;
    }

    public void a(String r3, C0702a r4) {
        this.f36a.put(r3, r4);
        String r5 = "hybrid_app_info_" + r3;
        a(this.f33a).edit().putString(r5, C0702a.a(r4)).commit();
    }

    public void a(String r2, String r3, String r4) {
        this.f34a.a(r2, r3, r4);
    }

    public void a(boolean r3) {
        this.f34a.a(r3);
        a(this.f33a).edit().putBoolean("paused", r3).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m199a() {
        Context r0 = this.f33a;
        return !TextUtils.equals(com.xiaomi.channel.commonutils.android.a.m167a(r0, r0.getPackageName()), this.f34a.e);
    }

    public boolean a(String r2, String r3) {
        return this.f34a.m210a(r2, r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m200a(String r2, String r3, String r4) {
        C0702a r5 = a(r4);
        if (r5 != null) goto L5;
    L9:
        return false;
    L5:
        if (TextUtils.equals(r2, r5.f38a) == false) goto L9;
        if (TextUtils.equals(r3, r5.b) == false) goto L9;
        return true;
    }

    public String b() {
        return this.f34a.b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m201b() {
        this.f34a.b();
    }

    public void b(String r3) {
        this.f36a.remove(r3);
        a(this.f33a).edit().remove("hybrid_app_info_" + r3).commit();
    }

    public void b(String r2, String r3, String r4) {
        this.f34a.b(r2, r3, r4);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m202b() {
        if (this.f34a.m209a() == true) goto L6;
        com.xiaomi.channel.commonutils.logger.b.m189a("Don't send message before initialization succeeded!");
        return false;
    L6:
        return true;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m203c() {
        return this.f34a.c;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m204c() {
        return this.f34a.m209a();
    }

    public String d() {
        return this.f34a.d;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m205d() {
        if (TextUtils.isEmpty(this.f34a.f38a) == false) goto L5;
    L11:
        return false;
    L5:
        if (TextUtils.isEmpty(this.f34a.b) == true) goto L11;
        if (TextUtils.isEmpty(this.f34a.c) == true) goto L11;
        if (TextUtils.isEmpty(this.f34a.d) == true) goto L11;
        return true;
    }

    public String e() {
        return this.f34a.g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m206e() {
        return this.f34a.f40b;
    }

    public String f() {
        return this.f34a.h;
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m207f() {
        return !this.f34a.f39a;
    }
}
