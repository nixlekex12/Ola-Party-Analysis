package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Splitter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ij {
    private static final Splitter d = null;
    private static final Splitter e = null;
    private final List a;
    private int b;
    private int c;

    private static final class a {
        public final int a;
        public final long b;
        public final int c;

        public a(int r1, long r2, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }
    }

    static {
        d = Splitter.on(':');
        e = Splitter.on('*');
    }

    public ij() {
        this.a = new ArrayList();
        this.b = 0;
    }

    private static int a(String r2) {
        r2.hashCode();
        byte r1 = -1;
        switch(r2.hashCode()) {
            case -1711564334: goto L22;
            case -1332107749: goto L18;
            case -1251387154: goto L14;
            case -830665521: goto L10;
            case 1760745220: goto L6;
            default: goto L25;
        };
    L25:
        switch(r1) {
            case 0: goto L36;
            case 1: goto L34;
            case 2: goto L32;
            case 3: goto L30;
            case 4: goto L28;
            default: goto L27;
        };
    L28:
        return 2817;
    L30:
        return 2820;
    L32:
        return 2816;
    L34:
        return 2819;
    L36:
        return 2192;
    L27:
        throw ah.a("Invalid SEF name", null);
    L6:
        if (r2.equals("Super_SlowMotion_BGM") == false) goto L25;
        r1 = 4;
        goto L25
    L10:
        if (r2.equals("Super_SlowMotion_Deflickering_On") == false) goto L25;
        r1 = 3;
        goto L25
    L14:
        if (r2.equals("Super_SlowMotion_Data") == false) goto L25;
        r1 = 2;
        goto L25
    L18:
        if (r2.equals("Super_SlowMotion_Edit_Data") == false) goto L25;
        r1 = 1;
        goto L25
    L22:
        if (r2.equals("SlowMotion_Data") == false) goto L25;
        r1 = 0;
        goto L25
    }

    private static gk a(yg r12, int r13) {
        ArrayList r0 = new ArrayList();
        String r14 = r12.c(r13);
        List<String> r15 = e.splitToList(r14);
        int r1 = 0;
    L4:
        if (r1 >= r15.size()) goto L15;
        List<String> r2 = d.splitToList(r15.get(r1));
        if (r2.size() != 3) goto L13;
        r0.add(new gk.b(Long.parseLong(r2.get(0)), Long.parseLong(r2.get(1)), 1 << (Integer.parseInt(r2.get(2)) - 1)));     // Catch: NumberFormatException -> L9
        r1 = r1 + 1;
    L9:
        e = move-exception;
        throw ah.a(null, e);
    L13:
        throw ah.a(null, null);
    L15:
        return new gk(r0);
    }

    private void a(j8 r5, qh r6) {
        yg r0 = new yg(8);
        r5.d(r0.c(), 0, 8);
        this.c = r0.m() + 8;
        if (r0.j() == 1397048916) goto L6;
        r6.a = 0;
        return;
    L6:
        r6.a = r5.f() - ((long) (this.c - 12));
        this.b = 2;
    }

    private void a(j8 r7, List r8) {
        long r0 = r7.f();
        int r3 = (int) ((r7.a() - r7.f()) - ((long) this.c));
        yg r2 = new yg(r3);
        int r5 = 0;
        r7.d(r2.c(), 0, r3);
    L4:
        if (r5 >= this.a.size()) goto L20;
        a r9 = (a) this.a.get(r5);
        r2.f((int) (r9.b - r0));
        r2.g(4);
        int r4 = r2.m();
        int r6 = a(r2.c(r4));
        int r10 = r9.c - (r4 + 8);
        if (r6 != 2192) goto L8;
        r8.add(a(r2, r10));
    L19:
        r5 = r5 + 1;
        goto L4
    L8:
        if (r6 == 2816) goto L19;
        if (r6 == 2817) goto L19;
        if (r6 == 2819) goto L19;
        if (r6 == 2820) goto L19;
        throw new IllegalStateException();
    }

    private void b(j8 r12, qh r13) {
        long r0 = r12.a();
        int r2 = this.c - 20;
        yg r3 = new yg(r2);
        r12.d(r3.c(), 0, r2);
        int r14 = 0;
    L4:
        if (r14 >= (r2 / 12)) goto L19;
        r3.g(2);
        short r4 = r3.o();
        if (r4 != 2192) goto L8;
    L16:
        this.a.add(new a(r4, (r0 - ((long) this.c)) - ((long) r3.m()), r3.m()));
    L17:
        r14 = r14 + 1;
        goto L4
    L8:
        if (r4 == 2816) goto L16;
        if (r4 == 2817) goto L16;
        if (r4 == 2819) goto L16;
        if (r4 == 2820) goto L16;
        r3.g(8);
        goto L17
    L19:
        if (this.a.isEmpty() == false) goto L23;
        long r1 = 0;
    L21:
        r13.a = r1;
        return;
    L23:
        this.b = 3;
        r1 = ((a) this.a.get(0)).b;
        goto L21
    }

    public int a(j8 r9, qh r10, List r11) {
        int r0 = this.b;
        long r1 = 0;
        if (r0 == 0) goto L14;
        if (r0 != 1) goto L6;
        a(r9, r10);
    L21:
        return 1;
    L6:
        if (r0 != 2) goto L8;
        b(r9, r10);
        goto L21
    L8:
        if (r0 != 3) goto L11;
        a(r9, r11);
        r10.a = 0;
        goto L21
    L11:
        throw new IllegalStateException();
    L14:
        long r4 = r9.a();
        if (r4 != (-1)) goto L17;
    L20:
        r10.a = r1;
        this.b = 1;
        goto L21
    L17:
        if (r4 < 8) goto L20;
        r1 = r4 - 8;
        goto L20
    }

    public void a() {
        this.a.clear();
        this.b = 0;
    }
}
