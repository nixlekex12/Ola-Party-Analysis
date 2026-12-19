package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;

/* JADX INFO: loaded from: classes.dex */
final class d extends b<Drawable> {
    private d(Drawable r1) {
        super(r1);
    }

    @Nullable
    static t<Drawable> d(@Nullable Drawable r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new d(r1);
    }

    @Override // com.bumptech.glide.load.engine.t
    public void a() {
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public Class<Drawable> b() {
        return this.a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return Math.max(1, (this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight()) * 4);
    }
}
