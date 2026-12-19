package com.ycloud.toolbox.camera.core;

import com.ycloud.api.videorecord.CameraDataUtils;

/* JADX INFO: loaded from: classes5.dex */
public interface j {
    void onCameraOpenFail(CameraDataUtils.CameraFacing r1, String r2);

    void onCameraOpenSuccess(CameraDataUtils.CameraFacing r1);

    void onCameraPreviewParameter(CameraDataUtils.CameraFacing r1, g r2);

    void onCameraRelease(CameraDataUtils.CameraFacing r1);
}
