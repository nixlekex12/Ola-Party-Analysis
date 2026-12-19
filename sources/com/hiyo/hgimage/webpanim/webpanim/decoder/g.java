package com.hiyo.hgimage.webpanim.webpanim.decoder;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;
import com.hiyo.hgimage.webpanim.webpanim.WebpHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class g implements com.bumptech.glide.load.g<InputStream, k> {
    public static final com.bumptech.glide.load.e<Boolean> c = null;
    private final com.bumptech.glide.load.g<ByteBuffer, k> a;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b b;

    static {
        c = com.bumptech.glide.load.e.f("com.yy.base.imageloader.webpanim.decoder.StreamWebpDecoder.DisableAnimation", Boolean.FALSE);
    }

    public g(com.bumptech.glide.load.g<ByteBuffer, k> r1, com.bumptech.glide.load.engine.bitmap_recycle.b r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull InputStream r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ t<k> b(@NonNull InputStream r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public t<k> c(@NonNull InputStream r7, int r8, int r9, @NonNull com.bumptech.glide.load.f r10, @Nullable com.bumptech.glide.load.engine.g.b r11) throws IOException {
        byte[] r12 = h.b(r7);
        if (r12 != null) goto L6;
        return null;
    L6:
        ByteBuffer r1 = ByteBuffer.wrap(r12);
        return this.a.b(r1, r8, r9, r10, r11);
    }

    public boolean d(@NonNull InputStream r2, @NonNull com.bumptech.glide.load.f r3) throws IOException {
        if (((Boolean) r3.c(c)).booleanValue() == false) goto L7;
        return false;
    L7:
        return WebpHeaderParser.e(WebpHeaderParser.b(r2, this.b));
    }
}
