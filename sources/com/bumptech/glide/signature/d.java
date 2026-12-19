package com.bumptech.glide.signature;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.l;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.bumptech.glide.load.c {
    private final Object b;

    public d(@NonNull Object r1) {
        this.b = l.d(r1);
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r3) {
        r3.update(this.b.toString().getBytes(com.bumptech.glide.load.c.a));
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r2) {
        if ((r2 instanceof d) == true) goto L5;
        return false;
    L5:
        return this.b.equals(((d) r2).b);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }
}
