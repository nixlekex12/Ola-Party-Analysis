package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class p extends e {
    private static final byte[] b = null;

    static {
        b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(com.bumptech.glide.load.c.a);
    }

    public p() {
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r2) {
        r2.update(b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    protected Bitmap c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r1, @NonNull Bitmap r2, int r3, int r4) {
        return y.e(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r1) {
        return r1 instanceof p;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return 1572326941;
    }
}
