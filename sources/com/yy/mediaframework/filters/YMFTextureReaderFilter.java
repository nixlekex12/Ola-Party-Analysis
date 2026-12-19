package com.yy.mediaframework.filters;

import com.yy.mediaframework.gpuimage.adapter.GlTextureImageReader;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class YMFTextureReaderFilter extends AbstractYYMediaFilter {
    private VideoLiveFilterContext mFilterContext;
    private GlTextureImageReader mGlImageReader;
    private int mHeight;
    private int mWidth;

    public YMFTextureReaderFilter(VideoLiveFilterContext r1) {
        this.mFilterContext = r1;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
        GlTextureImageReader r0 = this.mGlImageReader;
        if (r0 == null) goto L6;
        r0.destroy();
        this.mGlImageReader = null;
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r5, Object r6) {
        if (r5.mMasterTextureId >= 0) goto L5;
    L22:
        return false;
    L5:
        if (r5.mTextureTarget != 3553) goto L22;
        r5.addRef();
        GlTextureImageReader r7 = this.mGlImageReader;
        if (r7 != null) goto L10;
    L13:
        if (r7 == null) goto L15;
        r7.destroy();
    L15:
        this.mGlImageReader = new GlTextureImageReader(this.mFilterContext.getAndroidContext(), r5.mWidth, r5.mHeight);
        this.mWidth = r5.mWidth;
        this.mHeight = r5.mHeight;
    L16:
        byte[] r8 = this.mGlImageReader.read(r5.mMasterTextureId, r5.mWidth, r5.mHeight);
        if (r8 != null) goto L20;
        YMFLog.error(this, "[Util    ]", " GlImageReader read failed .");
        r5.decRef();
        return false;
    L20:
        r5.mRGBABytes = r8;
        r5.mImageFormat = 36;
        deliverToDownStream(r5);
        r5.decRef();
        return true;
    L10:
        if (this.mWidth != r5.mWidth) goto L13;
        if (this.mHeight == r5.mHeight) goto L16;
        goto L13
    }
}
