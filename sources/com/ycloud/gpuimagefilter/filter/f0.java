package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f0 extends c {
    private OrangeFilter.OF_FrameData a;
    public Map<Integer, Float> b;

    public f0() {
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
        this.mFilterId = OrangeFilter.createFilter(this.mOFContext, "FaceLiftingOptFilter");
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFThinFaceFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
        this.a = new OrangeFilter.OF_FrameData();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r20, Object r21) {
        OrangeFilter.OF_FrameData r2 = this.a;
        OrangeFilter.OF_FaceFrameData[] r3 = r20.mFaceFrameDataArr;
        r2.faceFrameDataArr = r3;
        if (r3 != null) goto L5;
        boolean r4 = false;
    L6:
        if (r4 == false) goto L15;
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, r2);
        int r8 = this.mOFContext;
        int r9 = this.mFilterId;
        int r10 = r20.mTextureId;
        int r12 = this.mTexture.f();
        int r5 = this.mOutputWidth;
        int r6 = this.mOutputHeight;
        if (r4 == false) goto L10;
        OrangeFilter.OF_FrameData r7 = this.a;
    L11:
        OrangeFilter.applyFilter(r8, r9, r10, 3553, r12, 3553, 0, 0, r5, r6, r7);
        if (this.mFBOReuse == false) goto L14;
        super.swapTexture(r20);
        goto L15
    L14:
        super.drawToFrameBuffer(r20);
        goto L15
    L10:
        r7 = null;
    L15:
        deliverToDownStream(r20);
        return true;
    L5:
        r4 = true;
        goto L6
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        Map<Integer, Float> r1 = ((com.ycloud.gpuimagefilter.param.w) r0.next().getValue()).a;
        this.b = r1;
        if (r1 == null) goto L4;
        if (r1.isEmpty() == true) goto L4;
        Iterator<Map.Entry<Integer, Float>> r2 = this.b.entrySet().iterator();
    L11:
        if (r2.hasNext() == false) goto L4;
        Map.Entry<Integer, Float> r3 = r2.next();
        OrangeFilter.setFilterParamf(this.mOFContext, this.mFilterId, r3.getKey().intValue(), r3.getValue().floatValue());
        goto L11
    }
}
