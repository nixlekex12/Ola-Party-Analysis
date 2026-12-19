package com.yy.hiyo.wallet.prop.gift.ui.bigeffect;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a implements Comparable<a> {
    final int a;
    final int b;
    final int c;
    final String d;
    final long f;
    final String g;
    long h;
    String i;
    String j;
    List<com.yy.hiyo.wallet.base.revenue.gift.bean.f> k;
    final String l;
    final int m;
    final int n;
    final String o;
    final int p;
    p q;
    boolean r;
    String s;
    public l t;
    String u;
    String v;
    public com.yy.hiyo.wallet.base.revenue.gift.bean.d w;

    a(com.yy.hiyo.wallet.base.revenue.gift.bean.d r6, String r7, int r8, p r9, long r10, String r12) {
        this.s = "";
        this.u = "";
        this.v = "";
        com.yy.hiyo.wallet.base.revenue.gift.bean.g r1 = r6.h();
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r2 = r6.e();
        this.a = r1.e();
        this.w = r6;
        this.q = r9;
        this.c = r1.c();
        this.f = r1.j();
        this.g = r1.m();
        this.i = r12;
        this.h = r10;
        if (r6.p() != null) goto L5;
        String r11 = "";
    L6:
        this.l = r11;
        if (r6.p() != null) goto L9;
        int r13 = -1;
    L10:
        this.b = r13;
        if (r6.p() != null) goto L13;
        String r14 = "";
    L14:
        this.s = r14;
        this.d = r7;
        this.p = r8;
        this.k = r6.h().h();
        if (r2 == null) goto L17;
        this.j = r2.a;
        this.o = r2.g;
        this.r = r2.k;
        this.u = r2.u;
        this.v = r2.v;
    L18:
        this.m = r6.b();
        this.n = r6.s();
        return;
    L17:
        this.j = "";
        this.o = "";
        goto L18
    L13:
        r14 = r6.p().getSvgaBannerUrl();
        goto L14
    L9:
        r13 = r6.p().getType();
        goto L10
    L5:
        r11 = r6.p().getStaticIcon();
        goto L6
    }

    a(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, String r2, int r3, p r4, long r5, String r7, l r8) {
        this(r1, r2, r3, r4, r5, r7);
        this.t = r8;
    }

    public int a(@NonNull a r3) {
        return (this.m + this.n) - (r3.m + r3.n);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull a r1) {
        return a(r1);
    }
}
