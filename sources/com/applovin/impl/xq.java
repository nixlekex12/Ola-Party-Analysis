package com.applovin.impl;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public interface xq {

    public static final class a {
        private final Handler a;
        private final xq b;

        public a(Handler r1, xq r2) {
            if (r2 == null) goto L5;
            Handler r3 = (Handler) a1.a(r1);
        L6:
            this.a = r3;
            this.b = r2;
            return;
        L5:
            r3 = null;
            goto L6
        }

        private /* synthetic */ void a(long r2, int r4) {
            ((xq) yp.a(this.b)).a(r2, r4);
        }

        public static /* synthetic */ void a(a r0, Object r1, long r2) {
            r0.a(r1, r2);
        }

        private /* synthetic */ void a(yq r2) {
            ((xq) yp.a(this.b)).a(r2);
        }

        private /* synthetic */ void a(Exception r2) {
            ((xq) yp.a(this.b)).b(r2);
        }

        private /* synthetic */ void a(Object r2, long r3) {
            ((xq) yp.a(this.b)).a(r2, r3);
        }

        private /* synthetic */ void b(int r2, long r3) {
            ((xq) yp.a(this.b)).a(r2, r3);
        }

        private /* synthetic */ void b(d9 r2, o5 r3) {
            ((xq) yp.a(this.b)).a(r2);
            ((xq) yp.a(this.b)).a(r2, r3);
        }

        public static /* synthetic */ void b(a r0, l5 r1) {
            r0.d(r1);
        }

        private /* synthetic */ void b(String r2) {
            ((xq) yp.a(this.b)).a(r2);
        }

        private /* synthetic */ void b(String r8, long r9, long r11) {
            ((xq) yp.a(this.b)).b(r8, r9, r11);
        }

        private /* synthetic */ void c(l5 r2) {
            r2.a();
            ((xq) yp.a(this.b)).b(r2);
        }

        public static /* synthetic */ void c(a r0, yq r1) {
            r0.a(r1);
        }

        private /* synthetic */ void d(l5 r2) {
            ((xq) yp.a(this.b)).d(r2);
        }

        public static /* synthetic */ void d(a r0, Exception r1) {
            r0.a(r1);
        }

        public static /* synthetic */ void e(a r0, l5 r1) {
            r0.c(r1);
        }

        public static /* synthetic */ void f(a r0, String r1, long r2, long r4) {
            r0.b(r1, r2, r4);
        }

        public static /* synthetic */ void g(a r0, d9 r1, o5 r2) {
            r0.b(r1, r2);
        }

        public static /* synthetic */ void h(a r0, String r1) {
            r0.b(r1);
        }

        public static /* synthetic */ void i(a r0, int r1, long r2) {
            r0.b(r1, r2);
        }

        public static /* synthetic */ void j(a r0, long r1, int r3) {
            r0.a(r1, r3);
        }

        public void a(final int r3, final long r4) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new fa0(this, r3, r4));
            return;
        }

        public void a(final d9 r3, final o5 r4) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new na0(this, r3, r4));
            return;
        }

        public void a(final l5 r3) {
            r3.a();
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new oa0(this, r3));
            return;
        }

        public void a(final Object r5) {
            if (this.a == null) goto L6;
            final long r0 = SystemClock.elapsedRealtime();
            this.a.post(new ma0(this, r5, r0));
            return;
        }

        public void a(final String r3) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new ha0(this, r3));
            return;
        }

        public void a(final String r10, final long r11, final long r13) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new ja0(this, r10, r11, r13));
            return;
        }

        public void b(final long r3, final int r5) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new ga0(this, r3, r5));
            return;
        }

        public void b(final l5 r3) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new la0(this, r3));
            return;
        }

        public void b(final yq r3) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new ia0(this, r3));
            return;
        }

        public void b(final Exception r3) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new ka0(this, r3));
            return;
        }
    }

    void a(int r1, long r2);

    void a(long r1, int r3);

    void a(d9 r1);

    void a(d9 r1, o5 r2);

    void a(yq r1);

    void a(Object r1, long r2);

    void a(String r1);

    void b(l5 r1);

    void b(Exception r1);

    void b(String r1, long r2, long r4);

    void d(l5 r1);
}
