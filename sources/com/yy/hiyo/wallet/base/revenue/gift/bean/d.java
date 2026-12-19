package com.yy.hiyo.wallet.base.revenue.gift.bean;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class d implements Comparable<d> {
    private final g a;
    private i b;
    private GiftItemInfo c;
    private final com.yy.hiyo.wallet.base.revenue.prop.bean.c d;
    private final int f;
    private int g;
    private final int h;
    private final int i;
    private h j;
    private GiftItemInfo k;
    private com.yy.hiyo.wallet.base.revenue.prop.bean.a l;
    private b m;
    private int n;

    @Nullable
    private final String o;

    static /* synthetic */ class a {
    }

    public static final class b {
        private g a;
        private i b;
        private GiftItemInfo c;
        private com.yy.hiyo.wallet.base.revenue.prop.bean.c d;
        private h e;
        private int f;
        private GiftItemInfo g;
        private com.yy.hiyo.wallet.base.revenue.prop.bean.a h;

        @Nullable
        private String i;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ g a(b r0) {
            return r0.a;
        }

        static /* synthetic */ i b(b r0) {
            return r0.b;
        }

        static /* synthetic */ h c(b r0) {
            return r0.e;
        }

        static /* synthetic */ GiftItemInfo d(b r0) {
            return r0.c;
        }

        static /* synthetic */ com.yy.hiyo.wallet.base.revenue.prop.bean.c e(b r0) {
            return r0.d;
        }

        static /* synthetic */ String f(b r0) {
            return r0.i;
        }

        static /* synthetic */ GiftItemInfo g(b r0) {
            return r0.g;
        }

        static /* synthetic */ int h(b r0) {
            return r0.f;
        }

        static /* synthetic */ com.yy.hiyo.wallet.base.revenue.prop.bean.a i(b r0) {
            return r0.h;
        }

        public b j(GiftItemInfo r1) {
            this.g = r1;
            return this;
        }

        public d k() {
            return new d(this);
        }

        public b l(com.yy.hiyo.wallet.base.revenue.prop.bean.a r1) {
            this.h = r1;
            return this;
        }

        public b m(com.yy.hiyo.wallet.base.revenue.prop.bean.c r1) {
            this.d = r1;
            return this;
        }

        public b n(g r1) {
            this.a = r1;
            return this;
        }

        public b o(h r1) {
            this.e = r1;
            return this;
        }

        public b p(i r1) {
            this.b = r1;
            return this;
        }

        public b q(GiftItemInfo r1) {
            this.c = r1;
            return this;
        }

        public b r(int r1) {
            this.f = r1;
            return this;
        }

        public b s(@Nullable String r1) {
            this.i = r1;
            return this;
        }
    }

    public d(b r6) {
        this.m = r6;
        g r0 = b.a(r6);
        this.a = r0;
        this.b = b.b(r6);
        this.j = b.c(r6);
        this.c = b.d(r6);
        this.d = b.e(r6);
        this.o = b.f(r6);
        this.k = b.g(r6);
        int r1 = com.yy.hiyo.wallet.base.revenue.gift.c.u(com.yy.hiyo.wallet.base.revenue.gift.c.l(this.c, r0.c()));
        this.h = r1;
        if (b.h(r6) > 0) goto L9;
        long r2 = r0.j();
        i r4 = this.b;
        if (r4 != null) goto L7;
        int r5 = 0;
    L8:
        int r3 = com.yy.hiyo.wallet.base.revenue.gift.c.p(r2, r1, r5);
    L10:
        this.f = r3;
        this.l = b.i(r6);
        GiftItemInfo r7 = this.c;
        this.i = com.yy.hiyo.wallet.base.revenue.gift.c.n(r7, this.k, com.yy.hiyo.wallet.base.revenue.gift.c.l(r7, r0.c()));
        return;
    L7:
        r5 = r4.b();
        goto L8
    L9:
        r3 = b.h(r6);
        goto L10
    }

    public static b B() {
        return new b(null);
    }

    public boolean A(int r2) {
        if ((this.i & r2) != r2) goto L5;
        return true;
    L5:
        return false;
    }

    public void C(int r1) {
        this.g = r1;
    }

    public void D(int r1) {
        this.n = r1;
    }

    public int a(@NonNull d r11) {
        if (z() == false) goto L8;
        if (r11.z() == true) goto L8;
        int r0 = -1;
    L18:
        if (r0 == 0) goto L20;
    L40:
        return r0;
    L20:
        if (this.b == null) goto L40;
        if (r11.b == null) goto L40;
        if (equals(r11) == false) goto L29;
        return this.b.b() - r11.b.b();
    L29:
        if (this.b.e() == 0) goto L40;
        if (r11.b.e() == 0) goto L40;
        long r4 = this.b.e() - r11.b.e();
        if (r4 > 0) goto L42;
        if (r4 >= 0) goto L38;
        return -1;
    L38:
        return 0;
    L42:
        return 1;
    L8:
        if (z() == true) goto L13;
        if (r11.z() == false) goto L13;
        r0 = 1;
    L13:
        if (z() == false) goto L15;
    L17:
        r0 = 0;
        goto L18
    L15:
        if (r11.z() == true) goto L17;
        r0 = q() - r11.q();
        goto L18
    }

    public int b() {
        return this.f;
    }

    public b c() {
        return this.m;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull d r1) {
        return a(r1);
    }

    public com.yy.hiyo.wallet.base.revenue.prop.bean.a d() {
        return this.l;
    }

    @Nullable
    public com.yy.hiyo.wallet.base.revenue.prop.bean.c e() {
        return this.d;
    }

    public boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof d) == false) goto L10;
        return this.a.equals(((d) r2).h());
    L10:
        return super.equals(r2);
    }

    public long f() {
        long r0 = com.yy.hiyo.wallet.base.revenue.gift.c.l(this.c, this.a.c());
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        return this.a.d();
    }

    public GiftItemInfo g() {
        return this.k;
    }

    @NonNull
    public g h() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() * 17;
    }

    public h i() {
        return this.j;
    }

    @Nullable
    public i o() {
        return this.b;
    }

    @Nullable
    public GiftItemInfo p() {
        return this.c;
    }

    public int q() {
        return this.f + this.g;
    }

    public int r() {
        return this.a.e();
    }

    public int s() {
        return this.g;
    }

    public long t() {
        g r0 = this.a;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.g();
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("GiftBroResult{giftInfo=");
        GiftItemInfo r1 = this.c;
        if (r1 != null) goto L5;
        String r2 = "";
    L6:
        r0.append(r2);
        r0.append(", level=");
        r0.append(this.i);
        r0.append(", basePriority=");
        r0.append(this.f);
        r0.append(", randomPriority=");
        r0.append(this.g);
        r0.append(", giftComboInfo=");
        r0.append(this.b);
        r0.append(", giftBroInfo=");
        r0.append(this.a);
        r0.append(", mGiftComboExpand=");
        r0.append(this.j);
        r0.append('}');
        return r0.toString();
    L5:
        r2 = r1.getName();
        goto L6
    }

    public String u() {
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r0 = this.d;
        if (r0 == null) goto L10;
        String r1 = r0.c;
        if (r1 != null) goto L9;
        return "";
    L9:
        return r1;
    L10:
        return "";
    }

    @Nullable
    public String v() {
        return this.o;
    }

    public int w() {
        return this.n;
    }

    public boolean x() {
        i r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.d() == false) goto L7;
        return true;
    }

    public boolean y() {
        g r0 = this.a;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.j() != com.yy.appbase.account.b.n()) goto L8;
        return true;
    L8:
        Iterator<f> r2 = this.a.h().iterator();
    L10:
        if (r2.hasNext() == false) goto L14;
        if (r2.next().b() != com.yy.appbase.account.b.n()) goto L10;
        return true;
    L14:
        return false;
    }

    public boolean z() {
        g r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.j() != com.yy.appbase.account.b.n()) goto L9;
        return true;
    L9:
        return false;
    }
}
