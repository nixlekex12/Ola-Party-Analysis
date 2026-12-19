package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class y extends zb {
    private final z f;
    private final a0 g;
    private final kr h;
    private final String i;
    private final List j;
    private final List k;
    private final List l;

    static final enum a extends Enum {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        private static final /* synthetic */ a[] f = null;

        static {
            a = new a("INFO", 0);
            b = new a("BIDDERS", 1);
            c = new a("WATERFALL", 2);
            d = new a("COUNT", 3);
            f = a();
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) f.clone();
        }
    }

    class b extends xf {
        private final kr p;
        final /* synthetic */ y q;

        b(y r3, kr r4, String r5, boolean r6) {
            this.q = r3;
            super(r4.b().d(), y.a(r3));
            this.p = r4;
            this.c = StringUtils.createSpannedString(r4.b().a(), -16777216, 18, 1);
            if (TextUtils.isEmpty(r5) == true) goto L5;
            SpannedString r7 = new SpannedString(r5);
        L6:
            this.d = r7;
            this.b = r6;
            return;
        L5:
            r7 = null;
            goto L6
        }

        @Override // com.applovin.impl.yb
        public int g() {
            return -12303292;
        }

        @Override // com.applovin.impl.xf, com.applovin.impl.yb
        public boolean o() {
            return this.b;
        }

        public kr v() {
            return this.p;
        }
    }

    y(z r1, a0 r2, kr r3, Context r4) {
        super(r4);
        this.f = r1;
        this.h = r3;
        if (r2 == null) goto L5;
        a0 r5 = r2;
    L6:
        this.g = r5;
        if (r2 == null) goto L9;
        String r6 = r2.c();
    L10:
        this.i = r6;
        this.j = h();
        this.k = e();
        this.l = l();
        notifyDataSetChanged();
        return;
    L9:
        r6 = r1.d();
        goto L10
    L5:
        r5 = r1.f();
        goto L6
    }

    static /* synthetic */ Context a(y r0) {
        return r0.a;
    }

    private yb d() {
        return yb.a().d("Ad Format").c(this.f.b()).a();
    }

    private List e() {
        kr r0 = this.h;
        if (r0 != null) goto L5;
    L8:
        List r1 = this.g.a();
        ArrayList r2 = new ArrayList(r1.size());
        Iterator r3 = r1.iterator();
    L10:
        if (r3.hasNext() == false) goto L25;
        kr r4 = (kr) r3.next();
        kr r5 = this.h;
        if (r5 == null) goto L17;
        if (r5.b().c().equals(r4.b().c()) == false) goto L10;
    L17:
        if (r4.a() == null) goto L19;
        String r6 = r4.a().a();
    L21:
        if (this.h != null) goto L23;
        boolean r7 = true;
    L24:
        r2.add(new b(this, r4, r6, r7));
        goto L10
    L23:
        r7 = false;
        goto L24
    L19:
        r6 = "";
        goto L21
    L25:
        return r2;
    L5:
        if (r0.d() == true) goto L8;
        return new ArrayList();
    }

    private yb f() {
        return yb.a().d("AB Test Experiment Name").c(j().b()).a();
    }

    private yb g() {
        return yb.a().d("ID").c(this.f.c()).a();
    }

    private List h() {
        ArrayList r0 = new ArrayList(2);
        r0.add(g());
        r0.add(d());
        if (this.g.b() == null) goto L6;
        r0.add(f());
    L6:
        if (this.h == null) goto L8;
        r0.add(i());
    L8:
        return r0;
    }

    private yb i() {
        return yb.a().d("Selected Network").c(this.h.b().a()).a();
    }

    private List l() {
        kr r0 = this.h;
        if (r0 != null) goto L5;
    L8:
        List r1 = this.g.e();
        ArrayList r2 = new ArrayList(r1.size());
        Iterator r3 = r1.iterator();
    L10:
        if (r3.hasNext() == false) goto L24;
        kr r4 = (kr) r3.next();
        kr r5 = this.h;
        if (r5 == null) goto L17;
        if (r5.b().c().equals(r4.b().c()) == false) goto L10;
    L17:
        if (this.h != null) goto L19;
        boolean r6 = true;
    L20:
        r2.add(new b(this, r4, null, r6));
        Iterator r7 = r4.c().iterator();
    L22:
        if (r7.hasNext() == false) goto L10;
        yf r8 = (yf) r7.next();
        r2.add(yb.a().d(r8.a()).c(r8.b()).b(true).a());
        goto L22
    L19:
        r6 = false;
        goto L20
    L24:
        return r2;
    L5:
        if (r0.d() == false) goto L8;
        return new ArrayList();
    }

    @Override // com.applovin.impl.zb
    protected int b() {
        return a.d.ordinal();
    }

    @Override // com.applovin.impl.zb
    protected List c(int r2) {
        if (r2 != a.a.ordinal()) goto L7;
        return this.j;
    L7:
        if (r2 != a.b.ordinal()) goto L11;
        return this.k;
    L11:
        return this.l;
    }

    @Override // com.applovin.impl.zb
    protected int d(int r2) {
        if (r2 != a.a.ordinal()) goto L8;
        List r3 = this.j;
    L6:
        return r3.size();
    L8:
        if (r2 != a.b.ordinal()) goto L10;
        r3 = this.k;
        goto L6
    L10:
        r3 = this.l;
        goto L6
    }

    @Override // com.applovin.impl.zb
    protected yb e(int r2) {
        if (r2 != a.a.ordinal()) goto L7;
        return new bj("INFO");
    L7:
        if (r2 != a.b.ordinal()) goto L11;
        return new bj("BIDDERS");
    L11:
        return new bj("WATERFALL");
    }

    public a0 j() {
        return this.g;
    }

    public String k() {
        return this.i;
    }
}
