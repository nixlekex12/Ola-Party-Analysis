package com.yy.hiyo.app.push;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
class c extends com.bumptech.glide.request.target.i<Bitmap> {
    com.yy.pushglide.b d;

    public c(com.yy.pushglide.b r3) {
        super(r3.j, r3.k);
        this.d = r3;
    }

    @Override // com.bumptech.glide.request.target.k
    public /* bridge */ /* synthetic */ void e(@NonNull Object r1, @Nullable com.bumptech.glide.request.transition.f r2) {
        j((Bitmap) r1, r2);
    }

    @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.k
    public void g(Drawable r1) {
        this.d.b();
    }

    @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.k
    public void i(@Nullable Drawable r3) {
        this.d.a(new Exception("onLoadFailed"));
    }

    public void j(@NonNull Bitmap r1, @Nullable com.bumptech.glide.request.transition.f<? super Bitmap> r2) {
        this.d.c(r1);
    }
}
