package com.applovin.impl.sdk;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.PixelCopy$OnPixelCopyFinishedListener;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 {
    public static /* bridge */ /* synthetic */ void a(Window r0, Rect r1, Bitmap r2, PixelCopy$OnPixelCopyFinishedListener r3, Handler r4) {
        PixelCopy.request(r0, r1, r2, r3, r4);
    }
}
