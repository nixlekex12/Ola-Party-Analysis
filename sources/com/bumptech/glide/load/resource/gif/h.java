package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class h implements com.bumptech.glide.load.g<GifDecoder, Bitmap> {
    private final com.bumptech.glide.load.engine.bitmap_recycle.d a;

    public h(com.bumptech.glide.load.engine.bitmap_recycle.d r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull GifDecoder r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ t<Bitmap> b(@NonNull GifDecoder r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public t<Bitmap> c(@NonNull GifDecoder r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return com.bumptech.glide.load.resource.bitmap.d.d(r1.getNextFrame(), this.a);
    }

    public boolean d(@NonNull GifDecoder r1, @NonNull com.bumptech.glide.load.f r2) {
        return true;
    }
}
