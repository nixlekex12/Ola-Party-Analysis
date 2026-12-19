package com.yy.base.imageloader.transform;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.h;
import com.bumptech.glide.load.resource.bitmap.y;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public class e extends d {
    private static final byte[] b = null;

    static {
        b = "com.yy.base.imageloader.transform.CenterCrop".getBytes(com.bumptech.glide.load.c.a);
    }

    public e() {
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
        return -1298730461;
    }
}
