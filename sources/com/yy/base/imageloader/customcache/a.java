package com.yy.base.imageloader.customcache;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private com.yy.base.cache.lru.a<String, c> a;
    private int b;

    /* JADX INFO: renamed from: com.yy.base.imageloader.customcache.a$a, reason: collision with other inner class name */
    class C0808a extends com.yy.base.cache.lru.a<String, c> {
        final /* synthetic */ a i;

        C0808a(a r1, int r2, float r3) {
            this.i = r1;
            super(r2, r3);
        }

        @Override // com.yy.base.cache.lru.a
        protected /* bridge */ /* synthetic */ int d(c r1) {
            return q(r1);
        }

        protected int q(c r1) {
            return r1.b();
        }
    }

    public static class b {
        public static final int c = 0;
        private int a;
        private int b;

        static {
            c = 15360;
        }

        public b() {
            this.a = 10240;
            this.b = c;
            b(0.1f);
        }

        static /* bridge */ /* synthetic */ int a(b r0) {
            return r0.a;
        }

        public void b(float r3) {
            if (r3 < 0.05f) goto L9;
            if (r3 > 0.8f) goto L9;
            this.a = Math.min(Math.round((r3 * Runtime.getRuntime().maxMemory()) / 1024.0f), this.b);
            return;
        L9:
            throw new IllegalArgumentException("setMemCacheSizePercent - percent must be between 0.05 and 0.8 (inclusive)");
        }
    }

    public static class c {
        private int a;
        private BitmapDrawable b;

        c(BitmapDrawable r4) {
            this.b = r4;
            int r5 = a.a(r4);
            this.a = r5;
            if (r5 <= 0) goto L6;
            this.a = Math.max(1, (int) Math.ceil(r5 / 1024.0f));
            return;
        }

        public BitmapDrawable a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }
    }

    public a(Context r2) {
        this(r2, new b());
    }

    public a(Context r1, b r2) {
        this.b = b.a(r2);
        g();
    }

    static /* bridge */ /* synthetic */ int a(BitmapDrawable r0) {
        return f(r0);
    }

    private static int f(BitmapDrawable r1) {
        Bitmap r2 = r1.getBitmap();
        if (r2 != null) goto L5;
        return 0;
    L5:
        if (r2.isRecycled() == false) goto L8;
        return 0;
    L8:
        return r2.getByteCount();
    }

    private void g() {
        this.a = new C0808a(this, this.b, 0.5f);
    }

    public void b(String r3, BitmapDrawable r4) {
        if (r3 == null) goto L17;
        if (r4 == null) goto L19;
        c r0 = new c(r4);     // Catch: Exception -> L12
        if (r0.b() > 0) goto L8;
        return;
    L8:
        com.yy.base.cache.lru.a<String, c> r5 = this.a;     // Catch: Exception -> L12
        if (r5 == null) goto L18;
        r5.h(r3, r0);     // Catch: Exception -> L12
        return;
    L18:
        return;
    L12:
        e = move-exception;
        m.c("ImageCache", "addBitmapToCache error", e, new Object[0]);
        return;
    L19:
        return;
    }

    public void c() {
        Object r0 = "0";
    L13:
        StringBuilder r4 = new StringBuilder();
        r4.append("error:");
        com.yy.base.cache.lru.a<String, c> r1 = this.a;
        if (r1 == null) goto L16;
        r0 = Integer.valueOf(r1.n());
    L16:
        r4.append(r0);
        m.l("ImageCache", r4.toString(), new Object[0]);
        return;
    L17:
        StringBuilder r5 = new StringBuilder();
        r5.append("error:");
        com.yy.base.cache.lru.a<String, c> r2 = this.a;
        if (r2 == null) goto L20;
        r0 = Integer.valueOf(r2.n());
    L20:
        r5.append(r0);
        m.l("ImageCache", r5.toString(), new Object[0]);
        return;
    L9:
        StringBuilder r6 = new StringBuilder();
        r6.append("error:");
        com.yy.base.cache.lru.a<String, c> r3 = this.a;
        if (r3 == null) goto L12;
        r0 = Integer.valueOf(r3.n());
    L12:
        r6.append(r0);
        m.l("ImageCache", r6.toString(), new Object[0]);
        return;
    L4:
        if (this.a.n() <= 12288) goto L7;
        com.yy.base.cache.lru.a<String, c> r7 = this.a;     // Catch: NoSuchMethodError -> L9 IllegalAccessError -> L13 IllegalStateException -> L17
        int r8 = r7.n() / 2;     // Catch: NoSuchMethodError -> L9 IllegalAccessError -> L13 IllegalStateException -> L17
    L6:
        r7.p(r8);     // Catch: NoSuchMethodError -> L9 IllegalAccessError -> L13 IllegalStateException -> L17
    L24:
        return;
    L7:
        r7 = this.a;     // Catch: NoSuchMethodError -> L9 IllegalAccessError -> L13 IllegalStateException -> L17
        r8 = r7.n() / 3;     // Catch: NoSuchMethodError -> L9 IllegalAccessError -> L13 IllegalStateException -> L17
        goto L6
    }

    public void d() {
        this.a.a();     // Catch: Exception -> L4
        return;
    L4:
        m.d("ImageCache", "cleanMemCache error:" + this.a.n(), new Object[0]);
    }

    public BitmapDrawable e(String r4) {
        com.yy.base.cache.lru.a<String, c> r0 = this.a;
        if (r0 == null) goto L5;
        c r1 = r0.c(r4);
    L6:
        if (r1 == null) goto L15;
        BitmapDrawable r2 = r1.a();
        if (r2 == null) goto L15;
        if (r2.getBitmap() != null) goto L12;
    L14:
        h(r4);
        goto L15
    L12:
        if (r2.getBitmap().isRecycled() == true) goto L14;
        return r2;
    L15:
        return null;
    L5:
        r1 = null;
        goto L6
    }

    public void h(String r2) {
        com.yy.base.cache.lru.a<String, c> r0 = this.a;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r0.i(r2);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }
}
