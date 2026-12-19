package com.yy.mediaframework.screenshot;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes9.dex */
public interface ScreenShotCallback {
    void onError(Throwable r1);

    void onTaked(Bitmap r1);
}
