package com.yy.videoplayer.decoder;

import android.view.Surface;
import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
public interface VideoSurfaceListener {
    void onSurfaceChanged(Surface r1, int r2, int r3, int r4, VideoConstant.OrientationType r5, VideoConstant.ScaleMode r6);

    void onSurfaceCreated(Surface r1);

    void onSurfaceDestroyed(Surface r1, boolean r2);

    void onSurfaceParentSizeChanged(View r1, int r2, int r3, int r4, VideoConstant.OrientationType r5, VideoConstant.ScaleMode r6);

    void onSurfaceRedraw();
}
