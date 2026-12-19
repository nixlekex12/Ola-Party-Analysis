package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.orangefilter.OrangeFilter;
import com.venus.Venus;
import com.ycloud.gpuimagefilter.utils.RhythmInfo;
import com.ycloud.mediafilters.AbstractYYMediaFilter;
import com.ycloud.mediafilters.IMediaFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class i extends AbstractYYMediaFilter implements h.d {
    protected static final Integer N = null;
    protected boolean A;
    protected boolean B;
    protected boolean C;
    protected boolean D;
    protected boolean E;
    protected com.ycloud.facedetection.j F;
    protected com.ycloud.api.videorecord.d G;
    protected int H;
    protected com.ycloud.toolbox.gles.utils.h I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected int f864J;
    protected com.ycloud.toolbox.gles.utils.e[] K;
    private com.ycloud.toolbox.gles.reader.b L;
    private boolean M;
    public com.ycloud.gpuimagefilter.utils.t a;
    public com.ycloud.gpuimagefilter.utils.w b;
    public com.ycloud.gpuimagefilter.utils.e c;
    protected com.ycloud.gpuimagefilter.utils.l<Integer, c> d;
    protected int f;
    protected AtomicBoolean g;
    protected long h;
    protected Looper i;
    protected Handler j;
    protected com.ycloud.gpuimagefilter.utils.q k;
    protected AtomicReference<String> l;
    protected AtomicReference<String> m;
    protected Context n;
    protected int o;
    protected boolean p;
    protected p0 q;
    protected boolean r;
    protected RhythmInfo s;
    protected String t;
    protected int u;
    protected boolean v;
    protected boolean w;
    protected boolean x;
    protected boolean y;
    protected boolean z;

    class a extends Handler {
        final /* synthetic */ i a;

        a(i r1, Looper r2, Handler.Callback r3) {
            this.a = r1;
            super(r2, r3);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            com.ycloud.gpuimagefilter.utils.l.b<Integer, com.ycloud.gpuimagefilter.utils.n> r5 = h.r().q(this.a.f);
            this.a.z(r5.d);
            i r0 = this.a;
            r0.h = r5.a;
        }
    }

    static {
        N = 0;
    }

    public i(Context r6, int r7, Looper r8) {
        this.a = new com.ycloud.gpuimagefilter.utils.t();
        this.b = new com.ycloud.gpuimagefilter.utils.w();
        this.c = new com.ycloud.gpuimagefilter.utils.e();
        this.d = new com.ycloud.gpuimagefilter.utils.l();
        this.f = -1;
        this.g = new AtomicBoolean(false);
        this.h = -1;
        this.i = null;
        this.j = null;
        this.k = new com.ycloud.gpuimagefilter.utils.q();
        this.l = new AtomicReference("null");
        this.m = new AtomicReference("null");
        this.o = -1;
        this.p = false;
        this.q = new p0(this.d);
        this.r = true;
        this.s = new RhythmInfo();
        this.t = null;
        this.u = 0;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = null;
        this.G = null;
        this.H = -1;
        this.I = null;
        this.f864J = 0;
        this.K = new com.ycloud.toolbox.gles.utils.e[2];
        this.L = null;
        this.M = false;
        this.n = r6.getApplicationContext();
        this.f = r7;
        this.i = r8;
    }

    public com.ycloud.facedetection.model.a A(Context r8, YYMediaSample r9, int r10) {
        com.ycloud.facedetection.model.a r11 = C(r8, r9);
        com.ycloud.gpuimagefilter.utils.f r0 = new com.ycloud.gpuimagefilter.utils.f(r9.mTimestampMs);
        OrangeFilter.OF_FaceFrameData[] r1 = r9.mFaceFrameDataArr;
        if (r1 == null) goto L15;
        if (r1.length <= 0) goto L15;
        int r2 = 0;
    L8:
        if (r2 >= r9.mFaceFrameDataArr.length) goto L15;
        com.ycloud.gpuimagefilter.utils.f.a r3 = new com.ycloud.gpuimagefilter.utils.f.a();
        int r4 = 0;
    L10:
        float[] r5 = r9.mFaceFrameDataArr[r2].facePoints;
        if (r4 >= r5.length) goto L13;
        r3.a.add(Float.valueOf(r5[r4]));
        r4 = r4 + 1;
        goto L10
    L13:
        r0.b.add(r3);
        r2 = r2 + 1;
    L15:
        if (this.c.a.size() < r10) goto L17;
        this.c.a.add(r10, r0);
    L17:
        return r11;
    }

    public com.ycloud.gpuimagefilter.utils.e.a B(YYMediaSample r9) {
        com.ycloud.gpuimagefilter.utils.e.a r0 = this.c.a(r9.mTimestampMs);
        if (r0.a == true) goto L5;
    L23:
        return r0;
    L5:
        if (this.c.a.get(r0.b).b.size() <= 0) goto L22;
        r9.mFaceFrameDataArr = new OrangeFilter.OF_FaceFrameData[this.c.a.get(r0.b).b.size()];
        int r2 = 0;
    L8:
        if (r2 >= r9.mFaceFrameDataArr.length) goto L23;
        com.ycloud.gpuimagefilter.utils.f.a r3 = this.c.a.get(r0.b).b.get(r2);
        if (r3 == null) goto L21;
        if (r3.a == null) goto L21;
        r9.mFaceFrameDataArr[r2] = new OrangeFilter.OF_FaceFrameData();
        OrangeFilter.OF_FaceFrameData r4 = r9.mFaceFrameDataArr[r2];
        r4.facePoints = new float[r3.a.size()];
        int r5 = 0;
    L14:
        float[] r6 = r9.mFaceFrameDataArr[r2].facePoints;
        if (r5 >= r6.length) goto L21;
        r6[r5] = r3.a.get(r5).floatValue();
        if ((r5 % 2) != 0) goto L19;
        float[] r7 = r9.mFaceFrameDataArr[r2].facePoints;
        r7[r5] = p(r7[r5], true);
    L20:
        r5 = r5 + 1;
        goto L14
    L19:
        float[] r8 = r9.mFaceFrameDataArr[r2].facePoints;
        r8[r5] = p(r8[r5], false);
    L21:
        r2 = r2 + 1;
        goto L8
    L22:
        r9.mFaceFrameDataArr = null;
        goto L23
    }

    public com.ycloud.facedetection.model.a C(Context r7, YYMediaSample r8) {
        com.ycloud.facedetection.model.a r9 = com.ycloud.facedetection.a.m(r7).k();
        if (this.z == false) goto L6;
        r8.mBodyFrameDataArr = new OrangeFilter.OF_BodyFrameData[0];
    L6:
        if (this.x == false) goto L9;
        r8.mFaceFrameDataArr = new OrangeFilter.OF_FaceFrameData[0];
    L9:
        if (this.y == false) goto L11;
        r8.mGestureFrameDataArr = new OrangeFilter.OF_GestureFrameData[0];
    L11:
        if (r9 == null) goto L34;
        OrangeFilter.OF_FrameData r0 = r9.a;
        if (r0 == null) goto L34;
        if (r9.g <= 0) goto L18;
        r8.mBodyFrameDataArr = r0.bodyFrameDataArr;
    L18:
        if (r9.d <= 0) goto L32;
        r8.mFaceFrameDataArr = r0.faceFrameDataArr;
        int r1 = 0;
    L21:
        if (r1 >= r8.mFaceFrameDataArr.length) goto L32;
        int r2 = 0;
    L23:
        float[] r3 = r8.mFaceFrameDataArr[r1].facePoints;
        if (r2 >= r3.length) goto L30;
        if ((r2 % 2) != 0) goto L28;
        r3[r2] = p(r3[r2], true);
    L29:
        r2 = r2 + 1;
        goto L23
    L28:
        r3[r2] = p(r3[r2], false);
        goto L29
    L30:
        r1 = r1 + 1;
    L32:
        if (r9.h <= 0) goto L34;
        r8.mGestureFrameDataArr = r9.a.gestureFrameDataArr;
    L34:
        return r9;
    }

    protected void D(YYMediaSample r9, com.ycloud.toolbox.gles.utils.h r10) {
        Venus.VN_ImageData r0 = com.ycloud.facedetection.a.m(this.n).l();
        if (r0 != null) goto L5;
        return;
    L5:
        r10.j(ByteBuffer.wrap(r0.data), r0.width, r0.height, 6409, 5121);
        OrangeFilter.OF_Texture r1 = r9.mSegmentFrameData.hairTexture;
        r1.textureID = r10.f();
        OrangeFilter.OF_Texture r11 = r9.mSegmentFrameData.hairTexture;
        r11.target = 3553;
        r11.width = r0.width;
        r11.height = r0.height;
    }

    protected void E(YYMediaSample r9, com.ycloud.toolbox.gles.utils.h r10) {
        Venus.VN_ImageData r0 = com.ycloud.facedetection.a.m(this.n).t();
        if (r0 != null) goto L5;
        return;
    L5:
        r10.j(ByteBuffer.wrap(r0.data), r0.width, r0.height, 6409, 5121);
        OrangeFilter.OF_Texture r1 = r9.mSegmentFrameData.bodyTexture;
        r1.textureID = r10.f();
        OrangeFilter.OF_Texture r11 = r9.mSegmentFrameData.bodyTexture;
        r11.target = 3553;
        r11.width = r0.width;
        r11.height = r0.height;
    }

    public int F(YYMediaSample r7) {
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r0 = this.d.e(N);
        ArrayList<V> r1 = r0.d;
        int r2 = 0;
        if (r1 != 0) goto L5;
        return 0;
    L5:
        if (r1.size() <= 0) goto L40;
        Iterator r3 = r0.d.iterator();
        int r4 = 0;
    L8:
        if (r3.hasNext() == false) goto L14;
        c r5 = (c) r3.next();
        if (r5.mFilterId <= 0) goto L8;
        if (r7.mApplyFilterIDs.contains(Integer.valueOf(r5.mFilterInfo.c)) == false) goto L8;
        r4 = r4 + 1;
        goto L8
    L14:
        if (r4 <= 0) goto L41;
        int[] r6 = new int[r4];
        Iterator r8 = r0.d.iterator();
    L17:
        if (r8.hasNext() == false) goto L24;
        c r9 = (c) r8.next();
        if (r9.mFilterId <= 0) goto L17;
        if (r7.mApplyFilterIDs.contains(Integer.valueOf(r9.mFilterInfo.c)) == false) goto L17;
        r6[r2] = r9.mFilterId;
        r2 = r2 + 1;
        goto L17
    L24:
        return OrangeFilter.getRequiredFrameData(this.o, r6);
    L41:
        return 0;
    L40:
        return 0;
    }

    public byte[] G(YYMediaSample r5) {
        if (this.L != null) goto L6;
        this.L = new com.ycloud.toolbox.gles.reader.b(r5.mWidth, r5.mHeight, false);
    L6:
        return this.L.e(r5.mTextureId, r5.mWidth, r5.mHeight);
    }

    protected void H(String r3) {
        int r4 = com.ycloud.common.f.a(r3);
        this.o = r4;
        OrangeFilter.setConfigBool(r4, 3, false);
        this.a.a = h.r().k();
        this.c.a = h.r().l();
        this.b.a = h.r().s();
        I();
        com.ycloud.toolbox.log.c.l(IMediaFilter.TAG, "init mOFContext = " + this.o);
    }

    protected void I() {
        com.ycloud.toolbox.gles.utils.h r0 = this.I;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        com.ycloud.toolbox.gles.utils.h r1 = new com.ycloud.toolbox.gles.utils.h(this.mOutputWidth, this.mOutputHeight);
        this.I = r1;
        this.f864J = r1.f();
        int r2 = 0;
    L7:
        if (r2 >= 2) goto L12;
        com.ycloud.toolbox.gles.utils.e r3 = this.K[r2];
        if (r3 == null) goto L11;
        r3.d();
    L11:
        this.K[r2] = new com.ycloud.toolbox.gles.utils.e(this.mOutputWidth, this.mOutputHeight);
        r2 = r2 + 1;
        goto L7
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
    public void J() {
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r0 = this.d.e(N);
        this.k.g(r0.d);
    }

    protected void K() {
        this.I.h(this.f864J);
    }

    public com.ycloud.gpuimagefilter.utils.w.b L(YYMediaSample r5, int r6) {
        com.ycloud.gpuimagefilter.utils.w.b r7 = this.b.a(r5.mTimestampMs, r6);
        if (r7.a == false) goto L7;
        com.ycloud.gpuimagefilter.utils.w.a r0 = this.b.a.get(r7.b);
        if (r0 == null) goto L7;
        this.F.d(r5, r0.b, r0.c, r0.d);
    L7:
        return r7;
    }

    public void M(YYMediaSample r8, byte[] r9, int r10) {
        Venus.VN_SegmentCacheData r0 = new Venus.VN_SegmentCacheData();
        r0.timestamp = r8.mTimestampMs;
        if (this.F == null) goto L10;
        Venus.VN_ImageData r1 = new Venus.VN_ImageData();
        this.F.g(r8, r9, r1, r8.mWidth, r8.mHeight);
        if (r10 < 0) goto L11;
        com.ycloud.gpuimagefilter.utils.w.a r11 = new com.ycloud.gpuimagefilter.utils.w.a();
        r11.a = r8.mTimestampMs;
        r11.e = r1.channel;
        r11.c = r1.width;
        r11.d = r1.height;
        byte[] r12 = r1.data;
        r11.b = r12;
        if (r12.length <= 0) goto L12;
        this.b.a.add(r10, r11);
        return;
    L12:
        return;
    L11:
        return;
    }

    public void N(com.ycloud.api.videorecord.d r1) {
        this.G = r1;
    }

    public void O(String r3, String r4) {
        this.l.set(new String(r3));
        this.m.set(new String(r4));
        com.ycloud.toolbox.log.c.l(IMediaFilter.TAG, "mMp4Name=" + this.l + " mJsonName=" + this.m);
    }

    public void P(String r2, int r3) {
        if (r2 != null) goto L6;
        RhythmInfo r0 = null;
    L4:
        this.s = r0;
    L8:
        this.t = r2;
        this.u = r3;
        return;
    L6:
        if (r2.equals(this.t) == true) goto L8;
        r0 = com.ycloud.gpuimagefilter.utils.j.a(r2);
        goto L4
    }

    public void Q() {
        if (this.g.getAndSet(true) == true) goto L6;
        h.r().e(this, this.i, this.f);
        a r0 = new a(this, this.i, null);
        this.j = r0;
        r0.sendEmptyMessage(100);
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void a(ArrayList<com.ycloud.gpuimagefilter.utils.n> r2, long r3) {
        if (v(r3) == true) goto L5;
        return;
    L5:
        z(r2);
        this.h = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void b(Integer r3, long r4) {
        if (v(r4) == true) goto L5;
        return;
    L5:
        this.h = r4;
        com.ycloud.gpuimagefilter.utils.l<Integer, c> r5 = this.d;
        Integer r6 = N;
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r7 = r5.f(r3, r6);
        if (r7.f != 0) goto L9;
        return;
    L9:
        if (this.r == false) goto L11;
        this.q.t(r3.intValue());
    L11:
        this.d.l(r3, Integer.valueOf(((c) r7.f).getFilterInfo().a), r6);
        s((c) r7.f);
        ((c) r7.f).clearAction();
        ((c) r7.f).destroy();
        J();
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void c(long r2) {
        if (v(r2) == true) goto L5;
        return;
    L5:
        this.h = r2;
        ArrayList<V> r3 = this.d.e(N).d;
        if (r3 == 0) goto L11;
        ListIterator r4 = r3.listIterator();
    L9:
        if (r4.hasNext() == false) goto L13;
        ((c) r4.next()).restoreAction();
        goto L9
    L13:
        return;
    }

    protected void destroy() {
        Handler r0 = this.j;
        if (r0 == null) goto L5;
        r0.removeCallbacksAndMessages(null);
    L5:
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r1 = this.d.e(N);
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        if (r1.d == null) goto L11;
        int r2 = 0;
    L9:
        if (r2 >= r1.d.size()) goto L11;
        ((c) r1.d.get(r2)).destroy();
        r2 = r2 + 1;
    L11:
        this.d.k(N);
        com.ycloud.toolbox.gles.utils.h r3 = this.I;
        if (r3 == null) goto L14;
        r3.d();
        this.I = null;
    L14:
        int r4 = 0;
    L16:
        if (r4 >= 2) goto L21;
        com.ycloud.toolbox.gles.utils.e r5 = this.K[r4];
        if (r5 == null) goto L20;
        r5.d();
        this.K[r4] = null;
    L20:
        r4 = r4 + 1;
        goto L16
    L21:
        com.ycloud.gpuimagefilter.utils.t r6 = this.a;
        if (r6 == null) goto L24;
        r6.a = null;
        this.a = null;
    L24:
        RhythmInfo r7 = this.s;
        if (r7 == null) goto L28;
        r7.rhythmInfoBeatList = null;
        r7.rhythmInfoPcmList = null;
        this.s = null;
    L28:
        if (this.E == false) goto L32;
        com.ycloud.facedetection.j r8 = this.F;
        if (r8 == null) goto L32;
        r8.b();
        this.b.a = null;
        this.b = null;
        this.E = false;
        this.F = null;
    L32:
        this.G = null;
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void e(ArrayList<Integer> r4, long r5) {
        if (v(r5) == true) goto L5;
        return;
    L5:
        this.h = r5;
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.isEmpty() == true) goto L28;
        ListIterator<Integer> r6 = r4.listIterator();
    L12:
        if (r6.hasNext() == false) goto L20;
        Integer r7 = r6.next();
        if (this.r == false) goto L16;
        this.q.t(r7.intValue());
    L16:
        com.ycloud.gpuimagefilter.utils.l<Integer, c> r8 = this.d;
        Integer r0 = N;
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r9 = r8.f(r7, r0);
        V r1 = r9.f;
        if (r1 == 0) goto L12;
        this.d.l(r7, Integer.valueOf(((c) r1).getFilterInfo().a), r0);
        ((c) r9.f).destroy();
        s((c) r9.f);
        goto L12
    L20:
        J();
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void f(long r2) {
        if (v(r2) == true) goto L5;
        return;
    L5:
        this.h = r2;
        ArrayList<V> r3 = this.d.e(N).d;
        if (r3 == 0) goto L11;
        ListIterator r4 = r3.listIterator();
    L9:
        if (r4.hasNext() == false) goto L13;
        ((c) r4.next()).clearAction();
        goto L9
    L13:
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void i(Integer r2, long r3) {
        if (v(r3) == true) goto L5;
        return;
    L5:
        this.h = r3;
        c r4 = (c) this.d.n(r2, N);
        if (r4 == null) goto L9;
        r4.restart();
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void j(com.ycloud.gpuimagefilter.utils.n r4, long r5) {
        if (v(r5) == true) goto L5;
        return;
    L5:
        this.h = r5;
        c r6 = x(r4);
        if (r6 == null) goto L10;
        this.d.a(Integer.valueOf(r4.c), Integer.valueOf(r4.a), r6, N);
        q(r6);
        if (this.r == false) goto L10;
        this.q.p(r4.c);
    L10:
        J();
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void k() {
        com.ycloud.toolbox.log.c.l(IMediaFilter.TAG, "of clearCachedResource:" + this.o);
        OrangeFilter.clearCachedResource(this.o);
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void l(ArrayList<com.ycloud.gpuimagefilter.utils.n> r1, long r2) {
        if (v(r2) == true) goto L5;
        return;
    L5:
        this.h = r2;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void n(com.ycloud.gpuimagefilter.utils.n r2, long r3, boolean r5) {
        if (v(r3) == true) goto L5;
        return;
    L5:
        this.h = r3;
        c r4 = (c) this.d.n(Integer.valueOf(r2.c), N);
        if (r4 == null) goto L11;
        r4.clearAction();
        if (r5 == false) goto L10;
        com.ycloud.gpuimagefilter.utils.n r6 = r4.getFilterInfo();
        r6.j(r2);
        r4.setFilterInfo(r6);
        goto L11
    L10:
        r4.setFilterInfo(r2);
    L11:
        r(r4);
    }

    @Override // com.ycloud.gpuimagefilter.filter.h.d
    public void o(com.ycloud.gpuimagefilter.utils.n r3, long r4, com.ycloud.gpuimagefilter.utils.v r6) {
        int r1 = 0;
        if (v(r4) == true) goto L7;
        if (r6 == null) goto L15;
        r6.a(0);
        return;
    L15:
        return;
    L7:
        this.h = r4;
        c r5 = (c) this.d.n(Integer.valueOf(r3.c), N);
        if (r5 == null) goto L12;
        int r7 = r5.mFilterId;
        int[] r8 = {r7};
        if (r7 == (-1)) goto L12;
        r1 = OrangeFilter.getRequiredFrameData(this.o, r8);
    L12:
        if (r6 == null) goto L16;
        r6.a(r1);
        return;
    }

    protected float p(float r1, boolean r2) {
        return r1 + 0.0f;
    }

    public void pause() {
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r0 = this.d.e(N);
        ArrayList<V> r1 = r0.d;
        if (r1 != 0) goto L5;
        return;
    L5:
        if (r1.size() <= 0) goto L12;
        Iterator r2 = r0.d.iterator();
    L8:
        if (r2.hasNext() == false) goto L13;
        ((c) r2.next()).pause();
        goto L8
    L13:
        return;
    }

    protected void q(c r3) {
        com.ycloud.toolbox.log.c.j(this, "FilterGroup.onFilterAdd: filterType:" + r3.getFilterInfo().a);
    }

    protected void r(c r1) {
    }

    public void resume() {
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r0 = this.d.e(N);
        ArrayList<V> r1 = r0.d;
        if (r1 != 0) goto L5;
        return;
    L5:
        if (r1.size() <= 0) goto L12;
        Iterator r2 = r0.d.iterator();
    L8:
        if (r2.hasNext() == false) goto L13;
        ((c) r2.next()).resume();
        goto L8
    L13:
        return;
    }

    protected void s(c r1) {
    }

    public void setUseForPlayer(boolean r1) {
        this.M = r1;
    }

    public com.ycloud.facedetection.model.a t(Context r8, YYMediaSample r9, int r10) {
        com.ycloud.facedetection.model.a r11 = C(r8, r9);
        com.ycloud.gpuimagefilter.utils.a r0 = new com.ycloud.gpuimagefilter.utils.a(r9.mTimestampMs);
        OrangeFilter.OF_BodyFrameData[] r1 = r9.mBodyFrameDataArr;
        if (r1 == null) goto L19;
        if (r1.length <= 0) goto L19;
        int r2 = 0;
    L8:
        if (r2 >= r9.mBodyFrameDataArr.length) goto L19;
        com.ycloud.gpuimagefilter.utils.a.C0711a r3 = new com.ycloud.gpuimagefilter.utils.a.C0711a();
        int r4 = 0;
    L10:
        float[] r5 = r9.mBodyFrameDataArr[r2].bodyPointsScore;
        if (r4 >= r5.length) goto L13;
        r3.b.add(Float.valueOf(r5[r4]));
        r4 = r4 + 1;
        goto L10
    L13:
        int r6 = 0;
    L14:
        float[] r7 = r9.mBodyFrameDataArr[r2].bodyPoints;
        if (r6 >= r7.length) goto L17;
        r3.a.add(Float.valueOf(r7[r6]));
        r6 = r6 + 1;
        goto L14
    L17:
        r0.b.add(r3);
        r2 = r2 + 1;
    L19:
        if (this.a.a.size() < r10) goto L21;
        this.a.a.add(r10, r0);
    L21:
        return r11;
    }

    public com.ycloud.gpuimagefilter.utils.t.a u(YYMediaSample r9) {
        com.ycloud.gpuimagefilter.utils.t.a r0 = this.a.a(r9.mTimestampMs);
        if (r0.a == true) goto L5;
    L29:
        return r0;
    L5:
        if (this.a.a.get(r0.b).b.size() <= 0) goto L28;
        r9.mBodyFrameDataArr = new OrangeFilter.OF_BodyFrameData[this.a.a.get(r0.b).b.size()];
        int r2 = 0;
    L8:
        if (r2 >= r9.mBodyFrameDataArr.length) goto L29;
        com.ycloud.gpuimagefilter.utils.a.C0711a r3 = this.a.a.get(r0.b).b.get(r2);
        if (r3 == null) goto L27;
        if (r3.a == null) goto L27;
        if (r3.b == null) goto L27;
        r9.mBodyFrameDataArr[r2] = new OrangeFilter.OF_BodyFrameData();
        OrangeFilter.OF_BodyFrameData r4 = r9.mBodyFrameDataArr[r2];
        r4.bodyPoints = new float[r3.a.size()];
        int r5 = 0;
    L16:
        OrangeFilter.OF_BodyFrameData r6 = r9.mBodyFrameDataArr[r2];
        float[] r7 = r6.bodyPoints;
        if (r5 >= r7.length) goto L23;
        r7[r5] = r3.a.get(r5).floatValue();
        if ((r5 % 2) != 0) goto L21;
        float[] r8 = r9.mBodyFrameDataArr[r2].bodyPoints;
        r8[r5] = p(r8[r5], true);
    L22:
        r5 = r5 + 1;
        goto L16
    L21:
        float[] r10 = r9.mBodyFrameDataArr[r2].bodyPoints;
        r10[r5] = p(r10[r5], false);
        goto L22
    L23:
        r6.bodyPointsScore = new float[r3.b.size()];
        int r11 = 0;
    L24:
        float[] r12 = r9.mBodyFrameDataArr[r2].bodyPointsScore;
        if (r11 >= r12.length) goto L27;
        r12[r11] = r3.b.get(r11).floatValue();
        r11 = r11 + 1;
    L27:
        r2 = r2 + 1;
        goto L8
    L28:
        r9.mBodyFrameDataArr = null;
        goto L29
    }

    protected boolean v(long r4) {
        if (this.g.get() == true) goto L5;
    L7:
        return false;
    L5:
        if (r4 <= this.h) goto L7;
        return true;
    }

    protected void w(YYMediaSample r6, boolean r7) {
        int r8 = F(r6);
        com.ycloud.gpuimagefilter.utils.l.b<Integer, V> r0 = this.d.e(N);
        ArrayList<V> r1 = r0.d;
        if (r1 != 0) goto L5;
    L12:
        boolean r2 = true;
        if ((r8 & TJ.FLAG_FORCESSE3) <= 0) goto L15;
        boolean r3 = true;
    L16:
        this.v = r3;
        if ((r8 & Segment.SHARE_MINIMUM) <= 0) goto L19;
        boolean r4 = true;
    L20:
        this.w = r4;
        com.ycloud.audio.b.a().c(this.w);
        if ((r8 & 1) <= 0) goto L23;
        boolean r5 = true;
    L24:
        this.x = r5;
        Context r9 = this.n;
        if (r7 == false) goto L30;
        if (com.ycloud.facedetection.a.r(r9).n() == this.x) goto L34;
        com.ycloud.facedetection.a r10 = com.ycloud.facedetection.a.r(this.n);
    L32:
        r10.H(this.x);
    L34:
        if ((r8 & 8) <= 0) goto L36;
        boolean r11 = true;
    L37:
        this.y = r11;
        Context r12 = this.n;
        if (r7 == false) goto L43;
        if (com.ycloud.facedetection.a.r(r12).o() == this.y) goto L46;
        com.ycloud.facedetection.a r13 = com.ycloud.facedetection.a.r(this.n);
    L45:
        r13.I(this.y);
    L46:
        boolean r14 = this.B;
        if ((r8 & 32) <= 0) goto L49;
        boolean r15 = true;
    L50:
        this.B = r15;
        if (r7 == false) goto L61;
        if (r14 == r15) goto L58;
        if (r15 == false) goto L56;
        OrangeFilter.setConfigInt(this.o, 9, 2);
        goto L58
    L56:
        OrangeFilter.setConfigInt(this.o, 9, 0);
    L58:
        if (com.ycloud.facedetection.a.r(this.n).q() == this.B) goto L65;
        com.ycloud.facedetection.a r16 = com.ycloud.facedetection.a.r(this.n);
    L63:
        r16.K(this.B);
    L65:
        if ((r8 & 4096) <= 0) goto L67;
        boolean r17 = true;
    L68:
        this.C = r17;
        if (r7 == false) goto L74;
        if (com.ycloud.facedetection.a.r(this.n).p() == this.C) goto L78;
        com.ycloud.facedetection.a r18 = com.ycloud.facedetection.a.r(this.n);
    L76:
        r18.J(this.C);
    L78:
        if ((r8 & 256) > 0) goto L81;
        r2 = false;
    L81:
        this.D = r2;
        return;
    L74:
        if (com.ycloud.facedetection.a.m(this.n).p() == this.C) goto L78;
        r18 = com.ycloud.facedetection.a.m(this.n);
        goto L76
    L67:
        r17 = false;
        goto L68
    L61:
        if (com.ycloud.facedetection.a.m(this.n).q() == this.B) goto L65;
        r16 = com.ycloud.facedetection.a.m(this.n);
        goto L63
    L49:
        r15 = false;
        goto L50
    L43:
        if (com.ycloud.facedetection.a.m(r12).o() == this.y) goto L46;
        r13 = com.ycloud.facedetection.a.m(this.n);
        goto L45
    L36:
        r11 = false;
        goto L37
    L30:
        if (com.ycloud.facedetection.a.m(r9).n() == this.x) goto L34;
        r10 = com.ycloud.facedetection.a.m(this.n);
        goto L32
    L23:
        r5 = false;
        goto L24
    L19:
        r4 = false;
        goto L20
    L15:
        r3 = false;
        goto L16
    L5:
        if (r1.size() <= 0) goto L12;
        Iterator r19 = r0.d.iterator();
    L8:
        if (r19.hasNext() == false) goto L12;
        c r20 = (c) r19.next();
        if ((r20 instanceof com.ycloud.gpuimagefilter.filter.a) == false) goto L8;
        r8 = r8 | r20.getFrameDataRequestMark();
        goto L8
    }

    protected c x(com.ycloud.gpuimagefilter.utils.n r10) {
        if (this.p == true) goto L6;
        com.ycloud.toolbox.log.c.e(IMediaFilter.TAG, "createFilter failed, filterGroup not init");
        return null;
    L6:
        if (r10 != null) goto L8;
        return null;
    L8:
        com.ycloud.gpuimagefilter.utils.g r1 = h.r().n(r10.a);
        if (r1 != null) goto L23;
        return null;
    L23:
        c r2 = (c) r1.a.newInstance();     // Catch: IllegalAccessException -> L17 InstantiationException -> L20
        if (r2 == null) goto L16;
        int r8 = this.o;
        if (r8 <= 0) goto L16;
        r2.init(this.n, this.mOutputWidth, this.mOutputHeight, false, r8);
        r2.setOutputTextures(this.I);
        r2.setCacheFBO(this.K);
        r2.setUseForPlayer(this.M);
        r2.setFilterInfo(r10);
    L16:
        return r2;
    L17:
        e = move-exception;
        e.printStackTrace();
        com.ycloud.toolbox.log.c.e(this, "[exception] occur: " + e.toString());
        return null;
    L20:
        e = move-exception;
        e.printStackTrace();
        com.ycloud.toolbox.log.c.e(this, "[exception] occur: " + e.toString());
        return null;
    }

    protected void y() {
        com.ycloud.toolbox.log.c.l(IMediaFilter.TAG, "destroyOFContext mOFContext = " + this.o);
        int r0 = this.o;
        if (r0 == (-1)) goto L6;
        com.ycloud.common.f.b(r0);
        this.o = -1;
        return;
    }

    public void z(ArrayList<com.ycloud.gpuimagefilter.utils.n> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.isEmpty() == true) goto L24;
        ListIterator<com.ycloud.gpuimagefilter.utils.n> r8 = r7.listIterator();
    L8:
        if (r8.hasNext() == false) goto L14;
        com.ycloud.gpuimagefilter.utils.n r0 = r8.next();
        c r1 = x(r0.a());
        if (r1 == null) goto L8;
        this.d.a(Integer.valueOf(r0.c), Integer.valueOf(r0.a), r1, N);
        q(r1);
        if (this.r == false) goto L8;
        this.q.p(r0.c);
        goto L8
    L14:
        J();
        return;
    }
}
