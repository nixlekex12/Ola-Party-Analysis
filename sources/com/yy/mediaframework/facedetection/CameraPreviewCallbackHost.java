package com.yy.mediaframework.facedetection;

import android.hardware.Camera;
import com.yy.mediaframework.CameraInterface;
import com.yy.mediaframework.CameraUtils;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.YMFLiveAPI;
import com.yy.mediaframework.YYCamera;
import com.yy.mediaframework.extra.YYSeiData;
import com.yy.mediaframework.utils.YMFLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes8.dex */
public class CameraPreviewCallbackHost implements Camera.PreviewCallback {
    private ArrayList<PreviewFrameCallback> mCameraPreviewClientList;
    private int previewHeight;
    private int previewWidth;
    private Object syncLock;

    public CameraPreviewCallbackHost() {
        this.mCameraPreviewClientList = new ArrayList();
        this.syncLock = new Object();
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] r11, Camera r12) {
        if (r11 != null) goto L4;
    L35:
        YMFLog.warn(this, "[CCapture]", " cameraDataBuffer is old");
        return;
    L4:
        if (CameraUtils.queryCameraBufferHashCode(r11.hashCode()) == false) goto L35;
        Object r0 = this.syncLock;
        monitor-enter(r0);
        ArrayList<PreviewFrameCallback> r1 = this.mCameraPreviewClientList;     // Catch: Throwable -> L32
        if (r1 != null) goto L11;
    L29:
        monitor-exit(r0);     // Catch: Throwable -> L32
        CameraInterface.getInstance().addCallbackBuffer(r11);
        return;
    L11:
        if (r1.size() <= 0) goto L29;
        Iterator<PreviewFrameCallback> r2 = this.mCameraPreviewClientList.iterator();     // Catch: Exception -> L27 Throwable -> L32
    L13:
        if (r2.hasNext() == false) goto L29;
        PreviewFrameCallback r3 = r2.next();     // Catch: Exception -> L27 Throwable -> L32
        if (r3 == null) goto L13;
        YYSeiData r4 = new YYSeiData();     // Catch: Exception -> L27 Throwable -> L32
        r4.cameraRotation = CameraInterface.getInstance().getRotation();     // Catch: Exception -> L27 Throwable -> L32
        r3.onPreviewFrameAvailable(17, r11, r12.getParameters().getPreviewSize().width, r12.getParameters().getPreviewSize().height, r12, r4);     // Catch: Exception -> L27 Throwable -> L32
        if (r4.data == null) goto L13;
        Queue<YYSeiData> r5 = CameraInterface.getInstance().getYYSeiQueue();     // Catch: Exception -> L27 Throwable -> L32
        if (YMFLiveAPI.getInstance().getEncodeStreamFlag() == Constant.EncodedStream.CameraStream) goto L22;
        r5.clear();     // Catch: Exception -> L27 Throwable -> L32
        goto L13
    L22:
        if (r5.size() <= 2) goto L24;
        r5.poll();     // Catch: Exception -> L27 Throwable -> L32
    L24:
        r5.offer(r4);     // Catch: Exception -> L27 Throwable -> L32
        goto L13
    L27:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", " ui code error " + e.toString());     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    }

    public void registerCallback(PreviewFrameCallback r3) {
        Object r0 = this.syncLock;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.mCameraPreviewClientList.contains(r3) == true) goto L7;
        this.mCameraPreviewClientList.add(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public void setPreviewCallbackWithBuffer() {
        YMFLog.info(this, "[Preview ]", "CameraPreviewCallbackHost setPreviewCallbackWithBuffer");
        YYCamera.getInstance().setPreviewCallbackWithBuffer(this);
    }

    public void unregisterCallback(PreviewFrameCallback r3) {
        Object r0 = this.syncLock;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.mCameraPreviewClientList.contains(r3) == false) goto L7;
        this.mCameraPreviewClientList.remove(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public void updatePreviewSize(int r1, int r2) {
        this.previewHeight = r2;
        this.previewWidth = r1;
    }
}
