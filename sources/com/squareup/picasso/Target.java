package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public interface Target {
    void onBitmapFailed(Exception r1, Drawable r2);

    void onBitmapLoaded(Bitmap r1, Picasso.LoadedFrom r2);

    void onPrepareLoad(Drawable r1);
}
