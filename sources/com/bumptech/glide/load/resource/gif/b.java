package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder;

/* JADX INFO: loaded from: classes.dex */
public final class b implements GifDecoder.a {
    private final com.bumptech.glide.load.engine.bitmap_recycle.d a;

    @Nullable
    private final com.bumptech.glide.load.engine.bitmap_recycle.b b;

    public b(com.bumptech.glide.load.engine.bitmap_recycle.d r1, @Nullable com.bumptech.glide.load.engine.bitmap_recycle.b r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder.a
    @NonNull
    public byte[] a(int r3) {
        com.bumptech.glide.load.engine.bitmap_recycle.b r0 = this.b;
        if (r0 != null) goto L7;
        return new byte[r3];
    L7:
        return (byte[]) r0.d(r3, byte[].class);
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder.a
    @NonNull
    public Bitmap b(int r2, int r3, @NonNull Bitmap.Config r4) {
        return this.a.e(r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder.a
    public void c(@NonNull Bitmap r2) {
        this.a.b(r2);
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder.a
    @NonNull
    public int[] d(int r3) {
        com.bumptech.glide.load.engine.bitmap_recycle.b r0 = this.b;
        if (r0 != null) goto L7;
        return new int[r3];
    L7:
        return (int[]) r0.d(r3, int[].class);
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder.a
    public void e(@NonNull byte[] r2) {
        com.bumptech.glide.load.engine.bitmap_recycle.b r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.put(r2);
    }

    @Override // com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder.a
    public void f(@NonNull int[] r2) {
        com.bumptech.glide.load.engine.bitmap_recycle.b r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.put(r2);
    }
}
