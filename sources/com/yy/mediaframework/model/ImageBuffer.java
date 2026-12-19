package com.yy.mediaframework.model;

import android.graphics.ImageFormat;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class ImageBuffer {
    public ByteBuffer mDataBuffer;
    public int mHeight;
    public int mImageFormat;
    public int mWidth;

    public ImageBuffer() {
        this.mImageFormat = 17;
    }

    public void clear() {
        ByteBuffer r0 = this.mDataBuffer;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    public int imageSize() {
        return ((this.mWidth * this.mHeight) * ImageFormat.getBitsPerPixel(this.mImageFormat)) / 8;
    }
}
