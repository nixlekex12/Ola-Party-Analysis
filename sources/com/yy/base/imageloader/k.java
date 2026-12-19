package com.yy.base.imageloader;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k {
    public static void a(g.d r0, Bitmap r1, boolean r2, @Nullable DataSource r3) {
        r0.onResourceReady(r1);
    }

    public static /* bridge */ /* synthetic */ void b(g.d r0, Object r1, boolean r2, @Nullable DataSource r3) {
        r0.onResourceReady((Bitmap) r1, r2, r3);
    }
}
