package com.tp.adx.sdk.util;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public class a implements ImageUrlLoader.HttpLoadListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ImageLoader c;

    public a(ImageLoader r1, int r2, int r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // com.tp.adx.sdk.util.ImageUrlLoader.HttpLoadListener
    public void onLoadFail(ResourceEntry r3, String r4) {
        Message r5 = this.c.e.obtainMessage();
        r5.what = 2;
        Bundle r0 = new Bundle();
        r0.putString("image_key", r3.resourceUrl);
        r5.setData(r0);
        this.c.e.sendMessage(r5);
    }

    @Override // com.tp.adx.sdk.util.ImageUrlLoader.HttpLoadListener
    public void onLoadSuccess(ResourceEntry r5) {
        Message r0 = this.c.e.obtainMessage();
        r0.what = 1;
        Bundle r1 = new Bundle();
        r1.putString("image_key", r5.resourceUrl);
        r0.setData(r1);
        Bitmap r2 = this.c.getBitmapFromDiskCache(r5, this.a, this.b);
        if (r2 == null) goto L5;
        this.c.addBitmapToMemoryCache(r5.resourceUrl, r2);
    L5:
        this.c.e.sendMessage(r0);
    }
}
