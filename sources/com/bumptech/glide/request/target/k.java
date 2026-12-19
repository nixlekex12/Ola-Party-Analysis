package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.manager.m;

/* JADX INFO: loaded from: classes.dex */
public interface k<R> extends m {
    @Nullable
    com.bumptech.glide.request.e a();

    void b(@NonNull j r1);

    void d(@Nullable Drawable r1);

    void e(@NonNull R r1, @Nullable com.bumptech.glide.request.transition.f<? super R> r2);

    void g(@Nullable Drawable r1);

    void h(@Nullable com.bumptech.glide.request.e r1);

    void i(@Nullable Drawable r1);

    void k(@NonNull j r1);
}
