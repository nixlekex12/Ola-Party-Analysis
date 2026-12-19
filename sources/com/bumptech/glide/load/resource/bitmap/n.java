package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class n implements com.bumptech.glide.load.i<Drawable> {
    private final com.bumptech.glide.load.i<Bitmap> b;
    private final boolean c;

    public n(com.bumptech.glide.load.i<Bitmap> r1, boolean r2) {
        this.b = r1;
        this.c = r2;
    }

    private com.bumptech.glide.load.engine.t<Drawable> d(Context r1, com.bumptech.glide.load.engine.t<Bitmap> r2) {
        return s.d(r1.getResources(), r2);
    }

    @Override // com.bumptech.glide.load.i
    @NonNull
    public com.bumptech.glide.load.engine.t<Drawable> a(@NonNull Context r3, @NonNull com.bumptech.glide.load.engine.t<Drawable> r4, int r5, int r6) {
        com.bumptech.glide.load.engine.bitmap_recycle.d r0 = com.bumptech.glide.c.d(r3).g();
        Drawable r1 = r4.get();
        com.bumptech.glide.load.engine.t<Bitmap> r2 = m.a(r0, r1, r5, r6);
        if (r2 == null) goto L5;
        com.bumptech.glide.load.engine.t<Bitmap> r7 = this.b.a(r3, r2, r5, r6);
        if (r7.equals(r2) == false) goto L14;
        r7.a();
        return r4;
    L14:
        return d(r3, r7);
    L5:
        if (this.c == true) goto L8;
        return r4;
    L8:
        throw new IllegalArgumentException("Unable to convert " + r1 + " to a Bitmap");
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r2) {
        this.b.b(r2);
    }

    public com.bumptech.glide.load.i<BitmapDrawable> c() {
        return this;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r2) {
        if ((r2 instanceof n) == true) goto L5;
        return false;
    L5:
        return this.b.equals(((n) r2).b);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.b.hashCode();
    }
}
