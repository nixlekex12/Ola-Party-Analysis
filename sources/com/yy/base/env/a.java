package com.yy.base.env;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a {
    public static String a() {
        return "olaparty://";
    }

    public static boolean b(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L9:
        return false;
    L5:
        if (r1.startsWith("hago") == false) goto L7;
    L8:
        return true;
    L7:
        if (r1.startsWith("olaparty") == false) goto L9;
        goto L8
    }

    public static boolean c() {
        return false;
    }

    public static boolean d() {
        return false;
    }

    public static boolean e() {
        return true;
    }
}
