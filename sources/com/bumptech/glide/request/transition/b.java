package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class b extends a<Bitmap> {
    public b(@NonNull g<Drawable> r1) {
        super(r1);
    }

    @Override // com.bumptech.glide.request.transition.a
    @NonNull
    protected /* bridge */ /* synthetic */ Bitmap b(@NonNull Bitmap r1) {
        return c(r1);
    }

    @NonNull
    protected Bitmap c(@NonNull Bitmap r1) {
        return r1;
    }
}
