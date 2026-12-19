package com.yy.mediaframework;

import com.yy.mediaframework.model.Rect;

/* JADX INFO: loaded from: classes8.dex */
public interface CameraListener {
    void notifyCameraOpenFail(String r1);

    void notifyCameraOpenSuccess();

    void notifyCameraPreviewParameter(int r1, int r2, int r3, CameraInterface.CameraResolutionMode r4);

    void onCameraExposureAreaChanged(Rect r1);

    void onCameraFocusAreaChanged(Rect r1);

    void onDualOpen(boolean r1);

    void onDualPictureSwitch();

    void reSetEncodingState();
}
