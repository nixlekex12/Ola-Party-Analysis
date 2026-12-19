package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g {
    public static String a(Context r2, String r3, String r4) {
        if (TextUtils.isEmpty(a.a(r3, r4)) == false) goto L5;
        y.c("hmsSdk", "getAndroidId(): to getConfigByType()");
        return c(r2, r3, r4);
    L5:
        return a.a(r3, r4);
    }

    public static String b(Context r1, String r2, String r3) {
        if (r3.equals("oper") == false) goto L7;
        return d(r1, r2, r3);
    L7:
        if (r3.equals("maint") == false) goto L11;
        return d(r1, r2, r3);
    L11:
        if (r3.equals("diffprivacy") == false) goto L15;
        return d(r1, r2, r3);
    L15:
        if (r3.equals("preins") == true) goto L17;
        y.f("hmsSdk", "getChannel(): Invalid type: " + r3);
        return "";
    L17:
        return d(r1, r2, r3);
    }

    public static String c(Context r0, String r1, String r2) {
        if (a.b(r1, r2) == true) goto L5;
        return "";
    L5:
        if (TextUtils.isEmpty(b.d()) == false) goto L8;
        String r3 = f.a(r0);
        i.c().b().b(r3);
    L8:
        return b.d();
    }

    public static String d(Context r1, String r2, String r3) {
        if (TextUtils.isEmpty(c.d(r2, r3)) == false) goto L5;
        l r4 = i.c().b();
        if (TextUtils.isEmpty(r4.h()) == false) goto L13;
        String r5 = f.b(r1);
        if (s0.a("channel", r5, 256) == true) goto L11;
        r5 = "";
    L11:
        r4.f(r5);
    L13:
        return r4.h();
    L5:
        return c.d(r2, r3);
    }
}
