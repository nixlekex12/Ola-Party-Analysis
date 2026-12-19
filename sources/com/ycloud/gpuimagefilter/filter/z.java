package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.api.common.SampleType;
import com.ycloud.ymrmodel.YYMediaSample;
import com.ycloud.ymrmodel.YYMediaSampleAlloc;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class z extends c {
    private static final String j = "z";
    private static b k;
    private boolean a;
    private int b;
    private OrangeFilter.OF_FrameData c;
    private int d;
    private int f;
    private OrangeFilter.OF_Texture[] g;
    private OrangeFilter.OF_Texture[] h;
    private com.ycloud.toolbox.gles.utils.h[] i;

    class a implements OrangeFilter.GameEventCallbackJsonListener {
        final /* synthetic */ z a;

        a(z r1) {
            this.a = r1;
        }

        @Override // com.orangefilter.OrangeFilter.GameEventCallbackJsonListener
        public void onEvent(int r2, String r3) {
            com.ycloud.toolbox.log.c.l(z.p(), "setGameEventCallback onEvent call");
            z.q().a(r3);
        }
    }

    public interface b {
        void a(String r1);
    }

    static {
    }

    public z() {
        this.d = 1;
        this.f = 1;
    }

    static /* synthetic */ String p() {
        return j;
    }

    static /* synthetic */ b q() {
        return k;
    }

    private void r(int r1, int r2, int r3, int r4, int r5, OrangeFilter.OF_Texture r6) {
        r6.textureID = r1;
        r6.target = r2;
        r6.format = r3;
        r6.width = r4;
        r6.height = r5;
    }

    private void y(String r9) {
        int r0 = 0;
        if (r9 == null) goto L28;
        int r1 = r9.lastIndexOf(File.separator);
        if (r1 >= 0) goto L8;
        com.ycloud.toolbox.log.c.e(j, "gameFilePath is invalid:" + r9 + ",just return!!!");
        return;
    L8:
        String r2 = r9.substring(0, r1);
        if (this.mFilterId > 0) goto L27;
        this.mFilterId = OrangeFilter.createGameFromFile(this.mOFContext, r9, r2);
        String r3 = j;
        com.ycloud.toolbox.log.c.l(r3, "setGameFilePath  GameId = " + this.mFilterId + " path =" + r9);
        int r10 = this.mFilterId;
        if (r10 > 0) goto L14;
        com.ycloud.toolbox.log.c.e(r3, "createGameFromFile failed.just return");
        this.a = false;
        return;
    L14:
        int r11 = OrangeFilter.getRequiredInputCount(this.mOFContext, r10);
        this.d = r11;
        if (r11 <= 0) goto L20;
        this.g = new OrangeFilter.OF_Texture[r11];
        int r12 = 0;
    L18:
        if (r12 >= this.d) goto L20;
        this.g[r12] = new OrangeFilter.OF_Texture();
        r12 = r12 + 1;
    L20:
        int r13 = OrangeFilter.getRequiredOutputCount(this.mOFContext, this.mFilterId);
        this.f = r13;
        if (r13 <= 0) goto L26;
        this.i = new com.ycloud.toolbox.gles.utils.h[r13];
        this.h = new OrangeFilter.OF_Texture[r13];
    L24:
        if (r0 >= this.f) goto L26;
        this.h[r0] = new OrangeFilter.OF_Texture();
        this.i[r0] = new com.ycloud.toolbox.gles.utils.h(this.mOutputWidth, this.mOutputHeight);
        r(this.i[r0].f(), 3553, 6408, this.mOutputWidth, this.mOutputHeight, this.h[r0]);
        r0 = r0 + 1;
    L26:
        com.ycloud.toolbox.log.c.j(this, "---mRequiredInputCnt=" + this.d + " mRequiredOutputCnt=" + this.f + " mOutputWidth=" + this.mOutputWidth + " mOutputHeight=" + this.mOutputHeight);
    L27:
        this.a = true;
        return;
    L28:
        this.a = false;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void changeSize(int r8, int r9) {
        super.changeSize(r8, r9);
        if (this.h == null) goto L11;
        int r10 = 0;
    L6:
        if (r10 >= this.f) goto L15;
        com.ycloud.toolbox.gles.utils.h r11 = this.i[r10];
        if (r11 == null) goto L10;
        r11.d();
        this.i[r10] = null;
    L10:
        this.i[r10] = new com.ycloud.toolbox.gles.utils.h(this.mOutputWidth, this.mOutputHeight);
        r(this.i[r10].f(), 3553, 6408, this.mOutputWidth, this.mOutputHeight, this.h[r10]);
        r10 = r10 + 1;
        goto L6
    L15:
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        if (this.h != null) goto L5;
    L15:
        int r0 = this.mFilterId;
        if (r0 == (-1)) goto L18;
        OrangeFilter.destroyGame(this.mOFContext, r0);
        OrangeFilter.freeGameEventCallbackJsonListener(this.mFilterId);
        k = null;
        this.mFilterId = -1;
    L18:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l(j, "destroy");
        return;
    L5:
        if (this.i == null) goto L14;
        int r1 = 0;
    L8:
        if (r1 >= this.f) goto L13;
        com.ycloud.toolbox.gles.utils.h r2 = this.i[r1];
        if (r2 == null) goto L12;
        r2.d();
        this.i[r1] = null;
    L12:
        r1 = r1 + 1;
        goto L8
    L13:
        this.i = null;
    L14:
        this.h = null;
        goto L15
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return j;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l(j, "init outputWidth=" + r3 + " outputHeight=" + r4);
        this.c = new OrangeFilter.OF_FrameData();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r13, Object r14) {
        if (this.a == false) goto L54;
        OrangeFilter.OF_FrameData r15 = this.c;
        r15.faceFrameDataArr = r13.mFaceFrameDataArr;
        OrangeFilter.OF_GestureFrameData[] r16 = r13.mGestureFrameDataArr;
        if (r16 != null) goto L7;
    L27:
        OrangeFilter.OF_FrameData r17 = this.c;
        r17.bodyFrameDataArr = r13.mBodyFrameDataArr;
        r17.segmentFrameData = r13.mSegmentFrameData;
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, r17);
        r(r13.mTextureId, 3553, 6408, this.mOutputWidth, this.mOutputHeight, this.g[0]);
        OrangeFilter.OF_Texture[] r18 = this.g;
        if (r18.length <= 1) goto L30;
        r(r13.mExtraTextureId, 3553, 6408, this.mOutputWidth, this.mOutputHeight, r18[1]);
    L30:
        OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, this.g, this.h);
        if (this.f != 1) goto L34;
        drawTextureToFrameBuffer(r13, this.h[0].textureID);
        r13.mWidth = this.mOutputWidth;
        r13.mHeight = this.mOutputHeight;
        deliverToDownStream(r13);
        return true;
    L34:
        int r19 = 0;
    L36:
        if (r19 >= this.f) goto L53;
        YYMediaSampleAlloc r2 = r13.mAllocator;
        if (r2 != null) goto L40;
        r2 = YYMediaSampleAlloc.globalAllocator();
    L40:
        YYMediaSample r3 = r2.alloc();
        r3.assigne(r13);
        int r4 = this.h[r19].textureID;
        r3.mTextureId = r4;
        r3.mSampleType = SampleType.VIDEO;
        int r5 = this.mOutputWidth;
        r3.mWidth = r5;
        int r6 = this.mOutputHeight;
        r3.mHeight = r6;
        r3.mEncodeWidth = r5;
        r3.mEncodeHeight = r6;
        if (r3.mDeliverToEncoder == false) goto L44;
        if (r19 != 0) goto L44;
        boolean r7 = true;
    L45:
        r3.mDeliverToEncoder = r7;
        if (r19 != 1) goto L48;
        boolean r8 = true;
    L49:
        r3.mDeliverToPreview = r8;
        r3.mDeliverToSnapshot = r7;
        if (r19 != 0) goto L52;
        drawTextureToFrameBuffer(r3, r4);
    L52:
        deliverToDownStream(r3);
        r3.decRef();
        r19 = r19 + 1;
        goto L36
    L48:
        r8 = false;
    L44:
        r7 = false;
        goto L45
    L53:
        return true;
    L7:
        if (r16.length <= 0) goto L27;
        int r110 = 0;
        int r9 = 0;
    L9:
        OrangeFilter.OF_GestureFrameData[] r10 = r13.mGestureFrameDataArr;
        if (r110 >= r10.length) goto L16;
        int r11 = r10[r110].type;
        if (r11 == 44) goto L14;
        if (r11 == 45) goto L14;
    L15:
        r110 = r110 + 1;
    L14:
        r9 = r9 + 1;
        goto L15
    L16:
        if (r9 <= 0) goto L27;
        OrangeFilter.OF_GestureFrameData[] r12 = new OrangeFilter.OF_GestureFrameData[r9];
        this.c.gestureFrameDataArr = r12;
        int r111 = 0;
        int r20 = 0;
    L18:
        if (r111 >= r9) goto L27;
        this.c.gestureFrameDataArr[r111] = new OrangeFilter.OF_GestureFrameData();
        OrangeFilter.OF_GestureFrameData[] r21 = r13.mGestureFrameDataArr;
        int r22 = r21[r20].type;
        if (r22 != 44) goto L23;
        OrangeFilter.OF_GestureFrameData r23 = this.c.gestureFrameDataArr[r111];
        int r24 = 22;
    L22:
        r23.type = r24;
        OrangeFilter.OF_GestureFrameData r25 = this.c.gestureFrameDataArr[r111];
        OrangeFilter.OF_GestureFrameData r26 = r21[r111];
        r25.x = r26.x;
        r25.y = r26.y;
        r25.width = r26.width;
        r25.height = r26.height;
        r111 = r111 + 1;
    L26:
        r20 = r20 + 1;
        goto L18
    L23:
        if (r22 != 45) goto L26;
        r23 = this.c.gestureFrameDataArr[r111];
        r24 = 32;
        goto L22
    L54:
        deliverToDownStream(r13);
        return true;
    }

    public void s() {
        com.ycloud.toolbox.log.c.l(j, "pauseGame GameId = " + this.mFilterId);
        int r0 = this.mFilterId;
        if (r0 <= 0) goto L6;
        OrangeFilter.pauseGame(this.mOFContext, r0);
        return;
    }

    public void t() {
        com.ycloud.toolbox.log.c.l(j, "resumeGame GameId = " + this.mFilterId);
        int r0 = this.mFilterId;
        if (r0 <= 0) goto L6;
        OrangeFilter.resumeGame(this.mOFContext, r0);
        return;
    }

    public void u(String r4) {
        com.ycloud.toolbox.log.c.l(j, "sendGameEventJson = " + r4);
        int r0 = this.mFilterId;
        if (r0 <= 0) goto L6;
        OrangeFilter.sendGameEventJson(this.mOFContext, r0, r4);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L26;
        com.ycloud.gpuimagefilter.param.o r1 = (com.ycloud.gpuimagefilter.param.o) r0.next().getValue();
        int r2 = r1.c;
        this.b = r2;
        if ((r2 & 1) == 0) goto L9;
        y(r1.a);
    L9:
        if ((this.b & 32) == 0) goto L12;
        w();
    L12:
        if ((this.b & 64) == 0) goto L15;
        s();
    L15:
        if ((this.b & TJ.FLAG_FORCESSE3) == 0) goto L18;
        t();
    L18:
        if ((this.b & 256) == 0) goto L21;
        x();
    L21:
        if ((this.b & 512) == 0) goto L24;
        v(r1.d);
    L24:
        if ((this.b & Segment.SHARE_MINIMUM) == 0) goto L4;
        u(r1.b);
        goto L4
    }

    public void v(b r2) {
        k = r2;
        if (r2 == null) goto L5;
        OrangeFilter.setGameEventCallbackJsonListener(this.mFilterId, new a(this));
        return;
    L5:
        com.ycloud.toolbox.log.c.l(j, "setGameEventCallback callback null");
        OrangeFilter.freeGameEventCallbackJsonListener(this.mFilterId);
    }

    public void w() {
        com.ycloud.toolbox.log.c.l(j, "startGame GameId = " + this.mFilterId);
        int r0 = this.mFilterId;
        if (r0 <= 0) goto L6;
        OrangeFilter.startGame(this.mOFContext, r0);
        this.a = true;
        return;
    }

    public void x() {
        com.ycloud.toolbox.log.c.l(j, "stopGame GameId = " + this.mFilterId);
        int r0 = this.mFilterId;
        if (r0 <= 0) goto L6;
        OrangeFilter.stopGame(this.mOFContext, r0);
        return;
    }
}
