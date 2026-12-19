package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class t extends c {
    public t() {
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
        com.ycloud.toolbox.log.c.l("OFBeautyFaceFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "OFBeautyFaceFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        this.mFilterId = OrangeFilter.createFilter(r6, "BeautyFilter6");
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFBeautyFaceFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r12, Object r13) {
        com.ycloud.toolbox.gles.utils.d.a("OFBeautyFilter processMediaSample start");
        OrangeFilter.applyFilter(this.mOFContext, this.mFilterId, r12.mTextureId, 3553, this.mTexture.f(), 3553, 0, 0, this.mOutputWidth, this.mOutputHeight, null);
        if (r12.mDebugLog == false) goto L6;
        com.ycloud.toolbox.log.c.l("OFBeautyFaceFilter", " sample.mTextureId log : OFBeautyFaceFilter applyFilter mTextureId = " + r12.mTextureId + " to " + this.mTexture.f() + " mOutputWidth = " + this.mOutputWidth + " mOutputHeight = " + this.mOutputHeight + " mOFContext = " + this.mOFContext + " mFilterId = " + this.mFilterId);
    L6:
        if (this.mFBOReuse == false) goto L8;
        super.swapTexture(r12);
    L9:
        com.ycloud.toolbox.gles.utils.d.a("processMediaSample end");
        deliverToDownStream(r12);
        return true;
    L8:
        super.drawToFrameBuffer(r12);
        goto L9
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        float r1 = ((com.ycloud.gpuimagefilter.param.d) r0.next().getValue()).a;
        if (r1 < 0.0f) goto L8;
        OrangeFilter.setFilterParamf(this.mOFContext, this.mFilterId, 0, r1);
    L8:
        com.ycloud.toolbox.log.c.l("OFBeautyFaceFilter", "updateParams beautyFaceParam=" + r1);
        goto L4
    }
}
