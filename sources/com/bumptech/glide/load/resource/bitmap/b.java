package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.bumptech.glide.load.h<BitmapDrawable> {
    private final com.bumptech.glide.load.engine.bitmap_recycle.d a;
    private final com.bumptech.glide.load.h<Bitmap> b;

    public b(com.bumptech.glide.load.engine.bitmap_recycle.d r1, com.bumptech.glide.load.h<Bitmap> r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.bumptech.glide.load.a
    public /* bridge */ /* synthetic */ boolean a(@NonNull Object r1, @NonNull File r2, @NonNull com.bumptech.glide.load.f r3) {
        return c((com.bumptech.glide.load.engine.t) r1, r2, r3);
    }

    @Override // com.bumptech.glide.load.h
    @NonNull
    public EncodeStrategy b(@NonNull com.bumptech.glide.load.f r2) {
        return this.b.b(r2);
    }

    public boolean c(@NonNull com.bumptech.glide.load.engine.t<BitmapDrawable> r4, @NonNull File r5, @NonNull com.bumptech.glide.load.f r6) {
        return this.b.a((Bitmap) new d(r4.get().getBitmap(), this.a), r5, r6);
    }
}
