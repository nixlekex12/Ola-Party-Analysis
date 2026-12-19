package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface d {
    void a();

    void b(Bitmap r1);

    void c(int r1);

    @NonNull
    Bitmap d(int r1, int r2, Bitmap.Config r3);

    @NonNull
    Bitmap e(int r1, int r2, Bitmap.Config r3);
}
