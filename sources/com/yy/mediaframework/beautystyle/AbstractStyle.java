package com.yy.mediaframework.beautystyle;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractStyle implements IBeautyStyle {
    Map<String, String> mParamMap;
    protected float[] mParams;
    protected int mProgress;
    protected float[] sDefaultParams;
    protected float[] sMaxParams;
    protected float[] sMinParams;

    public AbstractStyle() {
        this.sMinParams = new float[]{0.6f, 0.6f, 0.6f, 0.0f};
        float[] r2 = {0.67f, 0.75f, 0.7f, 0.1f, 0.7f};
        this.sDefaultParams = r2;
        this.sMaxParams = new float[]{0.75f, 0.9f, 0.75f, 0.2f};
        this.mParams = r2;
        this.mProgress = 50;
        this.mParamMap = new HashMap(5);
    }

    protected float calToRange(float r4, float r5, float r6, int r7) {
        if (r4 >= 0.0f) goto L6;
        r4 = 0.0f;
    L6:
        if (r5 >= 0.0f) goto L9;
        r5 = 0.0f;
    L9:
        if (r6 >= 0.0f) goto L11;
        r6 = 0.0f;
    L11:
        if (r7 >= 0) goto L14;
        r7 = 0;
    L14:
        if (r7 <= 50) goto L18;
        int r8 = Math.round(((((r4 - r6) / 50.0f) * Math.abs(r7 - 50)) + r6) * 1000.0f);
    L17:
        return r8 / 1000.0f;
    L18:
        if (r7 >= 50) goto L20;
        r8 = Math.round((r6 - (((r6 - r5) / 50.0f) * Math.abs(50 - r7))) * 1000.0f);
        goto L17
    L20:
        return r6;
    }

    @Override // com.yy.mediaframework.beautystyle.IBeautyStyle
    public void changeParams(int r2, float r3) {
        if (r2 > (-1)) goto L5;
        return;
    L5:
        if (r2 >= 4) goto L9;
        this.mParams[r2] = r3;
        return;
    }

    @Override // com.yy.mediaframework.beautystyle.IBeautyStyle
    public Map<String, String> getFilterParams() {
        this.mParamMap.put("0", String.valueOf(this.mParams[0]));
        this.mParamMap.put("1", String.valueOf(this.mParams[1]));
        this.mParamMap.put("2", String.valueOf(this.mParams[2]));
        this.mParamMap.put("3", String.valueOf(this.mParams[3]));
        this.mParamMap.put("4", String.valueOf(this.mParams[4]));
        return this.mParamMap;
    }

    @Override // com.yy.mediaframework.beautystyle.IBeautyStyle
    public void updateProgress(int r7) {
        this.mProgress = 100 - r7;
        int r0 = 0;
    L4:
        if (r0 >= 3) goto L6;
        this.mParams[r0] = calToRange(this.sMaxParams[r0], this.sMinParams[r0], this.sDefaultParams[r0], this.mProgress);
        r0 = r0 + 1;
        goto L4
    L6:
        this.mParams[3] = calToRange(this.sMaxParams[3], this.sMinParams[3], this.sDefaultParams[3], r7);
    }
}
