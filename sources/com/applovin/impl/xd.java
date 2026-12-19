package com.applovin.impl;

import android.os.Handler;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface xd {

    public static class a {
        public final int a;
        public final wd.a b;
        private final CopyOnWriteArrayList c;
        private final long d;

        /* JADX INFO: renamed from: com.applovin.impl.xd$a$a, reason: collision with other inner class name */
        private static final class C0150a {
            public Handler a;
            public xd b;

            public C0150a(Handler r1, xd r2) {
                this.a = r1;
                this.b = r2;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0);
        }

        private a(CopyOnWriteArrayList r1, int r2, wd.a r3, long r4) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
            this.d = r4;
        }

        private long a(long r4) {
            long r5 = r2.b(r4);
            if (r5 != (-9223372036854775807L)) goto L6;
            return -9223372036854775807L;
        L6:
            return this.d + r5;
        }

        public static /* synthetic */ void a(a r0, xd r1, ic r2, pd r3) {
            r0.b(r1, r2, r3);
        }

        private /* synthetic */ void a(xd r3, ic r4, pd r5) {
            r3.a(this.a, this.b, r4, r5);
        }

        private /* synthetic */ void a(xd r8, ic r9, pd r10, IOException r11, boolean r12) {
            r8.a(this.a, this.b, r9, r10, r11, r12);
        }

        private /* synthetic */ void a(xd r3, pd r4) {
            r3.a(this.a, this.b, r4);
        }

        public static /* synthetic */ void b(a r0, xd r1, ic r2, pd r3) {
            r0.a(r1, r2, r3);
        }

        private /* synthetic */ void b(xd r3, ic r4, pd r5) {
            r3.c(this.a, this.b, r4, r5);
        }

        public static /* synthetic */ void c(a r0, xd r1, ic r2, pd r3, IOException r4, boolean r5) {
            r0.a(r1, r2, r3, r4, r5);
        }

        private /* synthetic */ void c(xd r3, ic r4, pd r5) {
            r3.b(this.a, this.b, r4, r5);
        }

        public static /* synthetic */ void d(a r0, xd r1, ic r2, pd r3) {
            r0.c(r1, r2, r3);
        }

        public static /* synthetic */ void e(a r0, xd r1, pd r2) {
            r0.a(r1, r2);
        }

        public a a(int r8, wd.a r9, long r10) {
            return new a(this.c, r8, r9, r10);
        }

        public void a(int r13, d9 r14, int r15, Object r16, long r17) {
            a(new pd(1, r13, r14, r15, r16, a(r17), -9223372036854775807L));
        }

        public void a(Handler r3, xd r4) {
            a1.a(r3);
            a1.a(r4);
            this.c.add(new C0150a(r3, r4));
        }

        public void a(ic r13, int r14, int r15, d9 r16, int r17, Object r18, long r19, long r21) {
            a(r13, new pd(r14, r15, r16, r17, r18, a(r19), a(r21)));
        }

        public void a(ic r13, int r14, int r15, d9 r16, int r17, Object r18, long r19, long r21, IOException r23, boolean r24) {
            a(r13, new pd(r14, r15, r16, r17, r18, a(r19), a(r21)), r23, r24);
        }

        public void a(final ic r5, final pd r6) {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0150a r1 = (C0150a) r0.next();
            final xd r2 = r1.b;
            yp.a(r1.a, new u90(this, r2, r5, r6));
            goto L4
        }

        public void a(final ic r11, final pd r12, final IOException r13, final boolean r14) {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0150a r1 = (C0150a) r0.next();
            final xd r4 = r1.b;
            yp.a(r1.a, new v90(this, r4, r11, r12, r13, r14));
            goto L4
        }

        public void a(final pd r5) {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0150a r1 = (C0150a) r0.next();
            final xd r2 = r1.b;
            yp.a(r1.a, new x90(this, r2, r5));
            goto L4
        }

        public void a(xd r4) {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            C0150a r1 = (C0150a) r0.next();
            if (r1.b != r4) goto L4;
            this.c.remove(r1);
            goto L4
        }

        public void b(ic r13, int r14, int r15, d9 r16, int r17, Object r18, long r19, long r21) {
            b(r13, new pd(r14, r15, r16, r17, r18, a(r19), a(r21)));
        }

        public void b(final ic r5, final pd r6) {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0150a r1 = (C0150a) r0.next();
            final xd r2 = r1.b;
            yp.a(r1.a, new w90(this, r2, r5, r6));
            goto L4
        }

        public void c(ic r13, int r14, int r15, d9 r16, int r17, Object r18, long r19, long r21) {
            c(r13, new pd(r14, r15, r16, r17, r18, a(r19), a(r21)));
        }

        public void c(final ic r5, final pd r6) {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0150a r1 = (C0150a) r0.next();
            final xd r2 = r1.b;
            yp.a(r1.a, new y90(this, r2, r5, r6));
            goto L4
        }
    }

    void a(int r1, wd.a r2, ic r3, pd r4);

    void a(int r1, wd.a r2, ic r3, pd r4, IOException r5, boolean r6);

    void a(int r1, wd.a r2, pd r3);

    void b(int r1, wd.a r2, ic r3, pd r4);

    void c(int r1, wd.a r2, ic r3, pd r4);
}
