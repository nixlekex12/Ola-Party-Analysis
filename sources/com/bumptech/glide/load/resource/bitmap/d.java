package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.bumptech.glide.load.engine.t<Bitmap>, com.bumptech.glide.load.engine.o {
    private final Bitmap a;
    private final com.bumptech.glide.load.engine.bitmap_recycle.d b;

    public d(@NonNull Bitmap r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r3) {
        this.a = (Bitmap) com.bumptech.glide.util.l.e(r2, "Bitmap must not be null");
        this.b = (com.bumptech.glide.load.engine.bitmap_recycle.d) com.bumptech.glide.util.l.e(r3, "BitmapPool must not be null");
    }

    @Nullable
    public static d d(@Nullable Bitmap r1, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r2) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new d(r1, r2);
    }

    @Override // com.bumptech.glide.load.engine.t
    public void a() {
        this.b.b(this.a);
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public Class<Bitmap> b() {
        return Bitmap.class;
    }

    @NonNull
    public Bitmap c() {
        return this.a;
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public /* bridge */ /* synthetic */ Bitmap get() {
        return c();
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return com.bumptech.glide.util.m.k(this.a);
    }

    @Override // com.bumptech.glide.load.engine.o
    public void initialize() {
        this.a.prepareToDraw();
    }
}
