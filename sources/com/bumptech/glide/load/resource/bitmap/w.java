package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class w extends e {
    private static final byte[] c = null;
    private final int b;

    static {
        c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(com.bumptech.glide.load.c.a);
    }

    public w(int r3) {
        if (r3 <= 0) goto L5;
        boolean r0 = true;
    L6:
        com.bumptech.glide.util.l.a(r0, "roundingRadius must be greater than 0.");
        this.b = r3;
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r3) {
        r3.update(c);
        r3.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    protected Bitmap c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r1, @NonNull Bitmap r2, int r3, int r4) {
        return y.o(r1, r2, this.b);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r3) {
        if ((r3 instanceof w) == true) goto L5;
        return false;
    L5:
        if (this.b != ((w) r3).b) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return com.bumptech.glide.util.m.r(-569625254, com.bumptech.glide.util.m.q(this.b));
    }
}
