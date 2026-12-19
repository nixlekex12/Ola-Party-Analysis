package com.applovin.impl;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface y6 {

    public static class a {
        public final int a;
        public final wd.a b;
        private final CopyOnWriteArrayList c;

        /* JADX INFO: renamed from: com.applovin.impl.y6$a$a, reason: collision with other inner class name */
        private static final class C0151a {
            public Handler a;
            public y6 b;

            public C0151a(Handler r1, y6 r2) {
                this.a = r1;
                this.b = r2;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private a(CopyOnWriteArrayList r1, int r2, wd.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void a(a r0, y6 r1, Exception r2) {
            r0.a(r1, r2);
        }

        private /* synthetic */ void a(y6 r3) {
            r3.d(this.a, this.b);
        }

        private /* synthetic */ void a(y6 r3, int r4) {
            r3.e(this.a, this.b);
            r3.a(this.a, this.b, r4);
        }

        private /* synthetic */ void a(y6 r3, Exception r4) {
            r3.a(this.a, this.b, r4);
        }

        public static /* synthetic */ void b(a r0, y6 r1) {
            r0.d(r1);
        }

        private /* synthetic */ void b(y6 r3) {
            r3.a(this.a, this.b);
        }

        public static /* synthetic */ void c(a r0, y6 r1) {
            r0.b(r1);
        }

        private /* synthetic */ void c(y6 r3) {
            r3.c(this.a, this.b);
        }

        public static /* synthetic */ void d(a r0, y6 r1) {
            r0.a(r1);
        }

        private /* synthetic */ void d(y6 r3) {
            r3.b(this.a, this.b);
        }

        public static /* synthetic */ void e(a r0, y6 r1) {
            r0.c(r1);
        }

        public static /* synthetic */ void f(a r0, y6 r1, int r2) {
            r0.a(r1, r2);
        }

        public a a(int r3, wd.a r4) {
            return new a(this.c, r3, r4);
        }

        public void a() {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0151a r1 = (C0151a) r0.next();
            final y6 r2 = r1.b;
            yp.a(r1.a, new va0(this, r2));
            goto L4
        }

        public void a(final int r5) {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0151a r1 = (C0151a) r0.next();
            final y6 r2 = r1.b;
            yp.a(r1.a, new ua0(this, r2, r5));
            goto L4
        }

        public void a(Handler r3, y6 r4) {
            a1.a(r3);
            a1.a(r4);
            this.c.add(new C0151a(r3, r4));
        }

        public void a(final Exception r5) {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0151a r1 = (C0151a) r0.next();
            final y6 r2 = r1.b;
            yp.a(r1.a, new xa0(this, r2, r5));
            goto L4
        }

        public void b() {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0151a r1 = (C0151a) r0.next();
            final y6 r2 = r1.b;
            yp.a(r1.a, new ta0(this, r2));
            goto L4
        }

        public void c() {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0151a r1 = (C0151a) r0.next();
            final y6 r2 = r1.b;
            yp.a(r1.a, new sa0(this, r2));
            goto L4
        }

        public void d() {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            C0151a r1 = (C0151a) r0.next();
            final y6 r2 = r1.b;
            yp.a(r1.a, new wa0(this, r2));
            goto L4
        }

        public void e(y6 r4) {
            Iterator r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            C0151a r1 = (C0151a) r0.next();
            if (r1.b != r4) goto L4;
            this.c.remove(r1);
            goto L4
        }
    }

    void a(int r1, wd.a r2);

    void a(int r1, wd.a r2, int r3);

    void a(int r1, wd.a r2, Exception r3);

    void b(int r1, wd.a r2);

    void c(int r1, wd.a r2);

    void d(int r1, wd.a r2);

    void e(int r1, wd.a r2);
}
