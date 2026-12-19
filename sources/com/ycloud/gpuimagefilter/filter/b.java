package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b extends c {
    private OrangeFilter.OF_FrameData a;
    private boolean b;
    private h0 c;
    private String d;

    public b() {
    }

    private void p(String r5) {
        if (r5 == null) goto L20;
        int r1 = r5.lastIndexOf("/");
        if (r1 >= 0) goto L7;
        return;
    L7:
        String r2 = r5.substring(0, r1);
        int r3 = this.mFilterId;
        if ((-1) != r3) goto L10;
        this.mFilterId = OrangeFilter.createEffectFromFile(this.mOFContext, r5, r2);
    L12:
        if (this.mFilterId > 0) goto L15;
        this.b = false;
        return;
    L15:
        this.d = r5;
        OrangeFilter.OF_EffectInfo r6 = new OrangeFilter.OF_EffectInfo();
        OrangeFilter.getEffectInfo(this.mOFContext, this.mFilterId, r6);
        if (r6.version < 4) goto L18;
        OrangeFilter.setEffectMirrorMode(this.mOFContext, this.mFilterId, 2);
    L19:
        registerOFCallbackMsg();
        this.b = true;
        return;
    L18:
        OrangeFilter.setEffectMirrorMode(this.mOFContext, this.mFilterId, 1);
        goto L19
    L10:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r3, r5, r2);
        goto L12
    L20:
        this.b = false;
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
        com.ycloud.toolbox.log.c.l("ARGiftFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("ARGiftFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
        this.a = new OrangeFilter.OF_FrameData();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r8, Object r9) {
        com.ycloud.toolbox.gles.utils.d.a("ARGiftFilter process() begin");
        if (this.b == false) goto L25;
        OrangeFilter.OF_FaceFrameData[] r10 = r8.mFaceFrameDataArr;
        if (r10.length <= 0) goto L8;
        this.a.faceFrameDataArr = r10;
    L13:
        OrangeFilter.OF_FrameData r11 = this.a;
        r11.segmentFrameData = r8.mSegmentFrameData;
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, r11);
        long r1 = r8.mTimestampMs;
        if (r1 <= 0) goto L17;
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, (int) r1);
    L17:
        if (7 != OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, com.ycloud.gpuimagefilter.utils.b.k(r8), com.ycloud.gpuimagefilter.utils.b.m(this.mOutputWidth, this.mOutputHeight, this.mTexture.f()))) goto L22;
        h0 r12 = this.c;
        if (r12 == null) goto L22;
        r12.a(this.d);
    L22:
        if (this.mFBOReuse == false) goto L24;
        super.swapTexture(r8);
        goto L25
    L24:
        super.drawToFrameBuffer(r8);
        goto L25
    L8:
        if (com.ycloud.common.d.d().r() == false) goto L13;
        OrangeFilter.OF_FaceFrameData[] r2 = new OrangeFilter.OF_FaceFrameData[1];
        this.a.faceFrameDataArr = r2;
        if (r8.mWidth > r8.mHeight) goto L12;
        OrangeFilter.OF_FaceFrameData r13 = r2[0];
        r13.facePoints = com.ycloud.common.d.d().b();
        goto L13
    L12:
        OrangeFilter.OF_FaceFrameData r14 = r2[0];
        r14.facePoints = com.ycloud.common.d.d().c();
    L25:
        com.ycloud.toolbox.gles.utils.d.a("EffectFilter process() end");
        r8.mWidth = this.mOutputWidth;
        r8.mHeight = this.mOutputHeight;
        deliverToDownStream(r8);
        return true;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        com.ycloud.gpuimagefilter.param.b r1 = (com.ycloud.gpuimagefilter.param.b) r0.next().getValue();
        int r2 = r1.mOPType;
        this.mOPType = r2;
        if ((r2 & 1) == 0) goto L9;
        p(r1.a);
    L9:
        if ((this.mOPType & 32) == 0) goto L4;
        this.c = r1.b;
        goto L4
    }
}
