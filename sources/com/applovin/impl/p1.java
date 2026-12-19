package com.applovin.impl;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public interface p1 {

    public static final class a {
        private final Handler a;
        private final p1 b;

        public a(Handler r1, p1 r2) {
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

        private /* synthetic */ void a(int r8, long r9, long r11) {
            ((p1) yp.a(this.b)).b(r8, r9, r11);
        }

        private /* synthetic */ void a(long r2) {
            ((p1) yp.a(this.b)).a(r2);
        }

        public static /* synthetic */ void a(a r0, l5 r1) {
            r0.d(r1);
        }

        private /* synthetic */ void a(boolean r2) {
            ((p1) yp.a(this.b)).a(r2);
        }

        private /* synthetic */ void b(d9 r2, o5 r3) {
            ((p1) yp.a(this.b)).b(r2);
            ((p1) yp.a(this.b)).b(r2, r3);
        }

        public static /* synthetic */ void b(a r0, Exception r1) {
            r0.c(r1);
        }

        private /* synthetic */ void b(String r2) {
            ((p1) yp.a(this.b)).b(r2);
        }

        private /* synthetic */ void b(String r8, long r9, long r11) {
            ((p1) yp.a(this.b)).a(r8, r9, r11);
        }

        private /* synthetic */ void c(l5 r2) {
            r2.a();
            ((p1) yp.a(this.b)).c(r2);
        }

        public static /* synthetic */ void c(a r0, String r1, long r2, long r4) {
            r0.b(r1, r2, r4);
        }

        private /* synthetic */ void c(Exception r2) {
            ((p1) yp.a(this.b)).c(r2);
        }

        private /* synthetic */ void d(l5 r2) {
            ((p1) yp.a(this.b)).a(r2);
        }

        public static /* synthetic */ void d(a r0, long r1) {
            r0.a(r1);
        }

        private /* synthetic */ void d(Exception r2) {
            ((p1) yp.a(this.b)).a(r2);
        }

        public static /* synthetic */ void e(a r0, l5 r1) {
            r0.c(r1);
        }

        public static /* synthetic */ void f(a r0, Exception r1) {
            r0.d(r1);
        }

        public static /* synthetic */ void g(a r0, int r1, long r2, long r4) {
            r0.a(r1, r2, r4);
        }

        public static /* synthetic */ void h(a r0, d9 r1, o5 r2) {
            r0.b(r1, r2);
        }

        public static /* synthetic */ void i(a r0, boolean r1) {
            r0.a(r1);
        }

        public static /* synthetic */ void j(a r0, String r1) {
            r0.b(r1);
        }

        public void a(final d9 r3, final o5 r4) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new g20(this, r3, r4));
            return;
        }

        public void a(final l5 r3) {
            r3.a();
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new k20(this, r3));
            return;
        }

        public void a(final Exception r3) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new d20(this, r3));
            return;
        }

        public void a(final String r3) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new i20(this, r3));
            return;
        }

        public void a(final String r10, final long r11, final long r13) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new l20(this, r10, r11, r13));
            return;
        }

        public void b(final int r10, final long r11, final long r13) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new c20(this, r10, r11, r13));
            return;
        }

        public void b(final long r3) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new h20(this, r3));
            return;
        }

        public void b(final l5 r3) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new j20(this, r3));
            return;
        }

        public void b(final Exception r3) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new e20(this, r3));
            return;
        }

        public void b(final boolean r3) {
            Handler r0 = this.a;
            if (r0 == null) goto L6;
            r0.post(new f20(this, r3));
            return;
        }
    }

    void a(long r1);

    void a(l5 r1);

    void a(Exception r1);

    void a(String r1, long r2, long r4);

    void a(boolean r1);

    void b(int r1, long r2, long r4);

    void b(d9 r1);

    void b(d9 r1, o5 r2);

    void b(String r1);

    void c(l5 r1);

    void c(Exception r1);
}
