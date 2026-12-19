package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class s implements com.bumptech.glide.load.engine.t<BitmapDrawable>, com.bumptech.glide.load.engine.o {
    private final Resources a;
    private final com.bumptech.glide.load.engine.t<Bitmap> b;

    private s(@NonNull Resources r1, @NonNull com.bumptech.glide.load.engine.t<Bitmap> r2) {
        this.a = (Resources) com.bumptech.glide.util.l.d(r1);
        this.b = (com.bumptech.glide.load.engine.t) com.bumptech.glide.util.l.d(r2);
    }

    @Nullable
    public static com.bumptech.glide.load.engine.t<BitmapDrawable> d(@NonNull Resources r1, @Nullable com.bumptech.glide.load.engine.t<Bitmap> r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return new s(r1, r2);
    }

    @Override // com.bumptech.glide.load.engine.t
    public void a() {
        this.b.a();
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public Class<BitmapDrawable> b() {
        return BitmapDrawable.class;
    }

    @NonNull
    public BitmapDrawable c() {
        return new BitmapDrawable(this.a, this.b.get());
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public /* bridge */ /* synthetic */ BitmapDrawable get() {
        return c();
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return this.b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.o
    public void initialize() {
        com.bumptech.glide.load.engine.t<Bitmap> r0 = this.b;
        if ((r0 instanceof com.bumptech.glide.load.engine.o) == false) goto L6;
        ((com.bumptech.glide.load.engine.o) r0).initialize();
        return;
    }
}
