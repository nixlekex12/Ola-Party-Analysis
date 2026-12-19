package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class v extends e {
    private static final byte[] c = null;
    private final int b;

    static {
        c = "com.bumptech.glide.load.resource.bitmap.Rotate".getBytes(com.bumptech.glide.load.c.a);
    }

    public v(int r1) {
        this.b = r1;
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r3) {
        r3.update(c);
        r3.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    protected Bitmap c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r1, @NonNull Bitmap r2, int r3, int r4) {
        return y.m(r2, this.b);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r3) {
        if ((r3 instanceof v) == true) goto L5;
        return false;
    L5:
        if (this.b != ((v) r3).b) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return com.bumptech.glide.util.m.r(-950519196, com.bumptech.glide.util.m.q(this.b));
    }
}
