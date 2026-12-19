package com.ycloud.toolbox.camera.core;

import android.annotation.TargetApi;
import android.hardware.Camera;
import com.ycloud.api.videorecord.CameraDataUtils;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(15)
public class g {
    public CameraDataUtils.CameraFacing a;
    private long b;
    public CameraDataUtils.CameraState c;
    public int d;
    public int e;
    public boolean f;
    public String g;
    public int h;
    public int[] i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public CameraDataUtils.CameraResolutionMode n;

    public g(CameraDataUtils.CameraFacing r4) {
        CameraDataUtils.CameraFacing r0 = CameraDataUtils.CameraFacing.FacingUnknown;
        this.a = r0;
        this.b = -1;
        this.c = CameraDataUtils.CameraState.CameraStateClosed;
        this.g = "";
        this.h = 17;
        this.i = new int[2];
        this.n = CameraDataUtils.CameraResolutionMode.CAMERA_RESOLUTION_PRECISE_MODE;
        this.a = r4;
        if (r4 == r0) goto L5;
        a();
        return;
    L5:
        com.ycloud.toolbox.log.c.e("CameraInfoX", "Camera Facing is unknown");
    }

    public g(g r4) {
        CameraDataUtils.CameraFacing r0 = CameraDataUtils.CameraFacing.FacingUnknown;
        this.a = r0;
        this.b = -1;
        this.c = CameraDataUtils.CameraState.CameraStateClosed;
        this.g = "";
        this.h = 17;
        this.i = new int[2];
        this.n = CameraDataUtils.CameraResolutionMode.CAMERA_RESOLUTION_PRECISE_MODE;
        CameraDataUtils.CameraFacing r1 = r4.d();
        this.a = r1;
        if (r1 == r0) goto L5;
        a();
    L6:
        c(r4);
        return;
    L5:
        com.ycloud.toolbox.log.c.e("CameraInfoX", "Camera Facing is unknown");
        goto L6
    }

    private void a() {
        if (this.a != CameraDataUtils.CameraFacing.FacingFront) goto L5;
        boolean r0 = true;
    L6:
        this.j = r0;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void b(Camera.Parameters r2) {
        this.d = r2.getPreviewSize().width;
        this.e = r2.getPreviewSize().height;
        this.h = r2.getPreviewFormat();
        this.g = r2.getFocusMode();
        this.f = r2.getVideoStabilization();
        r2.getPreviewFpsRange(this.i);
    }

    public void c(g r5) {
        this.a = r5.a;
        this.c = r5.c;
        this.d = r5.d;
        this.e = r5.e;
        this.f = r5.f;
        this.g = r5.g;
        this.h = r5.h;
        System.arraycopy(r5.i, 0, this.i, 0, 2);
        this.j = r5.j;
        this.k = r5.k;
        this.l = r5.l;
        this.m = r5.m;
        this.n = r5.n;
    }

    public CameraDataUtils.CameraFacing d() {
        return this.a;
    }

    public long e() {
        return this.b;
    }

    public boolean f() {
        return this.j;
    }

    public void g() {
        this.c = CameraDataUtils.CameraState.CameraStateClosed;
        this.d = 0;
        this.e = 0;
        this.f = false;
        this.g = "";
        this.h = 17;
        int[] r1 = this.i;
        r1[0] = 0;
        r1[1] = 0;
        this.k = 0;
        this.l = 0;
        this.b = -1;
        this.n = CameraDataUtils.CameraResolutionMode.CAMERA_RESOLUTION_PRECISE_MODE;
    }

    public void h(CameraDataUtils.CameraFacing r2) {
        if (this.a == r2) goto L6;
        this.a = r2;
        a();
        com.ycloud.toolbox.log.c.l("CameraInfoX", "setCameraFacing:" + this.a);
        return;
    }

    public void i(long r1) {
        this.b = r1;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(" CameraInfo:");
        r0.append(" mCameraFacing-");
        r0.append(this.a);
        r0.append(" mCameraLinkID-");
        r0.append(this.b);
        r0.append(" mState-");
        r0.append(this.c);
        r0.append(" mPreviewWidth-");
        r0.append(this.d);
        r0.append(" mPreviewHeight-");
        r0.append(this.e);
        r0.append(" mVideoStabilization-");
        r0.append(this.f);
        r0.append(" mFocusMode-");
        String r1 = this.g;
        if (r1 != null) goto L5;
        r1 = "null";
    L5:
        r0.append(r1);
        r0.append(" mCameraFacingFront-");
        r0.append(this.j);
        r0.append(" mPreviewFpsRange-");
        r0.append("[");
        r0.append(this.i[0]);
        r0.append(", ");
        r0.append(this.i[1]);
        r0.append("]");
        r0.append(" mDisplayRotation-");
        r0.append(this.k);
        r0.append(" mDisplayOrientation-");
        r0.append(this.l);
        r0.append(" mResolutionMode-");
        r0.append(this.n);
        r0.append(" mCameraOrientation-");
        r0.append(this.m);
        return r0.toString();
    }
}
