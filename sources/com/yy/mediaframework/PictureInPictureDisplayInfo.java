package com.yy.mediaframework;

import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class PictureInPictureDisplayInfo {
    public float bottomOffset;
    public float scaleRatio;

    public PictureInPictureDisplayInfo() {
        this.bottomOffset = 0.15f;
        this.scaleRatio = 0.83f;
    }

    public PictureInPictureDisplayInfo(float r2, float r3) {
        this.bottomOffset = 0.15f;
        this.scaleRatio = 0.83f;
        update(r2, r3);
    }

    public boolean equals(PictureInPictureDisplayInfo r3) {
        if (this.bottomOffset == r3.bottomOffset) goto L5;
    L7:
        return false;
    L5:
        if (this.scaleRatio != r3.scaleRatio) goto L7;
        return true;
    }

    public boolean equals(Object r1) {
        return super.equals(r1);
    }

    public String toString() {
        return String.format(Locale.getDefault(), "PictureInPictureDisplayInfo::bottomOffset = %f,scaleRatio = %f", new Object[]{Float.valueOf(this.bottomOffset), Float.valueOf(this.scaleRatio)});
    }

    public void update(float r1, float r2) {
        this.bottomOffset = r1;
        this.scaleRatio = r2;
    }
}
