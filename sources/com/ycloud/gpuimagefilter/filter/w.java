package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class w extends c {
    private boolean a;
    private int b;
    private int c;
    private float d;
    private boolean f;
    private boolean g;
    private String h;
    private String i;
    private long j;

    public w() {
        this.a = true;
        this.b = -1;
        this.c = -1;
        this.h = "";
        this.i = "";
        this.j = -1;
        setFrameBufferReuse(true);
    }

    private void p(long r20) {
        com.ycloud.gpuimagefilter.utils.n r1 = this.mFilterInfo;
        if (r1 == null) goto L86;
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r2 = r1.i;
        if (r2 == null) goto L87;
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r3 = r2.entrySet().iterator();
    L9:
        if (r3.hasNext() == false) goto L88;
        com.ycloud.gpuimagefilter.param.c r4 = r3.next().getValue();
        this.a = r4.mVisible;
        com.ycloud.gpuimagefilter.param.g r5 = (com.ycloud.gpuimagefilter.param.g) r4;
        long r6 = r5.mStartPtsMs;
        long r7 = r5.mEndPtsMs;
        if ((-1) != r6) goto L15;
        if ((-1) != r7) goto L15;
    L18:
        String r8 = r5.a;
        String r9 = r5.b;
        if (r8 != null) goto L24;
        if (r9 != null) goto L24;
        this.g = false;
        return;
    L24:
        if (this.h == r8) goto L45;
        if (r8 != null) goto L27;
    L36:
        String r18 = ",just return!!!";
        String r21 = "/";
        int r10 = this.b;
        if (r10 > 0) goto L39;
        this.b = OrangeFilter.createEffectFromData(this.mOFContext, "{\"version\":1,\"filter_count\":1,\"filter_list\":[{\"type\":\"NV12toRGB\",\"paramf\":{}}]}", "");
    L41:
        if (this.b > 0) goto L44;
        com.ycloud.toolbox.log.c.e("OFDoubleColorTableFilter", "updateParams mColorTableParam1=" + r8 + " failed");
        this.g = false;
        return;
    L44:
        this.h = r8;
        com.ycloud.toolbox.log.c.l("OFDoubleColorTableFilter", "updateParams mColorTableParam1=" + r8 + " startPtsMs=" + r6 + " endPtsMs=" + r7);
    L47:
        if (this.i == r9) goto L69;
        if (r9 != null) goto L50;
    L59:
        int r11 = this.c;
        if (r11 > 0) goto L63;
        int r12 = OrangeFilter.createEffectFromData(this.mOFContext, "{\"version\":1,\"filter_count\":1,\"filter_list\":[{\"type\":\"NV12toRGB\",\"paramf\":{}}]}", "");
    L62:
        this.c = r12;
    L65:
        if (this.c > 0) goto L68;
        com.ycloud.toolbox.log.c.e("OFDoubleColorTableFilter", "updateParams mColorTableParam2=" + r9 + " failed");
        this.g = false;
        return;
    L68:
        this.i = r9;
        com.ycloud.toolbox.log.c.l("OFDoubleColorTableFilter", "updateParams mColorTableParam2=" + r9 + " startPtsMs=" + r6 + " endPtsMs=" + r7);
        goto L69
    L63:
        OrangeFilter.updateEffectFromData(this.mOFContext, r11, "{\"version\":1,\"filter_count\":1,\"filter_list\":[{\"type\":\"NV12toRGB\",\"paramf\":{}}]}", "");
        goto L65
    L50:
        if (r9.length() <= 0) goto L59;
        int r13 = r9.lastIndexOf(r21);
        if (r13 >= 0) goto L55;
        this.g = false;
        com.ycloud.toolbox.log.c.e("OFDoubleColorTableFilter", "colorTableParam2 is invalid:" + r8 + r18);
        return;
    L55:
        String r14 = r9.substring(0, r13);
        int r15 = this.c;
        if (r15 > 0) goto L58;
        r12 = OrangeFilter.createEffectFromFile(this.mOFContext, r9, r14);
        goto L62
    L58:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r15, r9, r14);
    L69:
        this.d = r5.c;
        this.f = r5.d;
        if ((r4.mOPType & 2) <= 0) goto L77;
        int r16 = this.b;
        if (r16 <= 0) goto L74;
        setFilterUIConf(r4.mUIConf, r16);
    L74:
        int r17 = this.c;
        if (r17 <= 0) goto L77;
        setFilterUIConf(r4.mUIConf, r17);
    L77:
        this.g = true;
        return;
    L39:
        OrangeFilter.updateEffectFromData(this.mOFContext, r10, "{\"version\":1,\"filter_count\":1,\"filter_list\":[{\"type\":\"NV12toRGB\",\"paramf\":{}}]}", "");
        goto L41
    L27:
        if (r8.length() <= 0) goto L36;
        int r19 = r8.lastIndexOf("/");
        if (r19 >= 0) goto L32;
        this.g = false;
        com.ycloud.toolbox.log.c.e("OFDoubleColorTableFilter", "colorTableParam1 is invalid:" + r8 + ",just return!!!");
        return;
    L32:
        r21 = "/";
        String r110 = r8.substring(0, r19);
        int r111 = this.b;
        if (r111 > 0) goto L35;
        int r112 = OrangeFilter.createEffectFromFile(this.mOFContext, r8, r110);
        this.b = r112;
        this.mFilterId = r112;
        r18 = ",just return!!!";
        goto L41
    L35:
        r18 = ",just return!!!";
        OrangeFilter.updateEffectFromFile(this.mOFContext, r111, r8, r110);
        goto L41
    L45:
        r18 = ",just return!!!";
        r21 = "/";
    L15:
        if (r20 < r6) goto L9;
        if (r20 >= r7) goto L9;
    L88:
        return;
    L87:
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        int r0 = this.b;
        if (r0 == (-1)) goto L5;
        OrangeFilter.destroyEffect(this.mOFContext, r0);
        this.b = -1;
    L5:
        int r1 = this.c;
        if (r1 == (-1)) goto L8;
        OrangeFilter.destroyEffect(this.mOFContext, r1);
        this.c = -1;
    L8:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("OFDoubleColorTableFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "OFDoubleColorTableFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFDoubleColorTableFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r18, Object r19) {
        com.ycloud.toolbox.gles.utils.d.a("DoubleColorTableFilter process() begin");
        long r2 = this.j;
        long r4 = r18.mTimestampMs;
        if (r2 == r4) goto L6;
        p(r4);
        this.j = r18.mTimestampMs;
    L6:
        if (this.g == true) goto L8;
    L13:
        com.ycloud.toolbox.gles.utils.d.a("DoubleColorTableFilter process() end");
        r18.mWidth = this.mOutputWidth;
        r18.mHeight = this.mOutputHeight;
        deliverToDownStream(r18);
        return true;
    L8:
        if (this.a == false) goto L13;
        OrangeFilter.applyDoubleEffect(this.mOFContext, this.b, this.c, this.d, this.f, r18.mTextureId, 3553, this.mTexture.f(), 3553, 0, 0, this.mOutputWidth, this.mOutputHeight, null);
        if (this.mFBOReuse == false) goto L12;
        super.swapTexture(r18);
        goto L13
    L12:
        super.drawToFrameBuffer(r18);
        goto L13
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void updateParams() {
        p(0);
    }
}
