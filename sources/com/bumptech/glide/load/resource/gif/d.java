package com.bumptech.glide.load.resource.gif;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.util.m;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.bumptech.glide.load.h<c> {
    public d() {
    }

    @Override // com.bumptech.glide.load.a
    public /* bridge */ /* synthetic */ boolean a(@NonNull Object r1, @NonNull File r2, @NonNull com.bumptech.glide.load.f r3) {
        return c((t) r1, r2, r3);
    }

    @Override // com.bumptech.glide.load.h
    @NonNull
    public EncodeStrategy b(@NonNull com.bumptech.glide.load.f r1) {
        return EncodeStrategy.SOURCE;
    }

    public boolean c(@NonNull t<c> r1, @NonNull File r2, @NonNull com.bumptech.glide.load.f r3) {
        com.bumptech.glide.util.a.e(r1.get().c(), r2);     // Catch: IOException -> L5
        return true;
    L5:
        e = move-exception;
        if (m.u("GifEncoder", 5) == false) goto L9;
        Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
    L9:
        return false;
    }
}
