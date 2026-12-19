package com.yy.hiyo.im.session.bean;

import android.text.TextUtils;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.base.utils.r;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    String a;
    long b;
    String c;
    int d;

    public a() {
    }

    public static a a(BbsNoticeDBBean r4) {
        a r0 = new a();
        String r1 = r4.u();
        if (TextUtils.isEmpty(r1) == true) goto L8;
        if (r1.length() <= 15) goto L8;
        r1 = r1.substring(0, 12).concat("...");
    L8:
        if (r4.I() != 1000) goto L12;
        if (r.f(r4.p()) == true) goto L12;
    L13:
        StringBuilder r2 = new StringBuilder();
        r2.append(r1);
        String r3 = " ";
    L14:
        r2.append(r3);
        r0.c = r2.toString();
        r0.a = r4.j();
        r0.b = r4.H();
        r0.d = r4.I();
        return r0;
    L12:
        if (r4.M() == true) goto L13;
        r2 = new StringBuilder();
        r2.append(r1);
        r3 = ": ";
        goto L14
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.c;
    }

    public long d() {
        return this.b;
    }

    public int e() {
        return this.d;
    }

    public void f(String r1) {
        this.a = r1;
    }

    public void g(String r1) {
        this.c = r1;
    }

    public void h(long r1) {
        this.b = r1;
    }

    public void i(int r1) {
        this.d = r1;
    }
}
