package com.bumptech.glide.load.resource.transcode;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {
    private final com.bumptech.glide.load.engine.bitmap_recycle.d a;
    private final e<Bitmap, byte[]> b;
    private final e<com.bumptech.glide.load.resource.gif.c, byte[]> c;

    public c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r1, @NonNull e<Bitmap, byte[]> r2, @NonNull e<com.bumptech.glide.load.resource.gif.c, byte[]> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    private static t<com.bumptech.glide.load.resource.gif.c> b(@NonNull t<Drawable> r0) {
        return r0;
    }

    @Override // com.bumptech.glide.load.resource.transcode.e
    @Nullable
    public t<byte[]> a(@NonNull t<Drawable> r3, @NonNull com.bumptech.glide.load.f r4) {
        Drawable r0 = r3.get();
        if ((r0 instanceof BitmapDrawable) == false) goto L7;
        return this.b.a(com.bumptech.glide.load.resource.bitmap.d.d(((BitmapDrawable) r0).getBitmap(), this.a), r4);
    L7:
        if ((r0 instanceof com.bumptech.glide.load.resource.gif.c) == true) goto L9;
        return null;
    L9:
        return this.c.a(b(r3), r4);
    }
}
