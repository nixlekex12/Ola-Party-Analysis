package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class v extends c {
    private boolean a;

    public v() {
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
        com.ycloud.toolbox.log.c.l("OFColorTableFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "OFColorTableFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFColorTableFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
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
        if (r0.hasNext() == false) goto L18;
        com.ycloud.gpuimagefilter.param.f r1 = (com.ycloud.gpuimagefilter.param.f) r0.next().getValue();
        String r2 = r1.a;
        if (r2 == null) goto L7;
        int r4 = r2.lastIndexOf("/");
        if (r4 < 0) goto L11;
        String r3 = r2.substring(0, r4);
        int r6 = this.mFilterId;
        if ((-1) != r6) goto L16;
        this.mFilterId = OrangeFilter.createEffectFromFile(this.mOFContext, r2, r3);
    L17:
        this.a = true;
        com.ycloud.toolbox.log.c.l("OFColorTableFilter", "updateParams mColorTableParam=" + r1.a);
        goto L4
    L16:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r6, r2, r3);
        goto L17
    L11:
        com.ycloud.toolbox.log.c.e("OFColorTableFilter", "ColorTableFilter param is invalid:" + r2 + ",just return!!!");
        return;
    L7:
        this.a = false;
        return;
    }
}
