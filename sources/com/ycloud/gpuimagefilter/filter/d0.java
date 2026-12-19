package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class d0 extends c {
    private OrangeFilter.OF_FrameData a;
    private float b;

    public d0() {
        setFrameBufferReuse(true);
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        int r0 = this.mFilterId;
        if (r0 == (-1)) goto L5;
        OrangeFilter.destroyFilter(this.mOFContext, r0);
        this.mFilterId = -1;
    L5:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("OFThinFaceFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "OFThinFaceFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        this.mFilterId = OrangeFilter.createFilter(this.mOFContext, "BasicThinFaceFilter");
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFThinFaceFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
        this.a = new OrangeFilter.OF_FrameData();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r19, Object r20) {
        OrangeFilter.OF_FrameData r2 = this.a;
        OrangeFilter.OF_FaceFrameData[] r3 = r19.mFaceFrameDataArr;
        r2.faceFrameDataArr = r3;
        if (r3 != null) goto L5;
        boolean r4 = false;
    L6:
        if (r4 == true) goto L8;
    L16:
        deliverToDownStream(r19);
        return true;
    L8:
        if (this.b <= 0.0f) goto L16;
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, r2);
        OrangeFilter.applyFilter(this.mOFContext, this.mFilterId, r19.mTextureId, 3553, this.mTexture.f(), 3553, 0, 0, this.mOutputWidth, this.mOutputHeight, this.a);
        if (r19.mDebugLog == false) goto L13;
        com.ycloud.toolbox.log.c.l("OFThinFaceFilter", "sample.mTextureId log : OFThinFaceFilter applyFilter mTextureId = " + r19.mTextureId + " to " + this.mTexture.f() + " mOutputWidth = " + this.mOutputWidth + " mOutputHeight = " + this.mOutputHeight + " mOFContext = " + this.mOFContext + " mFilterId = " + this.mFilterId);
    L13:
        if (this.mFBOReuse == false) goto L15;
        super.swapTexture(r19);
        goto L16
    L15:
        super.drawToFrameBuffer(r19);
        goto L16
    L5:
        r4 = true;
        goto L6
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        float r1 = ((com.ycloud.gpuimagefilter.param.u) r0.next().getValue()).a;
        if (r1 < 0.0f) goto L9;
        OrangeFilter.setFilterParamf(this.mOFContext, this.mFilterId, 0, r1);
    L9:
        if (this.b == r1) goto L4;
        com.ycloud.toolbox.log.c.l("OFThinFaceFilter", "updateParams thinFaceParam=" + r1);
        this.b = r1;
        goto L4
    }
}
