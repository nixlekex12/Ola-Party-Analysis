package com.yy.hiidostatis.inner.util.hdid;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static volatile b i = null;
    private static String j = "";
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private h h;

    static {
    }

    private b(h r2) {
        this.a = a();
        this.b = b();
        this.c = e();
        this.d = h();
        this.e = m();
        this.f = n();
        this.g = o();
        this.h = r2;
        d();
        l();
        this.h.a();
    }

    private int a() {
        if (TextUtils.isEmpty(Build.BOARD) == false) goto L5;
        return 0;
    L5:
        return Build.BOARD.length() % 10;
    }

    private int b() {
        String r0 = Build.BRAND;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return 0;
    L5:
        return r0.length() % 10;
    }

    private boolean c() {
        if (((((((this.a + this.b) + this.c) + this.d) + this.e) + this.f) + this.g) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private void d() {
        if (this.h == null) goto L6;
        return;
    L6:
        throw new RuntimeException("IConfig must be initialized !!");
    }

    private int e() {
        String r0 = Build.CPU_ABI;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return 0;
    L5:
        return r0.length() % 10;
    }

    private String f() {
        return UUID.randomUUID().toString();
    }

    private String g() {
        boolean r1 = c();
        boolean r2 = false;
    L16:
        String r3 = "";
    L17:
        this.h.a();
    L19:
        if (this.h.a() == false) goto L22;
        Log.e("ClientIdHelper", "serial = " + r3);
        Log.e("ClientIdHelper", "buildParamOk = " + r1);
    L22:
        if (TextUtils.isEmpty(r3) == false) goto L24;
    L26:
        if (r2 == true) goto L29;
        r3 = "";
    L29:
        String r4 = "35" + this.a + this.b + this.c + this.d + this.e + this.f + this.g;
        if (r1 == true) goto L32;
    L34:
        if (r1 == false) goto L39;
        StringBuilder r5 = new StringBuilder();
        r5.append("bp_");
        UUID r6 = new UUID(r4.hashCode(), r3.hashCode());
    L36:
        String r7 = r6.toString();
    L37:
        r5.append(r7);
        String r8 = r5.toString();
        if (TextUtils.isEmpty(r8) == false) goto L46;
        r8 = f();
    L46:
        return r8.replaceAll("_", "").replaceAll("-", "");
    L39:
        if (TextUtils.isEmpty(r3) == true) goto L41;
        r5 = new StringBuilder();
        r5.append("bs_");
        r6 = new UUID(r4.hashCode(), r3.hashCode());
        goto L36
    L41:
        r5 = new StringBuilder();
        r5.append("bc_");
        r7 = f();
        goto L37
    L32:
        if (TextUtils.isEmpty(r3) == true) goto L34;
        r5 = new StringBuilder();
        r5.append("bi_");
        r6 = new UUID(r4.hashCode(), r3.hashCode());
        goto L36
    L24:
        if (r3.equalsIgnoreCase("unKnown") == true) goto L26;
        r2 = true;
        goto L26
    L5:
        if (Build.VERSION.SDK_INT >= 26) goto L48;
    L10:
        r3 = "";
    L11:
        if (r3 != null) goto L52;
    L14:
        r3 = Build.class.getField("SERIAL").get(null).toString();     // Catch: Throwable -> L47
    L52:
        if (r3.isEmpty() == false) goto L19;
    L48:
        r3 = a.a();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);     // Catch: Throwable -> L16
        goto L10
    }

    private int h() {
        String r0 = Build.DEVICE;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return 0;
    L5:
        return r0.length() % 10;
    }

    public static b j() {
        if (i == null) goto L7;
        return i;
    L7:
        throw new RuntimeException("ClientIdHelper must be initialized ! init should be called Firstly !");
    }

    public static void k(h r2) {
        if (i == null) goto L5;
        return;
    L5:
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (i != null) goto L9;
        i = new b(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    }

    private boolean l() {
        String r0 = p();
        if (TextUtils.isEmpty(r0) == true) goto L6;
        r(r0);
        return true;
    L6:
        String r1 = g();
        if (TextUtils.isEmpty(r1) == true) goto L10;
        q(r1);
        return true;
    L10:
        return false;
    }

    private int m() {
        String r0 = Build.MANUFACTURER;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return 0;
    L5:
        return r0.length() % 10;
    }

    private int n() {
        String r0 = Build.MODEL;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return 0;
    L5:
        return r0.length() % 10;
    }

    private int o() {
        String r0 = Build.PRODUCT;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return 0;
    L5:
        return r0.length() % 10;
    }

    private String p() {
        this.h.a();
        return s().getString("hdcltid", null);
    }

    private void q(String r1) {
        r(r1);
        t();
    }

    private void r(String r1) {
        j = r1;
    }

    private SharedPreferences s() {
        return this.h.b().getSharedPreferences("hdcltid", 0);
    }

    private boolean t() {
        this.h.a();
        return s().edit().putString("hdcltid", j).commit();
    }

    public String i() {
        return j;
    }
}
