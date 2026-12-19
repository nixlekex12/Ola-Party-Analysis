package com.ycloud.gpuimagefilter.filter;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ycloud.mediafilters.AbstractYYMediaFilter;
import com.ycloud.mediafilters.MediaFilterContext;
import com.ycloud.ymrmodel.MediaSampleExtraInfo;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class q extends e {
    protected com.ycloud.toolbox.statistics.c S;
    protected AtomicBoolean T;
    MediaFilterContext U;
    private Handler V;
    private AbstractYYMediaFilter W;
    private boolean X;
    private MediaFormat Y;
    private ConcurrentLinkedQueue<YYMediaSample> Z;
    private boolean a0;
    private String b0;

    class a extends Handler {
        final /* synthetic */ q a;

        a(q r1, Looper r2, Handler.Callback r3) {
            this.a = r1;
            super(r2, r3);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            com.ycloud.gpuimagefilter.utils.l.b<Integer, com.ycloud.gpuimagefilter.utils.n> r5 = h.r().q(this.a.f);
            com.ycloud.toolbox.log.c.j(this, "startListen:   " + this.a.h + " currentResVers: " + r5.a);
            this.a.z(r5.d);
            this.a.h = r5.a;
        }
    }

    public q(MediaFilterContext r2, int r3, Looper r4, com.ycloud.toolbox.statistics.c r5, String r6) {
        super(r2.mAndroidContext, r3, r4);
        this.T = new AtomicBoolean(true);
        this.V = null;
        this.W = null;
        this.X = false;
        this.Y = null;
        this.Z = null;
        this.a0 = false;
        this.U = r2;
        this.S = r5;
        this.b0 = r6;
        setUseForPlayer(false);
    }

    private void V(YYMediaSample r2) {
        if (r2 == null) goto L4;
        this.Z.add(r2);
        r2.addRef();
    L4:
        Handler r3 = this.V;
        r3.sendMessage(Message.obtain(r3, 2));
    }

    private void Z(int r4, int r5) {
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

    @Override // com.ycloud.gpuimagefilter.filter.i
    public void Q() {
        if (this.g.getAndSet(true) == true) goto L9;
        h.r().e(this, this.i, this.f);
        this.j = new a(this, this.i, null);
        if (this.i.getThread().getId() != Thread.currentThread().getId()) goto L7;
        com.ycloud.gpuimagefilter.utils.l.b<Integer, com.ycloud.gpuimagefilter.utils.n> r0 = h.r().q(this.f);
        com.ycloud.toolbox.log.c.j(this, "startListen " + this.h + " currentResVers: " + r0.a);
        z(r0.d);
        this.h = r0.a;
        return;
    L7:
        this.j.sendEmptyMessage(100);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.e
    protected void S() {
        this.k.a(1610612736, this.O);
        J();
    }

    @TargetApi(16)
    public int W() {
        int r1 = 0;
        MediaFormat r2 = this.Y;     // Catch: Exception -> L9
        if (r2 != null) goto L6;
    L10:
        if (r1 < 0) goto L12;
        return r1;
    L12:
        return r1 + 360;
    L6:
        if (r2.containsKey("rotation-degrees") == false) goto L10;
        r1 = this.Y.getInteger("rotation-degrees");     // Catch: Exception -> L9
    L9:
        com.ycloud.toolbox.log.c.e(this, "get rotation-degrees fail");
        goto L10
    }

    @TargetApi(16)
    public void X(MediaFormat r5) {
        if (this.p == true) goto L15;
        this.Y = r5;
        this.Z = new ConcurrentLinkedQueue();
        int r6 = this.Y.getInteger("width");
        int r0 = this.Y.getInteger("height");
        int r1 = W();
        if (r1 != 90) goto L7;
    L10:
        R(r0, r6, true, this.b0);
    L11:
        com.ycloud.mediaprocess.i r7 = this.U.mStateMonitor;
        if (r7 == null) goto L16;
        r7.C(0);
        return;
    L16:
        return;
    L7:
        if (r1 == 270) goto L10;
        R(r6, r0, true, this.b0);
        goto L11
    }

    public AbstractYYMediaFilter Y(AbstractYYMediaFilter r3) {
        this.k.b(1610612736, r3);
        J();
        this.W = r3;
        return this;
    }

    public void a0(int r2, int r3) {
        if (r2 != 0) goto L5;
        if (r3 != 0) goto L5;
        return;
    L5:
        Z(r2, r3);
        c r0 = this.O;
        if (r0 == null) goto L8;
        ((o0) r0).s(r2, r3);
    L8:
        this.Q = new com.ycloud.toolbox.gles.utils.e(this.mOutputWidth, this.mOutputHeight);
    }

    @Override // com.ycloud.gpuimagefilter.filter.e, com.ycloud.gpuimagefilter.filter.i
    public void destroy() {
        super.destroy();
        if (this.Z == null) goto L8;
    L4:
        YYMediaSample r0 = this.Z.poll();
        if (r0 == null) goto L10;
        r0.decRef();
        goto L4
    L10:
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.e, com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r9, Object r10) {
        if (this.a0 == false) goto L5;
    L61:
        String r11 = "MediaExportGpuFilterGroup.processMediaSample, but fail: endOfStream=" + this.a0 + " mInited=" + this.p + " mEnable=" + this.T;
    L59:
        com.ycloud.toolbox.log.c.b(this, r11);
        return false;
    L5:
        if (this.p == false) goto L61;
        if (this.T.get() == false) goto L61;
        K();
        if (r9.mEndOfStream == true) goto L14;
        com.ycloud.mediaprocess.i r0 = this.U.mStateMonitor;
        if (r0 == null) goto L14;
        r0.A(0, r9.mYYPtsMillions);
    L14:
        r9.mTimestampMs = r9.mAndoridPtsNanos / 1000000;
        if (this.r == false) goto L17;
        this.q.processMediaSample(r9, r10);
    L17:
        MediaSampleExtraInfo r1 = new MediaSampleExtraInfo();
        com.ycloud.api.videorecord.d r2 = this.G;
        if (r2 == null) goto L20;
        r2.a(r1, r9.mTimestampMs);
    L20:
        int r3 = F(r9);
        if ((r3 & TJ.FLAG_FORCESSE3) <= 0) goto L23;
        boolean r4 = true;
    L24:
        com.ycloud.api.videorecord.d r5 = this.G;
        if (r5 == null) goto L28;
        if (r4 == false) goto L28;
        r5.a(r1, r9.mTimestampMs);
        r9.mAudioFrameData.beat = r1.getRhythmQuality();
        r9.mAudioFrameData.loudness = r1.getRhythmStrengthRatio();
        r9.mAudioFrameData.loudnessSmooth = r1.getRhythmSmoothRatio();
        r9.mAudioFrameData.frequencyData = r1.getRhythmFrequencyData();
    L28:
        this.S.i();
        u(r9);
        B(r9);
        if (r9.mDataByteBuffer == null) goto L34;
        if (r9.mTextureId != (-1)) goto L34;
        V(r9);
    L52:
        if ((r9.mBufferFlag & 4) != 0) goto L56;
        if (r9.mEndOfStream == true) goto L56;
    L58:
        r11 = "export gpu filter group: processMediaSample";
    L56:
        if (this.X == false) goto L58;
        this.a0 = true;
        this.W.processMediaSample(r9, this);
    L34:
        if (r9.mTextureId == (-1)) goto L52;
        this.X = true;
        this.Q.a();
        GLES20.glViewport(0, 0, this.mOutputWidth, this.mOutputHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        r9.mRgbaBytes = null;
        r9.mShouldUpsideDown = true;
        ((o0) this.O).w(r9, r10, false);
        if ((r3 & 32) <= 0) goto L38;
        boolean r12 = true;
    L39:
        this.B = r12;
        if (r12 == true) goto L42;
    L49:
        this.O.deliverToDownStream(r9);
        this.Q.l();
        return true;
    L42:
        if (this.E == true) goto L45;
        com.ycloud.facedetection.j r13 = new com.ycloud.facedetection.j(this.n);
        this.F = r13;
        r13.c(false);
        this.E = true;
    L45:
        if (this.F == null) goto L49;
        if (L(r9, 60).a == true) goto L49;
        M(r9, G(r9), -1);
        goto L49
    L38:
        r12 = false;
        goto L39
    L23:
        r4 = false;
        goto L24
    }

    public void stop() {
        this.T.set(false);
        com.ycloud.mediaprocess.i r0 = this.U.mStateMonitor;
        if (r0 == null) goto L6;
        r0.B(0);
        return;
    }
}
