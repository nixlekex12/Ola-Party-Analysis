package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class i extends l<ParcelFileDescriptor> {
    public i(ContentResolver r1, Uri r2) {
        super(r1, r2);
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<ParcelFileDescriptor> a() {
        return ParcelFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.l
    protected /* bridge */ /* synthetic */ void d(ParcelFileDescriptor r1) throws IOException {
        f(r1);
    }

    @Override // com.bumptech.glide.load.data.l
    protected /* bridge */ /* synthetic */ ParcelFileDescriptor e(Uri r1, ContentResolver r2) throws FileNotFoundException {
        return g(r1, r2);
    }

    protected void f(ParcelFileDescriptor r1) throws IOException {
        r1.close();
    }

    protected ParcelFileDescriptor g(Uri r3, ContentResolver r4) throws FileNotFoundException {
        AssetFileDescriptor r5 = r4.openAssetFileDescriptor(r3, "r");
        if (r5 == null) goto L7;
        return r5.getParcelFileDescriptor();
    L7:
        throw new FileNotFoundException("FileDescriptor is null for: " + r3);
    }
}
