package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Looper;
import com.ycloud.ymrmodel.MediaSampleExtraInfo;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.ArrayList;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class i0 extends i {
    private c O;
    private c P;
    private com.ycloud.api.process.a Q;
    private long R;
    private boolean S;

    public i0(Context r1, int r2, Looper r3) {
        super(r1, r2, r3);
        o0 r4 = new o0();
        this.O = r4;
        r4.setUseForPlayer(true);
        n0 r5 = new n0();
        this.P = r5;
        r5.setUseForPlayer(true);
        setUseForPlayer(true);
    }

    private void R(YYMediaSample r10) {
        byte[] r1 = G(r10);
        if (Math.abs(r10.mTimestampMs - this.R) <= 1000) goto L5;
        com.ycloud.facedetection.a.m(this.n).D();
    L5:
        this.R = r10.mTimestampMs;
        if (com.ycloud.facedetection.a.m(this.n).z(r1, r10.mWidth, r10.mHeight, this.S, 0, false, 0.0f) == false) goto L9;
        this.S = false;
        return;
    }

    private void b0(int r4, int r5) {
        com.ycloud.toolbox.log.c.l("PlayerFilterGroup", "updateFilterResource newWidth=" + r4 + " newHeight=" + r5 + " mOutputWidth" + this.mOutputWidth + " mOutputHeight" + this.mOutputHeight);
        this.mOutputWidth = r4;
        this.mOutputHeight = r5;
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r6 = this.d.e(i.N);
        int r7 = 0;
    L3:
        ArrayList<V> r0 = r6.d;
        if (r0 == 0) goto L8;
        if (r7 >= r0.size()) goto L11;
        ((c) r6.d.get(r7)).changeSize(this.mOutputWidth, this.mOutputHeight);
        r7 = r7 + 1;
        goto L3
    L11:
        return;
    }

    public float S() {
        c r0 = this.P;
        if ((r0 instanceof n0) == true) goto L5;
        return 0.0f;
    L5:
        return ((n0) r0).s();
    }

    public RectF T() {
        c r0 = this.P;
        if ((r0 instanceof n0) == true) goto L5;
        return null;
    L5:
        return ((n0) r0).t();
    }

    public void U(int r12, int r13, boolean r14, int r15, int r16, boolean r17, boolean r18, int r19, Bitmap r20, String r21, com.ycloud.api.process.a r22) {
        this.mOutputWidth = r12;
        this.mOutputHeight = r13;
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.H(r21);
        this.Q = r22;
        this.a.a.clear();
        this.c.a.clear();
        this.b.a.clear();
        com.ycloud.gpuimagefilter.param.x.d().b();
        com.ycloud.facedetection.a.m(this.n).D();
        c r4 = this.O;
        if (r4 == null) goto L7;
        if (r17 == false) goto L6;
        ((o0) r4).A(r17);
    L6:
        this.O.init(this.n, this.mOutputWidth, this.mOutputHeight, r14, this.o);
    L7:
        c r5 = this.P;
        if (r5 == null) goto L12;
        if (r17 == true) goto L11;
        r5.init(this.n, this.mOutputWidth, this.mOutputHeight, false, this.o);
        goto L12
    L11:
        ((n0) r5).x(r17);
        ((n0) this.P).A(r18);
        this.P.init(this.n, r15, r16, false, this.o);
        ((n0) this.P).D(this.mOutputWidth, this.mOutputHeight);
        ((n0) this.P).w(r19);
        ((n0) this.P).v(r20);
    L12:
        this.k.a(1610612736, this.O);
        this.k.b(1073741824, this.P);
        this.k.c();
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("PlayerFilterGroup", "init outputWidth=" + r12 + " outputHeight=" + r13);
        this.S = true;
        com.ycloud.datamanager.b.q().g(this.a.a);
        com.ycloud.datamanager.b.q().j(this.c.a);
        this.p = true;
    }

    public void V(int r3) {
        c r0 = this.P;
        if ((r0 instanceof n0) == false) goto L6;
        ((n0) r0).y(r3);
        return;
    }

    public void W(int r3) {
        c r0 = this.P;
        if ((r0 instanceof n0) == false) goto L6;
        ((n0) r0).z(r3);
        return;
    }

    public void X(int r3) {
        c r0 = this.P;
        if ((r0 instanceof n0) == false) goto L6;
        ((n0) r0).C(r3);
        return;
    }

    public void Y(int r3, int r4) {
        c r0 = this.P;
        if ((r0 instanceof n0) == false) goto L6;
        ((n0) r0).F(r3, r4);
        return;
    }

    public void Z() {
        c r0 = this.P;
        if ((r0 instanceof n0) == false) goto L6;
        ((n0) r0).G();
        return;
    }

    public void a0(com.ycloud.api.common.b r3, float r4) {
        c r0 = this.P;
        if ((r0 instanceof n0) == false) goto L6;
        ((n0) r0).I(r3, r4);
        return;
    }

    public void c0(int r2, int r3) {
        if (r2 != 0) goto L5;
        if (r3 != 0) goto L5;
        return;
    L5:
        b0(r2, r3);
        c r0 = this.O;
        if (r0 == null) goto L8;
        ((o0) r0).s(r2, r3);
    L8:
        c r1 = this.P;
        if (r1 == null) goto L12;
        r1.changeSize(r2, r3);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    public void destroy() {
        if (this.p == true) goto L5;
        return;
    L5:
        this.p = false;
        com.ycloud.facedetection.a.m(this.n).D();
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        c r0 = this.O;
        if (r0 == null) goto L8;
        r0.destroy();
        this.O = null;
    L8:
        c r1 = this.P;
        if (r1 == null) goto L12;
        r1.destroy();
        this.P = null;
    L12:
        if (this.n == null) goto L14;
        this.n = null;
    L14:
        y();
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("PlayerFilterGroup", "destroy");
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r7, Object r8) {
        if (this.p == true) goto L5;
        return false;
    L5:
        K();
        if (this.r == false) goto L8;
        this.q.processMediaSample(r7, r8);
    L8:
        MediaSampleExtraInfo r0 = new MediaSampleExtraInfo();
        com.ycloud.api.videorecord.d r2 = this.G;
        if (r2 == null) goto L11;
        r2.a(r0, r7.mTimestampMs);
    L11:
        int r3 = F(r7);
        if ((r3 & TJ.FLAG_FORCESSE3) <= 0) goto L14;
        boolean r4 = true;
    L15:
        if (r4 == false) goto L18;
        r7.mAudioFrameData.beat = r0.getRhythmQuality();
        r7.mAudioFrameData.loudness = r0.getRhythmStrengthRatio();
        r7.mAudioFrameData.loudnessSmooth = r0.getRhythmSmoothRatio();
        r7.mAudioFrameData.frequencyData = r0.getRhythmFrequencyData();
    L18:
        if ((r3 & 1) <= 0) goto L20;
        boolean r1 = true;
    L21:
        this.x = r1;
        if ((r3 & 32) <= 0) goto L24;
        boolean r5 = true;
    L25:
        this.B = r5;
        c r6 = this.O;
        if ((r6 instanceof o0) == false) goto L29;
        ((o0) r6).w(r7, r8, false);
    L29:
        if (this.B == true) goto L31;
    L38:
        Boolean r9 = Boolean.FALSE;
        if (this.z == false) goto L45;
        com.ycloud.gpuimagefilter.utils.t.a r10 = u(r7);
        if (r10.a == true) goto L45;
        R(r7);
        com.ycloud.facedetection.model.a r11 = t(this.n, r7, r10.b);
        if (r11 == null) goto L47;
        r9 = Boolean.TRUE;
    L47:
        if (this.x == false) goto L54;
        com.ycloud.gpuimagefilter.utils.e.a r12 = B(r7);
        if (r12.a == true) goto L54;
        if (r9.booleanValue() == true) goto L53;
        R(r7);
    L53:
        r11 = A(this.n, r7, r12.b);
    L54:
        r7.mRgbaBytes = null;
        r7.mShouldUpsideDown = true;
        r7.mHasPrepareFrameData = false;
        this.O.deliverToDownStream(r7);
        if (this.z == false) goto L57;
    L58:
        com.ycloud.facedetection.a.m(this.n).C(r11);
    L59:
        return true;
    L57:
        if (this.x == false) goto L59;
    L45:
        r11 = null;
        goto L47
    L31:
        if (this.E == true) goto L34;
        com.ycloud.facedetection.j r13 = new com.ycloud.facedetection.j(this.n);
        this.F = r13;
        r13.c(false);
        this.E = true;
    L34:
        if (this.F == null) goto L38;
        com.ycloud.gpuimagefilter.utils.w.b r14 = L(r7, 10);
        if (r14.a == true) goto L38;
        M(r7, G(r7), r14.b);
        goto L38
    L24:
        r5 = false;
        goto L25
    L20:
        r1 = false;
        goto L21
    L14:
        r4 = false;
        goto L15
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    protected void q(c r2) {
        super.q(r2);
        if ((r2 instanceof y) == false) goto L6;
        ((y) r2).s(this.Q);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    protected void r(c r1) {
        super.r(r1);
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    protected void s(c r1) {
        super.s(r1);
        if (r1 == null) goto L6;
        com.ycloud.toolbox.gles.utils.d.a("removeFilter end");
        return;
    }
}
