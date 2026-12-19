package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements k<T> {
    private final int a;
    private final int b;

    @Nullable
    private com.bumptech.glide.request.e c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public c(int r4, int r5) {
        if (m.y(r4, r5) == false) goto L7;
        this.a = r4;
        this.b = r5;
        return;
    L7:
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + r4 + " and height: " + r5);
    }

    @Override // com.bumptech.glide.request.target.k
    @Nullable
    public final com.bumptech.glide.request.e a() {
        return this.c;
    }

    @Override // com.bumptech.glide.request.target.k
    public final void b(@NonNull j r1) {
    }

    @Override // com.bumptech.glide.request.target.k
    public void g(@Nullable Drawable r1) {
    }

    @Override // com.bumptech.glide.request.target.k
    public final void h(@Nullable com.bumptech.glide.request.e r1) {
        this.c = r1;
    }

    @Override // com.bumptech.glide.request.target.k
    public void i(@Nullable Drawable r1) {
    }

    @Override // com.bumptech.glide.request.target.k
    public final void k(@NonNull j r3) {
        r3.f(this.a, this.b);
    }

    @Override // com.bumptech.glide.manager.m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.m
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.m
    public void onStop() {
    }
}
