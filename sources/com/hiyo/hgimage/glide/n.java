package com.hiyo.hgimage.glide;

import android.graphics.Bitmap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static final int a(@Nullable Bitmap r8, @Nullable String r9) {
        if (r9 == null) goto L25;
        if (r8 == null) goto L25;
        if (RuntimeContextKt.g() == false) goto L25;
        if (r8.isRecycled() == false) goto L11;
        return 0;
    L11:
        j r2 = RuntimeContextKt.e();
        int r10 = com.bumptech.glide.util.m.k(r8);
        if (r10 <= 3145728) goto L17;
        if (r2 == null) goto L24;
        StringBuilder r0 = new StringBuilder();
        String r1 = "bitmap is over 3M, please check! url:";
    L15:
        r0.append(r1);
        r0.append(r9);
        j.a.a(r2, "ImageLoader", r0.toString(), null, 4, null);
    L24:
        return r10;
    L17:
        if (r10 <= 2097152) goto L21;
        if (r2 == null) goto L24;
        r0 = new StringBuilder();
        r1 = "bitmap is over 2M, please check! url:";
        goto L15
    L21:
        if (r10 <= 1048576) goto L24;
        if (r2 == null) goto L24;
        r0 = new StringBuilder();
        r1 = "bitmap is over 1M, please check! url:";
    L25:
        return 0;
    }
}
