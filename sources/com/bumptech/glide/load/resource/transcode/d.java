package com.bumptech.glide.load.resource.transcode;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;

/* JADX INFO: loaded from: classes.dex */
public class d implements e<com.bumptech.glide.load.resource.gif.c, byte[]> {
    public d() {
    }

    @Override // com.bumptech.glide.load.resource.transcode.e
    @Nullable
    public t<byte[]> a(@NonNull t<com.bumptech.glide.load.resource.gif.c> r1, @NonNull com.bumptech.glide.load.f r2) {
        return new com.bumptech.glide.load.resource.bytes.b(com.bumptech.glide.util.a.d(r1.get().c()));
    }
}
