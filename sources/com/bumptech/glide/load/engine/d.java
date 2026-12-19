package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class d<DataType> implements com.bumptech.glide.load.engine.cache.a.b {
    private final com.bumptech.glide.load.a<DataType> a;
    private final DataType b;
    private final com.bumptech.glide.load.f c;

    d(com.bumptech.glide.load.a<DataType> r1, DataType r2, com.bumptech.glide.load.f r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // com.bumptech.glide.load.engine.cache.a.b
    public boolean a(@NonNull File r4) {
        return this.a.a(this.b, r4, this.c);
    }
}
