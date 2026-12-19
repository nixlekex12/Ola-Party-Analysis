package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public final class t implements com.bumptech.glide.load.g<ParcelFileDescriptor, Bitmap> {
    private final l a;

    public t(l r1) {
        this.a = r1;
    }

    private boolean e(@NonNull ParcelFileDescriptor r6) {
        String r0 = Build.MANUFACTURER;
        if ("HUAWEI".equalsIgnoreCase(r0) == true) goto L9;
        if ("HONOR".equalsIgnoreCase(r0) == true) goto L9;
        return true;
    L9:
        if (r6.getStatSize() <= 536870912) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull ParcelFileDescriptor r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ com.bumptech.glide.load.engine.t<Bitmap> b(@NonNull ParcelFileDescriptor r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public com.bumptech.glide.load.engine.t<Bitmap> c(@NonNull ParcelFileDescriptor r7, int r8, int r9, @NonNull com.bumptech.glide.load.f r10, @Nullable com.bumptech.glide.load.engine.g.b r11) throws IOException {
        return this.a.d(r7, r8, r9, r10, r11);
    }

    public boolean d(@NonNull ParcelFileDescriptor r1, @NonNull com.bumptech.glide.load.f r2) {
        if (e(r1) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.a.o(r1) == false) goto L7;
        return true;
    }
}
