package com.applovin.impl;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class gh extends bk {
    private final yg o;
    private final yg p;
    private final a q;
    private Inflater r;

    private static final class a {
        private final yg a;
        private final int[] b;
        private boolean c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;

        public a() {
            this.a = new yg();
            this.b = new int[256];
        }

        static /* synthetic */ void a(a r0, yg r1, int r2) {
            r0.c(r1, r2);
        }

        private void a(yg r4, int r5) {
            if (r5 >= 4) goto L5;
            return;
        L5:
            r4.g(3);
            if ((r4.w() & TJ.FLAG_FORCESSE3) == 0) goto L8;
            boolean r1 = true;
        L9:
            int r2 = r5 - 4;
            if (r1 == true) goto L12;
        L18:
            int r6 = this.a.d();
            int r0 = this.a.e();
            if (r6 >= r0) goto L23;
            if (r2 <= 0) goto L24;
            int r3 = Math.min(r2, r0 - r6);
            r4.a(this.a.c(), r6, r3);
            this.a.f(r6 + r3);
            return;
        L24:
            return;
        L23:
            return;
        L12:
            if (r2 >= 7) goto L14;
            return;
        L14:
            int r7 = r4.z();
            if (r7 >= 4) goto L17;
            return;
        L17:
            this.h = r4.C();
            this.i = r4.C();
            this.a.d(r7 - 4);
            r2 = r5 - 11;
            goto L18
        L8:
            r1 = false;
            goto L9
        }

        static /* synthetic */ void b(a r0, yg r1, int r2) {
            r0.a(r1, r2);
        }

        private void b(yg r2, int r3) {
            if (r3 >= 19) goto L5;
            return;
        L5:
            this.d = r2.C();
            this.e = r2.C();
            r2.g(11);
            this.f = r2.C();
            this.g = r2.C();
        }

        static /* synthetic */ void c(a r0, yg r1, int r2) {
            r0.b(r1, r2);
        }

        private void c(yg r20, int r21) {
            if ((r21 % 5) == 2) goto L5;
            return;
        L5:
            r20.g(2);
            Arrays.fill(this.b, 0);
            int r2 = r21 / 5;
            int r4 = 0;
        L6:
            if (r4 >= r2) goto L8;
            int r5 = r20.w();
            int r6 = r20.w();
            int r7 = r20.w();
            int r8 = r20.w();
            int r9 = r20.w();
            double r10 = r6;
            double r11 = r7 - 128;
            int r12 = (int) ((1.402d * r11) + r10);
            double r13 = r8 - 128;
            int[] r14 = this.b;
            int r15 = (r9 << 24) | (yp.a(r12, 0, 255) << 16);
            r14[r5] = ((yp.a((int) ((r10 - (0.34414d * r13)) - (r11 * 0.71414d)), 0, 255) << 8) | r15) | yp.a((int) (r10 + (r13 * 1.772d)), 0, 255);
            r4 = r4 + 1;
            goto L6
        L8:
            this.c = true;
        }

        public z4 a() {
            if (this.d != 0) goto L5;
            return null;
        L5:
            if (this.e != 0) goto L7;
            return null;
        L7:
            if (this.h != 0) goto L9;
            return null;
        L9:
            if (this.i != 0) goto L11;
            return null;
        L11:
            if (this.a.e() != 0) goto L13;
            return null;
        L13:
            if (this.a.d() == this.a.e()) goto L15;
            return null;
        L15:
            if (this.c == false) goto L49;
            this.a.f(0);
            int r0 = this.h * this.i;
            int[] r2 = new int[r0];
            int r3 = 0;
        L18:
            if (r3 >= r0) goto L35;
            int r4 = this.a.w();
            if (r4 != 0) goto L21;
            int r5 = this.a.w();
            if (r5 == 0) goto L18;
            if ((r5 & 64) != 0) goto L28;
            int r6 = r5 & 63;
        L30:
            if ((r5 & TJ.FLAG_FORCESSE3) != 0) goto L32;
            int r7 = 0;
        L33:
            int r8 = r6 + r3;
            Arrays.fill(r2, r3, r8, r7);
        L22:
            r3 = r8;
            goto L18
        L32:
            r7 = this.b[this.a.w()];
            goto L33
        L28:
            r6 = ((r5 & 63) << 8) | this.a.w();
            goto L30
        L21:
            r8 = r3 + 1;
            r2[r3] = this.b[r4];
            goto L22
        L35:
            return new z4.b().a(Bitmap.createBitmap(r2, this.h, this.i, Bitmap.Config.ARGB_8888)).b(this.f / this.d).b(0).a(this.g / this.e, 0).a(0).d(this.h / this.d).a(this.i / this.e).a();
        L49:
            return null;
        }

        public void b() {
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.a.d(0);
            this.c = false;
        }
    }

    public gh() {
        super("PgsDecoder");
        this.o = new yg();
        this.p = new yg();
        this.q = new a();
    }

    private static z4 a(yg r5, a r6) {
        int r0 = r5.e();
        int r1 = r5.w();
        int r2 = r5.C();
        int r3 = r5.d() + r2;
        z4 r4 = null;
        if (r3 <= r0) goto L7;
        r5.f(r0);
        return null;
    L7:
        if (r1 == 128) goto L13;
        switch(r1) {
            case 20: goto L12;
            case 21: goto L11;
            case 22: goto L10;
            default: goto L14;
        };
    L10:
        a.c(r6, r5, r2);
        goto L14
    L11:
        a.b(r6, r5, r2);
        goto L14
    L12:
        a.a(r6, r5, r2);
    L14:
        r5.f(r3);
        return r4;
    L13:
        r4 = r6.a();
        r6.b();
        goto L14
    }

    private void a(yg r3) {
        if (r3.a() > 0) goto L5;
        return;
    L5:
        if (r3.g() == 120) goto L7;
        return;
    L7:
        if (this.r != null) goto L10;
        this.r = new Inflater();
    L10:
        if (yp.a(r3, this.p, this.r) == false) goto L15;
        r3.a(this.p.c(), this.p.e());
        return;
    }

    @Override // com.applovin.impl.bk
    protected kl a(byte[] r1, int r2, boolean r3) {
        this.o.a(r1, r2);
        a(this.o);
        this.q.b();
        ArrayList r4 = new ArrayList();
    L4:
        if (this.o.a() < 3) goto L9;
        z4 r5 = a(this.o, this.q);
        if (r5 == null) goto L4;
        r4.add(r5);
        goto L4
    L9:
        return new hh(Collections.unmodifiableList(r4));
    }
}
