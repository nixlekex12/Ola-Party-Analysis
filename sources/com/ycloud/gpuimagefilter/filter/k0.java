package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.orangefilter.OrangeFilter;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.facedetection.Accelerometer;
import com.ycloud.mediafilters.AbstractYYMediaFilter;
import com.ycloud.mediafilters.FrameConsumer;
import com.ycloud.mediafilters.GLReshape;
import com.ycloud.mediafilters.MediaFilterContext;
import com.ycloud.mediarecord.MediaPlayerWrapper;
import com.ycloud.svplayer.surface.InputSurface;
import com.ycloud.svplayer.surface.PlayerGLManager;
import com.ycloud.toolbox.video.VideoModeUtils;
import com.ycloud.ymrmodel.MediaSampleExtraInfo;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class k0 extends i {
    private c O;
    private Accelerometer P;
    private AbstractYYMediaFilter Q;
    private AbstractYYMediaFilter R;
    private com.ycloud.facedetection.b S;
    private com.ycloud.facedetection.c T;
    private long U;
    private boolean V;
    private InputSurface W;
    private PlayerGLManager.SurfaceWrapper X;
    private MediaPlayerWrapper Y;
    private MediaFilterContext Z;
    private com.ycloud.toolbox.gles.utils.h a0;
    private com.ycloud.toolbox.gles.utils.h b0;
    private FrameConsumer c0;
    private int d0;
    private int e0;
    private float f0;
    private HashMap<Integer, Integer> g0;
    private GLReshape h0;
    private float i0;
    private float j0;
    private boolean k0;
    private boolean l0;
    private int m0;
    private int n0;

    class a extends Handler {
        final /* synthetic */ k0 a;

        a(k0 r1, Looper r2, Handler.Callback r3) {
            this.a = r1;
            super(r2, r3);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            switch(r4.what) {
                case 1: goto L29;
                case 2: goto L27;
                case 3: goto L24;
                case 4: goto L19;
                case 5: goto L16;
                case 6: goto L13;
                case 7: goto L8;
                case 8: goto L6;
                default: goto L4;
            };
        L4:
            com.ycloud.gpuimagefilter.utils.l.b<Integer, com.ycloud.gpuimagefilter.utils.n> r5 = h.r().q(this.a.f);
            this.a.z(r5.d);
            k0 r0 = this.a;
            r0.h = r5.a;
            return;
        L8:
            k0.S(this.a).updateTexImage();
            k0 r1 = this.a;
            if (r1.A == true) goto L11;
            ((o0) k0.T(r1)).u(r4.arg1, r4.arg2);
        L11:
            k0 r6 = this.a;
            boolean r2 = true;
        L22:
            r6.A = r2;
            return;
        L29:
            this.a.Z();
            k0.R(this.a).setVideoPath((String) r4.obj);
            if (k0.R(this.a) == null) goto L45;
            k0.R(this.a).setRenderMSGHandle(this.a.j);
            return;
        L45:
            return;
        L6:
            if (k0.R(this.a) == null) goto L34;
            k0.R(this.a).setAutoLoop(((Boolean) r4.obj).booleanValue());
            return;
        L34:
            return;
        L13:
            if (k0.R(this.a) == null) goto L36;
            k0.R(this.a).setPlaybackSpeed(((Float) r4.obj).floatValue());
            return;
        L36:
            return;
        L16:
            if (k0.R(this.a) == null) goto L38;
            k0.R(this.a).seekTo(((Integer) r4.obj).intValue());
            return;
        L38:
            return;
        L19:
            if (k0.R(this.a) == null) goto L21;
            k0.R(this.a).stopPlayback();
        L21:
            r6 = this.a;
            r2 = false;
            goto L22
        L24:
            if (k0.R(this.a) == null) goto L41;
            k0.R(this.a).pause();
            return;
        L41:
            return;
        L27:
            if (k0.R(this.a) == null) goto L43;
            k0.R(this.a).start();
            return;
        }
    }

    public k0(Context r1, int r2, Looper r3) {
        super(r1, r2, r3);
        o0 r4 = new o0();
        this.O = r4;
        r4.setUseForPlayer(false);
        setUseForPlayer(false);
    }

    static /* synthetic */ MediaPlayerWrapper R(k0 r0) {
        return r0.Y;
    }

    static /* synthetic */ InputSurface S(k0 r0) {
        return r0.W;
    }

    static /* synthetic */ c T(k0 r0) {
        return r0.O;
    }

    private void U(YYMediaSample r4) {
        if (this.x == false) goto L5;
    L15:
        com.ycloud.facedetection.a.m(this.n).E(true);
        if (com.ycloud.common.d.d().v() == false) goto L18;
        com.ycloud.facedetection.a.m(this.n).A();
    L18:
        com.ycloud.facedetection.model.a r5 = C(this.n, r4);
        com.ycloud.facedetection.c r0 = this.T;
        if (r0 == null) goto L21;
        r0.a(r5);
    L21:
        boolean r1 = a0(r5);
        if (this.x == false) goto L24;
        b0(r1);
    L24:
        com.ycloud.facedetection.a.m(this.n).C(r5);
        this.V = true;
        return;
    L5:
        if (this.y == true) goto L15;
        if (this.B == true) goto L15;
        if (this.C == true) goto L15;
        if (this.V == false) goto L14;
        com.ycloud.facedetection.a.m(this.n).E(false);
    L14:
        this.V = false;
    }

    private void V(YYMediaSample r4) {
        if (this.D == true) goto L5;
        int r5 = this.H;
        if (r5 == (-1)) goto L13;
        OrangeFilter.destroyAvatar(this.o, r5);
        this.H = -1;
        return;
    L13:
        return;
    L5:
        if (this.H != (-1)) goto L7;
        this.H = OrangeFilter.createAvatar(this.o, "", 1);
    L7:
        r4.mAvatarId = this.H;
    }

    private void k0(YYMediaSample r5) {
        int r0 = Accelerometer.b();
        if (r0 != 0) goto L5;
    L8:
        int r2 = this.o;
        int r3 = 1;
    L9:
        OrangeFilter.setConfigInt(r2, 6, r3);
        r5.mDisplayRotation = r0;
        return;
    L5:
        if (r0 == 2) goto L8;
        r2 = this.o;
        r3 = 0;
        goto L9
    }

    private void l0(int r4, int r5) {
        com.ycloud.toolbox.log.c.l("RecordFilterGroup", "sample.mTextureId log : updateFilterResource newWidth=" + r4 + " newHeight=" + r5 + " mOutputWidth" + this.mOutputWidth + " mOutputHeight" + this.mOutputHeight);
        this.mOutputWidth = r4;
        this.mOutputHeight = r5;
        com.ycloud.toolbox.gles.utils.h r0 = this.I;
        if (r0 != null) goto L5;
    L9:
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r6 = this.d.e(i.N);
        int r7 = 0;
    L10:
        ArrayList<V> r1 = r6.d;
        if (r1 == 0) goto L15;
        if (r7 >= r1.size()) goto L18;
        ((c) r6.d.get(r7)).changeSize(this.mOutputWidth, this.mOutputHeight);
        ((c) r6.d.get(r7)).setOutputTextures(this.I);
        ((c) r6.d.get(r7)).setCacheFBO(this.K);
        r7 = r7 + 1;
        goto L10
    L18:
        return;
    L15:
        return;
    L5:
        if (r0.g() == r4) goto L7;
    L8:
        I();
        goto L9
    L7:
        if (this.I.e() == r5) goto L9;
        goto L8
    }

    private void m0() {
        MediaFilterContext r0 = this.Z;
        if (r0 == null) goto L8;
        float r1 = r0.getRecordConfig().getRecordSpeed();
        if (r1 == this.f0) goto L9;
        com.ycloud.toolbox.log.c.l("RecordFilterGroup", "set play speed of animation:" + r1);
        this.f0 = r1;
        OrangeFilter.setConfigFloat(this.o, 8, 1.0f / r1);
        return;
    L9:
        return;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.ycloud.gpuimagefilter.filter.i
    public void J() {
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r0 = this.d.e(i.N);
        this.k.h(r0.d);
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    public void Q() {
        if (this.g.getAndSet(true) == true) goto L6;
        h.r().e(this, this.i, this.f);
        a r0 = new a(this, this.i, null);
        this.j = r0;
        r0.sendEmptyMessage(100);
        return;
    }

    protected void W(YYMediaSample r2, long r3, boolean r5) {
        if (this.G != null) goto L5;
        return;
    L5:
        if (this.v == false) goto L13;
        MediaSampleExtraInfo r0 = new MediaSampleExtraInfo();
        if (r5 == false) goto L9;
        this.G.a(r0, r3);
    L10:
        OrangeFilter.OF_AudioFrameData r4 = r2.mAudioFrameData;
        r4.beat = r0.getRhythmQuality();
        OrangeFilter.OF_AudioFrameData r6 = r2.mAudioFrameData;
        r6.loudness = r0.getRhythmStrengthRatio();
        OrangeFilter.OF_AudioFrameData r7 = r2.mAudioFrameData;
        r7.loudnessSmooth = r0.getRhythmSmoothRatio();
        OrangeFilter.OF_AudioFrameData r8 = r2.mAudioFrameData;
        r8.frequencyData = r0.getRhythmFrequencyData();
        return;
    L9:
        this.G.b(r0);
        goto L10
    }

    public int X(int r3) {
        monitor-enter(this);
        HashMap<Integer, Integer> r0 = this.g0;     // Catch: Throwable -> L11
        if (r0 != null) goto L6;
    L8:
        int r4 = 0;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return r4;
    L6:
        if (r0.containsKey(Integer.valueOf(r3)) == false) goto L8;
        r4 = this.g0.get(Integer.valueOf(r3)).intValue();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public void Y(Context r9, int r10, int r11, int r12, String r13) {
        if (r9 == null) goto L22;
        if (r10 <= 0) goto L22;
        if (r11 <= 0) goto L22;
        this.mOutputWidth = r10;
        this.mOutputHeight = r11;
        this.a0 = new com.ycloud.toolbox.gles.utils.h();
        this.b0 = new com.ycloud.toolbox.gles.utils.h();
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.H(r13);
        this.n = r9;
        c r14 = this.O;
        if (r14 != null) goto L10;
    L14:
        Accelerometer r15 = new Accelerometer(this.n.getApplicationContext());
        this.P = r15;
        r15.c();
        this.k.a(1610612736, this.O);
        J();
        Z();
        this.f0 = 1.0f;
        this.p = true;
        if (this.l0 == true) goto L17;
    L19:
        com.ycloud.toolbox.gles.utils.d.a("init end");
        String r16 = "init outputWidth=" + r10 + " outputHeight=" + r11;
    L20:
        com.ycloud.toolbox.log.c.l("RecordFilterGroup", r16);
        return;
    L17:
        if (this.h0 != null) goto L19;
        this.h0 = new GLReshape(VideoModeUtils.VideoMode.AspectFill);
        goto L19
    L10:
        if (this.l0 == false) goto L12;
        r14.setFrameBufferReuse(false);
    L13:
        this.O.init(this.n, this.mOutputWidth, this.mOutputHeight, true, this.o);
        goto L14
    L12:
        r14.setFrameBufferReuse(true);
        this.O.setOutputTextures(this.I);
        this.O.setCacheFBO(this.K);
    L22:
        r16 = "init context=" + r9 + " outputWidth=" + r10 + " outputHeight=" + r11;
        goto L20
    }

    public void Z() {
        if (this.W != null) goto L6;
        InputSurface r0 = new InputSurface();
        this.W = r0;
        r0.setup();
        InputSurface r2 = this.W;
        this.X = new PlayerGLManager.SurfaceWrapper(r2, r2.getSurface(), this.W.getSurfaceTexture(), 1, this.W.getTextureId());
    L6:
        if (this.Y != null) goto L9;
        MediaPlayerWrapper r1 = new MediaPlayerWrapper(this.n);
        this.Y = r1;
        r1.setMediaFilterContext(this.Z);
        this.Y.setInputSurface(this.X);
        return;
    }

    public boolean a0(com.ycloud.facedetection.model.a r2) {
        if (this.x == false) goto L8;
        if (r2 == null) goto L8;
        if (r2.d <= 0) goto L8;
        return true;
    L8:
        return false;
    }

    public void b0(boolean r5) {
        if (this.S != null) goto L5;
        return;
    L5:
        CopyOnWriteArrayList<V> r0 = this.d.g(8, i.N).e;
        if (r0 != 0) goto L8;
    L17:
        com.ycloud.facedetection.b r6 = this.S;
        int r1 = 0;
    L18:
        r6.m0(r1);
        return;
    L8:
        if (r0.isEmpty() == true) goto L17;
        if (com.ycloud.facedetection.a.m(this.n).x() == false) goto L16;
        if (r5 == false) goto L13;
        r6 = this.S;
        r1 = 1;
        goto L18
    L13:
        long r2 = this.U + 1;
        this.U = r2;
        if (r2 <= 10) goto L20;
        r6 = this.S;
        r1 = 2;
        goto L18
    L20:
        return;
    L16:
        this.U = 0;
    }

    public void c0(AspectRatioType r2) {
        c r0 = this.O;
        if (r0 == null) goto L6;
        ((o0) r0).z(r2);
        return;
    }

    public void d0(boolean r1) {
        this.l0 = r1;
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    public void destroy() {
        if (this.p == true) goto L5;
        return;
    L5:
        this.p = false;
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        com.ycloud.toolbox.gles.utils.h r0 = this.a0;
        if (r0 == null) goto L8;
        r0.d();
        this.a0 = null;
    L8:
        com.ycloud.toolbox.gles.utils.h r1 = this.b0;
        if (r1 == null) goto L11;
        r1.d();
        this.b0 = null;
    L11:
        com.ycloud.facedetection.a.m(this.n).D();
        c r2 = this.O;
        if (r2 == null) goto L14;
        r2.destroy();
        this.O = null;
    L14:
        this.P.d();
        y();
        MediaPlayerWrapper r3 = this.Y;
        if (r3 == null) goto L17;
        r3.release();
        this.Y = null;
    L17:
        InputSurface r4 = this.W;
        if (r4 == null) goto L20;
        r4.release();
        this.W = null;
        com.ycloud.toolbox.log.c.l("RecordFilterGroup", "releaseInternal mPlayerInputSurface release");
    L20:
        Handler r5 = this.j;
        if (r5 == null) goto L23;
        r5.removeCallbacksAndMessages(null);
        this.j = null;
    L23:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("RecordFilterGroup", "destroy");
    }

    public void e0(com.ycloud.facedetection.b r1) {
        this.S = r1;
    }

    public void f0(com.ycloud.facedetection.c r1) {
        this.T = r1;
    }

    public AbstractYYMediaFilter g0(AbstractYYMediaFilter r2, AbstractYYMediaFilter r3) {
        this.Q = r2;
        this.R = r3;
        this.k.b(536870912, r2);
        this.k.b(1073741824, this.R);
        this.k.g(null);
        return this;
    }

    public void h0(MediaFilterContext r1) {
        this.Z = r1;
    }

    public void i0(com.ycloud.api.videorecord.e r2) {
        c r0 = this.O;
        if (r0 == null) goto L6;
        ((o0) r0).C(r2);
        return;
    }

    public void j0(String r9, int r10, int r11, int r12, int r13, boolean r14) {
        c r0 = this.O;
        if (r0 == null) goto L6;
        ((o0) r0).D(r9, r10, r11, r12, r13, r14);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    protected float p(float r3, boolean r4) {
        float r0 = this.i0;
        if (r0 <= 0.0f) goto L8;
        if (r4 != this.k0) goto L8;
        return (r3 * r0) - this.j0;
    L8:
        return super.p(r3, r4);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r10, Object r11) {
        if (this.p == true) goto L5;
        return false;
    L5:
        K();
        if (this.r == false) goto L8;
        this.q.processMediaSample(r10, r11);
    L8:
        k0(r10);
        m0();
        w(r10, false);
        W(r10, 0, false);
        if (this.A == false) goto L11;
        r10.mExtraTextureId = this.W.getTextureId();
        this.W.getTransformMatrix(r10.mExtraTextureTransform);
    L11:
        c r0 = this.O;
        if ((r0 instanceof o0) == false) goto L18;
        if (this.l0 == false) goto L16;
        r0.changeSize(r10.mWidth, r10.mHeight);
    L16:
        ((o0) this.O).w(r10, r11, false);
    L18:
        if (this.l0 == false) goto L43;
        FrameConsumer r12 = this.c0;
        if (r12 == null) goto L38;
        int r13 = r12.getWidth();
        int r8 = this.c0.getHeight();
        if (r13 == this.d0) goto L24;
    L29:
        com.ycloud.toolbox.log.c.l("RecordFilterGroup", "processMediaSample :  frameConsumerWidth = " + r13 + " frameConsumerHeight = " + r8 + " mClipWidth = " + this.d0 + " mClipHeight = " + this.e0 + " mInputWidth = " + this.m0 + " mInputHeight = " + this.n0 + " sample.mWidth = " + r10.mWidth + " sample.mHeight = " + r10.mHeight);
        int r2 = r10.mWidth;
        this.m0 = r2;
        int r3 = r10.mHeight;
        this.n0 = r3;
        VideoModeUtils.a r4 = VideoModeUtils.a(r2, r3, r13, r8, VideoModeUtils.VideoMode.AspectFill);
        int r5 = Math.abs(r4.c);
        int r6 = Math.abs(r4.d);
        if (r5 == 0) goto L32;
        float r1 = r5;
        float r7 = r13;
        this.i0 = ((2.0f * r1) + r7) / r7;
        this.j0 = r1 / r7;
        this.k0 = true;
    L33:
        this.d0 = r13;
        this.e0 = r8;
        com.ycloud.toolbox.log.c.l("RecordFilterGroup", "FrameConsumer:(" + r13 + "," + r8 + "), sample:(" + r10.mWidth + "," + r10.mHeight + "), Scale:(" + this.i0 + "," + this.j0 + ")");
    L34:
        int r9 = this.h0.reshape(r10, r13, r8, false, false);
        if (r10.mDebugLog == false) goto L37;
        com.ycloud.toolbox.log.c.l("RecordFilterGroup", "sample.mTextureId log : RecordFilterGroup clip  mTextureId = " + r10.mTextureId + " to = " + r9 + " group textureId = " + this.I.f() + " sample.mWidth = " + r13 + " sample.mHeight = " + r8);
    L37:
        r10.mTextureId = r9;
        r10.mWidth = r13;
        r10.mHeight = r8;
        goto L38
    L32:
        float r14 = r6;
        float r15 = r8;
        this.i0 = ((2.0f * r14) + r15) / r15;
        this.j0 = r14 / r15;
        this.k0 = false;
        goto L33
    L24:
        if (r8 != this.e0) goto L29;
        if (this.m0 != r10.mWidth) goto L29;
        if (this.n0 == r10.mHeight) goto L34;
    L38:
        int r16 = r10.mWidth;
        if (r16 == this.mOutputWidth) goto L41;
    L42:
        l0(r16, r10.mHeight);
        goto L43
    L41:
        if (r10.mHeight != this.mOutputHeight) goto L42;
    L43:
        U(r10);
        if (this.B == false) goto L47;
        E(r10, this.a0);
    L47:
        if (this.C == false) goto L49;
        D(r10, this.b0);
    L49:
        V(r10);
        this.O.deliverToDownStream(r10);
        monitor-enter(this);
        this.g0 = r10.mEffectFiltersTimestamp;     // Catch: Throwable -> L54
        monitor-exit(this);     // Catch: Throwable -> L54
        return true;
    L54:
        th = move-exception;
        throw th;
    }

    public void setFrameConsumer(FrameConsumer r1) {
        this.c0 = r1;
    }
}
