package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.bumptech.glide.load.a<ByteBuffer> {
    public c() {
    }

    @Override // com.bumptech.glide.load.a
    public /* bridge */ /* synthetic */ boolean a(@NonNull ByteBuffer r1, @NonNull File r2, @NonNull com.bumptech.glide.load.f r3) {
        return c(r1, r2, r3);
    }

    public boolean c(@NonNull ByteBuffer r1, @NonNull File r2, @NonNull com.bumptech.glide.load.f r3) {
        com.bumptech.glide.util.a.e(r1, r2);     // Catch: IOException -> L4
        return true;
    L4:
        com.bumptech.glide.util.m.u("ByteBufferEncoder", 3);
        return false;
    }
}
