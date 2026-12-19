package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class g0 extends c {
    private boolean a;
    private boolean b;
    private String c;
    private long d;
    private OrangeFilter.OF_FrameData f;
    private com.ycloud.gpuimagefilter.param.y g;
    private boolean h;

    public g0() {
        this.b = true;
        this.c = "";
        this.d = -1;
        this.h = true;
    }

    private void p(String r5) {
        if (r5 != null) goto L5;
        this.a = false;
        return;
    L5:
        if (this.c.equals(r5) == false) goto L7;
        return;
    L7:
        int r1 = r5.lastIndexOf("/");
        if (r1 >= 0) goto L11;
        com.ycloud.toolbox.log.c.e("OFTimeRangeEffectFilter", "TimeRangeEffect param is invalid:" + r5 + ",just return!!!");
        return;
    L11:
        String r2 = r5.substring(0, r1);
        int r3 = this.mFilterId;
        if (r3 > 0) goto L17;
        int r4 = OrangeFilter.createEffectFromFile(this.mOFContext, r5, r2);
        this.mFilterId = r4;
        if (r4 > 0) goto L18;
        com.ycloud.toolbox.log.c.e("OFTimeRangeEffectFilter", "createEffectFromFile failed.just return");
        this.a = false;
        return;
    L18:
        OrangeFilter.OF_EffectInfo r0 = new OrangeFilter.OF_EffectInfo();
        OrangeFilter.getEffectInfo(this.mOFContext, this.mFilterId, r0);
        com.ycloud.gpuimagefilter.utils.n r6 = this.mFilterInfo;
        if (r6 == null) goto L25;
        OrangeFilter.OF_EffectInfo r7 = r6.h;
        if (r7 == null) goto L25;
        r7.duration = r0.duration;
        com.ycloud.gpuimagefilter.utils.u r8 = h.r().p(this.mFilterInfo.g);
        if (r8 == null) goto L25;
        com.ycloud.gpuimagefilter.utils.n r9 = this.mFilterInfo;
        r8.a(r9.c, r9);
    L25:
        this.c = r5;
        this.a = true;
        return;
    L17:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r3, r5, r2);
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
        com.ycloud.toolbox.log.c.l("OFTimeRangeEffectFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "OFTimeRangeEffectFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFTimeRangeEffectFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
        OrangeFilter.OF_FrameData r7 = new OrangeFilter.OF_FrameData();
        this.f = r7;
        r7.audioFrameData = new OrangeFilter.OF_AudioFrameData();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r6, Object r7) {
        if (this.a == true) goto L5;
    L26:
        deliverToDownStream(r6);
        return true;
    L5:
        if (this.b == false) goto L26;
        if (r6.mApplyFilterIDs.contains(Integer.valueOf(this.mFilterInfo.c)) == false) goto L26;
        if (this.h == false) goto L13;
        OrangeFilter.OF_AudioFrameData r8 = r6.mAudioFrameData;
        if (r8 == null) goto L13;
        this.f.audioFrameData = r8;
    L13:
        OrangeFilter.OF_FrameData r9 = this.f;
        r9.faceFrameDataArr = r6.mFaceFrameDataArr;
        r9.bodyFrameDataArr = r6.mBodyFrameDataArr;
        r9.segmentFrameData = r6.mSegmentFrameData;
        if (this.g.b == true) goto L19;
        if (this.d != (-1)) goto L19;
        this.d = r6.mTimestampMs;
        OrangeFilter.pauseEffectAnimation(this.mOFContext, this.mFilterId);
    L19:
        if (this.g.b == true) goto L25;
        int r10 = (int) (r6.mTimestampMs - this.d);
        if (r10 > 0) goto L24;
        r10 = 0;
    L24:
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, r10);
    L25:
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, this.f);
        OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, com.ycloud.gpuimagefilter.utils.b.k(r6), com.ycloud.gpuimagefilter.utils.b.m(this.mOutputWidth, this.mOutputHeight, this.mTexture.f()));
        super.drawToFrameBuffer(r6);
        goto L26
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r0 = this.mFilterInfo.i;
        if (r0 != null) goto L5;
    L18:
        this.a = false;
        return;
    L5:
        if (r0.entrySet().isEmpty() == true) goto L18;
        this.a = true;
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r1 = this.mFilterInfo.i.entrySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L25;
        com.ycloud.gpuimagefilter.param.y r2 = (com.ycloud.gpuimagefilter.param.y) r1.next().getValue();
        this.g = r2;
        int r3 = r2.mOPType;
        this.mOPType = r3;
        if ((r3 & 1) <= 0) goto L12;
        String r4 = r2.a;
        p(r4);
        com.ycloud.toolbox.log.c.l("OFTimeRangeEffectFilter", "OFTimeRangeEffectFilter updateParams:" + r4);
    L12:
        int r5 = this.mOPType;
        if ((r5 & 4) <= 0) goto L16;
        this.b = r2.mVisible;
    L16:
        if ((r5 & 2) <= 0) goto L8;
        setFilterUIConf(r2.mUIConf);
        goto L8
    }
}
