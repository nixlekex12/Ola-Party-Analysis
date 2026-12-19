package com.opensource.svgaplayer.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface d {
    @Nullable
    Bitmap a(@Nullable String r1, @Nullable BitmapFactory.Options r2);

    @Nullable
    Bitmap b(int r1, int r2, @NotNull Bitmap.Config r3);

    @Nullable
    Bitmap c(@Nullable byte[] r1, int r2, int r3, @Nullable BitmapFactory.Options r4);

    @Nullable
    Bitmap d(@Nullable InputStream r1, @Nullable BitmapFactory.Options r2);
}
