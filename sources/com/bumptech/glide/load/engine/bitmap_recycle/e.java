package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {
    public e() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void a() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void b(Bitmap r1) {
        r1.recycle();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void c(int r1) {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    @NonNull
    public Bitmap d(int r1, int r2, Bitmap.Config r3) {
        return Bitmap.createBitmap(r1, r2, r3);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    @NonNull
    public Bitmap e(int r1, int r2, Bitmap.Config r3) {
        return d(r1, r2, r3);
    }
}
