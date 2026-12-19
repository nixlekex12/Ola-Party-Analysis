package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c0 extends c {
    private static final String b = "c0";
    private boolean a;

    static {
    }

    public c0() {
    }

    private void p(String r5) {
        if (r5 == null) goto L16;
        int r1 = r5.lastIndexOf("/");
        if (r1 >= 0) goto L8;
        com.ycloud.toolbox.log.c.e(b, "OFStretchFilter param is invalid:" + r5 + ",just return!!!");
        return;
    L8:
        String r2 = r5.substring(0, r1);
        int r3 = this.mFilterId;
        if ((-1) != r3) goto L14;
        int r6 = OrangeFilter.createEffectFromFile(this.mOFContext, r5, r2);
        this.mFilterId = r6;
        if (r6 > 0) goto L15;
        com.ycloud.toolbox.log.c.e(b, "createEffectFromFile failed.just return");
        this.a = false;
        return;
    L15:
        this.a = true;
        return;
    L14:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r3, r5, r2);
        goto L15
    L16:
        this.a = false;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        int r0 = this.mFilterId;
        if (r0 == (-1)) goto L5;
        OrangeFilter.destroyEffect(this.mOFContext, r0);
        this.mFilterId = -1;
    L5:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l(b, "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return b;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l(b, "init outputWidth=" + r3 + " outputHeight=" + r4);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r6, Object r7) {
        if (this.a == false) goto L5;
        OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, com.ycloud.gpuimagefilter.utils.b.k(r6), com.ycloud.gpuimagefilter.utils.b.m(this.mOutputWidth, this.mOutputHeight, this.mTexture.f()));
        super.drawToFrameBuffer(r6);
    L5:
        deliverToDownStream(r6);
        return true;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        com.ycloud.gpuimagefilter.param.t r1 = (com.ycloud.gpuimagefilter.param.t) r0.next().getValue();
        if ((r1.mOPType & 1) <= 0) goto L9;
        p(r1.b);
    L9:
        if ((r1.mOPType & 32) <= 0) goto L4;
        OrangeFilter.OF_EffectInfo r2 = new OrangeFilter.OF_EffectInfo();
        OrangeFilter.getEffectInfo(this.mOFContext, this.mFilterId, r2);
        int r4 = 0;
    L12:
        if (r4 >= r2.filterCount) goto L4;
        int r5 = r2.filterList[r4];
        OrangeFilter.setFilterParamf(this.mOFContext, r5, 0, r1.c);
        r4 = r4 + 1;
        goto L12
    }
}
