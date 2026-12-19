package com.bumptech.glide.load.resource.transcode;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.resource.bitmap.s;
import com.bumptech.glide.util.l;

/* JADX INFO: loaded from: classes.dex */
public class b implements e<Bitmap, BitmapDrawable> {
    private final Resources a;

    public b(@NonNull Resources r1) {
        this.a = (Resources) l.d(r1);
    }

    @Override // com.bumptech.glide.load.resource.transcode.e
    @Nullable
    public t<BitmapDrawable> a(@NonNull t<Bitmap> r1, @NonNull com.bumptech.glide.load.f r2) {
        return s.d(this.a, r1);
    }
}
