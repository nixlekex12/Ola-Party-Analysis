package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.opengl.Matrix;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import com.yy.webgame.ar.ARGameRenderer;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a extends c {
    private OrangeFilter.OF_FrameData a;
    private int b;
    private com.ycloud.gpuimagefilter.param.a c;
    int[] d;
    private ARGameRenderer f;

    public a() {
        this.b = -1;
        this.d = new int[2];
        setFrameBufferReuse(true);
    }

    private ARGameRenderer.FrameData p(OrangeFilter.OF_FrameData r7) {
        OrangeFilter.OF_FaceFrameData[] r0 = r7.faceFrameDataArr;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.length == 0) goto L48;
        ARGameRenderer.FrameData r1 = this.f.getFrameData();
        r1.imageData = r7.imageData;
        r1.width = r7.width;
        r1.height = r7.height;
        r1.widthStep = r7.widthStep;
        r1.format = r7.format;
        r1.rotateType = r7.rotateType;
        r1.cameraMat = r7.cameraMat;
        r1.pickPoint = r7.pickPoint;
        r1.pickOn = true;
        r1.pickResult = true;
        r1.faceCount = r7.faceFrameDataArr.length;
        int r2 = 0;
        int r3 = 0;
    L9:
        if (r3 >= r7.faceFrameDataArr.length) goto L14;
        ARGameRenderer.FaceFrameData[] r4 = r1.faceFrameDataArr;
        if (r4[r3] == null) goto L13;
        r4[r3] = new ARGameRenderer.FaceFrameData();
    L13:
        ARGameRenderer.FaceFrameData r5 = r1.faceFrameDataArr[r3];
        OrangeFilter.OF_FaceFrameData r6 = r7.faceFrameDataArr[r3];
        r5.facePoints = r6.facePoints;
        r5.openMouthIntensity = r6.openMouthIntensity;
        r5.isMouthOpen = r6.isMouthOpen;
        r5.isEyeBlink = r6.isEyeBlink;
        r5.isHeadYaw = r6.isHeadYaw;
        r5.isHeadPitch = r6.isHeadPitch;
        r5.isBrowJump = r6.isBrowJump;
        r3 = r3 + 1;
        goto L9
    L14:
        OrangeFilter.OF_GestureFrameData[] r8 = r7.gestureFrameDataArr;
        if (r8 != null) goto L17;
    L25:
        OrangeFilter.OF_BodyFrameData[] r9 = r7.bodyFrameDataArr;
        if (r9 != null) goto L28;
    L36:
        return r1;
    L28:
        if (r9.length <= 0) goto L36;
        r1.bodyCount = r9.length;
    L31:
        if (r2 >= r7.bodyFrameDataArr.length) goto L36;
        ARGameRenderer.BodyFrameData[] r10 = r1.bodyFrameDataArr;
        if (r10[r2] != null) goto L35;
        r10[r2] = new ARGameRenderer.BodyFrameData();
    L35:
        ARGameRenderer.BodyFrameData r11 = r1.bodyFrameDataArr[r2];
        OrangeFilter.OF_BodyFrameData r12 = r7.bodyFrameDataArr[r2];
        r11.bodyPoints = r12.bodyPoints;
        r11.bodyPointsScore = r12.bodyPointsScore;
        r11.contourPoints = r12.contourPoints;
        r11.contourPointsScore = r12.contourPointsScore;
        r2 = r2 + 1;
        goto L31
    L17:
        if (r8.length <= 0) goto L25;
        r1.gestureCount = r8.length;
        int r13 = 0;
    L20:
        if (r13 >= r7.gestureFrameDataArr.length) goto L25;
        ARGameRenderer.GestureFrameData[] r14 = r1.gestureFrameDataArr;
        if (r14[r13] != null) goto L24;
        r14[r13] = new ARGameRenderer.GestureFrameData();
    L24:
        ARGameRenderer.GestureFrameData r15 = r1.gestureFrameDataArr[r13];
        OrangeFilter.OF_GestureFrameData r16 = r7.gestureFrameDataArr[r13];
        r15.type = r16.type;
        r15.x = r16.x;
        r15.y = r16.y;
        r15.width = r16.width;
        r15.height = r16.height;
        r13 = r13 + 1;
        goto L20
    L48:
        return null;
    }

    private void q(int r8, int r9) {
        if (r8 == this.mOutputWidth) goto L5;
    L6:
        this.mOutputWidth = r8;
        this.mOutputHeight = r9;
        OrangeFilter.OF_FrameData r0 = this.a;
        r0.width = r8;
        r0.height = r9;
        setFrameBufferReuse(false);
        init(this.mContext, this.mOutputWidth, this.mOutputHeight, false, this.mOFContext);
        setFrameBufferReuse(true);
        ARGameRenderer r1 = this.f;
        if (r1 == null) goto L11;
        r1.renderSizeChanged(r8, r9);
        return;
    L11:
        return;
    L5:
        if (r9 != this.mOutputHeight) goto L6;
    }

    private void r(com.ycloud.gpuimagefilter.param.a r4) {
        if (this.b != (-1)) goto L6;
        OrangeFilter.OF_FrameData r1 = this.a;
        r1.imageData = new byte[1];
        r1.width = this.mOutputWidth;
        r1.height = this.mOutputHeight;
        r1.faceFrameDataArr = new OrangeFilter.OF_FaceFrameData[0];
        r1.trackOn = true;
        Matrix.setIdentityM(r1.cameraMat, 0);
        com.ycloud.toolbox.log.c.l("ARGameFilter", "updateParamPath mTrackID =" + this.b);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        this.d = null;
        com.ycloud.argame.a.b().e();
        this.f = null;
        this.a = null;
        this.c = null;
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("ARGameFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public com.ycloud.gpuimagefilter.utils.n getFilterInfo() {
        return super.getFilterInfo();
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "ARGameFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public int getFrameDataRequestMark() {
        int r0 = this.f.getFrameDataRequestType();
        if ((r0 & 1) == 0) goto L5;
        int r1 = 1;
    L7:
        if ((r0 & 2) == 0) goto L10;
        r1 = r1 | 8;
    L10:
        if ((r0 & 4) == 0) goto L13;
        r1 = r1 | 16;
    L13:
        if ((r0 & 8) == 0) goto L16;
        r1 = r1 | 32;
    L16:
        if ((r0 & 16) != 0) goto L18;
        return r1;
    L18:
        return r1 | 4096;
    L5:
        r1 = 0;
        goto L7
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        this.a = new OrangeFilter.OF_FrameData();
        com.ycloud.toolbox.log.c.l("ARGameFilter", "ArGameFilter init outputWidth=" + r3 + " outputHeight=" + r4 + "  " + this);
        ARGameRenderer r7 = com.ycloud.argame.a.b().f();
        this.f = r7;
        r7.setDebugEnabled(false);
        com.ycloud.argame.a.b().a(this.mContext);
        this.f.renderSizeChanged(this.mOutputWidth, this.mOutputHeight);
        com.ycloud.toolbox.log.c.l("ARGameFilter", "ArGameFilter init end ");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void pause() {
        ARGameRenderer r0 = this.f;
        if (r0 == null) goto L6;
        r0.pause();
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r3, Object r4) {
        if (this.f != null) goto L6;
        return false;
    L6:
        if (r3.mApplyFilterIDs.contains(Integer.valueOf(this.mFilterInfo.c)) == false) goto L20;
        q(r3.mWidth, r3.mHeight);
        OrangeFilter.OF_FaceFrameData[] r5 = r3.mFaceFrameDataArr;
        if (r5 != null) goto L10;
    L12:
        this.f.getFrameData().faceCount = 0;
    L13:
        OrangeFilter.OF_FrameData r6 = this.a;
        r6.bodyFrameDataArr = r3.mBodyFrameDataArr;
        r6.segmentFrameData = r3.mSegmentFrameData;
        this.f.handleFrameData();
        int[] r7 = this.d;
        int r1 = r3.mTextureId;
        r7[0] = r1;
        if (r1 <= 0) goto L17;
        this.f.render(r7, this.mTexture.f());
    L17:
        if (this.mFBOReuse == false) goto L19;
        super.swapTexture(r3);
        goto L20
    L19:
        super.drawToFrameBuffer(r3);
        goto L20
    L10:
        if (r5.length <= 0) goto L12;
        OrangeFilter.OF_FrameData r2 = this.a;
        r2.faceFrameDataArr = r5;
        p(r2);
    L20:
        deliverToDownStream(r3);
        return true;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void resume() {
        ARGameRenderer r0 = this.f;
        if (r0 == null) goto L6;
        r0.resume();
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void setFilterInfo(com.ycloud.gpuimagefilter.utils.n r1) {
        super.setFilterInfo(r1);
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        com.ycloud.gpuimagefilter.param.a r1 = (com.ycloud.gpuimagefilter.param.a) r0.next().getValue();
        this.c = r1;
        com.ycloud.toolbox.log.c.b("ARGameFilter", "updateParams opType =" + r1.mOPType + " paramId = " + r1.mParameterID + " this=" + this);
        if ((r1.mOPType & 1) <= 0) goto L8;
        r(r1);
    L8:
        r1.mOPType = 0;
        goto L4
    }
}
