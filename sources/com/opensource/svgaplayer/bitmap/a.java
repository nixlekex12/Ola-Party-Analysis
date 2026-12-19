package com.opensource.svgaplayer.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class a implements com.opensource.svgaplayer.cache.f<Bitmap> {
    private final Bitmap a;
    private final com.opensource.svgaplayer.recycle.d b;

    public a(@NonNull Bitmap r2, @NonNull com.opensource.svgaplayer.recycle.d r3) {
        this.a = (Bitmap) com.opensource.svgaplayer.utils.b.b(r2, "Bitmap must not be null");
        this.b = (com.opensource.svgaplayer.recycle.d) com.opensource.svgaplayer.utils.b.b(r3, "BitmapPool must not be null");
    }

    @Nullable
    public static a c(@Nullable Bitmap r1, @NonNull com.opensource.svgaplayer.recycle.d r2) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new a(r1, r2);
    }

    @Override // com.opensource.svgaplayer.cache.f
    public void a() {
        this.b.b(this.a);
    }

    @NonNull
    public Bitmap b() {
        return this.a;
    }

    @Override // com.opensource.svgaplayer.cache.f
    public int getSize() {
        return com.opensource.svgaplayer.utils.g.d(this.a);
    }
}
