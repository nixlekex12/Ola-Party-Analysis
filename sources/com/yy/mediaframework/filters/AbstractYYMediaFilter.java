package com.yy.mediaframework.filters;

import com.yy.mediaframework.IMediaFilter;
import com.yy.mediaframework.model.YYMediaSample;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractYYMediaFilter implements IMediaFilter {
    final float[] SLAVE_VEX_RIGHT_BOTTOM;
    protected ArrayList<IMediaFilter> mDownStreamList;
    protected int mImageHeight;
    protected int mImageWidth;
    protected int mOutputHeight;
    protected int mOutputWidth;
    protected FloatBuffer mSlaveVertexBuffer;

    protected AbstractYYMediaFilter() {
        this.mDownStreamList = new ArrayList();
        this.mImageWidth = 0;
        this.mImageHeight = 0;
        this.mOutputWidth = 0;
        this.mOutputHeight = 0;
        float[] r1 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, -1.0f, 1.0f, -1.0f};
        this.SLAVE_VEX_RIGHT_BOTTOM = r1;
        FloatBuffer r2 = ByteBuffer.allocateDirect(r1.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mSlaveVertexBuffer = r2;
        r2.put(r1).position(0);
    }

    public AbstractYYMediaFilter addDownStream(IMediaFilter r2) {
        if (this.mDownStreamList.indexOf(r2) >= 0) goto L5;
        this.mDownStreamList.add(r2);
    L5:
        return this;
    }

    public boolean checkImageSizeUpdated(int r2, int r3, boolean r4) {
        if (r2 == this.mImageWidth) goto L5;
    L9:
        if (r4 == false) goto L13;
        this.mImageWidth = r2;
        this.mImageHeight = r3;
        return true;
    L13:
        return true;
    L5:
        if (r3 != this.mImageHeight) goto L9;
        return false;
    }

    public boolean checkOuptuSizeUpdate(int r2, int r3, boolean r4) {
        if (r2 == this.mOutputWidth) goto L5;
    L9:
        if (r4 == false) goto L13;
        this.mOutputWidth = r2;
        this.mOutputHeight = r3;
        return true;
    L13:
        return true;
    L5:
        if (r3 != this.mOutputHeight) goto L9;
        return false;
    }

    public void deInit() {
    }

    public boolean deliverToDownStream(YYMediaSample r3) {
        Iterator<IMediaFilter> r0 = this.mDownStreamList.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().processMediaSample(r3, this);
        goto L4
    L6:
        return false;
    }

    @Override // com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        return false;
    }

    public void removeAllDownStream() {
        this.mDownStreamList.clear();
    }

    public void removeDownStream(IMediaFilter r2) {
        this.mDownStreamList.remove(r2);
    }

    public void setImageSize(int r1, int r2) {
        this.mImageHeight = r2;
        this.mImageWidth = r1;
    }

    public void setOutputSize(int r1, int r2) {
        this.mOutputWidth = r1;
        this.mOutputHeight = r2;
    }
}
