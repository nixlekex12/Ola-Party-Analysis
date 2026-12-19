package com.yy.mediaframework.beautystyle;

/* JADX INFO: loaded from: classes8.dex */
public class MagicBeautyNewStyle extends AbstractStyle {
    public MagicBeautyNewStyle() {
        this.sMinParams = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.sDefaultParams = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        this.sMaxParams = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        this.mParams = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
    }

    @Override // com.yy.mediaframework.beautystyle.AbstractStyle, com.yy.mediaframework.beautystyle.IBeautyStyle
    public void updateProgress(int r6) {
        this.mProgress = r6;
        int r7 = 0;
    L4:
        if (r7 >= 4) goto L6;
        this.mParams[r7] = calToRange(this.sMaxParams[r7], this.sMinParams[r7], 0.5f, this.mProgress);
        r7 = r7 + 1;
        goto L4
    }
}
