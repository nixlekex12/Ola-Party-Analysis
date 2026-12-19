package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.bumptech.glide.load.h<Bitmap> {
    public static final com.bumptech.glide.load.e<Integer> b = null;
    public static final com.bumptech.glide.load.e<Bitmap.CompressFormat> c = null;

    @Nullable
    private final com.bumptech.glide.load.engine.bitmap_recycle.b a;

    static {
        b = com.bumptech.glide.load.e.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
        c = com.bumptech.glide.load.e.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    }

    public c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r1) {
        this.a = r1;
    }

    private Bitmap.CompressFormat d(Bitmap r2, com.bumptech.glide.load.f r3) {
        Bitmap.CompressFormat r4 = (Bitmap.CompressFormat) r3.c(c);
        if (r4 == null) goto L6;
        return r4;
    L6:
        if (r2.hasAlpha() == false) goto L10;
        return Bitmap.CompressFormat.PNG;
    L10:
        return Bitmap.CompressFormat.JPEG;
    }

    @Override // com.bumptech.glide.load.a
    public /* bridge */ /* synthetic */ boolean a(@NonNull Object r1, @NonNull File r2, @NonNull com.bumptech.glide.load.f r3) {
        return c((com.bumptech.glide.load.engine.t) r1, r2, r3);
    }

    @Override // com.bumptech.glide.load.h
    @NonNull
    public EncodeStrategy b(@NonNull com.bumptech.glide.load.f r1) {
        return EncodeStrategy.TRANSFORMED;
    }

    public boolean c(@NonNull com.bumptech.glide.load.engine.t<Bitmap> r6, @NonNull File r7, @NonNull com.bumptech.glide.load.f r8) {
        Bitmap r9 = r6.get();
        Bitmap.CompressFormat r1 = d(r9, r8);
        com.bumptech.glide.util.pool.b.d("encode: [%dx%d] %s", Integer.valueOf(r9.getWidth()), Integer.valueOf(r9.getHeight()), r1);
        com.bumptech.glide.util.g.b();     // Catch: Throwable -> L31
        int r10 = ((Integer) r8.c(b)).intValue();     // Catch: Throwable -> L31
        boolean r2 = false;
        OutputStream r3 = null;
        FileOutputStream r4 = new FileOutputStream(r7);     // Catch: Throwable -> L18 IOException -> L36
    L17:
        r3 = r4;
    L15:
        th = th;
        r3 = r4;
    L28:
        if (r3 != null) goto L43;
    L30:
        throw th;     // Catch: Throwable -> L31
    L43:
        r3.close();     // Catch: IOException -> L35 Throwable -> L31
        goto L30
    L7:
        if (this.a == null) goto L10;
        r3 = new com.bumptech.glide.load.data.c(r4, this.a);     // Catch: Throwable -> L15 IOException -> L17
    L11:
        r9.compress(r1, r10, r3);     // Catch: Throwable -> L18 IOException -> L36
        r3.close();     // Catch: Throwable -> L18 IOException -> L36
        r2 = true;
    L41:
        r3.close();     // Catch: IOException -> L34 Throwable -> L31
    L25:
        com.bumptech.glide.util.m.u("BitmapEncoder", 2);     // Catch: Throwable -> L31
        com.bumptech.glide.util.pool.b.e();
        return r2;
    L10:
        r3 = r4;
    L18:
        th = th;
    L21:
        com.bumptech.glide.util.m.u("BitmapEncoder", 3);     // Catch: Throwable -> L18
        if (r3 == null) goto L25;
    L31:
        th = move-exception;
        com.bumptech.glide.util.pool.b.e();
        throw th;
    }
}
