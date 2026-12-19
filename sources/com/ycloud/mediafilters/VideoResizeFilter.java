package com.ycloud.mediafilters;

import android.content.Context;
import com.ycloud.gpuimagefilter.filter.c;
import com.ycloud.gpuimagefilter.param.a0;
import com.ycloud.toolbox.gles.utils.b;
import com.ycloud.toolbox.gles.utils.e;
import com.ycloud.toolbox.video.VideoModeUtils;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class VideoResizeFilter extends c {
    protected e mFrameBuffer;
    protected com.ycloud.toolbox.gles.render.e mMvpTextureRenderer;

    public VideoResizeFilter() {
    }

    private VideoModeUtils.a calcTextureRenderRect(int r5, int r6, int r7, int r8) {
        VideoModeUtils.a r0 = new VideoModeUtils.a(r5, r6);
        int r3 = 0;
        if ((r6 / r5) >= (r8 / r7)) goto L5;
        int r9 = (r7 * r6) / r8;
        r3 = (r5 - r9) / 2;
        r5 = r9;
        int r10 = 0;
    L6:
        r0.c = r3;
        r0.d = r10;
        r0.a = r5;
        r0.b = r6;
        return r0;
    L5:
        int r11 = (r8 * r5) / r7;
        r10 = (r6 - r11) / 2;
        r6 = r11;
        goto L6
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r1, int r2, int r3, boolean r4, int r5) {
        super.init(r1, r2, r3, r4, r5);
        this.mMvpTextureRenderer = new com.ycloud.toolbox.gles.render.e();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r10, Object r11) {
        if (r10.mWidth == this.mOutputWidth) goto L5;
    L8:
        this.mFrameBuffer.a();
        this.mMvpTextureRenderer.m(VideoModeUtils.VideoMode.AspectFill);
        this.mMvpTextureRenderer.o(r10.mTextureId, b.g, r10.mWidth, r10.mHeight, this.mOutputWidth, this.mOutputHeight);
        r10.mWidth = this.mOutputWidth;
        r10.mHeight = this.mOutputHeight;
        r10.mTextureId = this.mFrameBuffer.g();
        r10.mFrameBufferId = this.mFrameBuffer.e();
        this.mFrameBuffer.l();
        super.deliverToDownStream(r10);
        return true;
    L5:
        if (r10.mHeight != this.mOutputHeight) goto L8;
        super.deliverToDownStream(r10);
        return true;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void setOutputSize(int r2, int r3) {
        super.setOutputSize(r2, r3);
        this.mFrameBuffer = new e(this.mOutputWidth, this.mOutputHeight);
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        a0 r1 = (a0) r0.next().getValue();
        this.mOutputWidth = r1.a;
        this.mOutputHeight = r1.b;
        this.mFrameBuffer = new e(this.mOutputWidth, this.mOutputHeight);
        goto L4
    }
}
