package com.vk.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static volatile a i;
    public String a;
    public int b;
    public String c;
    public String d;
    public boolean e;
    public long f;
    public String g;
    private Map<String, Boolean> h;

    private a() {
    }

    public static a b() {
        if (i != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (i != null) goto L9;
        i = j(e.a(), "VK_SDK_ACCESS_TOKEN_PLEASE_DONT_TOUCH");     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return i;
    }

    public static void d(Context r0, String r1) {
        if (r0 != null) goto L4;
        return;
    L4:
        SharedPreferences.Editor r2 = PreferenceManager.getDefaultSharedPreferences(r0).edit();
        r2.remove(r1);
        r2.apply();
    }

    static a e(@NonNull Context r1, @Nullable a r2) {
        a r0 = i;
        i = r2;
        if (i == null) goto L5;
        i.f();
    L6:
        return r0;
    L5:
        d(r1, "VK_SDK_ACCESS_TOKEN_PLEASE_DONT_TOUCH");
        goto L6
    }

    public static a i(@Nullable Map<String, String> r10) {
        if (r10 != null) goto L5;
        return null;
    L5:
        if (r10.size() == 0) goto L38;
        a r4 = new a();
        r4.a = r10.get("access_token");     // Catch: Exception -> L32
        r4.c = r10.get("user_id");     // Catch: Exception -> L32
        r4.d = r10.get("secret");     // Catch: Exception -> L32
        r4.g = r10.get("email");     // Catch: Exception -> L32
        int r5 = 0;
        r4.e = false;     // Catch: Exception -> L32
        if (r10.get("expires_in") == null) goto L11;
        r4.b = Integer.parseInt(r10.get("expires_in"));     // Catch: Exception -> L32
    L11:
        String r2 = r10.get("scope");     // Catch: Exception -> L32
        if (r2 == null) goto L18;
        HashMap r6 = new HashMap();     // Catch: Exception -> L32
        String[] r3 = r2.split(",");     // Catch: Exception -> L32
        int r7 = r3.length;     // Catch: Exception -> L32
    L14:
        if (r5 >= r7) goto L16;
        r6.put(r3[r5], Boolean.TRUE);     // Catch: Exception -> L32
        r5 = r5 + 1;     // Catch: Exception -> L32
        goto L14
    L16:
        r4.h = r6;     // Catch: Exception -> L32
    L18:
        if (r10.containsKey("https_required") == false) goto L21;
        r4.e = r10.get("https_required").equals("1");     // Catch: Exception -> L32
    L24:
        if (r10.containsKey("created") == false) goto L27;
        long r0 = Long.parseLong(r10.get("created"));     // Catch: Exception -> L32
    L26:
        r4.f = r0;     // Catch: Exception -> L32
        if (r4.a != null) goto L31;
        return null;
    L31:
        return r4;
    L27:
        r0 = System.currentTimeMillis();     // Catch: Exception -> L32
        goto L26
    L21:
        if (r4.d != null) goto L24;
        r4.e = true;     // Catch: Exception -> L32
    L39:
        return null;
    L38:
        return null;
    }

    public static a j(Context r1, String r2) {
        return k(PreferenceManager.getDefaultSharedPreferences(r1).getString(r2, null));
    }

    public static a k(String r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return i(com.vk.sdk.util.c.a(r0));
    }

    public a a(@NonNull a r2) {
        Map<String, String> r0 = l();
        r0.putAll(r2.l());
        return i(r0);
    }

    public boolean c() {
        int r0 = this.b;
        if (r0 > 0) goto L5;
    L7:
        return false;
    L5:
        if ((((long) (r0 * 1000)) + this.f) >= System.currentTimeMillis()) goto L7;
        return true;
    }

    public void f() {
        g(e.a(), "VK_SDK_ACCESS_TOKEN_PLEASE_DONT_TOUCH");
    }

    public void g(Context r2, String r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        SharedPreferences.Editor r4 = PreferenceManager.getDefaultSharedPreferences(r2).edit();
        r4.putString(r3, h());
        r4.apply();
    }

    protected String h() {
        return com.vk.sdk.util.b.b(l());
    }

    protected Map<String, String> l() {
        HashMap r0 = new HashMap();
        r0.put("access_token", this.a);
        r0.put("expires_in", "" + this.b);
        r0.put("user_id", this.c);
        r0.put("created", "" + this.f);
        Map<String, Boolean> r1 = this.h;
        if (r1 == null) goto L5;
        r0.put("scope", TextUtils.join(",", r1.keySet()));
    L5:
        String r2 = this.d;
        if (r2 == null) goto L9;
        r0.put("secret", r2);
    L9:
        if (this.e == false) goto L11;
        r0.put("https_required", "1");
    L11:
        String r3 = this.g;
        if (r3 == null) goto L14;
        r0.put("email", r3);
    L14:
        return r0;
    }
}
