package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.os.Looper;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.MediaSampleExtraInfo;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class e extends i {
    protected c O;
    protected c P;
    protected com.ycloud.toolbox.gles.utils.e Q;
    private com.ycloud.toolbox.gles.reader.b R;

    public e(Context r1, int r2, Looper r3) {
        super(r1, r2, r3);
        o0 r4 = new o0();
        this.O = r4;
        r4.setUseForPlayer(false);
        this.P = new n0();
        com.ycloud.toolbox.gles.reader.a.a(r1);
        setUseForPlayer(false);
    }

    public void R(int r16, int r17, boolean r18, String r19) {
        this.mOutputWidth = r16;
        this.mOutputHeight = r17;
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.H(r19);
        c r3 = this.O;
        if (r3 == null) goto L5;
        r3.init(this.n, this.mOutputWidth, this.mOutputHeight, r18, this.o);
    L5:
        c r9 = this.P;
        if (r9 == null) goto L8;
        r9.init(this.n, this.mOutputWidth, this.mOutputHeight, false, this.o);
    L8:
        S();
        this.Q = new com.ycloud.toolbox.gles.utils.e(this.mOutputWidth, this.mOutputHeight);
        this.p = true;
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("FFmpegFilterGroup", "init outputWidth=" + r16 + " outputHeight=" + r17);
    }

    protected void S() {
        this.k.a(1610612736, this.O);
        this.k.b(1073741824, this.P);
        this.k.c();
    }

    public void T(YYMediaSample r2) {
        this.Q.a();
        processMediaSample(r2, this);
        this.Q.l();
    }

    public void U(ByteBuffer r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        r5.rewind();
        if (this.R != null) goto L7;
        this.R = new com.ycloud.toolbox.gles.reader.b(this.mOutputWidth, this.mOutputHeight, true);
    L7:
        byte[] r0 = this.R.e(this.Q.g(), this.mOutputWidth, this.mOutputHeight);
        if (r0 != null) goto L11;
        com.ycloud.toolbox.gles.utils.a.d(this.Q.e(), this.mOutputWidth, this.mOutputHeight, r5);
    L15:
        r5.rewind();
        return;
    L11:
        if (r0.length <= r5.remaining()) goto L13;
        int r1 = r5.remaining();
    L14:
        r5.put(r0, 0, r1);
        goto L15
    L13:
        r1 = r0.length;
        goto L14
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        if (this.p == true) goto L5;
        return;
    L5:
        this.p = false;
        super.destroy();
        this.n = null;
        com.ycloud.toolbox.gles.reader.b r1 = this.R;
        if (r1 == null) goto L8;
        r1.b();
        this.R = null;
    L8:
        c r2 = this.O;
        if (r2 == null) goto L11;
        r2.destroy();
        this.O = null;
    L11:
        c r3 = this.P;
        if (r3 == null) goto L14;
        r3.destroy();
        this.P = null;
    L14:
        int r4 = this.o;
        if (r4 == (-1)) goto L17;
        com.ycloud.common.f.b(r4);
        this.o = -1;
    L17:
        com.ycloud.toolbox.gles.utils.e r5 = this.Q;
        if (r5 == null) goto L20;
        r5.d();
        this.Q = null;
    L20:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("FFmpegFilterGroup", "destroy");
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
        if (r4 == false) goto L17;
        OrangeFilter.OF_AudioFrameData r5 = r7.mAudioFrameData;
        r5.beat = r0.getRhythmQuality();
        OrangeFilter.OF_AudioFrameData r6 = r7.mAudioFrameData;
        r6.loudness = r0.getRhythmStrengthRatio();
        OrangeFilter.OF_AudioFrameData r9 = r7.mAudioFrameData;
        r9.loudnessSmooth = r0.getRhythmSmoothRatio();
        OrangeFilter.OF_AudioFrameData r10 = r7.mAudioFrameData;
        r10.frequencyData = r0.getRhythmFrequencyData();
    L17:
        u(r7);
        B(r7);
        if ((r3 & 32) <= 0) goto L20;
        boolean r1 = true;
    L21:
        this.B = r1;
        if (r1 == true) goto L24;
    L31:
        r7.mRgbaBytes = null;
        r7.mShouldUpsideDown = false;
        this.O.processMediaSample(r7, r8);
        return true;
    L24:
        if (this.E == true) goto L27;
        com.ycloud.facedetection.j r11 = new com.ycloud.facedetection.j(this.n);
        this.F = r11;
        r11.c(false);
        this.E = true;
    L27:
        if (this.F == null) goto L31;
        if (L(r7, 60).a == true) goto L31;
        M(r7, r7.mRgbaBytes, -1);
        goto L31
    L20:
        r1 = false;
        goto L21
    L14:
        r4 = false;
        goto L15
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
