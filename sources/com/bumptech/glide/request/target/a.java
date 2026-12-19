package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class a<Z> implements k<Z> {
    private com.bumptech.glide.request.e a;

    public a() {
    }

    @Override // com.bumptech.glide.request.target.k
    @Nullable
    public com.bumptech.glide.request.e a() {
        return this.a;
    }

    @Override // com.bumptech.glide.request.target.k
    public void d(@Nullable Drawable r1) {
    }

    @Override // com.bumptech.glide.request.target.k
    public void g(@Nullable Drawable r1) {
    }

    @Override // com.bumptech.glide.request.target.k
    public void h(@Nullable com.bumptech.glide.request.e r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.request.target.k
    public void i(@Nullable Drawable r1) {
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
