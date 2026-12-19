package com.ycloud.ymrmodel;

import com.orangefilter.OrangeFilter;
import com.ycloud.toolbox.gles.utils.b;

/* JADX INFO: loaded from: classes5.dex */
public class EncodeMediaSample {
    public long mAndoridPtsNanos;
    public OrangeFilter.OF_BodyFrameData[] mBodyFrameDataArr;
    public int mClipHeight;
    public int mClipWidth;
    public OrangeFilter.OF_FaceFrameData[] mFaceFrameDataArr;
    public int mHeight;
    public float[] mTransform;
    public int mWidth;

    public EncodeMediaSample() {
        this.mTransform = new float[16];
    }

    public void assigne(YYMediaSample r3) {
        this.mWidth = r3.mWidth;
        this.mHeight = r3.mHeight;
        this.mClipWidth = r3.mClipWidth;
        this.mClipHeight = r3.mClipHeight;
        this.mAndoridPtsNanos = r3.mAndoridPtsNanos;
        this.mTransform = r3.mTransform;
        this.mFaceFrameDataArr = r3.mFaceFrameDataArr;
        this.mBodyFrameDataArr = r3.mBodyFrameDataArr;
    }

    public void reset() {
        this.mWidth = 0;
        this.mHeight = 0;
        this.mClipWidth = 0;
        this.mClipHeight = 0;
        this.mAndoridPtsNanos = 0;
        float[] r1 = b.g;
        float[] r2 = this.mTransform;
        System.arraycopy(r1, 0, r2, 0, r2.length);
        this.mFaceFrameDataArr = null;
        this.mBodyFrameDataArr = null;
    }
}
