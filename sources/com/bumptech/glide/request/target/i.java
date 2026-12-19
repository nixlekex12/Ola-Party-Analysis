package com.bumptech.glide.request.target;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.m;
import com.hiyo.hgimage.glide.RuntimeContextKt;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class i<Z> extends a<Z> {
    private final int b;
    private final int c;

    public i() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public i(int r1, int r2) {
        this.b = r1;
        this.c = r2;
    }

    @Override // com.bumptech.glide.request.target.k
    public void b(@NonNull j r1) {
    }

    @Override // com.bumptech.glide.request.target.k
    public final void k(@NonNull j r3) {
        if (m.y(this.b, this.c) == true) goto L9;
        r3.f(Integer.MIN_VALUE, Integer.MIN_VALUE);
        if (RuntimeContextKt.g() == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.b + " and height: " + this.c + ", either provide dimensions in the constructor or call override()");
    L9:
        r3.f(this.b, this.c);
    }
}
