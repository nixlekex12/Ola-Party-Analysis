package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends l<AssetFileDescriptor> {
    public a(ContentResolver r1, Uri r2) {
        super(r1, r2);
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<AssetFileDescriptor> a() {
        return AssetFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.l
    protected /* bridge */ /* synthetic */ void d(AssetFileDescriptor r1) throws IOException {
        f(r1);
    }

    @Override // com.bumptech.glide.load.data.l
    protected /* bridge */ /* synthetic */ AssetFileDescriptor e(Uri r1, ContentResolver r2) throws FileNotFoundException {
        return g(r1, r2);
    }

    protected void f(AssetFileDescriptor r1) throws IOException {
        r1.close();
    }

    protected AssetFileDescriptor g(Uri r3, ContentResolver r4) throws FileNotFoundException {
        AssetFileDescriptor r5 = r4.openAssetFileDescriptor(r3, "r");
        if (r5 == null) goto L6;
        return r5;
    L6:
        throw new FileNotFoundException("FileDescriptor is null for: " + r3);
    }
}
