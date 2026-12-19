package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class m extends b<InputStream> {
    public m(AssetManager r1, String r2) {
        super(r1, r2);
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.b
    protected /* bridge */ /* synthetic */ void d(InputStream r1) throws IOException {
        f(r1);
    }

    @Override // com.bumptech.glide.load.data.b
    protected /* bridge */ /* synthetic */ InputStream e(AssetManager r1, String r2) throws IOException {
        return g(r1, r2);
    }

    protected void f(InputStream r1) throws IOException {
        r1.close();
    }

    protected InputStream g(AssetManager r1, String r2) throws IOException {
        return r1.open(r2);
    }
}
