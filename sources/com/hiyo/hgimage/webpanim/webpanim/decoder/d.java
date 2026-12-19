package com.hiyo.hgimage.webpanim.webpanim.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.t;
import com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser;
import com.yy.base.imageloader.webpanim.WebPImage;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class d implements com.bumptech.glide.load.g<ByteBuffer, k> {
    public static final com.bumptech.glide.load.e<Boolean> d = null;
    private final Context a;
    private final com.bumptech.glide.load.engine.bitmap_recycle.d b;
    private final com.bumptech.glide.load.resource.gif.b c;

    static {
        d = com.bumptech.glide.load.e.f("com.bumptech.glide.integration.webp.decoder.ByteBufferWebpDecoder.DisableAnimation", Boolean.FALSE);
    }

    public d(Context r1, com.bumptech.glide.load.engine.bitmap_recycle.b r2, com.bumptech.glide.load.engine.bitmap_recycle.d r3) {
        this.a = r1.getApplicationContext();
        this.b = r3;
        this.c = new com.bumptech.glide.load.resource.gif.b(r3, r2);
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull ByteBuffer r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ t<k> b(@NonNull ByteBuffer r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public t<k> c(@NonNull ByteBuffer r10, int r11, int r12, @NonNull com.bumptech.glide.load.f r13, @Nullable com.bumptech.glide.load.engine.g.b r14) throws IOException {
        int r15 = r10.remaining();
        byte[] r0 = new byte[r15];
        r10.get(r0, 0, r15);
        WebPImage r16 = WebPImage.create(r0);
        int r1 = h.a(r16.getWidth(), r16.getHeight(), r11, r12);
        i r3 = new i(this.c, r16, r10, r1);
        r3.advance();
        Bitmap r8 = r3.getNextFrame();
        if (r8 != null) goto L6;
        return null;
    L6:
        com.bumptech.glide.load.resource.b r5 = com.bumptech.glide.load.resource.b.c();
        if (r14 == null) goto L10;
        r14.a(ImageHeaderParser.ImageType.ANIMATED_WEBP);
    L10:
        return new m(new k(this.a, r3, this.b, r5, r11, r12, r8));
    }

    public boolean d(@NonNull ByteBuffer r2, @NonNull com.bumptech.glide.load.f r3) throws IOException {
        if (((Boolean) r3.c(d)).booleanValue() == false) goto L7;
        return false;
    L7:
        return WebpHeaderParser.e(WebpHeaderParser.c(r2));
    }
}
