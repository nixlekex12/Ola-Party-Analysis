package com.tp.ads;

import android.graphics.Bitmap;
import com.tp.adx.sdk.ui.InnerActivity;
import com.tp.adx.sdk.util.BitmapUtil;
import com.tp.adx.sdk.util.ImageLoader;

/* JADX INFO: loaded from: classes4.dex */
public class d implements ImageLoader.ImageLoaderListener {
    public final /* synthetic */ InnerActivity a;

    public d(InnerActivity r1) {
        this.a = r1;
    }

    @Override // com.tp.adx.sdk.util.ImageLoader.ImageLoaderListener
    public void onFail(String r1, String r2) {
    }

    @Override // com.tp.adx.sdk.util.ImageLoader.ImageLoaderListener
    public void onSuccess(String r1, Bitmap r2) {
        if (r2 == null) goto L5;
        this.a.p.setImageBitmap(r2);
        InnerActivity r3 = this.a;
        r3.V = BitmapUtil.blurBitmap(r3, r2);
        return;
    }
}
