package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
interface k {
    int a(Bitmap r1);

    void b(Bitmap r1);

    @Nullable
    Bitmap d(int r1, int r2, Bitmap.Config r3);

    @Nullable
    Bitmap removeLast();
}
