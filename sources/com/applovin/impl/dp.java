package com.applovin.impl;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class dp implements i8 {
    public static final m8 t = null;
    private final int a;
    private final int b;
    private final List c;
    private final yg d;
    private final SparseIntArray e;
    private final ep.c f;
    private final SparseArray g;
    private final SparseBooleanArray h;
    private final SparseBooleanArray i;
    private final cp j;
    private bp k;
    private k8 l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;
    private ep q;
    private int r;
    private int s;

    private class a implements cj {
        private final xg a;
        final /* synthetic */ dp b;

        public a(dp r2) {
            this.b = r2;
            this.a = new xg(new byte[4]);
        }

        @Override // com.applovin.impl.cj
        public void a(io r1, k8 r2, ep.d r3) {
        }

        @Override // com.applovin.impl.cj
        public void a(yg r10) {
            if (r10.w() == 0) goto L6;
            return;
        L6:
            if ((r10.w() & TJ.FLAG_FORCESSE3) != 0) goto L8;
            return;
        L8:
            r10.g(6);
            int r0 = r10.a() / 4;
            int r3 = 0;
        L9:
            if (r3 >= r0) goto L18;
            r10.a(this.a, 4);
            int r4 = this.a.a(16);
            this.a.d(3);
            if (r4 != 0) goto L13;
            this.a.d(13);
        L16:
            r3 = r3 + 1;
            goto L9
        L13:
            int r5 = this.a.a(13);
            if (dp.a(this.b).get(r5) != null) goto L16;
            dp.a(this.b).put(r5, new dj(new b(this.b, r5)));
            dp.d(this.b);
            goto L16
        L18:
            if (dp.e(this.b) == 2) goto L25;
            dp.a(this.b).remove(0);
            return;
        }
    }

    private class b implements cj {
        private final xg a;
        private final SparseArray b;
        private final SparseIntArray c;
        private final int d;
        final /* synthetic */ dp e;

        public b(dp r2, int r3) {
            this.e = r2;
            this.a = new xg(new byte[5]);
            this.b = new SparseArray();
            this.c = new SparseIntArray();
            this.d = r3;
        }

        private ep.b a(yg r12, int r13) {
            int r0 = r12.d();
            int r14 = r13 + r0;
            String r1 = null;
            ArrayList r2 = null;
            int r3 = -1;
        L4:
            if (r12.d() >= r14) goto L49;
            int r4 = r12.w();
            int r6 = r12.d() + r12.w();
            if (r6 > r14) goto L49;
            if (r4 != 5) goto L23;
            long r5 = r12.y();
            if (r5 != 1094921523) goto L14;
        L24:
            r3 = 129;
        L48:
            r12.g(r6 - r12.d());
            goto L4
        L14:
            if (r5 != 1161904947) goto L17;
        L27:
            r3 = 135;
            goto L48
        L17:
            if (r5 != 1094921524) goto L20;
        L32:
            r3 = 172;
            goto L48
        L20:
            if (r5 != 1212503619) goto L48;
            r3 = 36;
            goto L48
        L23:
            if (r4 == 106) goto L24;
            if (r4 == 122) goto L27;
            if (r4 != 127) goto L34;
            if (r12.w() != 21) goto L48;
        L34:
            if (r4 != 123) goto L37;
            r3 = 138;
            goto L48
        L37:
            if (r4 != 10) goto L39;
            r1 = r12.c(3).trim();
            goto L48
        L39:
            if (r4 != 89) goto L46;
            r2 = new ArrayList();
        L42:
            if (r12.d() >= r6) goto L44;
            String r7 = r12.c(3).trim();
            int r8 = r12.w();
            byte[] r9 = new byte[4];
            r12.a(r9, 0, 4);
            r2.add(new ep.a(r7, r8, r9));
            goto L42
        L44:
            r3 = 89;
            goto L48
        L46:
            if (r4 != 111) goto L48;
            r3 = 257;
        L49:
            r12.f(r14);
            return new ep.b(r3, r1, r2, Arrays.copyOfRange(r12.c(), r0, r14));
        }

        @Override // com.applovin.impl.cj
        public void a(io r1, k8 r2, ep.d r3) {
        }

        @Override // com.applovin.impl.cj
        public void a(yg r17) {
            if (r17.w() == 2) goto L6;
            return;
        L6:
            if (dp.e(this.e) != 1) goto L8;
        L13:
            io r2 = (io) dp.f(this.e).get(0);
        L15:
            if ((r17.w() & TJ.FLAG_FORCESSE3) != 0) goto L17;
            return;
        L17:
            r17.g(1);
            int r6 = r17.C();
            int r7 = 3;
            r17.g(3);
            r17.a(this.a, 2);
            this.a.d(3);
            int r10 = 13;
            dp.b(this.e, this.a.a(13));
            r17.a(this.a, 2);
            int r9 = 4;
            this.a.d(4);
            r17.g(this.a.a(12));
            if (dp.e(this.e) == 2) goto L20;
        L24:
            this.b.clear();
            this.c.clear();
            int r8 = r17.a();
        L25:
            if (r8 <= 0) goto L48;
            r17.a(this.a, 5);
            int r4 = this.a.a(8);
            this.a.d(r7);
            int r14 = this.a.a(r10);
            this.a.d(r9);
            int r11 = this.a.a(12);
            ep.b r12 = a(r17, r11);
            if (r4 == 6) goto L29;
            if (r4 == 5) goto L29;
        L30:
            r8 = r8 - (r11 + 5);
            if (dp.e(this.e) != 2) goto L33;
            int r13 = r4;
        L35:
            if (dp.j(this.e).get(r13) == true) goto L47;
            if (dp.e(this.e) != 2) goto L41;
            if (r4 != 21) goto L41;
            ep r5 = dp.g(this.e);
        L43:
            if (dp.e(this.e) == 2) goto L45;
        L46:
            this.c.put(r13, r14);
            this.b.put(r13, r5);
            goto L47
        L45:
            if (r14 >= this.c.get(r13, Segment.SIZE)) goto L47;
        L41:
            r5 = dp.h(this.e).a(r4, r12);
        L47:
            r7 = 3;
            r9 = 4;
            r10 = 13;
            goto L25
        L33:
            r13 = r14;
        L29:
            r4 = r12.a;
            goto L30
        L48:
            int r1 = this.c.size();
            int r15 = 0;
        L49:
            if (r15 >= r1) goto L58;
            int r16 = this.c.keyAt(r15);
            int r18 = this.c.valueAt(r15);
            dp.j(this.e).put(r16, true);
            dp.k(this.e).put(r18, true);
            ep r19 = (ep) this.b.valueAt(r15);
            if (r19 == null) goto L56;
            if (r19 == dp.g(this.e)) goto L55;
            r19.a(r2, dp.i(this.e), new ep.d(r6, r16, Segment.SIZE));
        L55:
            dp.a(this.e).put(r18, r19);
        L56:
            r15 = r15 + 1;
            goto L49
        L58:
            if (dp.e(this.e) == 2) goto L60;
            dp.a(this.e).remove(this.d);
            dp r3 = this.e;
            if (dp.e(r3) != 1) goto L66;
            int r20 = 0;
        L67:
            dp.a(r3, r20);
            if (dp.b(this.e) != 0) goto L79;
            dp.i(this.e).c();
        L62:
            dp.a(this.e, true);
            return;
        L79:
            return;
        L66:
            r20 = dp.b(this.e) - 1;
            goto L67
        L60:
            if (dp.c(this.e) == true) goto L70;
            dp.i(this.e).c();
            dp.a(this.e, 0);
            goto L62
        L70:
            return;
        L20:
            if (dp.g(this.e) != null) goto L24;
            ep.b r21 = new ep.b(21, null, null, yp.f);
            dp r110 = this.e;
            dp.a(r110, dp.h(r110).a(21, r21));
            if (dp.g(this.e) == null) goto L24;
            dp.g(this.e).a(r2, dp.i(this.e), new ep.d(r6, 21, Segment.SIZE));
            goto L24
        L8:
            if (dp.e(this.e) == 2) goto L13;
            if (dp.b(this.e) == 1) goto L13;
            r2 = new io(((io) dp.f(this.e).get(0)).a());
            dp.f(this.e).add(r2);
            goto L15
        }
    }

    static {
        t = new iw();
    }

    public dp() {
        this(0);
    }

    public dp(int r3) {
        this(1, r3, 112800);
    }

    public dp(int r4, int r5, int r6) {
        this(r4, new io(0), new l6(r5), r6);
    }

    public dp(int r1, io r2, ep.c r3, int r4) {
        this.f = (ep.c) a1.a(r3);
        this.b = r4;
        this.a = r1;
        if (r1 != 1) goto L5;
    L8:
        this.c = Collections.singletonList(r2);
    L9:
        this.d = new yg(new byte[9400], 0);
        this.h = new SparseBooleanArray();
        this.i = new SparseBooleanArray();
        this.g = new SparseArray();
        this.e = new SparseIntArray();
        this.j = new cp(r4);
        this.l = k8.e;
        this.s = -1;
        d();
        return;
    L5:
        if (r1 == 2) goto L8;
        ArrayList r5 = new ArrayList();
        this.c = r5;
        r5.add(r2);
        goto L9
    }

    static /* synthetic */ int a(dp r0, int r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ SparseArray a(dp r0) {
        return r0.g;
    }

    static /* synthetic */ ep a(dp r0, ep r1) {
        r0.q = r1;
        return r1;
    }

    private void a(long r14) {
        if (this.o == true) goto L10;
        this.o = true;
        if (this.j.a() == (-9223372036854775807L)) goto L7;
        bp r0 = new bp(this.j.b(), this.j.a(), r14, this.s, this.b);
        this.k = r0;
        k8 r15 = this.l;
        ej r16 = r0.a();
    L8:
        r15.a(r16);
        return;
    L7:
        r15 = this.l;
        r16 = new ej.b(this.j.a());
        goto L8
    }

    private boolean a(int r4) {
        if (this.a != 2) goto L5;
    L8:
        return true;
    L5:
        if (this.n == true) goto L8;
        if (this.i.get(r4, false) == false) goto L8;
        return false;
    }

    static /* synthetic */ boolean a(dp r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    private int b() {
        int r0 = this.d.d();
        int r1 = this.d.e();
        int r2 = fp.a(this.d.c(), r0, r1);
        this.d.f(r2);
        int r3 = r2 + 188;
        if (r3 <= r1) goto L11;
        int r4 = this.r + (r2 - r0);
        this.r = r4;
        if (this.a == 2) goto L7;
    L12:
        return r3;
    L7:
        if (r4 <= 376) goto L12;
        throw ah.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
    L11:
        this.r = 0;
        goto L12
    }

    static /* synthetic */ int b(dp r0) {
        return r0.m;
    }

    static /* synthetic */ int b(dp r0, int r1) {
        r0.s = r1;
        return r1;
    }

    private boolean b(j8 r7) {
        byte[] r0 = this.d.c();
        if ((9400 - this.d.d()) >= 188) goto L9;
        int r1 = this.d.a();
        if (r1 <= 0) goto L7;
        System.arraycopy(r0, this.d.d(), r0, 0, r1);
    L7:
        this.d.a(r0, r1);
    L9:
        if (this.d.a() >= 188) goto L14;
        int r2 = this.d.e();
        int r4 = r7.a(r0, r2, 9400 - r2);
        if (r4 == (-1)) goto L12;
        this.d.e(r2 + r4);
        goto L9
    L12:
        return false;
    L14:
        return true;
    }

    static /* synthetic */ boolean c(dp r0) {
        return r0.n;
    }

    private static /* synthetic */ i8[] c() {
        return new i8[]{new dp()};
    }

    static /* synthetic */ int d(dp r2) {
        int r0 = r2.m;
        r2.m = r0 + 1;
        return r0;
    }

    private void d() {
        this.h.clear();
        this.g.clear();
        SparseArray r0 = this.f.a();
        int r1 = r0.size();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        this.g.put(r0.keyAt(r3), (ep) r0.valueAt(r3));
        r3 = r3 + 1;
        goto L3
    L5:
        this.g.put(0, new dj(new a(this)));
        this.q = null;
    }

    static /* synthetic */ int e(dp r0) {
        return r0.a;
    }

    public static /* synthetic */ i8[] e() {
        return c();
    }

    static /* synthetic */ List f(dp r0) {
        return r0.c;
    }

    static /* synthetic */ ep g(dp r0) {
        return r0.q;
    }

    static /* synthetic */ ep.c h(dp r0) {
        return r0.f;
    }

    static /* synthetic */ k8 i(dp r0) {
        return r0.l;
    }

    static /* synthetic */ SparseBooleanArray j(dp r0) {
        return r0.h;
    }

    static /* synthetic */ SparseBooleanArray k(dp r0) {
        return r0.i;
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r17, qh r18) {
        long r3 = r17.a();
        if (this.n == false) goto L25;
        if (r3 != (-1)) goto L7;
    L12:
        a(r3);
        if (this.p == false) goto L18;
        this.p = false;
        a(0, 0);
        if (r17.f() == 0) goto L18;
        r18.a = 0;
        return 1;
    L18:
        bp r5 = this.k;
        if (r5 == null) goto L25;
        if (r5.b() == false) goto L25;
        return this.k.a(r17, r18);
    L7:
        if (this.a == 2) goto L12;
        if (this.j.c() == true) goto L12;
        return this.j.a(r17, r18, this.s);
    L25:
        if (b(r17) == true) goto L28;
        return -1;
    L28:
        int r1 = b();
        int r2 = this.d.e();
        if (r1 <= r2) goto L31;
        return 0;
    L31:
        int r6 = this.d.j();
        if ((8388608 & r6) == 0) goto L36;
    L33:
        this.d.f(r1);
        return 0;
    L36:
        if ((4194304 & r6) == 0) goto L38;
        int r11 = 1;
    L39:
        int r12 = (2096896 & r6) >> 8;
        if ((r6 & 32) == 0) goto L42;
        boolean r13 = true;
    L44:
        if ((r6 & 16) == 0) goto L46;
        ep r14 = (ep) this.g.get(r12);
    L47:
        if (r14 == null) goto L33;
        if (this.a == 2) goto L57;
        int r7 = r6 & 15;
        int r8 = this.e.get(r12, r7 - 1);
        this.e.put(r12, r7);
        if (r8 == r7) goto L33;
        if (r7 == ((r8 + 1) & 15)) goto L57;
        r14.a();
    L57:
        if (r13 == false) goto L63;
        int r9 = this.d.w();
        if ((this.d.w() & 64) == 0) goto L61;
        int r10 = 2;
    L62:
        r11 = r11 | r10;
        this.d.g(r9 - 1);
        goto L63
    L61:
        r10 = 0;
    L63:
        boolean r15 = this.n;
        if (a(r12) == false) goto L67;
        this.d.e(r1);
        r14.a(this.d, r11);
        this.d.e(r2);
    L67:
        if (this.a == 2) goto L33;
        if (r15 == true) goto L33;
        if (this.n == false) goto L33;
        if (r3 == (-1)) goto L33;
        this.p = true;
        goto L33
    L46:
        r14 = null;
        goto L47
    L42:
        r13 = false;
        goto L44
    L38:
        r11 = 0;
        goto L39
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r11, long r13) {
        if (this.a == 2) goto L5;
        boolean r12 = true;
    L6:
        a1.b(r12);
        int r14 = this.c.size();
        int r1 = 0;
    L8:
        if (r1 >= r14) goto L25;
        io r4 = (io) this.c.get(r1);
        if (r4.c() != (-9223372036854775807L)) goto L12;
        boolean r5 = true;
    L13:
        if (r5 == true) goto L21;
        long r6 = r4.a();
        if (r6 == (-9223372036854775807L)) goto L23;
        if (r6 == 0) goto L23;
        if (r6 == r13) goto L23;
    L22:
        r4.d(r13);
    L23:
        r1 = r1 + 1;
        goto L8
    L21:
        if (r5 == false) goto L23;
    L12:
        r5 = false;
        goto L13
    L25:
        if (r13 == 0) goto L29;
        bp r15 = this.k;
        if (r15 == null) goto L29;
        r15.b(r13);
    L29:
        this.d.d(0);
        this.e.clear();
        int r16 = 0;
    L31:
        if (r16 >= this.g.size()) goto L33;
        ((ep) this.g.valueAt(r16)).a();
        r16 = r16 + 1;
        goto L31
    L33:
        this.r = 0;
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r1) {
        this.l = r1;
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r7) {
        byte[] r0 = this.d.c();
        r7.c(r0, 0, 940);
        int r2 = 0;
    L4:
        if (r2 >= 188) goto L14;
        int r3 = 0;
    L7:
        if (r3 >= 5) goto L12;
        if (r0[(r3 * 188) + r2] != 71) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        r2 = r2 + 1;
        goto L4
    L12:
        r7.a(r2);
        return true;
    L14:
        return false;
    }
}
