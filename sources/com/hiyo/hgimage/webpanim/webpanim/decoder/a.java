package com.hiyo.hgimage.webpanim.webpanim.decoder;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.t;
import com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser;
import com.yy.base.imageloader.webpanim.WebPImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final com.bumptech.glide.load.e<Boolean> d = null;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b a;
    private final com.bumptech.glide.load.engine.bitmap_recycle.d b;
    private final com.bumptech.glide.load.resource.gif.b c;

    static {
        d = com.bumptech.glide.load.e.f("com.yy.base.imageloader.webpanim.decoder.AnimatedWebpBitmapDecoder.DisableBitmap", Boolean.FALSE);
    }

    public a(com.bumptech.glide.load.engine.bitmap_recycle.b r2, com.bumptech.glide.load.engine.bitmap_recycle.d r3) {
        this.a = r2;
        this.b = r3;
        this.c = new com.bumptech.glide.load.resource.gif.b(r3, r2);
    }

    public t<Bitmap> a(InputStream r7, int r8, int r9, com.bumptech.glide.load.f r10, com.bumptech.glide.load.engine.g.b r11) throws IOException {
        byte[] r12 = h.b(r7);
        if (r12 != null) goto L7;
        return null;
    L7:
        return b(ByteBuffer.wrap(r12), r8, r9, r10, r11);
    }

    public t<Bitmap> b(ByteBuffer r3, int r4, int r5, com.bumptech.glide.load.f r6, com.bumptech.glide.load.engine.g.b r7) throws IOException {
        int r8 = r3.remaining();
        byte[] r0 = new byte[r8];
        r3.get(r0, 0, r8);
        WebPImage r9 = WebPImage.create(r0);
        int r10 = h.a(r9.getWidth(), r9.getHeight(), r4, r5);
        i r11 = new i(this.c, r9, r3, r10);
        r11.advance();     // Catch: Throwable -> L9
        Bitmap r12 = r11.getNextFrame();     // Catch: Throwable -> L9
        if (r7 == null) goto L6;
        r7.a(ImageHeaderParser.ImageType.ANIMATED_WEBP);     // Catch: Throwable -> L9
    L6:
        com.bumptech.glide.load.resource.bitmap.d r13 = com.bumptech.glide.load.resource.bitmap.d.d(r12, this.b);     // Catch: Throwable -> L9
        r11.clear();
        return r13;
    L9:
        th = move-exception;
        r11.clear();
        throw th;
    }

    public boolean c(InputStream r2, @NonNull com.bumptech.glide.load.f r3) throws IOException {
        if (((Boolean) r3.c(d)).booleanValue() == false) goto L7;
        return false;
    L7:
        return WebpHeaderParser.e(WebpHeaderParser.b(r2, this.a));
    }

    public boolean d(ByteBuffer r2, @NonNull com.bumptech.glide.load.f r3) throws IOException {
        if (((Boolean) r3.c(d)).booleanValue() == false) goto L7;
        return false;
    L7:
        return WebpHeaderParser.e(WebpHeaderParser.c(r2));
    }
}
