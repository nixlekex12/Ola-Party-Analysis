package org.twebrtc;

import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public interface CameraEnumerator {
    CameraVideoCapturer createCapturer(String r1, CameraVideoCapturer.CameraEventsHandler r2);

    String[] getDeviceNames();

    List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(String r1);

    boolean isBackFacing(String r1);

    boolean isFrontFacing(String r1);
}
