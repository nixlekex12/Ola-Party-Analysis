package com.yy.hiyo.camera.album.helpers;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends com.bumptech.glide.load.resource.bitmap.e {
    private int b;

    public m(int r1) {
        this.b = r1;
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NotNull MessageDigest r2) {
        Intrinsics.checkNotNullParameter(r2, "messageDigest");
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    @NotNull
    protected Bitmap c(@NotNull com.bumptech.glide.load.engine.bitmap_recycle.d r8, @NotNull Bitmap r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r8, "pool");
        Intrinsics.checkNotNullParameter(r9, "toTransform");
        Matrix r5 = new Matrix();
        r5.postRotate(this.b);
        Bitmap r12 = com.yy.base.memoryrecycle.b.d(r9, 0, 0, r9.getWidth(), r9.getHeight(), r5, true);
        Intrinsics.checkNotNullExpressionValue(r12, "createBitmap(toTransform…orm.height, matrix, true)");
        return r12;
    }
}
