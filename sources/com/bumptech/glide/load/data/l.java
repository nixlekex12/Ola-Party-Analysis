package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class l<T> implements d<T> {
    private final Uri a;
    private final ContentResolver b;
    private T c;

    public l(ContentResolver r1, Uri r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        T r0 = this.c;
        if (r0 == null) goto L9;
        d(r0);     // Catch: IOException -> L6
        return;
    L10:
        return;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(@NonNull Priority r3, @NonNull d.a<? super T> r4) {
        T r5 = e(this.a, this.b);     // Catch: FileNotFoundException -> L4
        this.c = r5;     // Catch: FileNotFoundException -> L4
        r4.d(r5);     // Catch: FileNotFoundException -> L4
        return;
    L4:
        e = move-exception;
        com.bumptech.glide.util.m.u("LocalUriFetcher", 3);
        r4.onLoadFailed(e);
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }

    protected abstract void d(T r1) throws IOException;

    protected abstract T e(Uri r1, ContentResolver r2) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
