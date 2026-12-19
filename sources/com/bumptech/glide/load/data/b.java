package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements d<T> {
    private final String a;
    private final AssetManager b;
    private T c;

    public b(AssetManager r1, String r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        T r0 = this.c;
        if (r0 != null) goto L8;
        return;
    L8:
        d(r0);     // Catch: IOException -> L7
        return;
    }

    @Override // com.bumptech.glide.load.data.d
    public void c(@NonNull Priority r3, @NonNull d.a<? super T> r4) {
        T r5 = e(this.b, this.a);     // Catch: IOException -> L4
        this.c = r5;     // Catch: IOException -> L4
        r4.d(r5);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        com.bumptech.glide.util.m.u("AssetPathFetcher", 3);
        r4.onLoadFailed(e);
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }

    protected abstract void d(T r1) throws IOException;

    protected abstract T e(AssetManager r1, String r2) throws IOException;

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
