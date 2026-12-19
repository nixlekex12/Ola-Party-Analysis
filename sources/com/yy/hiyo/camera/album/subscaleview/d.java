package com.yy.hiyo.camera.album.subscaleview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface d {
    void a();

    @NotNull
    Point b(@NotNull Context r1, @NotNull Uri r2);

    @NotNull
    Bitmap c(@NotNull Rect r1, int r2);

    boolean isReady();
}
