package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a0 extends c {
    private float a;
    private String b;

    public a0() {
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
        com.ycloud.toolbox.log.c.l("OFLookupTableFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "OFLookupTableFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        this.mFilterId = OrangeFilter.createFilter(this.mOFContext, "LookUpTableFilter");
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFLookupTableFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r12, Object r13) {
        OrangeFilter.applyFilter(this.mOFContext, this.mFilterId, r12.mTextureId, 3553, this.mTexture.f(), 3553, 0, 0, this.mOutputWidth, this.mOutputHeight, null);
        if (this.mFBOReuse == false) goto L5;
        super.swapTexture(r12);
    L6:
        deliverToDownStream(r12);
        return true;
    L5:
        super.drawToFrameBuffer(r12);
        goto L6
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L16;
        com.ycloud.gpuimagefilter.param.k r1 = (com.ycloud.gpuimagefilter.param.k) r0.next().getValue();
        String r2 = r1.b;
        if (r2 != null) goto L8;
    L10:
        float r3 = r1.a;
        if (this.a == r3) goto L4;
        if (r3 >= 0.0f) goto L15;
        r3 = 0.0f;
    L15:
        this.a = r3;
        OrangeFilter.OF_Paramf r4 = new OrangeFilter.OF_Paramf();
        OrangeFilter.getFilterParamfData(this.mOFContext, this.mFilterId, 0, r4);
        float r5 = r4.minVal;
        OrangeFilter.setFilterParamf(this.mOFContext, this.mFilterId, 0, r5 + ((r4.maxVal - r5) * r3));
        com.ycloud.toolbox.log.c.l("OFLookupTableFilter", "updateParams intensityParam: " + r3);
        goto L4
    L8:
        if (r2.equals(this.b) == true) goto L10;
        this.b = r2;
        OrangeFilter.setLookupTable(this.mOFContext, this.mFilterId, r2);
        com.ycloud.toolbox.log.c.l("OFLookupTableFilter", "updateParams setLookupTable: " + r2);
        goto L10
    }
}
