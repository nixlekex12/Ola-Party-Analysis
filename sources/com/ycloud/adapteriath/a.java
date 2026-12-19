package com.ycloud.adapteriath;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.Toast;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.api.config.ResolutionType;
import com.ycloud.api.videorecord.CameraDataUtils;
import com.ycloud.api.videorecord.NewVideoRecord;
import com.ycloud.api.videorecord.VideoSurfaceView;
import com.ycloud.api.videorecord.j;
import com.ycloud.mediarecord.VideoRecordException;
import com.ycloud.toolbox.camera.core.g;
import com.ycloud.toolbox.video.VideoModeUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class a implements tv.athena.live.vsprotocol.a {
    private Activity a;
    private NewVideoRecord b;
    private ViewGroup c;
    private VideoSurfaceView d;
    private j e;
    private tv.athena.live.vsprotocol.c f;
    private com.ycloud.adapteriath.f g;
    private com.ycloud.adapteriath.b h;
    private int i;
    private int j;
    private int k;
    private int l;
    private Map<Integer, Integer> m;
    private Map<Integer, VideoModeUtils.VideoMode> n;
    private Handler o;
    private tv.athena.live.vsprotocol.d p;
    private tv.athena.live.vsprotocol.a.b q;
    boolean r;

    /* JADX INFO: renamed from: com.ycloud.adapteriath.a$a, reason: collision with other inner class name */
    class C0706a implements j {
        final /* synthetic */ a a;

        C0706a(a r1) {
            this.a = r1;
        }

        @Override // com.ycloud.api.videorecord.j
        public void onVideoRecordError(int r2, String r3) {
            if (r2 != 3) goto L7;
            Toast.makeText(a.j(this.a), r3, 1).show();
            return;
        }
    }

    class b implements com.ycloud.toolbox.camera.core.j {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.ycloud.toolbox.camera.core.j
        public void onCameraOpenFail(CameraDataUtils.CameraFacing r3, String r4) {
            com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", " onCameraOpenFail cameraFacing " + r3 + " reason " + r4);
        }

        @Override // com.ycloud.toolbox.camera.core.j
        public void onCameraOpenSuccess(CameraDataUtils.CameraFacing r3) {
            com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", " onCameraOpenSuccess cameraFacing " + r3);
        }

        @Override // com.ycloud.toolbox.camera.core.j
        public void onCameraPreviewParameter(CameraDataUtils.CameraFacing r2, g r3) {
            com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", " onCameraPreviewParameter cameraFacing " + r2);
        }

        @Override // com.ycloud.toolbox.camera.core.j
        public void onCameraRelease(CameraDataUtils.CameraFacing r3) {
            com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", " onCameraRelease cameraFacing " + r3);
        }
    }

    class c implements Runnable {
        final /* synthetic */ tv.athena.live.vsprotocol.a.C2880a a;
        final /* synthetic */ a b;

        c(a r1, tv.athena.live.vsprotocol.a.C2880a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.k(this.b, this.a);
            a.m(this.b).N(a.l(this.b));
        }
    }

    class d implements Runnable {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.n(this.a).removeView(a.l(this.a));
            a.o(this.a, null);
        }
    }

    class e implements Runnable {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ Runnable b;
        final /* synthetic */ a c;

        e(a r1, AtomicBoolean r2, Runnable r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            AtomicBoolean r0 = this.a;
            monitor-enter(r0);
            this.b.run();     // Catch: Throwable -> L7
            this.a.notifyAll();     // Catch: Throwable -> L7
            this.a.set(true);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    class f implements com.ycloud.api.videorecord.f {
        final /* synthetic */ a a;

        f(a r1) {
            this.a = r1;
        }

        @Override // com.ycloud.api.videorecord.f
        public void a(int r2, String r3) {
            if (a.p(this.a) == null) goto L6;
            a.p(this.a).a(r2, r3);
            return;
        }
    }

    public a(Activity r5) {
        this.i = 720;
        this.j = 1280;
        this.k = 720;
        this.l = 1280;
        this.r = true;
        this.a = r5;
        com.ycloud.toolbox.camera.b.o();
        HashMap r6 = new HashMap();
        this.m = r6;
        r6.put(0, 0);
        this.m.put(3, 1);
        this.m.put(1, 2);
        this.m.put(2, 3);
        HashMap r7 = new HashMap();
        this.n = r7;
        r7.put(0, VideoModeUtils.VideoMode.ScacleToFill);
        this.n.put(1, VideoModeUtils.VideoMode.AspectFit);
        this.n.put(2, VideoModeUtils.VideoMode.AspectFill);
        this.o = new Handler(Looper.getMainLooper());
    }

    static /* synthetic */ Activity j(a r0) {
        return r0.a;
    }

    static /* synthetic */ void k(a r0, tv.athena.live.vsprotocol.a.C2880a r1) {
        r0.r(r1);
    }

    static /* synthetic */ VideoSurfaceView l(a r0) {
        return r0.d;
    }

    static /* synthetic */ NewVideoRecord m(a r0) {
        return r0.b;
    }

    static /* synthetic */ ViewGroup n(a r0) {
        return r0.c;
    }

    static /* synthetic */ ViewGroup o(a r0, ViewGroup r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ tv.athena.live.vsprotocol.a.b p(a r0) {
        return r0.q;
    }

    private CameraDataUtils.CameraFacing q(int r3) {
        CameraDataUtils.CameraFacing r0 = CameraDataUtils.CameraFacing.FacingFront;
        if (r3 == r0.getValue()) goto L10;
        CameraDataUtils.CameraFacing r1 = CameraDataUtils.CameraFacing.FacingBack;
        if (r3 != r1.getValue()) goto L9;
        return r1;
    L9:
        return CameraDataUtils.CameraFacing.FacingUnknown;
    L10:
        return r0;
    }

    private void r(@NotNull tv.athena.live.vsprotocol.a.C2880a r3) {
        this.d = new VideoSurfaceView(this.c.getContext());
        if (r3.c() == false) goto L6;
        this.d.setZOrderOnTop(true);
    L6:
        if (r3.b() == false) goto L8;
        this.d.setZOrderMediaOverlay(true);
    L8:
        ViewGroup.LayoutParams r4 = new ViewGroup.LayoutParams(-1, -1);
        this.c.addView(this.d, r4);
    }

    private void s(int r2, int r3) {
        this.k = r2;
        this.l = r3;
        NewVideoRecord r0 = this.b;
        if (r0 == null) goto L6;
        r0.onPause();
        this.b.z(r2, r3);
        this.b.onResume();
        return;
    }

    private void t(Runnable r4) {
        AtomicBoolean r0 = new AtomicBoolean(false);
        new Handler(Looper.getMainLooper()).post(new e(this, r0, r4));
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (r0.get() == false) goto L15;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L15:
        r0.wait();     // Catch: InterruptedException -> L8 Throwable -> L12
    L8:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L12
        goto L10
    }

    @Override // tv.athena.live.vsprotocol.a
    public void a(int r4) {
        if (this.b != null) goto L6;
        com.ycloud.toolbox.log.c.d("MFCustomVideoCamera", "setLocalVideoScaleMode mVideoRecord is null.");
        return;
    L6:
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "setLocalVideoScaleMode: mode = " + r4);
        VideoModeUtils.VideoMode r0 = this.n.get(Integer.valueOf(r4));
        if (r0 != null) goto L9;
        com.ycloud.toolbox.log.c.d("MFCustomVideoCamera", "setLocalVideoScaleMode no map mode:" + r4 + "use default ScacleToFill.");
        r0 = VideoModeUtils.VideoMode.ScacleToFill;
    L9:
        this.b.H(r0);
    }

    @Override // tv.athena.live.vsprotocol.a
    public void b() {
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "onVideoFrameStart Consumer:" + this.f + ", Record:" + this.b);
        if (this.g != null) goto L10;
        tv.athena.live.vsprotocol.c r0 = this.f;
        if (r0 != null) goto L7;
        return;
    L7:
        if (this.b == null) goto L12;
        com.ycloud.adapteriath.f r1 = new com.ycloud.adapteriath.f(r0, this.i, this.j, 0);
        this.g = r1;
        this.b.D(r1);
        return;
    L12:
        return;
    }

    @Override // tv.athena.live.vsprotocol.a
    public void c(int r6, int r7) {
        if (this.r == false) goto L11;
        this.r = false;
        if (r6 <= 480) goto L8;
        this.k = 720;
        this.l = 1280;
        goto L11
    L8:
        if (this.k <= 480) goto L10;
        s(480, 640);
        goto L11
    L10:
        this.k = 480;
        this.l = 640;
    L11:
        int r0 = this.k;
        if (r6 <= r0) goto L17;
        if (r6 <= 480) goto L16;
        if (r0 > 480) goto L16;
        s(720, 1280);
    L16:
        this.k = 480;
        this.l = 640;
    L17:
        this.i = r6;
        this.j = r7;
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "onVideoEncodeSizeChange width = " + r6 + " height = " + r7 + " mCaptureWidth = " + this.k + " mCaptureHeight = " + this.l + " mVideoRecord = " + this.b + " mATHVideoFrameConsumerWrapper = " + this.g);
        com.ycloud.adapteriath.f r8 = this.g;
        if (r8 == null) goto L21;
        r8.setWidth(this.i);
        this.g.setHeight(this.j);
        return;
    }

    @Override // tv.athena.live.vsprotocol.a
    public void d() {
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "onVideoFrameStop.");
        NewVideoRecord r0 = this.b;
        if (r0 == null) goto L5;
        r0.D(null);
    L5:
        this.f = null;
        this.g = null;
    }

    @Override // tv.athena.live.vsprotocol.a
    public tv.athena.live.vsprotocol.b e(@Nullable ViewGroup r3, int r4, @Nullable tv.athena.live.vsprotocol.d r5) {
        return g(r3, new tv.athena.live.vsprotocol.a.C2880a(r4, false, false), r5);
    }

    @Override // tv.athena.live.vsprotocol.a
    public void f(int r4) {
        if (this.b != null) goto L6;
        com.ycloud.toolbox.log.c.d("MFCustomVideoCamera", "switchCamera mVideoRecord is null.");
        return;
    L6:
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "switchCamera to i:" + r4);
        this.b.T(q(r4));
    }

    @Override // tv.athena.live.vsprotocol.a
    public tv.athena.live.vsprotocol.b g(@Nullable ViewGroup r7, @NotNull tv.athena.live.vsprotocol.a.C2880a r8, tv.athena.live.vsprotocol.d r9) {
        com.ycloud.adapteriath.b r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "startPreview camereFacing = " + r8.a());
        this.e = new C0706a(this);
        if (this.b != null) goto L8;
        this.b = new NewVideoRecord(this.a, this.d, ResolutionType.R720P, true);
    L8:
        CameraDataUtils.CameraFacing r1 = q(r8.a());
        this.b.z(this.k, this.l);
        this.b.F(this.e);
        this.b.y(r1);
        this.b.I(24);
        this.b.x(new b(this));
        this.c = r7;
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L11;
        r(r8);
        this.b.N(this.d);
    L21:
        this.p = r9;     // Catch: VideoRecordException -> L14
        this.b.O(new com.ycloud.adapteriath.c(this.o, r9));     // Catch: VideoRecordException -> L14
    L16:
        this.h = new com.ycloud.adapteriath.b(this.b);
        if (this.f == null) goto L20;
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "startPreview setFrameConsumer:" + this.f + " mConsumerWidth = " + this.i + " mConsumerHeight = " + this.j + this.b);
        com.ycloud.adapteriath.f r10 = new com.ycloud.adapteriath.f(this.f, this.i, this.j, 0);
        this.g = r10;
        this.b.D(r10);
    L20:
        return this.h;
    L14:
        e = move-exception;
        e.printStackTrace();
        goto L16
    L11:
        t(new c(this, new tv.athena.live.vsprotocol.a.C2880a(r8.a(), r8.c(), r8.b())));
        goto L21
    }

    @Override // tv.athena.live.vsprotocol.a
    public void h(String r9, int r10, int r11, int r12, @NotNull tv.athena.live.vsprotocol.a.b r13) {
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "takePreviewSnapshot: path = " + r9 + " width = " + r10 + " height = " + r11 + " quality = " + r12);
        this.q = r13;
        NewVideoRecord r14 = this.b;
        if (r14 != null) goto L5;
        return;
    L5:
        r14.t(AspectRatioType.ASPECT_RATIO_16_9, 0, 0);
        this.b.J(new f(this));
        this.b.V(r9, r10, r11, 0, r12, false);
    }

    @Override // tv.athena.live.vsprotocol.a
    public void i(@Nullable tv.athena.live.vsprotocol.c r3) {
        this.f = r3;
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "onInitialize IATHCustomVideoFrameConsumer:" + r3);
    }

    @Override // tv.athena.live.vsprotocol.a
    public void onDispose() {
    }

    @Override // tv.athena.live.vsprotocol.a
    public int setLocalVideoMirrorMode(int r4) {
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "setLocalVideoMirrorMode " + r4);
        if (this.b != null) goto L6;
        com.ycloud.toolbox.log.c.d("MFCustomVideoCamera", "setLocalVideoMirrorMode mVideoRecord is null.");
        return -1;
    L6:
        Integer r0 = this.m.get(Integer.valueOf(r4));
        if (r0 != null) goto L9;
        com.ycloud.toolbox.log.c.d("MFCustomVideoCamera", "setLocalVideoMirrorMode no map mode:" + r4 + "use default no mirror.");
        r0 = 3;
    L9:
        this.b.E(r0.intValue());
        return 0;
    }

    @Override // tv.athena.live.vsprotocol.a
    public void stopPreview() {
        com.ycloud.toolbox.log.c.l("MFCustomVideoCamera", "stopPreview.");
        if (this.b != null) goto L5;
        return;
    L5:
        com.ycloud.adapteriath.b r0 = this.h;
        if (r0 == null) goto L9;
        r0.t();
        this.h = null;
    L9:
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L11;
        this.c.removeView(this.d);
        this.c = null;
    L12:
        this.d = null;
        this.b.F(null);
        this.b.x(null);
        this.b.onPause();
        this.b.q();
        this.b = null;
        this.p = null;
        this.r = true;
        return;
    L11:
        t(new d(this));
        goto L12
    }
}
