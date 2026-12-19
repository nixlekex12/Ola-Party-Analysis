package com.opensource.svgaplayer.recycle;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
interface j {
    int a(Bitmap r1);

    void b(Bitmap r1);

    String c(int r1, int r2, Bitmap.Config r3);

    @Nullable
    Bitmap d(int r1, int r2, Bitmap.Config r3);

    String e(Bitmap r1);

    @Nullable
    Bitmap removeLast();
}
