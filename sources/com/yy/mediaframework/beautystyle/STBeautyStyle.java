package com.yy.mediaframework.beautystyle;

/* JADX INFO: loaded from: classes8.dex */
public class STBeautyStyle extends AbstractStyle {
    public STBeautyStyle() {
        this.sMinParams = new float[]{0.0f, 0.0f, 0.15f, 0.0f};
        this.sDefaultParams = new float[]{0.375f, 0.0f, 0.2f, 0.38f, 0.7f};
        this.sMaxParams = new float[]{0.7f, 0.0f, 0.23f, 0.75f};
        this.mParams = new float[]{0.375f, 0.0f, 0.2f, 0.38f, 0.7f};
    }

    @Override // com.yy.mediaframework.beautystyle.AbstractStyle, com.yy.mediaframework.beautystyle.IBeautyStyle
    public void updateProgress(int r7) {
        this.mProgress = r7;
        int r0 = 0;
    L4:
        if (r0 >= 3) goto L6;
        this.mParams[r0] = calToRange(this.sMaxParams[r0], this.sMinParams[r0], this.sDefaultParams[r0], this.mProgress);
        r0 = r0 + 1;
        goto L4
    L6:
        this.mParams[3] = calToRange(this.sMaxParams[3], this.sMinParams[3], this.sDefaultParams[3], r7);
        this.mParams[4] = (r7 * 1.0f) / 100.0f;
    }
}
