package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.bumptech.glide.j<f, Bitmap> {
    public f() {
    }

    @NonNull
    public static f i(@NonNull com.bumptech.glide.request.transition.c r1) {
        return new f().g(r1);
    }

    @NonNull
    public f g(@NonNull com.bumptech.glide.request.transition.c r1) {
        return h(r1);
    }

    @NonNull
    public f h(@NonNull com.bumptech.glide.request.transition.g<Drawable> r2) {
        return f(new com.bumptech.glide.request.transition.b(r2));
    }
}
