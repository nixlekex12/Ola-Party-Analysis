package com.ycloud.ymrmodel;

import android.graphics.ImageFormat;
import com.ycloud.api.common.SampleType;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class ImageBuffer extends YYMediaSampleBase {
    public ByteBuffer mDataBuffer;
    public int mHeight;
    public int mImageFormat;
    public int mWidth;

    public ImageBuffer() {
        this.mImageFormat = 17;
        this.mSampleType = SampleType.VIDEO;
    }

    public void clear() {
        ByteBuffer r0 = this.mDataBuffer;
        if (r0 == null) goto L6;
        r0.clear();
        this.mDataBuffer.position(0);
        return;
    }

    public int imageSize() {
        return ((this.mWidth * this.mHeight) * ImageFormat.getBitsPerPixel(this.mImageFormat)) / 8;
    }
}
