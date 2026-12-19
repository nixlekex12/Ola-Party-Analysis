package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
final class y5 implements n7 {
    private final byte[] a;
    private final ArrayDeque b;
    private final aq c;
    private m7 d;
    private int e;
    private int f;
    private long g;

    static /* synthetic */ class a {
    }

    private static final class b {
        private final int a;
        private final long b;

        private b(int r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        /* synthetic */ b(int r1, long r2, a r4) {
            this(r1, r2);
        }

        static /* synthetic */ long a(b r2) {
            return r2.b;
        }

        static /* synthetic */ int b(b r0) {
            return r0.a;
        }
    }

    public y5() {
        this.a = new byte[8];
        this.b = new ArrayDeque();
        this.c = new aq();
    }

    private double a(j8 r3, int r4) {
        long r0 = b(r3, r4);
        if (r4 != 4) goto L6;
        return Float.intBitsToFloat((int) r0);
    L6:
        return Double.longBitsToDouble(r0);
    }

    private long b(j8 r5) {
        r5.b();
    L3:
        r5.c(this.a, 0, 4);
        int r0 = aq.a(this.a[0]);
        if (r0 == (-1)) goto L10;
        if (r0 > 4) goto L10;
        int r2 = (int) aq.a(this.a, r0, false);
        if (this.d.c(r2) == false) goto L10;
        r5.a(r0);
        return r2;
    L10:
        r5.a(1);
        goto L3
    }

    private long b(j8 r7, int r8) {
        int r1 = 0;
        r7.d(this.a, 0, r8);
        long r2 = 0;
    L3:
        if (r1 >= r8) goto L5;
        r2 = (r2 << 8) | ((long) (this.a[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r1 = r1 + 1;
        goto L3
    L5:
        return r2;
    }

    private static String c(j8 r2, int r3) {
        if (r3 != 0) goto L5;
        return "";
    L5:
        byte[] r0 = new byte[r3];
        r2.d(r0, 0, r3);
    L6:
        if (r3 <= 0) goto L11;
        if (r0[r3 - 1] != 0) goto L11;
        r3 = r3 - 1;
    L11:
        return new String(r0, 0, r3);
    }

    @Override // com.applovin.impl.n7
    public void a(m7 r1) {
        this.d = r1;
    }

    @Override // com.applovin.impl.n7
    public boolean a(j8 r13) {
        a1.b(this.d);
    L3:
        b r0 = (b) this.b.peek();
        if (r0 == null) goto L10;
        if (r13.f() < b.a(r0)) goto L10;
        this.d.a(b.b((b) this.b.pop()));
        return true;
    L10:
        if (this.e != 0) goto L19;
        long r4 = this.c.a(r13, true, false, 4);
        if (r4 != (-2)) goto L15;
        r4 = b(r13);
    L15:
        if (r4 == (-1)) goto L16;
        this.f = (int) r4;
        this.e = 1;
        goto L19
    L16:
        return false;
    L19:
        if (this.e != 1) goto L21;
        this.g = this.c.a(r13, false, true, 8);
        this.e = 2;
    L21:
        int r1 = this.d.b(this.f);
        if (r1 != 0) goto L23;
        r13.a((int) this.g);
        this.e = 0;
        goto L3
    L23:
        a r5 = null;
        if (r1 != 1) goto L26;
        long r6 = r13.f();
        this.b.push(new b(this.f, this.g + r6, r5));
        this.d.a(this.f, r6, this.g);
        this.e = 0;
        return true;
    L26:
        if (r1 != 2) goto L28;
        long r8 = this.g;
        if (r8 > 8) goto L56;
        this.d.a(this.f, b(r13, (int) r8));
        this.e = 0;
        return true;
    L56:
        throw ah.a("Invalid integer size: " + this.g, null);
    L28:
        if (r1 == 3) goto L45;
        if (r1 != 4) goto L31;
        this.d.a(this.f, (int) this.g, r13);
        this.e = 0;
        return true;
    L31:
        if (r1 != 5) goto L42;
        long r9 = this.g;
        if (r9 != 4) goto L35;
    L39:
        this.d.a(this.f, a(r13, (int) r9));
        this.e = 0;
        return true;
    L35:
        if (r9 == 8) goto L39;
        throw ah.a("Invalid float size: " + this.g, null);
    L42:
        throw ah.a("Invalid element type " + r1, null);
    L45:
        long r7 = this.g;
        if (r7 > 2147483647L) goto L50;
        this.d.a(this.f, c(r13, (int) r7));
        this.e = 0;
        return true;
    L50:
        throw ah.a("String element size: " + this.g, null);
    }

    @Override // com.applovin.impl.n7
    public void reset() {
        this.e = 0;
        this.b.clear();
        this.c.b();
    }
}
