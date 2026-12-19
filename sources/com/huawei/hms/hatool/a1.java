package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a1 {
    public a1() {
    }

    public final x0 a(int r3) {
        if (r3 == 0) goto L7;
        String r4 = f();
        if (TextUtils.isEmpty(r4) == true) goto L9;
        return new x0(y0.b, r4);
    L9:
        return new x0(y0.d, r4);
    L7:
        r4 = "";
        goto L9
    }

    public x0 a(Context r3) {
        String r4 = c();
        if (TextUtils.isEmpty(r4) == false) goto L5;
        String r5 = a();
        if (TextUtils.isEmpty(r5) == false) goto L9;
        boolean r6 = e();
        String r0 = b();
        if (TextUtils.isEmpty(r0) == true) goto L17;
        if (r6 == false) goto L16;
        return new x0(y0.c, r0);
    L16:
        return new x0(y0.b, a(r0));
    L17:
        if (r6 == false) goto L21;
        return a(d());
    L21:
        return b(d());
    L9:
        return new x0(y0.a, r5);
    L5:
        return new x0(y0.b, r4);
    }

    public abstract String a();

    public abstract String a(String r1);

    public final x0 b(int r3) {
        if ((r3 & 4) == 0) goto L8;
        String r4 = f();
        if (TextUtils.isEmpty(r4) == true) goto L10;
        return new x0(y0.b, r4);
    L10:
        return new x0(y0.d, r4);
    L8:
        r4 = "";
        goto L10
    }

    public abstract String b();

    public abstract String c();

    public abstract int d();

    public final boolean e() {
        l r0 = i.c().b();
        if (TextUtils.isEmpty(r0.l()) == false) goto L6;
        r0.h(f.a());
    L6:
        return !TextUtils.isEmpty(r0.l());
    }

    public final String f() {
        l r0 = i.c().b();
        if (TextUtils.isEmpty(r0.i()) == false) goto L6;
        r0.e(b1.c());
    L6:
        return r0.i();
    }
}
