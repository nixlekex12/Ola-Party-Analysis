package com.ycloud.api.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import com.ycloud.gpuimagefilter.filter.m;

/* JADX INFO: loaded from: classes4.dex */
public class BaseImageView extends SurfaceView {
    private Context a;
    private com.ycloud.imageprocess.a b;

    public BaseImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = r1;
        this.b = new com.ycloud.imageprocess.a(this, r1);
    }

    public BaseImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = r1;
        this.b = new com.ycloud.imageprocess.a(this, r1);
    }

    public m getImageFilterSessionWrapper() {
        com.ycloud.imageprocess.a r0 = this.b;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.a();
    }

    public void setFaceDetectionListener(com.ycloud.facedetection.b r2) {
        com.ycloud.imageprocess.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.d(r2);
        return;
    }

    public void setImageProcessListener(com.ycloud.api.process.c r1) {
    }

    public void setPreMultiplyAlpha(boolean r1) {
    }
}
