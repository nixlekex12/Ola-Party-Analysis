package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class b0 extends c {
    private static final String f = "b0";
    private OrangeFilter.OF_FrameData a;
    private boolean b;
    private String c;
    private long d;

    static {
    }

    public b0() {
        this.c = "";
        this.d = -1;
    }

    private void p(String r5) {
        if (r5 != null) goto L5;
    L21:
        this.b = false;
        return;
    L5:
        if (this.c.equals(r5) == false) goto L7;
        return;
    L7:
        com.ycloud.toolbox.log.c.b(this, "OFPuzzleFilter.setOrangeFilterParams");
        if (r5.lastIndexOf("/") >= 0) goto L11;
        com.ycloud.toolbox.log.c.e(f, "Puzzle filter param is invalid:" + r5 + ",just return!!!");
        return;
    L11:
        String r1 = r5.substring(0, r5.lastIndexOf("/"));
        int r3 = this.mFilterId;
        if ((-1) != r3) goto L16;
        int r2 = OrangeFilter.createEffectFromFile(this.mOFContext, r5, r1);
        this.mFilterId = r2;
        if (r2 > 0) goto L18;
        com.ycloud.toolbox.log.c.e(this, "0FPuzzleFilter.setOrangeFilterParameter, OrangeFilter.createEffectFromFile fail: " + this.mFilterId);
    L18:
        if (this.mFilterId > 0) goto L20;
        com.ycloud.toolbox.log.c.e(this, "setOrangeFilerParams fail:  " + this.mFilterId);
        goto L21
    L20:
        this.c = r5;
        this.b = true;
        return;
    L16:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r3, r5, r1);
        goto L18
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
        com.ycloud.toolbox.log.c.l(f, "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return f;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l(f, "init outputWidth=" + r3 + " outputHeight=" + r4);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r6, Object r7) {
        if (this.b == true) goto L5;
    L15:
        deliverToDownStream(r6);
        return true;
    L5:
        if (this.d != (-1)) goto L7;
        this.d = r6.mTimestampMs;
        OrangeFilter.pauseEffectAnimation(this.mOFContext, this.mFilterId);
    L7:
        long r0 = r6.mTimestampMs;
        if (r0 >= this.d) goto L10;
        this.d = r0;
    L10:
        int r8 = (int) (r0 - this.d);
        if (r8 > 0) goto L14;
        r8 = 0;
    L14:
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, r8);
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, this.a);
        OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, com.ycloud.gpuimagefilter.utils.b.k(r6), com.ycloud.gpuimagefilter.utils.b.m(this.mOutputWidth, this.mOutputHeight, this.mTexture.f()));
        super.drawToFrameBuffer(r6);
        goto L15
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void updateParams() {
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r0 = this.mFilterInfo.i;
        if (r0 != null) goto L5;
    L10:
        this.b = false;
        return;
    L5:
        if (r0.entrySet().isEmpty() == true) goto L10;
        this.b = true;
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r1 = this.mFilterInfo.i.entrySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        String r2 = ((com.ycloud.gpuimagefilter.param.q) r1.next().getValue()).a;
        p(r2);
        com.ycloud.toolbox.log.c.l(f, "OFPuzzleFilter updateParams:" + r2);
        goto L8
    }
}
