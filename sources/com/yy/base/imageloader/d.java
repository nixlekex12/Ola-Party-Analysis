package com.yy.base.imageloader;

import android.graphics.Bitmap;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static d c;
    private static d d;
    private a a;
    private b b;

    public static class a {
        public static final a d = null;
        public static final a e = null;
        public static final a f = null;
        public static final a g = null;
        public static final a h = null;
        private float a;
        private int b;
        private int c;

        static {
            d = new a(1.0f);
            e = new a(0.7f);
            f = new a(0.5f);
            g = new a(0.3f);
            h = new a(0.1f);
        }

        public a(float r1) {
            this.a = r1;
        }

        public a(int r1, int r2) {
            this.b = r1;
            this.c = r2;
        }

        public int a() {
            int r0 = this.c;
            if (r0 <= 0) goto L10;
            return r0;
        L10:
            this.c = (int) (w0.g(com.yy.base.g.b) * this.a);     // Catch: Exception -> L7
        L9:
            return this.c;
        L7:
            this.c = 300;
            goto L9
        }

        public int b() {
            int r0 = this.b;
            if (r0 <= 0) goto L10;
            return r0;
        L10:
            this.b = (int) (w0.j(com.yy.base.g.b) * this.a);     // Catch: Exception -> L7
        L9:
            return this.b;
        L7:
            this.b = 300;
            goto L9
        }
    }

    public static class b {
        public static final b b = null;
        public static final b c = null;
        private Bitmap.Config a;

        static {
            b = new b(Bitmap.Config.RGB_565);
            c = new b(Bitmap.Config.ARGB_8888);
        }

        public b(Bitmap.Config r1) {
            this.a = r1;
        }

        public Bitmap.Config a() {
            return this.a;
        }
    }

    public d(int r2, int r3) {
        this.a = a.g;
        this.b = b.b;
        this.a = new a(r2, r3);
    }

    public d(a r2, b r3) {
        this.a = a.g;
        b r0 = b.b;
        this.a = r2;
        this.b = r3;
    }

    public static synchronized d a() {
        monitor-enter(d.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        c = new d(a.g, b.b);     // Catch: Throwable -> L10
    L7:
        d r1 = c;     // Catch: Throwable -> L10
        monitor-exit(d.class);
        return r1;
    }

    public static synchronized d b() {
        monitor-enter(d.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (d != null) goto L7;
        d = new d(a.d, b.b);     // Catch: Throwable -> L10
    L7:
        d r1 = d;     // Catch: Throwable -> L10
        monitor-exit(d.class);
        return r1;
    }

    public a c() {
        return this.a;
    }

    public b d() {
        return this.b;
    }
}
