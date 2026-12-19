package com.bumptech.glide.load.resource.bytes;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.util.l;

/* JADX INFO: loaded from: classes.dex */
public class b implements t<byte[]> {
    private final byte[] a;

    public b(byte[] r1) {
        this.a = (byte[]) l.d(r1);
    }

    @Override // com.bumptech.glide.load.engine.t
    public void a() {
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public Class<byte[]> b() {
        return byte[].class;
    }

    @NonNull
    public byte[] c() {
        return this.a;
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public /* bridge */ /* synthetic */ byte[] get() {
        return c();
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return this.a.length;
    }
}
