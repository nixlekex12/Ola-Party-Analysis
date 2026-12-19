package com.tp.ads;

import android.content.Context;
import android.graphics.Bitmap;
import com.tp.adx.sdk.util.BitmapUtil;
import com.tp.adx.sdk.util.ImageLoader;

/* JADX INFO: loaded from: classes4.dex */
public class h implements ImageLoader.ImageLoaderListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ com.tp.adx.sdk.ui.e b;

    public h(com.tp.adx.sdk.ui.e r1, Context r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // com.tp.adx.sdk.util.ImageLoader.ImageLoaderListener
    public void onFail(String r1, String r2) {
    }

    @Override // com.tp.adx.sdk.util.ImageLoader.ImageLoaderListener
    public void onSuccess(String r2, Bitmap r3) {
        if (r3 == null) goto L12;
        this.b.b.setImageBitmap(r3);     // Catch: Throwable -> L7
        com.tp.adx.sdk.ui.e r4 = this.b;     // Catch: Throwable -> L7
        r4.c = BitmapUtil.blurBitmap(this.a, r3);     // Catch: Throwable -> L7
        com.tp.adx.sdk.ui.e r5 = this.b;     // Catch: Throwable -> L7
        Bitmap r6 = r5.c;     // Catch: Throwable -> L7
        if (r6 == null) goto L13;
        r5.d.setImageBitmap(r6);     // Catch: Throwable -> L7
        return;
    L13:
        return;
    L7:
        th = move-exception;
        th.printStackTrace();
        return;
    }
}
