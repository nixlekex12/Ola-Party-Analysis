package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class h extends e {
    private static final byte[] b = null;

    static {
        b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(com.bumptech.glide.load.c.a);
    }

    public h() {
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r2) {
        r2.update(b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    protected Bitmap c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r1, @NonNull Bitmap r2, int r3, int r4) {
        return y.b(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r1) {
        return r1 instanceof h;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return -599754482;
    }
}
