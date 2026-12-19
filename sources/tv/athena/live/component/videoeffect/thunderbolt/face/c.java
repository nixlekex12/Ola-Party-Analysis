package tv.athena.live.component.videoeffect.thunderbolt.face;

import android.content.Context;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.orangefilter.OrangeFilter;
import com.orangefilter.OrangeFilterApi;
import com.thunder.livesdk.video.IVideoCaptureObserver;
import com.venus.Venus;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.CameraInterface;
import com.yy.mediaframework.CameraUtils;
import java.io.File;
import java.lang.reflect.Array;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.vsprotocol.ATHFaceDetectionResult;

/* JADX INFO: loaded from: classes12.dex */
public class c implements tv.athena.live.component.videoeffect.thunderbolt.face.a, IVideoCaptureObserver {
    protected AccDirection A;
    protected AtomicBoolean B;
    private b C;
    private AtomicInteger D;
    private t<ATHFaceDetectionResult> E;
    private int F;
    private int a;
    private int b;
    private int c;
    private int d;
    private final int e;
    private int f;
    private byte[] g;
    private byte[] h;
    private byte[] i;
    private boolean j;
    private boolean k;
    private boolean l;
    private HandlerThread m;
    private Handler n;
    private final Object o;
    private final Object p;
    private tv.athena.live.component.videoeffect.thunderbolt.face.b q;
    private ConcurrentLinkedQueue<tv.athena.live.component.videoeffect.thunderbolt.face.b> r;
    private Context s;
    private AtomicBoolean t;
    private tv.athena.live.component.videoeffect.thunderbolt.face.b u;
    private int v;
    private String w;
    private String[] x;
    private Venus.VN_FaceFrameDataArr y;
    protected String[] z;

    class a extends Handler {
        final /* synthetic */ c a;

        a(c r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
        L16:
            tv.athena.live.component.videoeffect.thunderbolt.util.a.a("VenusMobileFaceDetectionWrapper", "handleMessage  " + r3.what + " :");
            return;
        L3:
            if (c.b(this.a) == false) goto L5;
        L18:
            return;
        L5:
            if (c.c(this.a) == false) goto L18;
            int r0 = r3.what;     // Catch: Exception -> L16
            if (r0 == 100) goto L13;
            if (r0 != 104) goto L18;
            this.a.p();     // Catch: Exception -> L16
            goto L18
        L13:
            if (((Boolean) r3.obj).booleanValue() == false) goto L18;
            c.d(this.a);     // Catch: Exception -> L16
            goto L18
        }
    }

    class b {
        int a;
        int b;
        byte[] c;
        final /* synthetic */ c d;

        public b(c r1, int r2, int r3, byte[] r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }
    }

    public c(Context r8) {
        this.e = 5;
        this.f = 1;
        this.o = new Object();
        this.p = new Object();
        this.r = null;
        this.t = new AtomicBoolean(false);
        this.u = new tv.athena.live.component.videoeffect.thunderbolt.face.b();
        this.v = -1;
        this.w = Environment.getExternalStorageDirectory().getPath();
        this.x = new String[]{this.w + "/venus_face_data/model0.vnmodel", this.w + "/venus_face_data/model1.vnmodel", this.w + "/venus_face_data/model2.vnmodel", this.w + "/venus_face_data/model3.vnmodel", this.w + "/venus_face_data/model4.vnmodel", this.w + "/venus_face_data/model5.vnmodel", this.w + "/venus_face_data/model6.vnmodel"};
        this.y = new Venus.VN_FaceFrameDataArr();
        this.z = null;
        this.B = new AtomicBoolean(false);
        this.C = null;
        this.D = new AtomicInteger(0);
        this.E = new t();
        this.F = 0;
        this.s = r8.getApplicationContext();
        this.r = new ConcurrentLinkedQueue();
        this.A = new AccDirection(r8);
        int r9 = 0;
    L3:
        if (r9 >= 5) goto L5;
        tv.athena.live.component.videoeffect.thunderbolt.face.b r1 = new tv.athena.live.component.videoeffect.thunderbolt.face.b();
        r1.a = new OrangeFilter.OF_FrameData();
        this.r.add(r1);
        r9 = r9 + 1;
        goto L3
    L5:
        this.t.set(false);
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "VenusMobileFaceDetectionWrapper construct");
    }

    static /* synthetic */ boolean b(c r0) {
        return r0.k;
    }

    static /* synthetic */ boolean c(c r0) {
        return r0.j;
    }

    static /* synthetic */ void d(c r0) {
        r0.m();
    }

    private void e(Venus.VN_FaceFrameDataArr r15) {
    L62:
        e = move-exception;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.b("VenusMobileFaceDetectionWrapper", "[face] exception:", e);
        return;
    L3:
        if (this.l == true) goto L61;
        if (r15 == null) goto L71;
        tv.athena.live.component.videoeffect.thunderbolt.face.b r0 = this.r.poll();     // Catch: Exception -> L62
        if (r0 != null) goto L10;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "[face] not point info in queue!!!");     // Catch: Exception -> L62
        return;
    L10:
        int r1 = r15.faceCount;     // Catch: Exception -> L62
        if (r1 > 0) goto L13;
        r0.c = 0;     // Catch: Exception -> L62
        OrangeFilter.OF_FrameData r2 = r0.a;     // Catch: Exception -> L62
        if (r2 == null) goto L40;
        r2.faceFrameDataArr = null;     // Catch: Exception -> L62
    L40:
        tv.athena.live.component.videoeffect.thunderbolt.face.b r3 = this.u;     // Catch: Exception -> L62
        if (r3 == null) goto L51;
        int r7 = r0.c;     // Catch: Exception -> L62
        float r8 = 0.0f;
        if (r7 <= 0) goto L50;
        Venus.VN_FaceFrameData[] r16 = r15.faceItemArr;     // Catch: Exception -> L62
        if (r16 == null) goto L49;
        Venus.VN_FaceFrameData r17 = r16[0];     // Catch: Exception -> L62
        if (r17 == null) goto L49;
        r8 = r17.scores;     // Catch: Exception -> L62
    L49:
        r3.a(r7, r8, (float[][]) Array.newInstance(Float.TYPE, new int[]{1, 212}));     // Catch: Exception -> L62
        System.arraycopy(r0.b[0], 0, this.u.b[0], 0, 212);     // Catch: Exception -> L62
        goto L51
    L50:
        r3.a(0, 0.0f, null);     // Catch: Exception -> L62
    L51:
        Object r18 = this.p;     // Catch: Exception -> L62
        monitor-enter(r18);     // Catch: Exception -> L62
        tv.athena.live.component.videoeffect.thunderbolt.face.b r4 = this.q;     // Catch: Throwable -> L58
        this.q = r0;     // Catch: Throwable -> L58
        monitor-exit(r18);     // Catch: Throwable -> L58
        if (r4 == null) goto L72;
        this.r.add(r4);     // Catch: Exception -> L62
        return;
    L72:
        return;
    L58:
        th = move-exception;
        throw th;     // Catch: Exception -> L62
    L13:
        if (r1 == r0.c) goto L15;
    L16:
        r0.a = new OrangeFilter.OF_FrameData();     // Catch: Exception -> L62
    L17:
        int r5 = r15.faceCount;     // Catch: Exception -> L62
        if (r5 == r0.c) goto L20;
    L21:
        r0.b = (float[][]) Array.newInstance(Float.TYPE, new int[]{r5, 212});     // Catch: Exception -> L62
    L22:
        int r6 = r15.faceCount;     // Catch: Exception -> L62
        if (r6 == r0.c) goto L25;
    L26:
        r0.a.faceFrameDataArr = new OrangeFilter.OF_FaceFrameData[r6];     // Catch: Exception -> L62
        int r9 = 0;
    L28:
        if (r9 >= r15.faceCount) goto L30;
        r0.a.faceFrameDataArr[r9] = new OrangeFilter.OF_FaceFrameData();     // Catch: Exception -> L62
        r9 = r9 + 1;     // Catch: Exception -> L62
    L30:
        r0.c = r15.faceCount;     // Catch: Exception -> L62
        float[][] r10 = r0.b;     // Catch: Exception -> L62
        int r11 = 0;
    L32:
        if (r11 >= r15.faceCount) goto L40;
        float[] r12 = r15.faceItemArr[r11].facePoints;     // Catch: Exception -> L62
        int r13 = r12.length / 2;     // Catch: Exception -> L62
        int r14 = 0;
    L34:
        if (r14 >= r13) goto L36;
        float[] r19 = r10[r11];     // Catch: Exception -> L62
        int r110 = r14 * 2;     // Catch: Exception -> L62
        r19[r110] = r12[r110];     // Catch: Exception -> L62
        int r111 = r110 + 1;     // Catch: Exception -> L62
        r19[r111] = r12[r111];     // Catch: Exception -> L62
        r14 = r14 + 1;     // Catch: Exception -> L62
        goto L34
    L36:
        r0.a.faceFrameDataArr[r11].facePoints = r0.b[r11];     // Catch: Exception -> L62
        r11 = r11 + 1;     // Catch: Exception -> L62
        goto L32
    L25:
        if (r0.a.faceFrameDataArr != null) goto L30;
    L20:
        if (r0.b != null) goto L22;
    L15:
        if (r0.a != null) goto L17;
    L71:
        return;
    }

    private void g() {
        Object r0 = this.o;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.t.get() == false) goto L10;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "[face] VenusMobileWrapper deInitVenus begin");     // Catch: Throwable -> L13
        Venus.destroyFaceCpu(this.v);     // Catch: Throwable -> L13
        this.v = -1;     // Catch: Throwable -> L13
        Handler r1 = this.n;     // Catch: Throwable -> L13
        if (r1 == null) goto L9;
        r1.removeCallbacksAndMessages(null);     // Catch: Throwable -> L13
        this.m.quitSafely();     // Catch: Throwable -> L13
        this.n = null;     // Catch: Throwable -> L13
        this.m = null;     // Catch: Throwable -> L13
    L9:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "[face] VenusMobileWrapper deInitVenus end");     // Catch: Throwable -> L13
    L10:
        this.g = null;     // Catch: Throwable -> L13
        this.h = null;     // Catch: Throwable -> L13
        this.i = null;     // Catch: Throwable -> L13
        this.b = 0;     // Catch: Throwable -> L13
        this.a = 0;     // Catch: Throwable -> L13
        this.t.set(false);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
    }

    private tv.athena.live.component.videoeffect.thunderbolt.face.b h() {
        if (this.t.get() == true) goto L7;
        tv.athena.live.component.videoeffect.thunderbolt.face.b r0 = this.q;
        if (r0 == null) goto L7;
        r0.c = 0;
        r0.b = null;
    L7:
        Object r1 = this.p;
        monitor-enter(r1);
        tv.athena.live.component.videoeffect.thunderbolt.face.b r2 = this.q;     // Catch: Throwable -> L12
        this.q = null;     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        return r2;
    L12:
        th = move-exception;
        throw th;
    }

    private boolean i(int r1, int r2, int r3, int r4) {
        if ((r1 * r2) == (r3 * r4)) goto L5;
        return true;
    L5:
        return false;
    }

    private void k() {
        Object r0 = this.o;
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L5:
        if (this.t.get() == true) goto L21;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "[face] VenusMobileWrapper initSTMobile begin");     // Catch: Throwable -> L24
        String[] r1 = this.z;     // Catch: Throwable -> L24
        if (r1 == null) goto L13;
        int r4 = r1.length;     // Catch: Throwable -> L24
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L11;
        String r6 = r1[r5];     // Catch: Throwable -> L24
        File r7 = new File(r6);     // Catch: Throwable -> L24
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "mFaceModelPathOption: " + r6 + " isExist = " + tv.athena.util.common.a.h(r7) + " fileSize = " + r7.length());     // Catch: Throwable -> L24
        r5 = r5 + 1;     // Catch: Throwable -> L24
        goto L9
    L11:
        int r2 = Venus.createFaceCpu(this.z, 0);     // Catch: Throwable -> L24
    L12:
        this.v = r2;     // Catch: Throwable -> L24
        if (this.v < 0) goto L20;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "Venus createFaceCpu success, faceId:" + this.v);     // Catch: Throwable -> L24
        this.j = true;     // Catch: Throwable -> L24
    L20:
        com.yy.base.taskexecutor.hook.b r3 = new com.yy.base.taskexecutor.hook.b("venus handle thread", "\u200btv.athena.live.component.videoeffect.thunderbolt.face.VenusMobileFaceDetectionWrapper", "tv.athena.live.component.videoeffect.thunderbolt.face.VenusMobileFaceDetectionWrapper#initVenus");     // Catch: Throwable -> L24
        this.m = r3;     // Catch: Throwable -> L24
        f.h(r3, "\u200btv.athena.live.component.videoeffect.thunderbolt.face.VenusMobileFaceDetectionWrapper").start();     // Catch: Throwable -> L24
        this.n = new a(this, this.m.getLooper());     // Catch: Throwable -> L24
        goto L21
    L13:
        String[] r8 = this.x;     // Catch: Throwable -> L24
        int r9 = r8.length;     // Catch: Throwable -> L24
        int r10 = 0;
    L14:
        if (r10 >= r9) goto L16;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "mFaceModelPath: " + r8[r10]);     // Catch: Throwable -> L24
        r10 = r10 + 1;     // Catch: Throwable -> L24
        goto L14
    L16:
        r2 = Venus.createFaceCpu(this.x, 0);     // Catch: Throwable -> L24
    L21:
        this.t.set(true);     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
    }

    private void m() {
        Object r2 = this.o;
        monitor-enter(r2);
    L85:
        th = move-exception;
        throw th;
    L5:
        if (this.t.get() == false) goto L83;
        byte[] r0 = this.h;     // Catch: Throwable -> L85
        int r4 = 2;
        if (r0 != null) goto L9;
    L12:
        this.h = new byte[((this.b * this.a) * 3) / 2];     // Catch: Throwable -> L85
    L13:
        byte[] r1 = this.h;     // Catch: Throwable -> L85
        if (r1 == null) goto L80;
        byte[] r5 = this.g;     // Catch: Throwable -> L85
        if (r5 == null) goto L80;
        if (r1.length != r5.length) goto L80;
        System.arraycopy(r5, 0, r1, 0, r5.length);     // Catch: Throwable -> L85
        monitor-exit(r2);     // Catch: Throwable -> L85
        if (CameraInterface.getInstance().getCameraFacing() != CameraUtils.CameraFacing.FacingFront) goto L25;
        boolean r3 = true;
    L26:
        int r6 = AccDirection.b();
        if (r3 == true) goto L30;
        if (r6 != 0) goto L30;
    L35:
        if (CameraInterface.getInstance().getCameraInfo().orientation != 270) goto L39;
        if ((r4 & 1) != 1) goto L39;
    L42:
        r4 = r4 ^ 2;
    L43:
        int r10 = r4;
        if (CameraInterface.getInstance().getDisplayRotation() != 0) goto L46;
        boolean r7 = true;
    L47:
        Venus.VN_FaceFrameDataArr r8 = new Venus.VN_FaceFrameDataArr();
        Object r15 = this.o;
        monitor-enter(r15);
    L77:
        th = move-exception;
        throw th;
    L50:
        if (this.j == true) goto L52;
    L74:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("VenusMobileFaceDetectionWrapper", "processCameraData while mSTMobileHumanActionNative is null, just return");     // Catch: Throwable -> L77
        monitor-exit(r15);     // Catch: Throwable -> L77
        return;
    L52:
        if (this.t.get() == false) goto L74;
        if (this.f == 1) goto L58;
        OrangeFilterApi.nv12DownSample(this.h, this.i, this.a, this.b, this.d, this.c);     // Catch: Throwable -> L77
    L58:
        if (this.f == 1) goto L60;
        Venus.applyFaceCpu2(this.v, 7, r10, this.a, this.b, this.i, r8);     // Catch: Throwable -> L77
    L61:
        if (r7 == false) goto L63;
        Venus.processFaceResult(r8, r3, r6);     // Catch: Throwable -> L77
    L66:
        monitor-exit(r15);     // Catch: Throwable -> L77
        if (this.l == false) goto L70;
        return;
    L70:
        if (this.k == true) goto L91;
        e(r8);
        this.y = r8;
        return;
    L91:
        return;
    L63:
        if (r6 != 3) goto L65;
        Venus.processFaceResult(r8, r3, 0);     // Catch: Throwable -> L77
        goto L66
    L65:
        Venus.processFaceResult(r8, r3, r6 + 1);     // Catch: Throwable -> L77
        goto L66
    L60:
        Venus.applyFaceCpu2(this.v, 7, r10, this.a, this.b, this.h, r8);     // Catch: Throwable -> L77
        goto L61
    L46:
        r7 = false;
    L39:
        if (CameraInterface.getInstance().getCameraInfo().orientation != 90) goto L43;
        if ((r4 & 1) != 0) goto L43;
    L30:
        if (r3 == true) goto L33;
        if (r6 != 2) goto L33;
        r4 = 0;
    L33:
        r4 = r6;
        goto L35
    L25:
        r3 = false;
    L80:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("VenusMobileFaceDetectionWrapper", "mTmpBuffer or mImageData null");     // Catch: Throwable -> L85
        monitor-exit(r2);     // Catch: Throwable -> L85
        return;
    L9:
        if (this.l == true) goto L12;
        if (r0.length == (((this.a * this.b) * 3) / 2)) goto L13;
    L83:
        monitor-exit(r2);     // Catch: Throwable -> L85
    }

    private void r(int r4, int r5) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "updatePreviewCallbackBufferInfo,previewWidth: " + r4 + " ,previewHeight: " + r5);
        if (r4 >= r5) goto L5;
        this.b = r4;
        this.a = r5;
    L6:
        int r6 = this.b;
        int r7 = this.f;
        this.c = r6 / r7;
        this.d = this.a / r7;
        Object r8 = this.o;
        monitor-enter(r8);
        int r9 = this.b;     // Catch: Throwable -> L11
        int r0 = this.a;     // Catch: Throwable -> L11
        this.g = new byte[((r9 * r0) * 3) / 2];     // Catch: Throwable -> L11
        this.h = new byte[((r9 * r0) * 3) / 2];     // Catch: Throwable -> L11
        this.i = new byte[((this.c * this.d) * 3) / 2];     // Catch: Throwable -> L11
        monitor-exit(r8);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L5:
        this.b = r5;
        this.a = r4;
        goto L6
    }

    @Override // tv.athena.live.component.videoeffect.thunderbolt.face.a
    @NotNull
    public tv.athena.live.component.videoeffect.thunderbolt.face.b a() {
        tv.athena.live.component.videoeffect.thunderbolt.face.b r0 = h();
        n(r0);
        return r0;
    }

    public void f() {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "[face] Venus deInit enter");
        g();
        this.A.d();
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "[face] Venus deInit exit");
    }

    public void j() {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "Venus init enter");
        k();
        this.A.c();
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "Venus init exit");
    }

    public void l(u<ATHFaceDetectionResult> r2) {
        this.E.k(r2);
    }

    public void n(tv.athena.live.component.videoeffect.thunderbolt.face.b r3) {
        Object r0 = this.p;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.q != null) goto L7;
        this.q = r3;     // Catch: Throwable -> L11
        r3 = null;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L11
        if (r3 == null) goto L16;
        this.r.add(r3);
        return;
    }

    public void o(u<ATHFaceDetectionResult> r2) {
        this.E.o(r2);
    }

    @Override // com.thunder.livesdk.video.IVideoCaptureObserver
    public void onCaptureVideoFrame(int r2, int r3, byte[] r4, int r5, int r6) {
        this.C = new b(this, r3, r2, r4);
        if (r4 != null) goto L6;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.a("VenusMobileFaceDetectionWrapper", "onCaptureVideoFrame error, data: " + r4);
        return;
    L6:
        Object r7 = this.o;
        monitor-enter(r7);
        int r8 = this.b;     // Catch: Throwable -> L39
        if (r8 == 0) goto L36;
        int r0 = this.a;     // Catch: Throwable -> L39
        if (r0 == 0) goto L36;
        if (i(r8, r0, r2, r3) == true) goto L36;
        System.arraycopy(r4, 0, this.g, 0, r4.length);     // Catch: Exception -> L18 Throwable -> L39
    L20:
        monitor-exit(r7);     // Catch: Throwable -> L39
        int r9 = this.F + 1;
        this.F = r9;
        if (r9 <= 500) goto L24;
        this.F = 0;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "===> onCaptureVideoFrame, mInited=" + this.t.get());
    L24:
        Object r10 = this.o;
        monitor-enter(r10);
    L33:
        th = move-exception;
        throw th;
    L27:
        if (this.n != null) goto L29;
    L31:
        monitor-exit(r10);     // Catch: Throwable -> L33
        return;
    L29:
        if (this.t.get() == false) goto L31;
        this.n.removeMessages(100);     // Catch: Throwable -> L33
        Message r11 = Message.obtain();     // Catch: Throwable -> L33
        r11.what = 100;     // Catch: Throwable -> L33
        r11.obj = Boolean.TRUE;     // Catch: Throwable -> L33
        this.n.sendMessage(r11);     // Catch: Throwable -> L33
        goto L31
    L18:
        e = move-exception;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.a("VenusMobileFaceDetectionWrapper", "===> onCaptureVideoFrame error " + e.getMessage());     // Catch: Throwable -> L39
    L36:
        r(r2, r3);     // Catch: Throwable -> L39
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("VenusMobileFaceDetectionWrapper", "onCaptureVideoFrame  should updatePreviewCallbackBufferInfo  !!");     // Catch: Throwable -> L39
        monitor-exit(r7);     // Catch: Throwable -> L39
        return;
    L39:
        th = move-exception;
        throw th;
    }

    public void p() {
        Object r0 = this.p;
        monitor-enter(r0);
        this.g = null;     // Catch: Throwable -> L16
        this.q = null;     // Catch: Throwable -> L16
        this.n.removeMessages(100);     // Catch: Throwable -> L16
        Venus.destroyFaceCpu(this.v);     // Catch: Throwable -> L16
        String[] r1 = this.z;     // Catch: Throwable -> L16
        if (r1 == null) goto L9;
        int r2 = Venus.createFaceCpu(r1, 0);     // Catch: Throwable -> L16
    L8:
        this.v = r2;     // Catch: Throwable -> L16
        if (this.v < 0) goto L13;
        this.j = true;     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L13:
        this.j = false;     // Catch: Throwable -> L16
        goto L14
    L9:
        r2 = Venus.createFaceCpu(this.x, 0);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public void q(String[] r3) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VenusMobileFaceDetectionWrapper", "venus setFaceModelPathOption");
        this.z = r3;
    }
}
