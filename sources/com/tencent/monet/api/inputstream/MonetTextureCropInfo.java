package com.tencent.monet.api.inputstream;

import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes4.dex */
public class MonetTextureCropInfo {

    @IntRange
    private int mCropBottom;

    @IntRange
    private int mCropLeft;

    @IntRange
    private int mCropRight;

    @IntRange
    private int mCropTop;

    public MonetTextureCropInfo(@IntRange int r1, @IntRange int r2, @IntRange int r3, @IntRange int r4) {
        this.mCropLeft = r1;
        this.mCropRight = r2;
        this.mCropTop = r3;
        this.mCropBottom = r4;
    }

    public int cropBottom() {
        return this.mCropBottom;
    }

    public int cropLeft() {
        return this.mCropLeft;
    }

    public int cropRight() {
        return this.mCropRight;
    }

    public int cropTop() {
        return this.mCropTop;
    }
}
