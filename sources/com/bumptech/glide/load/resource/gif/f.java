package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.util.l;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class f implements com.bumptech.glide.load.i<c> {
    private final com.bumptech.glide.load.i<Bitmap> b;

    public f(com.bumptech.glide.load.i<Bitmap> r1) {
        this.b = (com.bumptech.glide.load.i) l.d(r1);
    }

    @Override // com.bumptech.glide.load.i
    @NonNull
    public t<c> a(@NonNull Context r5, @NonNull t<c> r6, int r7, int r8) {
        c r0 = r6.get();
        com.bumptech.glide.load.engine.bitmap_recycle.d r1 = com.bumptech.glide.c.d(r5).g();
        t<Bitmap> r3 = new com.bumptech.glide.load.resource.bitmap.d(r0.e(), r1);
        t<Bitmap> r9 = this.b.a(r5, r3, r7, r8);
        if (r3.equals(r9) == true) goto L5;
        r3.a();
    L5:
        Bitmap r10 = r9.get();
        r0.m(this.b, r10);
        return r6;
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r2) {
        this.b.b(r2);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r2) {
        if ((r2 instanceof f) == true) goto L5;
        return false;
    L5:
        return this.b.equals(((f) r2).b);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.b.hashCode();
    }
}
