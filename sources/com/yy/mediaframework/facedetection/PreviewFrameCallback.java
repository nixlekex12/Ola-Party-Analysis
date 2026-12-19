package com.yy.mediaframework.facedetection;

import android.hardware.Camera;
import com.yy.mediaframework.extra.YYSeiData;

/* JADX INFO: loaded from: classes8.dex */
public interface PreviewFrameCallback {
    void onPreviewFrameAvailable(int r1, byte[] r2, int r3, int r4, Camera r5, YYSeiData r6);
}
