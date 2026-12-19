package com.hiyo.hgimage.gif.decoder;

import com.bumptech.glide.load.engine.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.bumptech.glide.load.resource.transcode.e<pl.droidsonroids.gif.c, byte[]> {
    public c() {
    }

    @Override // com.bumptech.glide.load.resource.transcode.e
    @Nullable
    public t<byte[]> a(@NotNull t<pl.droidsonroids.gif.c> r2, @NotNull com.bumptech.glide.load.f r3) {
        Intrinsics.checkNotNullParameter(r2, "toTranscode");
        Intrinsics.checkNotNullParameter(r3, "options");
        if ((r2 instanceof e) == true) goto L5;
        return null;
    L5:
        return new com.bumptech.glide.load.resource.bytes.b(com.bumptech.glide.util.a.d(((e) r2).d()));
    }
}
