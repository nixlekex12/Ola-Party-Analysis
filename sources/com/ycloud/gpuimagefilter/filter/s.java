package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class s extends c {
    private static b d;
    private OrangeFilter.OF_FrameData a;
    private boolean b;
    private OrangeFilter.BasketBallGameListener c;

    class a implements OrangeFilter.BasketBallGameListener {
        final /* synthetic */ s a;

        a(s r1) {
            this.a = r1;
        }

        @Override // com.orangefilter.OrangeFilter.BasketBallGameListener
        public void basketBallGameCallbackFunc(int r4, OrangeFilter.BasketballGameEventData r5) {
            com.ycloud.toolbox.log.c.j(this, "basketBallGameCallbackFunc ballNo=" + r5.ballNo + " maxCombo=" + r5.totalCombo + " finalScore=" + r5.finalScore);
            if (s.p() == null) goto L6;
            s.p().a(r4, r5.ballNo, r5.totalCombo, r5.finalScore);
            return;
        }
    }

    public interface b {
        void a(int r1, int r2, int r3, int r4);
    }

    public s() {
        this.c = new a(this);
    }

    static /* synthetic */ b p() {
        return d;
    }

    private void y(String r4) {
        if (r4 != null) goto L5;
        this.b = false;
        return;
    L5:
        if (this.mFilterId > 0) goto L7;
        OrangeFilter.setConfigBool(this.mOFContext, 3, false);
        this.mFilterId = OrangeFilter.createGameFromFile(this.mOFContext, r4 + File.separator + "basketball.ofgame", r4);
        com.ycloud.toolbox.log.c.l("BasketballGameFilter", "setBasketballFilePath  basketBallGameId = " + this.mFilterId + " path =" + r4);
    L7:
        registerOFCallbackMsg();
        this.b = true;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        int r0 = this.mFilterId;
        if (r0 == (-1)) goto L5;
        OrangeFilter.destroyGame(this.mOFContext, r0);
        this.mFilterId = -1;
    L5:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("OFBasketBallGameFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "OFBasketBallGameFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFBasketBallGameFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
        this.a = new OrangeFilter.OF_FrameData();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r20, Object r21) {
        if (this.b == true) goto L5;
    L15:
        deliverToDownStream(r20);
        return true;
    L5:
        if (r() == false) goto L15;
        OrangeFilter.OF_FrameData r2 = this.a;
        OrangeFilter.OF_FaceFrameData[] r4 = r20.mFaceFrameDataArr;
        r2.faceFrameDataArr = r4;
        if (r4 != null) goto L9;
        boolean r5 = false;
    L10:
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, r2);
        int r8 = this.mOFContext;
        int r9 = this.mFilterId;
        int r10 = r20.mTextureId;
        int r12 = this.mTexture.f();
        int r3 = this.mOutputWidth;
        int r6 = this.mOutputHeight;
        if (r5 == false) goto L13;
        OrangeFilter.OF_FrameData r7 = this.a;
    L14:
        OrangeFilter.applyGameRGBA(r8, r9, r10, 3553, r12, 3553, 0, 0, r3, r6, r7);
        super.drawToFrameBuffer(r20);
        goto L15
    L13:
        r7 = null;
        goto L14
    L9:
        r5 = true;
        goto L10
    }

    public void q(int r4) {
        com.ycloud.toolbox.log.c.l("BasketballGameFilter", "destroyBasketballGame  basketBallGameId = " + this.mFilterId);
        this.b = false;
        if (this.mFilterId <= 0) goto L6;
        OrangeFilter.setBasketBallGameListener(null);
        OrangeFilter.destroyGame(r4, this.mFilterId);
        this.mFilterId = 0;
        d = null;
        return;
    }

    public boolean r() {
        if (this.mFilterId <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void s() {
        com.ycloud.toolbox.log.c.l("BasketballGameFilter", "pauseBasketballGame  basketBallGameId = " + this.mFilterId);
        int r0 = this.mFilterId;
        if (r0 <= 0) goto L6;
        OrangeFilter.pauseGame(this.mOFContext, r0);
        return;
    }

    public void t() {
        com.ycloud.toolbox.log.c.l("BasketballGameFilter", "resumeBasketballGame  basketBallGameId = " + this.b);
        int r0 = this.mFilterId;
        if (r0 <= 0) goto L6;
        OrangeFilter.resumeGame(this.mOFContext, r0);
        return;
    }

    public void u(b r1) {
        d = r1;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L34;
        com.ycloud.gpuimagefilter.param.n r1 = (com.ycloud.gpuimagefilter.param.n) r0.next().getValue();
        int r2 = this.mOPType;
        int r3 = r1.mOPType;
        if (r2 == r3) goto L4;
        this.mOPType = r3;
        if ((r3 & 16) <= 0) goto L11;
        this.mFilterMessageCallbackRef = r1.mFilterMessageCallbackRef;
    L11:
        if ((r3 & 1) == 0) goto L14;
        y(r1.a);
    L14:
        if ((this.mOPType & 32) == 0) goto L17;
        w();
    L17:
        if ((this.mOPType & Segment.SHARE_MINIMUM) == 0) goto L20;
        v(r1.b);
    L20:
        if ((this.mOPType & 512) == 0) goto L23;
        u(r1.c);
    L23:
        if ((this.mOPType & 64) == 0) goto L26;
        s();
    L26:
        if ((this.mOPType & TJ.FLAG_FORCESSE3) == 0) goto L29;
        t();
    L29:
        if ((this.mOPType & 256) == 0) goto L32;
        x();
    L32:
        if ((this.mOPType & 2048) == 0) goto L4;
        q(this.mOFContext);
        goto L4
    }

    public void v(int r3) {
        com.ycloud.toolbox.log.c.l("BasketballGameFilter", "setBasketballGameData  basketBallGameId = " + this.mFilterId + " score=" + r3);
        if (this.mFilterId <= 0) goto L6;
        OrangeFilter.BasketballGameData r0 = new OrangeFilter.BasketballGameData();
        r0.topScore = r3;
        OrangeFilter.setGameData(this.mOFContext, this.mFilterId, r0);
        OrangeFilter.setBasketBallGameListener(this.c);
        return;
    }

    public void w() {
        com.ycloud.toolbox.log.c.l("BasketballGameFilter", "startBasketballGame  basketBallGameId = " + this.mFilterId);
        int r0 = this.mFilterId;
        if (r0 <= 0) goto L6;
        OrangeFilter.startGame(this.mOFContext, r0);
        return;
    }

    public void x() {
        com.ycloud.toolbox.log.c.l("BasketballGameFilter", "stopBasketballGame  basketBallGameId =" + this.mFilterId);
        int r0 = this.mFilterId;
        if (r0 <= 0) goto L6;
        OrangeFilter.stopGame(this.mOFContext, r0);
        return;
    }
}
