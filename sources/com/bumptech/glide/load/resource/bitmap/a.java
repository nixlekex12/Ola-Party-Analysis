package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class a<DataType> implements com.bumptech.glide.load.g<DataType, BitmapDrawable> {
    private final com.bumptech.glide.load.g<DataType, Bitmap> a;
    private final Resources b;

    public a(@NonNull Resources r1, @NonNull com.bumptech.glide.load.g<DataType, Bitmap> r2) {
        this.b = (Resources) com.bumptech.glide.util.l.d(r1);
        this.a = (com.bumptech.glide.load.g) com.bumptech.glide.util.l.d(r2);
    }

    @Override // com.bumptech.glide.load.g
    public boolean a(@NonNull DataType r2, @NonNull com.bumptech.glide.load.f r3) throws IOException {
        return this.a.a(r2, r3);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public com.bumptech.glide.load.engine.t<BitmapDrawable> b(@NonNull DataType r7, int r8, int r9, @NonNull com.bumptech.glide.load.f r10, @Nullable com.bumptech.glide.load.engine.g.b r11) throws IOException {
        com.bumptech.glide.load.engine.t<Bitmap> r12 = this.a.b(r7, r8, r9, r10, r11);
        return s.d(this.b, r12);
    }
}
