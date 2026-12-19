package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class g extends c {
    private com.ycloud.toolbox.gles.render.d a;
    private float b;

    public g() {
        this.b = 0.5f;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        super.destroy();
        com.ycloud.toolbox.gles.render.d r0 = this.a;
        if (r0 == null) goto L5;
        r0.a();
        this.a = null;
    L5:
        this.mIsInit = false;
        com.ycloud.toolbox.log.c.l("FadeBlendFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "FadeBlendFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r1, int r2, int r3, boolean r4, int r5) {
        super.init(r1, r2, r3, r4, r5);
        this.a = new com.ycloud.toolbox.gles.render.d();
        com.ycloud.toolbox.log.c.l("FadeBlendFilter", "init outputWidth=" + r2 + " outputHeight=" + r3 + " isExtTexture" + r4);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r10, Object r11) {
        if (r10.mTextureId1 == (-1)) goto L5;
        this.mFrameBuffers[0].a();
        this.a.f(r10.mTextureId, r10.mTextureId1, this.b, com.ycloud.toolbox.gles.utils.b.h, 2, com.ycloud.toolbox.gles.utils.b.j, 2);
        r10.mTextureId = this.mFrameBuffers[0].g();
        r10.mFrameBufferId = this.mFrameBuffers[0].e();
        this.mFrameBuffers[0].l();
    L5:
        deliverToDownStream(r10);
        return true;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        float r1 = ((com.ycloud.gpuimagefilter.param.i) r0.next().getValue()).a;
        if (r1 < 0.0f) goto L10;
        if (r1 > 1.0f) goto L10;
        this.b = r1;
    L10:
        com.ycloud.toolbox.log.c.l("FadeBlendFilter", "updateParams tweenFactor=" + r1);
        goto L4
    }
}
