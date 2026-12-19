package com.hiyo.hgimage.webpanim.webpanim.decoder;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.LruCache;
import com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.yy.base.imageloader.webpanim.WebPFrame;
import com.yy.base.imageloader.webpanim.WebPImage;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class i implements GifDecoder {
    private ByteBuffer a;
    private WebPImage b;
    private final GifDecoder.a c;
    private int d;
    private final int[] e;
    private final com.yy.base.imageloader.webpanim.c[] f;
    private int g;
    private int h;
    private int i;
    private final Paint j;
    private Bitmap.Config k;
    private final LruCache<Integer, Bitmap> l;

    class a extends LruCache<Integer, Bitmap> {
        final /* synthetic */ i a;

        a(i r1, int r2) {
            this.a = r1;
            super(r2);
        }

        protected void a(boolean r1, Integer r2, Bitmap r3, Bitmap r4) {
            if (r3 == null) goto L5;
            i.h(this.a).c(r3);
            return;
        }

        @Override // android.util.LruCache
        protected /* bridge */ /* synthetic */ void entryRemoved(boolean r1, Integer r2, Bitmap r3, Bitmap r4) {
            a(r1, r2, r3, r4);
        }
    }

    public i(GifDecoder.a r4, WebPImage r5, ByteBuffer r6, int r7) {
        this.d = -1;
        this.k = Bitmap.Config.ARGB_8888;
        this.c = r4;
        this.b = r5;
        this.e = r5.getFrameDurations();
        this.f = new com.yy.base.imageloader.webpanim.c[r5.getFrameCount()];
        int r8 = 0;
    L4:
        if (r8 >= this.b.getFrameCount()) goto L6;
        this.f[r8] = com.yy.base.imageloader.webpanim.c.a(this.b.getFrame(r8), this.b.getFrameInfo(r8).a);
        com.bumptech.glide.util.m.u("WebpDecoder", 3);
        r8 = r8 + 1;
        goto L4
    L6:
        Paint r9 = new Paint();
        this.j = r9;
        r9.setColor(0);
        r9.setStyle(Paint.Style.FILL);
        r9.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.l = new a(this, 5);
        r(new com.bumptech.glide.load.resource.gif.gifdecoder.b(), r6, r7);
    }

    static /* synthetic */ GifDecoder.a h(i r0) {
        return r0.c;
    }

    private void i(int r5, Bitmap r6) {
        this.l.remove(Integer.valueOf(r5));
        Bitmap r0 = this.c.b(r6.getWidth(), r6.getHeight(), r6.getConfig());
        r0.eraseColor(0);
        new Canvas(r0).drawBitmap(r6, 0.0f, 0.0f, null);
        this.l.put(Integer.valueOf(r5), r0);
    }

    private void j() {
        if (RuntimeContextKt.g() == true) goto L5;
        return;
    L5:
        if (this.b == null) goto L8;
        return;
    L8:
        throw new RuntimeException("Webp动画已经被清理，不能继续使用该Drawable请检查");
    }

    private void k(Canvas r10, com.yy.base.imageloader.webpanim.c r11) {
        int r0 = r11.b;
        int r1 = this.g;
        int r2 = r11.c;
        r10.drawRect(r0 / r1, r2 / r1, (r0 + r11.d) / r1, (r2 + r11.e) / r1, this.j);
    }

    private boolean n(com.yy.base.imageloader.webpanim.c r4) {
        j();
        WebPImage r0 = this.b;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r4.b == 0) goto L8;
        return false;
    L8:
        if (r4.c == 0) goto L10;
        return false;
    L10:
        if (r4.d == r0.getWidth()) goto L12;
        return false;
    L12:
        if (r4.e != this.b.getHeight()) goto L18;
        return true;
    L18:
        return false;
    }

    private boolean o(int r4) {
        if (r4 != 0) goto L5;
        return true;
    L5:
        com.yy.base.imageloader.webpanim.c[] r1 = this.f;
        com.yy.base.imageloader.webpanim.c r2 = r1[r4];
        com.yy.base.imageloader.webpanim.c r5 = r1[r4 - 1];
        if (r2.g == true) goto L11;
        if (n(r2) == false) goto L11;
        return true;
    L11:
        if (r5.h == true) goto L13;
    L15:
        return false;
    L13:
        if (n(r5) == false) goto L15;
        return true;
    }

    private int p(int r5, Canvas r6) {
    L2:
        if (r5 < 0) goto L23;
        com.yy.base.imageloader.webpanim.c r0 = this.f[r5];
        if (r0.h == true) goto L6;
    L10:
        Bitmap r1 = this.l.get(Integer.valueOf(r5));
        if (r1 == null) goto L20;
        if (r1.isRecycled() == true) goto L20;
        r6.drawBitmap(r1, 0.0f, 0.0f, null);
        if (r0.h == false) goto L18;
        k(r6, r0);
    L18:
        return r5 + 1;
    L20:
        if (o(r5) == true) goto L21;
        r5 = r5 - 1;
        goto L2
    L21:
        return r5;
    L6:
        if (n(r0) == false) goto L10;
        return r5 + 1;
    L23:
        return 0;
    }

    private void q(int r8, Canvas r9) {
        com.yy.base.imageloader.webpanim.c r0 = this.f[r8];
        int r1 = r0.d;
        int r2 = this.g;
        int r3 = r1 / r2;
        int r4 = r0.e / r2;
        int r5 = r0.b / r2;
        int r6 = r0.c / r2;
        WebPFrame r7 = null;
        WebPFrame r10 = this.b.getFrame(r8);     // Catch: Throwable -> L9 Exception -> L13
        Bitmap r11 = this.c.b(r3, r4, this.k);     // Catch: Throwable -> L6 Exception -> L8
        r11.eraseColor(0);     // Catch: Throwable -> L6 Exception -> L8
        r10.renderFrame(r3, r4, r11);     // Catch: Throwable -> L6 Exception -> L8
        r9.drawBitmap(r11, r5, r6, null);     // Catch: Throwable -> L6 Exception -> L8
        this.c.c(r11);     // Catch: Throwable -> L6 Exception -> L8
        r10.dispose();
        return;
    L8:
        r7 = r10;
    L6:
        th = th;
        r7 = r10;
    L10:
        if (r7 == null) goto L12;
        r7.dispose();
    L12:
        throw th;
    L9:
        th = th;
    L14:
        if (r7 == null) goto L22;
        r7.dispose();
        return;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public int a() {
        if (this.e.length == 0) goto L9;
        int r0 = this.d;
        if (r0 >= 0) goto L8;
        return 0;
    L8:
        return l(r0);
    L9:
        return 0;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public void advance() {
        this.d = (this.d + 1) % f();
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public void b(Bitmap.Config r4) {
        if (r4 != Bitmap.Config.ARGB_8888) goto L7;
        this.k = r4;
        return;
    L7:
        throw new IllegalArgumentException("Unsupported format: " + r4 + ", must be one of " + Bitmap.Config.ARGB_8888);
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public void c() {
        this.d = -1;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public void clear() {
        this.b.dispose();
        this.b = null;
        this.l.evictAll();
        this.a = null;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public int d() {
        return this.d;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public int e() {
        j();
        WebPImage r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getSizeInBytes();
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public int f() {
        j();
        WebPImage r0 = this.b;
        if (r0 != null) goto L7;
        return 1;
    L7:
        return r0.getFrameCount();
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public int g() {
        if (m() != 0) goto L7;
        return 0;
    L7:
        return m() + 1;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public ByteBuffer getData() {
        return this.a;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder
    public Bitmap getNextFrame() {
        int r0 = d();
        Bitmap r1 = this.c.b(this.i, this.h, Bitmap.Config.ARGB_8888);
        Canvas r2 = new Canvas(r1);
        r2.drawColor(0, PorterDuff.Mode.SRC);
        if (o(r0) == true) goto L5;
        int r3 = p(r0 - 1, r2);
    L6:
        com.bumptech.glide.util.m.u("WebpDecoder", 3);
    L7:
        if (r3 >= r0) goto L15;
        com.yy.base.imageloader.webpanim.c r6 = this.f[r3];
        if (r6.g == true) goto L11;
        k(r2, r6);
    L11:
        q(r3, r2);
        if (r6.h == false) goto L14;
        k(r2, r6);
    L14:
        r3 = r3 + 1;
        goto L7
    L15:
        com.yy.base.imageloader.webpanim.c r4 = this.f[r0];
        if (r4.g == true) goto L18;
        k(r2, r4);
    L18:
        q(r0, r2);
        com.bumptech.glide.util.m.u("WebpDecoder", 3);
        i(r0, r1);
        return r1;
    L5:
        r3 = r0;
        goto L6
    }

    public int l(int r3) {
        if (r3 < 0) goto L6;
        int[] r0 = this.e;
        if (r3 >= r0.length) goto L6;
        return r0[r3];
    L6:
        return -1;
    }

    public int m() {
        j();
        WebPImage r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getLoopCount();
    }

    public void r(com.bumptech.glide.load.resource.gif.gifdecoder.b r2, ByteBuffer r3, int r4) {
        if (r4 <= 0) goto L8;
        int r5 = Integer.highestOneBit(r4);
        ByteBuffer r6 = r3.asReadOnlyBuffer();
        this.a = r6;
        r6.position(0);
        this.g = r5;
        j();
        WebPImage r7 = this.b;
        if (r7 == null) goto L9;
        this.i = r7.getWidth() / r5;
        this.h = this.b.getHeight() / r5;
        return;
    L9:
        return;
    L8:
        throw new IllegalArgumentException("Sample size must be >=0, not: " + r4);
    }
}
