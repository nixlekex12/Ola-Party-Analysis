package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.opengl.Matrix;
import com.orangefilter.OrangeFilter;
import com.ycloud.gpuimagefilter.param.OFEditStickerEffectFilterParameter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class x extends c {
    private boolean a;
    private boolean b;
    private OrangeFilter.OF_FrameData c;
    private int d;
    private long f;
    private long g;
    private int h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;
    private OFEditStickerEffectFilterParameter n;
    private a o;
    private b p;

    public static class a {
        public long a;
        public float b;
        public float c;
        public float d;
        public float e;
        public float f;
        public float g;

        public a() {
            this.b = -1.0f;
            this.c = -1.0f;
            this.d = -1.0f;
            this.e = -1.0f;
        }

        public a(long r1, float r3, float r4, float r5, float r6, float r7, float r8) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof a) == false) goto L14;
            a r4 = (a) r3;
            if (r4.b == this.b) goto L7;
            return false;
        L7:
            if (r4.c == this.c) goto L9;
            return false;
        L9:
            if (r4.d == this.d) goto L11;
            return false;
        L11:
            if (r4.e != this.e) goto L19;
            return true;
        L19:
            return false;
        L14:
            return false;
        }
    }

    public static class b {
        public long a;
        public Map<String, Object> b;

        public b(long r1) {
            this.a = r1;
            this.b = new HashMap();
        }
    }

    public x() {
        this.b = true;
        this.d = -1;
        this.f = -1;
        this.g = -1;
        this.j = 20000;
        this.m = true;
        this.o = new a();
        this.p = null;
        setFrameBufferReuse(true);
    }

    private void p(float r3, float r4) {
        Iterator<a> r0 = this.n.mTracedDataInfoList.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        a r1 = r0.next();
        r1.e = r3;
        r1.d = r4;
        goto L4
    }

    private void q(float r8, float r9, float r10, float r11) {
        com.ycloud.toolbox.log.c.b("OFEditStickerEffectFilter", "changeTracker " + r8 + " " + r9 + " " + r10 + " " + r11 + " this=" + this);
        OFEditStickerEffectFilterParameter r0 = this.n;
        r0.mTranslateX = r8;
        r0.mTranslateY = r9;
        r0.mRotation = r10;
        r0.mScale = r11;
        OrangeFilter.OF_Transform r1 = new OrangeFilter.OF_Transform();
        r1.rotation = r10;
        r1.translateX = r8;
        r1.translateY = r9;
        if (r11 != 0.0f) goto L5;
        r11 = 1.0f;
    L5:
        r1.scale = r11;
        OrangeFilter.OF_FrameData r12 = this.c;
        r12.trackOn = true;
        Matrix.setIdentityM(r12.cameraMat, 0);
        Matrix.translateM(this.c.cameraMat, 0, r1.translateX, r1.translateY, 0.0f);
        Matrix.rotateM(this.c.cameraMat, 0, r1.rotation, 0.0f, 0.0f, 1.0f);
        float[] r13 = this.c.cameraMat;
        float r14 = r1.scale;
        Matrix.scaleM(r13, 0, r14, r14, 1.0f);
    }

    private b r(long r9) {
        if (this.n.mUIConfInfoList.size() != 0) goto L5;
        return null;
    L5:
        int r0 = 0;
        int r2 = this.n.mUIConfInfoList.size() - 1;
    L7:
        if ((r0 + 1) >= r2) goto L12;
        int r3 = ((r2 - r0) / 2) + r0;
        if (this.n.mUIConfInfoList.get(r3).a < r9) goto L10;
        r2 = r3;
        goto L7
    L10:
        r0 = r3;
        goto L7
    L12:
        b r4 = this.n.mUIConfInfoList.get(r0);
        if (r0 != 0) goto L15;
    L24:
        return r4;
    L15:
        if (Math.abs(r9 - r4.a) < 40) goto L24;
        b r1 = this.n.mUIConfInfoList.get(r2);
        if (r2 != this.n.mUIConfInfoList.size()) goto L20;
    L23:
        return r1;
    L20:
        if (Math.abs(r1.a - r9) < 40) goto L23;
        return null;
    }

    private a s(long r8, boolean r10) {
        if (this.n.mTracedDataInfoList.size() != 0) goto L5;
        return null;
    L5:
        int r11 = 0;
        int r1 = this.n.mTracedDataInfoList.size() - 1;
    L7:
        if ((r11 + 1) >= r1) goto L12;
        int r2 = ((r1 - r11) / 2) + r11;
        if (this.n.mTracedDataInfoList.get(r2).a < r8) goto L10;
        r1 = r2;
        goto L7
    L10:
        r11 = r2;
        goto L7
    L12:
        a r3 = this.n.mTracedDataInfoList.get(r11);
        if (r11 != 0) goto L15;
    L24:
        return r3;
    L15:
        if (Math.abs(r8 - r3.a) < 40) goto L24;
        a r12 = this.n.mTracedDataInfoList.get(r1);
        if (r1 != this.n.mTracedDataInfoList.size()) goto L20;
    L23:
        return r12;
    L20:
        if (Math.abs(r12.a - r8) < 40) goto L23;
        return null;
    }

    private b t(long r8, Map<String, Object> r10) {
        b r0 = new b(r8);
        r0.b = r10;
        if (this.n.mUIConfInfoList.size() == 0) goto L5;
        int r1 = 0;
        int r2 = this.n.mUIConfInfoList.size();
    L10:
        if (r1 >= r2) goto L16;
        int r3 = (r1 + r2) / 2;
        if (r8 < this.n.mUIConfInfoList.get(r3).a) goto L13;
        r1 = r3 + 1;
        goto L10
    L13:
        r2 = r3;
        goto L10
    L16:
        if (r1 < 1) goto L18;
        int r4 = r1 - 1;
        long r5 = this.n.mUIConfInfoList.get(r4).a;
        List<b> r9 = this.n.mUIConfInfoList;
        if (r5 == r8) goto L22;
        r9.add(r1, r0);
    L25:
        return r0;
    L22:
        if (r9.get(r4).b == null) goto L25;
        this.n.mUIConfInfoList.get(r4).b.putAll(r10);
        goto L25
    L18:
        return this.n.mUIConfInfoList.get(r1);
    L5:
        if (r0.a >= 100) goto L7;
        r0.a = 0;
    L7:
        this.n.mUIConfInfoList.add(r0);
        h r11 = h.r();
        com.ycloud.gpuimagefilter.utils.n r12 = this.mFilterInfo;
        int r13 = r12.c;
        OFEditStickerEffectFilterParameter r6 = this.n;
        r11.L(r13, r6.mParameterID, r6, r12.g);
        return r0;
    }

    private void u(a r9) {
        if (this.n.mTracedDataInfoList.size() == 0) goto L5;
        int r0 = 0;
        int r1 = this.n.mTracedDataInfoList.size() - 1;
    L10:
        int r2 = r0 + 1;
        if (r2 >= r1) goto L16;
        int r3 = ((r1 - r0) / 2) + r0;
        if (this.n.mTracedDataInfoList.get(r3).a < r9.a) goto L14;
        r1 = r3;
        goto L10
    L14:
        r0 = r3;
        goto L10
    L16:
        a r4 = this.n.mTracedDataInfoList.get(r1);
        long r5 = r9.a;
        long r6 = r4.a;
        if (r5 <= r6) goto L20;
        this.n.mTracedDataInfoList.add(r1 + 1, r9);
        return;
    L20:
        if (r5 >= r6) goto L22;
        this.n.mTracedDataInfoList.add(r2, r9);
        return;
    L22:
        this.n.mTracedDataInfoList.set(r1, r9);
        return;
    L5:
        if (r9.a >= 100) goto L7;
        r9.a = 0;
    L7:
        this.n.mTracedDataInfoList.add(r9);
    }

    private void v(int r7, int r8) {
        if (r7 == this.mOutputWidth) goto L5;
    L6:
        this.mOutputWidth = r7;
        this.mOutputHeight = r8;
        OrangeFilter.OF_FrameData r0 = this.c;
        r0.width = r7;
        r0.height = r8;
        setFrameBufferReuse(false);
        super.clear();
        init(this.mContext, this.mOutputWidth, this.mOutputHeight, false, this.mOFContext);
        setFrameBufferReuse(true);
        return;
    L5:
        if (r8 != this.mOutputHeight) goto L6;
    }

    private void w(OFEditStickerEffectFilterParameter r8) {
        String r0 = r8.mEffectDirectory;
        if (r0 == null) goto L36;
        int r1 = r0.lastIndexOf("/");
        if (r1 >= 0) goto L8;
        com.ycloud.toolbox.log.c.e("OFEditStickerEffectFilter", "OFEditStickerEffect param is invalid:" + r8.mEffectDirectory + ",just return!!!");
        return;
    L8:
        String r2 = r8.mEffectDirectory.substring(0, r1);
        int r3 = this.mFilterId;
        if (r3 > 0) goto L24;
        com.ycloud.toolbox.log.c.l("OFEditStickerEffectFilter", "OFEditStickerEffect effectDirectory = " + r8.mEffectDirectory);
        int r4 = OrangeFilter.createEffectFromFile(this.mOFContext, r8.mEffectDirectory, r2);
        this.mFilterId = r4;
        if (r4 > 0) goto L14;
        com.ycloud.toolbox.log.c.e("OFEditStickerEffectFilter", "createEffectFromFile failed.just return");
        this.a = false;
        return;
    L14:
        OrangeFilter.OF_EffectInfo r5 = new OrangeFilter.OF_EffectInfo();
        OrangeFilter.getEffectInfo(this.mOFContext, this.mFilterId, r5);
        int r6 = 0;
    L16:
        if (r6 >= r5.filterCount) goto L22;
        int r7 = r5.filterList[r6];
        if (OrangeFilter.getFilterType(this.mOFContext, r7).equals("TrackPlaneAnimationFilter") == false) goto L20;
        OrangeFilter.TrackPlaneAnimFilterExtData r9 = new OrangeFilter.TrackPlaneAnimFilterExtData();
        OrangeFilter.getFilterExtData(this.mOFContext, r7, r9);
        int[] r10 = r9.framePartition;
        int r11 = r10[0];
        int r12 = r9.timeInterval;
        this.h = r11 * r12;
        this.i = r10[2] * r12;
    L20:
        r6 = r6 + 1;
        goto L16
    L22:
        if (r8.mNeedRepeatRender == true) goto L25;
        OrangeFilter.pauseEffectAnimation(this.mOFContext, this.mFilterId);
    L25:
        OrangeFilter.OF_EffectInfo r13 = new OrangeFilter.OF_EffectInfo();
        OrangeFilter.getEffectInfo(this.mOFContext, this.mFilterId, r13);
        com.ycloud.gpuimagefilter.utils.n r14 = this.mFilterInfo;
        if (r14 == null) goto L33;
        OrangeFilter.OF_EffectInfo r15 = r14.h;
        if (r15 == null) goto L33;
        r15.duration = r13.duration;
        com.ycloud.gpuimagefilter.utils.u r16 = h.r().p(this.mFilterInfo.g);
        if (r16 == null) goto L33;
        com.ycloud.gpuimagefilter.utils.n r17 = this.mFilterInfo;
        r16.a(r17.c, r17);
    L33:
        if (this.d != (-1)) goto L35;
        OrangeFilter.OF_FrameData r18 = this.c;
        r18.imageData = new byte[1];
        r18.width = this.mOutputWidth;
        r18.height = this.mOutputHeight;
        r18.faceFrameDataArr = new OrangeFilter.OF_FaceFrameData[0];
        r18.trackOn = true;
        Matrix.setIdentityM(r18.cameraMat, 0);
        com.ycloud.toolbox.log.c.l("OFEditStickerEffectFilter", "updateParamPath mTrackID =" + this.d);
    L35:
        registerOFCallbackMsg();
        this.a = true;
        return;
    L24:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r3, r8.mEffectDirectory, r2);
        goto L25
    L36:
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
        this.a = false;
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("OFEditStickerEffectFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public com.ycloud.gpuimagefilter.utils.n getFilterInfo() {
        return super.getFilterInfo();
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "OFEditStickerEffectFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFEditStickerEffectFilter", "init outputWidth=" + r3 + " outputHeight=" + r4 + "  " + this);
        this.c = new OrangeFilter.OF_FrameData();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r13, Object r14) {
        if (this.a == true) goto L5;
    L57:
        deliverToDownStream(r13);
        return true;
    L5:
        if (this.b == false) goto L57;
        if (r13.mApplyFilterIDs.contains(Integer.valueOf(this.mFilterInfo.c)) == false) goto L57;
        if (this.f != (-1)) goto L11;
        this.f = r13.mTimestampMs - ((long) this.h);
    L11:
        processSendMessage(r13.mTimestampMs);
        v(r13.mWidth, r13.mHeight);
        if (this.n.mNeedRepeatRender == true) goto L18;
        int r15 = (int) (r13.mTimestampMs - this.f);
        if (r15 > 0) goto L17;
        r15 = 0;
    L17:
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, r15);
    L19:
        OFEditStickerEffectFilterParameter r16 = this.n;
        if (r16 != null) goto L22;
    L44:
        OFEditStickerEffectFilterParameter r17 = this.n;
        if (r17.mUseFadeout == true) goto L47;
    L50:
        OrangeFilter.OF_FaceFrameData[] r18 = r13.mFaceFrameDataArr;
        if (r18 == null) goto L53;
        this.c.faceFrameDataArr = r18;
    L53:
        OrangeFilter.OF_FrameData r19 = this.c;
        r19.bodyFrameDataArr = r13.mBodyFrameDataArr;
        r19.segmentFrameData = r13.mSegmentFrameData;
        com.ycloud.toolbox.log.c.l("OFEditStickerEffectFilter", "OrangeFilter.applyFrame");
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, this.c);
        OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, com.ycloud.gpuimagefilter.utils.b.k(r13), com.ycloud.gpuimagefilter.utils.b.m(this.mOutputWidth, this.mOutputHeight, this.mTexture.f()));
        if (this.mFBOReuse == false) goto L56;
        super.swapTexture(r13);
        goto L57
    L56:
        super.drawToFrameBuffer(r13);
        goto L57
    L47:
        if (r17.mFadeoutStartPtsMs >= r13.mTimestampMs) goto L49;
        this.c.trackOn = false;
        goto L50
    L49:
        this.c.trackOn = true;
        goto L50
    L22:
        if (this.k == false) goto L24;
        long r4 = r13.mTimestampMs;
        float r6 = r16.mTranslateX;
        float r7 = r16.mTranslateY;
        float r8 = r16.mRotation;
        float r9 = r16.mScale;
        float[] r110 = this.c.cameraMat;
        u(new a(r4, r6, r7, r8, r9, r110[12], r110[13]));
        this.k = false;
    L30:
        if (this.m == false) goto L40;
        boolean r111 = this.l;
        long r2 = r13.mTimestampMs;
        if (r111 == false) goto L34;
        b r112 = t(r2, this.n.mUIConf);
        this.l = false;
    L35:
        if (r112 == null) goto L44;
        if (r112.equals(this.p) == true) goto L44;
        this.p = r112;
    L43:
        setFilterUIConf(r112.b);
        goto L44
    L34:
        r112 = r(r2);
        goto L35
    L40:
        if (this.l == false) goto L44;
        r112 = t(0, this.n.mUIConf);
        this.l = false;
        if (r112 == null) goto L44;
    L24:
        a r113 = s(r13.mTimestampMs, false);
        if (r113 == null) goto L30;
        if (this.o.equals(r113) == true) goto L30;
        q(r113.b, r113.c, r113.d, r113.e);
        this.o = r113;
        goto L30
    L18:
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, (int) (r13.mTimestampMs - this.f));
        goto L19
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void setFilterInfo(com.ycloud.gpuimagefilter.utils.n r1) {
        super.setFilterInfo(r1);
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L120;
        OFEditStickerEffectFilterParameter r1 = (OFEditStickerEffectFilterParameter) r0.next().getValue();
        this.n = r1;
        com.ycloud.toolbox.log.c.b("OFEditStickerEffectFilter", "updateParams opType =" + r1.mOPType + " paramId = " + r1.mParameterID + " this=" + this);
        this.b = r1.mVisible;
        int r2 = r1.mOPType;
        if ((r2 & 16) <= 0) goto L9;
        this.mFilterMessageCallbackRef = r1.mFilterMessageCallbackRef;
    L9:
        if ((r2 & 1) <= 0) goto L12;
        w(r1);
    L12:
        if ((r1.mOPType & 5152) <= 0) goto L17;
        q(r1.mTranslateX, r1.mTranslateY, r1.mRotation, r1.mScale);
        if ((r1.mOPType & 5120) <= 0) goto L17;
        p(r1.mScale, r1.mRotation);
    L17:
        if ((r1.mOPType & 16384) <= 0) goto L25;
        OrangeFilter.OF_EffectInfo r3 = new OrangeFilter.OF_EffectInfo();
        OrangeFilter.getEffectInfo(this.mOFContext, this.mFilterId, r3);
        int r6 = 0;
    L20:
        if (r6 >= r3.filterCount) goto L25;
        int r7 = r3.filterList[r6];
        if ("TrackPlaneAnimationFilter".equals(OrangeFilter.getFilterType(this.mOFContext, r7)) == true) goto L23;
        r6 = r6 + 1;
        goto L20
    L23:
        OrangeFilter.OF_Paramf r4 = new OrangeFilter.OF_Paramf();
        r4.val = r1.mRatio2background;
        r4.name = "Width";
        OrangeFilter.setFilterParamData(this.mOFContext, r7, "Width", r4);
    L25:
        int r5 = r1.mOPType;
        if ((r5 & 512) <= 0) goto L29;
        this.k = true;
    L29:
        if ((r5 & 64) <= 0) goto L54;
        com.ycloud.toolbox.log.c.l("OFEditStickerEffectFilter", "updateParams mStartPtsMs =" + r1.mStartPtsMs + " mEndPtsMs = " + r1.mEndPtsMs + " this=" + this);
        this.f = r1.mStartPtsMs;
        this.g = r1.mEndPtsMs;
        OFEditStickerEffectFilterParameter r8 = this.n;
        if (r8.mStickerType != 1) goto L40;
        List<a> r9 = r8.mTracedDataInfoList;
        if (r9 == null) goto L40;
        if (r9.size() <= 0) goto L38;
        this.f = this.n.mTracedDataInfoList.get(0).a;
        OFEditStickerEffectFilterParameter r10 = this.n;
        r10.mStartPtsMs = r10.mTracedDataInfoList.get(0).a;
    L38:
        if (this.n.mUIConfInfoList.size() <= 0) goto L40;
        this.f = this.n.mUIConfInfoList.get(0).a;
        OFEditStickerEffectFilterParameter r11 = this.n;
        r11.mStartPtsMs = r11.mUIConfInfoList.get(0).a;
    L40:
        int r12 = this.h;
        if (r12 <= 0) goto L46;
        long r13 = r1.mStartPtsMs;
        this.f = r13 - ((long) r12);
        OFEditStickerEffectFilterParameter r14 = this.n;
        if ((r13 - ((long) r12)) <= 0) goto L45;
        r13 = r13 - ((long) r12);
    L45:
        r14.mStartPtsMs = r13;
    L46:
        int r15 = this.i;
        if (r15 <= 0) goto L54;
        OFEditStickerEffectFilterParameter r16 = this.n;
        long r17 = r1.mEndPtsMs;
        if ((((long) r15) + r17) <= this.j) goto L51;
        long r18 = r1.mFadeoutStartPtsMs;
    L52:
        r16.mEndPtsMs = r18;
        r16.mUseFadeout = true;
        goto L54
    L51:
        r18 = r17 + ((long) r15);
    L54:
        if ((r1.mOPType & 2048) <= 0) goto L68;
        OrangeFilter.OF_EffectInfo r19 = new OrangeFilter.OF_EffectInfo();
        OrangeFilter.getEffectInfo(this.mOFContext, this.mFilterId, r19);
        int r20 = 0;
    L57:
        if (r20 >= r19.filterCount) goto L68;
        int r21 = r19.filterList[r20];
        String r22 = OrangeFilter.getFilterType(this.mOFContext, r21);
        if ("TrackParticleFilter".equals(r22) == false) goto L61;
    L62:
        OrangeFilter.setFilterParamf(this.mOFContext, r21, 7, r1.mColorR);
        OrangeFilter.setFilterParamf(this.mOFContext, r21, 8, r1.mColorG);
        OrangeFilter.setFilterParamf(this.mOFContext, r21, 9, r1.mColorB);
    L64:
        if ("CustomLuaFilter".equals(r22) == false) goto L66;
        OrangeFilter.OF_ParamColor r23 = new OrangeFilter.OF_ParamColor();
        r23.name = "Color";
        float[] r24 = r23.val;
        r24[0] = r1.mColorR;
        r24[1] = r1.mColorG;
        r24[2] = r1.mColorB;
        r24[3] = 1.0f;
        OrangeFilter.setFilterParamData(this.mOFContext, r21, "Color", r23);
    L66:
        r20 = r20 + 1;
        goto L57
    L61:
        if ("TrackParticleSystemFilter".equals(r22) == false) goto L64;
    L68:
        if ((r1.mOPType & 256) <= 0) goto L88;
        String[] r25 = r1.mTexts;
        if (r25 == null) goto L88;
        if (r25.length <= 0) goto L88;
        OrangeFilter.OF_EffectInfo r26 = new OrangeFilter.OF_EffectInfo();
        OrangeFilter.getEffectInfo(this.mOFContext, this.mFilterId, r26);
        int r27 = 0;
        int r28 = 0;
    L75:
        if (r27 >= r26.filterCount) goto L88;
        int r29 = r26.filterList[r27];
        if (OrangeFilter.getFilterType(this.mOFContext, r29).equals("TrackTextFilter") == false) goto L87;
        if (r29 <= 0) goto L87;
        String[] r30 = r1.mTexts;
        if (r28 >= r30.length) goto L87;
        String r31 = r30[r28];
        if (r31 != null) goto L84;
    L86:
        r28 = r28 + 1;
        goto L87
    L84:
        if (r31.equals("") == true) goto L86;
        OrangeFilter.TrackTextFilterExtData r32 = new OrangeFilter.TrackTextFilterExtData();
        r32.text = r1.mTexts[r28];
        OrangeFilter.setFilterExtData(this.mOFContext, r29, r32);
    L87:
        r27 = r27 + 1;
    L88:
        OFEditStickerEffectFilterParameter r33 = this.n;
        if (r33.mPresetDataArray == true) goto L91;
    L97:
        int r34 = r1.mOPType;
        if ((32768 & r34) <= 0) goto L101;
        this.m = false;
        this.l = true;
    L101:
        if ((r34 & 2) <= 0) goto L106;
        if (this.mFilterId <= 0) goto L106;
        this.m = true;
        this.l = true;
    L106:
        if ((r34 & 8) <= 0) goto L119;
        com.ycloud.facedetection.model.a r35 = r1.mDataDetectionPointInfo;
        if (r35 == null) goto L117;
        OrangeFilter.OF_FrameData r36 = this.c;
        r36.faceFrameDataArr = new OrangeFilter.OF_FaceFrameData[0];
        if (r35 == null) goto L117;
        OrangeFilter.OF_FrameData r37 = r35.a;
        if (r37 == null) goto L117;
        if (r35.d <= 0) goto L117;
        r36.faceFrameDataArr = r37.faceFrameDataArr;
    L117:
        if (r1.mFilterMessages.size() <= 0) goto L119;
        cacheFilterMessageInfo(r1.mFilterMessages);
    L119:
        r1.mOPType = 0;
        goto L4
    L91:
        if (r33.mTracedDataInfoList.size() <= 0) goto L97;
        OrangeFilter.OF_EffectTrackDataArr r38 = new OrangeFilter.OF_EffectTrackDataArr();
        r38.arr = new OrangeFilter.OF_EffectTrackData[this.n.mTracedDataInfoList.size() - 1];
        int r39 = 0;
    L93:
        OrangeFilter.OF_EffectTrackData[] r40 = r38.arr;
        if (r39 >= r40.length) goto L96;
        r40[r39] = new OrangeFilter.OF_EffectTrackData();
        r38.arr[r39].timestamp = (int) (this.n.mTracedDataInfoList.get(r39).a - this.f);
        r38.arr[r39].x = this.n.mTracedDataInfoList.get(r39).f;
        r38.arr[r39].y = this.n.mTracedDataInfoList.get(r39).g;
        r39 = r39 + 1;
        goto L93
    L96:
        OrangeFilter.setEffectTrackData(this.mOFContext, this.mFilterId, r38);
        goto L97
    }
}
