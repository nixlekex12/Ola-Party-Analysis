package com.bumptech.glide.load.resource.gif;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.util.m;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class j implements com.bumptech.glide.load.g<InputStream, c> {
    private final List<ImageHeaderParser> a;
    private final com.bumptech.glide.load.g<ByteBuffer, c> b;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b c;

    public j(List<ImageHeaderParser> r1, com.bumptech.glide.load.g<ByteBuffer, c> r2, com.bumptech.glide.load.engine.bitmap_recycle.b r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private static byte[] e(InputStream r4) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(16384);
        byte[] r1 = new byte[16384];     // Catch: IOException -> L10
    L4:
        int r2 = r4.read(r1);     // Catch: IOException -> L10
        if (r2 == (-1)) goto L7;
        r0.write(r1, 0, r2);     // Catch: IOException -> L10
        goto L4
    L7:
        r0.flush();     // Catch: IOException -> L10
        return r0.toByteArray();
    L10:
        e = move-exception;
        if (m.u("StreamGifDecoder", 5) == false) goto L19;
        Log.w("StreamGifDecoder", "Error reading data from stream", e);
        return null;
    L19:
        return null;
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull InputStream r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ t<c> b(@NonNull InputStream r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public t<c> c(@NonNull InputStream r7, int r8, int r9, @NonNull com.bumptech.glide.load.f r10, @Nullable com.bumptech.glide.load.engine.g.b r11) throws IOException {
        byte[] r12 = e(r7);
        if (r12 != null) goto L6;
        return null;
    L6:
        ByteBuffer r1 = ByteBuffer.wrap(r12);
        return this.b.b(r1, r8, r9, r10, r11);
    }

    public boolean d(@NonNull InputStream r2, @NonNull com.bumptech.glide.load.f r3) throws IOException {
        if (((Boolean) r3.c(i.b)).booleanValue() == false) goto L5;
    L7:
        return false;
    L5:
        if (com.bumptech.glide.load.b.f(this.a, r2, this.c) != ImageHeaderParser.ImageType.GIF) goto L7;
        return true;
    }
}
