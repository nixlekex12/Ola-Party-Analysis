package com.hiyo.hgimage.glide;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.io.FileDescriptor;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface i {
    @Nullable
    Bitmap a(@Nullable String r1, @Nullable BitmapFactory.Options r2);

    @Nullable
    Bitmap b(int r1, int r2, @NotNull Bitmap.Config r3);

    @Nullable
    Bitmap c(@NotNull byte[] r1, int r2, int r3, @Nullable BitmapFactory.Options r4);

    @Nullable
    Bitmap d(@Nullable String r1);

    @Nullable
    Bitmap e(@Nullable InputStream r1, @Nullable Rect r2, @Nullable BitmapFactory.Options r3);

    @Nullable
    Bitmap f(@Nullable Bitmap r1);

    @Nullable
    Bitmap g(@NotNull FileDescriptor r1, @NotNull Rect r2, @NotNull BitmapFactory.Options r3);

    @Nullable
    Bitmap h(@Nullable Bitmap r1, int r2, int r3, int r4, int r5, @Nullable Matrix r6, boolean r7);
}
