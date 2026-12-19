package com.yy.mediaframework.screenlive;

import android.view.Surface;

/* JADX INFO: loaded from: classes9.dex */
public interface ScreenSurfaceCallback {
    void attachSurface(Surface r1);

    void detachSurface();

    void surfaceChange(Surface r1);

    void surfaceCreated(Surface r1);

    void surfaceDestroyed(Surface r1);
}
