package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class u implements com.bumptech.glide.load.g<Uri, Bitmap> {
    private final com.bumptech.glide.load.resource.drawable.e a;
    private final com.bumptech.glide.load.engine.bitmap_recycle.d b;

    public u(com.bumptech.glide.load.resource.drawable.e r1, com.bumptech.glide.load.engine.bitmap_recycle.d r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull Uri r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ com.bumptech.glide.load.engine.t<Bitmap> b(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public com.bumptech.glide.load.engine.t<Bitmap> c(@NonNull Uri r7, int r8, int r9, @NonNull com.bumptech.glide.load.f r10, @Nullable com.bumptech.glide.load.engine.g.b r11) throws IOException {
        com.bumptech.glide.load.engine.t<Drawable> r12 = this.a.c(r7, r8, r9, r10, r11);
        if (r12 != null) goto L6;
        return null;
    L6:
        Drawable r13 = r12.get();
        return m.a(this.b, r13, r8, r9);
    }

    public boolean d(@NonNull Uri r1, @NonNull com.bumptech.glide.load.f r2) {
        return "android.resource".equals(r1.getScheme());
    }
}
