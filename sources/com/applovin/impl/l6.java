package com.applovin.impl;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class l6 implements ep.c {
    private final int a;
    private final List b;

    public l6(int r2) {
        this(r2, ab.h());
    }

    public l6(int r1, List r2) {
        this.a = r1;
        this.b = r2;
    }

    private jj a(ep.b r2) {
        return new jj(c(r2));
    }

    private boolean a(int r2) {
        if ((r2 & this.a) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private wp b(ep.b r2) {
        return new wp(c(r2));
    }

    private List c(ep.b r13) {
        if (a(32) == true) goto L5;
        yg r0 = new yg(r13.d);
        List r14 = this.b;
    L8:
        if (r0.a() <= 0) goto L29;
        int r1 = r0.w();
        int r2 = r0.w();
        int r3 = r0.d() + r2;
        if (r1 != 134) goto L28;
        r14 = new ArrayList();
        int r4 = r0.w() & 31;
        int r5 = 0;
    L12:
        if (r5 >= r4) goto L28;
        String r6 = r0.c(3);
        int r7 = r0.w();
        boolean r8 = true;
        if ((r7 & TJ.FLAG_FORCESSE3) == 0) goto L16;
        boolean r9 = true;
    L17:
        if (r9 == false) goto L19;
        int r10 = r7 & 63;
        String r11 = "application/cea-708";
    L20:
        byte r12 = (byte) r0.w();
        r0.g(1);
        List r15 = null;
        if (r9 == false) goto L27;
        if ((r12 & 64) != 0) goto L26;
        r8 = false;
    L26:
        r15 = m3.a(r8);
    L27:
        r14.add(new d9.b().f(r11).e(r6).a(r10).a(r15).a());
        r5 = r5 + 1;
        goto L12
    L19:
        r11 = "application/cea-608";
        r10 = 1;
        goto L20
    L16:
        r9 = false;
    L28:
        r0.f(r3);
        goto L8
    L29:
        return r14;
    L5:
        return this.b;
    }

    @Override // com.applovin.impl.ep.c
    public SparseArray a() {
        return new SparseArray();
    }

    @Override // com.applovin.impl.ep.c
    public ep a(int r5, ep.b r6) {
        if (r5 == 2) goto L74;
        if (r5 == 3) goto L72;
        if (r5 == 4) goto L72;
        if (r5 == 21) goto L70;
        if (r5 == 27) goto L65;
        if (r5 == 36) goto L63;
        if (r5 == 89) goto L61;
        if (r5 == 138) goto L59;
        if (r5 == 172) goto L57;
        if (r5 == 257) goto L55;
        if (r5 == 129) goto L53;
        if (r5 == 130) goto L50;
        if (r5 == 134) goto L45;
        if (r5 == 135) goto L53;
        switch(r5) {
            case 15: goto L40;
            case 16: goto L38;
            case 17: goto L33;
            default: goto L31;
        };
    L31:
        return null;
    L33:
        if (a(2) == false) goto L36;
        return null;
    L36:
        return new fh(new wb(r6.b));
    L38:
        return new fh(new ea(b(r6)));
    L40:
        if (a(2) == false) goto L43;
        return null;
    L43:
        return new fh(new k0(false, r6.b));
    L45:
        if (a(16) == false) goto L48;
        return null;
    L48:
        return new dj(new bh("application/x-scte35"));
    L50:
        if (a(64) == true) goto L59;
        return null;
    L53:
        return new fh(new j(r6.b));
    L55:
        return new dj(new bh("application/vnd.dvb.ait"));
    L57:
        return new fh(new m(r6.b));
    L59:
        return new fh(new c7(r6.b));
    L61:
        return new fh(new k7(r6.c));
    L63:
        return new fh(new ga(a(r6)));
    L65:
        if (a(4) == false) goto L68;
        return null;
    L68:
        return new fh(new fa(a(r6), a(1), a(8)));
    L70:
        return new fh(new wa());
    L72:
        return new fh(new nf(r6.b));
    L74:
        return new fh(new da(b(r6)));
    }
}
