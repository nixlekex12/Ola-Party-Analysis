package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class h extends b<AssetFileDescriptor> {
    public h(AssetManager r1, String r2) {
        super(r1, r2);
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<AssetFileDescriptor> a() {
        return AssetFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.b
    protected /* bridge */ /* synthetic */ void d(AssetFileDescriptor r1) throws IOException {
        f(r1);
    }

    @Override // com.bumptech.glide.load.data.b
    protected /* bridge */ /* synthetic */ AssetFileDescriptor e(AssetManager r1, String r2) throws IOException {
        return g(r1, r2);
    }

    protected void f(AssetFileDescriptor r1) throws IOException {
        r1.close();
    }

    protected AssetFileDescriptor g(AssetManager r1, String r2) throws IOException {
        return r1.openFd(r2);
    }
}
