package com.ycloud.api.videorecord;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.m;
import androidx.lifecycle.w;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.api.config.ResolutionType;
import com.ycloud.api.config.TakePictureConfig;
import com.ycloud.api.config.TakePictureParam;
import com.ycloud.gpuimagefilter.filter.l0;
import com.ycloud.mediafilters.FrameConsumer;
import com.ycloud.mediarecord.NewVideoRecordSession;
import com.ycloud.mediarecord.VideoRecordException;
import com.ycloud.toolbox.video.VideoModeUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class NewVideoRecord implements h, m {
    private static final String m = "NewVideoRecord";
    private NewVideoRecordSession a;
    private Object b;
    private AtomicBoolean c;
    private h d;
    private boolean f;
    private Handler g;
    private String h;
    private Handler i;
    private Handler.Callback j;
    private Handler k;
    private Handler.Callback l;

    class a implements Handler.Callback {
        final /* synthetic */ NewVideoRecord a;

        a(NewVideoRecord r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r5) {
            int r0 = r5.what;
            String r1 = com.ycloud.toolbox.camera.b.g().h();
            if (r1 == null) goto L9;
            if (r1.equals(NewVideoRecord.a(this.a)) == true) goto L9;
            com.ycloud.toolbox.log.c.f(NewVideoRecord.b(), "msg %d drop : error InstanceId", new Object[]{Integer.valueOf(r0)});
            return false;
        L9:
            if (r0 == 3) goto L29;
            if (r0 != 5) goto L13;
            NewVideoRecord.e(this.a);
        L40:
            return false;
        L13:
            if (r0 != 6) goto L15;
            NewVideoRecord.f(this.a);     // Catch: VideoRecordException -> L24
        L24:
            e = e;
            String r2 = NewVideoRecord.b();
            StringBuilder r3 = new StringBuilder();
        L26:
            r3.append("VideoRecordException ");
            r3.append(e.toString());
            com.ycloud.toolbox.log.c.e(r2, r3.toString());
            goto L40
        L15:
            if (r0 != 7) goto L40;
            NewVideoRecord.g(this.a, (h) r5.obj);     // Catch: VideoRecordException -> L20
        L20:
            e = e;
            r2 = NewVideoRecord.b();
            r3 = new StringBuilder();
            goto L26
        L29:
            if (NewVideoRecord.c(this.a) == null) goto L32;
            NewVideoRecord.c(this.a).removeMessages(3);
        L32:
            if (NewVideoRecord.d(this.a) == null) goto L40;
            if (r5.obj != null) goto L37;
        L39:
            NewVideoRecord.d(this.a).switchCamera();
            goto L40
        L37:
            if (NewVideoRecord.d(this.a).getCameraFacing() != r5.obj) goto L39;
            com.ycloud.toolbox.log.c.i(NewVideoRecord.b(), "switchCamera same facing, no effect.");
            goto L40
        }
    }

    class b implements Handler.Callback {
        final /* synthetic */ NewVideoRecord a;

        b(NewVideoRecord r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            int r4 = r3.what;
            if (r4 == 1) goto L39;
            if (r4 == 2) goto L33;
            if (r4 == 4) goto L18;
            if (r4 == 8) goto L12;
            return false;
        L12:
            if (NewVideoRecord.h(this.a) == null) goto L15;
            NewVideoRecord.h(this.a).removeMessages(8);
        L15:
            if (NewVideoRecord.d(this.a) == null) goto L51;
            NewVideoRecord.d(this.a).pauseRecord();
            return false;
        L51:
            return false;
        L18:
            if (NewVideoRecord.h(this.a) == null) goto L21;
            NewVideoRecord.h(this.a).removeMessages(4);
            NewVideoRecord.h(this.a).getLooper().quitSafely();
        L21:
            if (NewVideoRecord.d(this.a) == null) goto L53;
            NewVideoRecord.d(this.a).release();
            Object r5 = NewVideoRecord.i(this.a);
            monitor-enter(r5);
        L29:
            th = move-exception;
            throw th;
        L25:
            if (NewVideoRecord.i(this.a) == null) goto L27;
            NewVideoRecord.i(this.a).notify();     // Catch: Throwable -> L29
            NewVideoRecord.j(this.a, null);     // Catch: Throwable -> L29
        L27:
            monitor-exit(r5);     // Catch: Throwable -> L29
            com.ycloud.toolbox.log.c.l(NewVideoRecord.b(), " VideoRecordPresentor release handler thread safely!");
            return false;
        L53:
            return false;
        L33:
            if (NewVideoRecord.h(this.a) == null) goto L36;
            NewVideoRecord.h(this.a).removeMessages(2);
        L36:
            if (NewVideoRecord.d(this.a) == null) goto L55;
            NewVideoRecord.d(this.a).stopRecord();
            return false;
        L55:
            return false;
        L39:
            if (NewVideoRecord.h(this.a) == null) goto L47;
            NewVideoRecord.h(this.a).removeMessages(1);
        L47:
            NewVideoRecord.d(this.a).startRecord();     // Catch: VideoRecordException -> L43
            return false;
        L43:
            e = move-exception;
            e.printStackTrace();
            return false;
        }
    }

    class c implements Runnable {
        final /* synthetic */ NewVideoRecord a;

        c(NewVideoRecord r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            w.h().getLifecycle().a(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ NewVideoRecord a;

        d(NewVideoRecord r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NewVideoRecord.d(this.a) == null) goto L6;
            NewVideoRecord.d(this.a).delayInitSTMobile();
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ NewVideoRecord a;

        e(NewVideoRecord r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            w.h().getLifecycle().c(this.a);
        }
    }

    static {
    }

    public NewVideoRecord(Context r8, VideoSurfaceView r9, ResolutionType r10) {
        this.c = new AtomicBoolean(false);
        this.f = false;
        this.g = null;
        this.j = new a(this);
        this.l = new b(this);
        o(r8, r9, r10, "", false);
    }

    public NewVideoRecord(Context r8, VideoSurfaceView r9, ResolutionType r10, boolean r11) {
        this.c = new AtomicBoolean(false);
        this.f = false;
        this.g = null;
        this.j = new a(this);
        this.l = new b(this);
        o(r8, r9, r10, "", r11);
    }

    static /* synthetic */ String a(NewVideoRecord r0) {
        return r0.h;
    }

    static /* synthetic */ String b() {
        return m;
    }

    static /* synthetic */ Handler c(NewVideoRecord r0) {
        return r0.i;
    }

    static /* synthetic */ NewVideoRecordSession d(NewVideoRecord r0) {
        return r0.a;
    }

    static /* synthetic */ void e(NewVideoRecord r0) {
        r0.l();
    }

    static /* synthetic */ void f(NewVideoRecord r0) throws VideoRecordException {
        r0.m();
    }

    static /* synthetic */ void g(NewVideoRecord r0, h r1) throws VideoRecordException {
        r0.n(r1);
    }

    static /* synthetic */ Handler h(NewVideoRecord r0) {
        return r0.k;
    }

    static /* synthetic */ Object i(NewVideoRecord r0) {
        return r0.b;
    }

    static /* synthetic */ Object j(NewVideoRecord r0, Object r1) {
        r0.b = r1;
        return r1;
    }

    private void l() {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    private void m() throws VideoRecordException {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    private void n(h r3) throws VideoRecordException {
        NewVideoRecordSession r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 == null) goto L7;
        r0.setPreviewListener(this);
    L8:
        this.d = r3;
        this.a.onResume();
        return;
    L7:
        r0.setPreviewListener(null);
        goto L8
    }

    private void o(Context r9, VideoSurfaceView r10, ResolutionType r11, String r12, boolean r13) {
        com.ycloud.a.c().d();
        com.ycloud.toolbox.log.c.l(m, "VideoRecord begin, SDK version : " + com.ycloud.toolbox.sys.f.a());
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("ymrsdk_camera", "\u200bcom.ycloud.api.videorecord.NewVideoRecord", "com.ycloud.api.videorecord.NewVideoRecord#init");
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.ycloud.api.videorecord.NewVideoRecord").start();
        this.h = com.ycloud.toolbox.camera.b.g().h();
        this.i = new Handler(r0.getLooper(), this.j);
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("ymrsdk_record", "\u200bcom.ycloud.api.videorecord.NewVideoRecord", "com.ycloud.api.videorecord.NewVideoRecord#init");
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200bcom.ycloud.api.videorecord.NewVideoRecord").start();
        this.k = new Handler(r1.getLooper(), this.l);
        this.c.set(false);
        this.a = new NewVideoRecordSession(r9, r10, r11, r12, r13);
        if (r13 == false) goto L6;
        Handler r14 = new Handler(Looper.getMainLooper());
        this.g = r14;
        r14.post(new c(this));
        return;
    }

    public void A(boolean r2) {
        this.a.setEnableAudioRecord(r2);
    }

    public void B(com.ycloud.facedetection.b r3) {
        com.ycloud.toolbox.log.c.l(m, " setFaceDetectionListener");
        this.a.setFaceDetectionListener(r3);
    }

    public void C(com.ycloud.facedetection.c r2) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.setFaceDetectionPointInfoListener(r2);
        return;
    }

    public void D(FrameConsumer r2) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.setFrameConsumer(r2);
        return;
    }

    public void E(int r2) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.setLocalVideoMirrorMode(r2);
        return;
    }

    public void F(j r2) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.setErrorListener(r2);
        return;
    }

    public void G(String r2) {
        this.a.setOutputPath(r2);
    }

    public void H(VideoModeUtils.VideoMode r2) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.setPreviewAspectMode(r2);
        return;
    }

    public void I(int r1) {
    }

    public void J(f r2) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.setPreviewSnapshotListener(r2);
        return;
    }

    public void K(i r3) {
        com.ycloud.toolbox.log.c.l(m, " setRecordListener!!!");
        this.a.setRecordListener(r3);
    }

    public void L(TakePictureConfig r2) {
        if (r2 != null) goto L5;
        com.ycloud.toolbox.log.c.e(m, " setTakePictureConfig error! config == null.");
        return;
    L5:
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L9;
        r0.setTakePictureConfig(r2);
        return;
    }

    public void M(int r2, int r3) {
        this.a.setVideoSize(r2, r3);
    }

    public void N(VideoSurfaceView r2) {
        this.a.setVideoSurfaceView(r2);
    }

    public void O(h r3) throws VideoRecordException {
        com.ycloud.toolbox.log.c.l(m, "camera render videorecord startPreview!");
        Message r0 = Message.obtain();
        r0.what = 7;
        r0.obj = r3;
        this.i.sendMessage(r0);
    }

    public void P() {
        com.ycloud.toolbox.log.c.l(m, " startRecord!!!");
        if (this.k == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = 1;
        this.k.sendMessageDelayed(r0, 100);
        return;
    }

    public void Q() {
        com.ycloud.toolbox.log.c.l(m, " stopRecord!!!");
        Handler r0 = this.k;
        if (r0 == null) goto L6;
        r0.sendEmptyMessageDelayed(2, 120);
        return;
    }

    public void R() {
        this.i.sendEmptyMessageDelayed(3, 100);
    }

    public void T(CameraDataUtils.CameraFacing r4) {
        Message r0 = Message.obtain();
        r0.what = 3;
        r0.obj = r4;
        this.i.sendMessageDelayed(r0, 100);
    }

    public void U(TakePictureParam r4) {
        if (r4 != null) goto L5;
        com.ycloud.toolbox.log.c.e(m, " takePicture error! param == null.");
        return;
    L5:
        int r0 = r4.a;
        if (r0 < 1) goto L8;
        if (r0 > 100) goto L8;
    L9:
        NewVideoRecordSession r1 = this.a;
        if (r1 == null) goto L12;
        r1.takePicture(r4);
        return;
    L12:
        com.ycloud.toolbox.log.c.e(m, "takePicture error ! mVideoRecord == null.");
        return;
    L8:
        r4.a = 100;
        goto L9
    }

    public void V(String r8, int r9, int r10, int r11, int r12, boolean r13) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.takePreviewSnapshot(r8, r9, r10, r11, r12, r13);
        return;
    }

    protected void finalize() throws Throwable {
        super.finalize();
    }

    public l0 k() {
        return this.a.getRecordFilterSessionWrapper();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    void onBackground() {
        com.ycloud.toolbox.log.c.l(m, "APP foreground -> background, isAppOnBack = " + this.f + " this = " + this);
        if (this.f == true) goto L6;
        onPause();
        this.f = true;
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    void onForeground() {
        com.ycloud.toolbox.log.c.l(m, "APP background -> foreground, isAppOnBack = " + this.f + " this = " + this);
        if (this.f == false) goto L6;
        onResume();
        this.f = false;
        return;
    }

    public void onPause() {
        com.ycloud.toolbox.log.c.l(m, " VideoRecord onPause!");
        this.i.sendEmptyMessage(5);
    }

    public void onResume() {
        com.ycloud.toolbox.log.c.l(m, "camera render videorecord onResume!");
        this.i.sendEmptyMessage(6);
    }

    @Override // com.ycloud.api.videorecord.h
    public void onStart() {
        h r0 = this.d;
        if (r0 == null) goto L5;
        r0.onStart();
    L6:
        this.k.post(new d(this));
        return;
    L5:
        com.ycloud.toolbox.log.c.e(m, "xielinbo onStart mVideoPreviewListener is null!");
        goto L6
    }

    public void p() {
        com.ycloud.toolbox.log.c.l(m, "[tracer] pauseRecord!!!");
        Handler r0 = this.k;
        if (r0 == null) goto L6;
        r0.sendEmptyMessage(8);
        return;
    }

    @TargetApi(18)
    public void q() {
        String r0 = m;
        com.ycloud.toolbox.log.c.l(r0, " VideoRecord release begin!");
        this.d = null;
        Handler r2 = this.i;
        if (r2 == null) goto L6;
        r2.removeCallbacksAndMessages(null);
        this.i.getLooper().quitSafely();
    L6:
        if (this.k != null) goto L8;
    L20:
        Handler r1 = this.g;
        if (r1 == null) goto L28;
        r1.removeCallbacksAndMessages(null);
        this.g.post(new e(this));
        this.g = null;
        return;
    L28:
        return;
    L8:
        if (this.c.get() == true) goto L20;
        this.c.set(true);
        Object r3 = new Object();
        this.b = r3;
        monitor-enter(r3);
        this.k.sendEmptyMessage(4);     // Catch: Throwable -> L17
        this.b.wait();     // Catch: InterruptedException -> L14 Throwable -> L17
        com.ycloud.toolbox.log.c.l(r0, " VideoRecord release end!");     // Catch: InterruptedException -> L14 Throwable -> L17
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L17
        goto L20
    L14:
        com.ycloud.toolbox.log.c.e(m, "release wait is interrupt!");     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public void r(int r2) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.removeAudioFile(r2);
        return;
    }

    public void s() {
        com.ycloud.toolbox.log.c.l(m, "resetMemMediaData");
        com.ycloud.datamanager.b.q().v();
        com.ycloud.datamanager.a.n().s();
    }

    public void t(AspectRatioType r2, int r3, int r4) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.setAspectRatio(r2, r3, r4);
        return;
    }

    public void u(int r2, float r3) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.setAudioFileVolume(r2, r3);
        return;
    }

    public void v(com.ycloud.api.videorecord.a r3) {
        com.ycloud.toolbox.log.c.l(m, "setAudioRecordListener!!!");
        this.a.setAudioRecordListener(r3);
    }

    public int w(String r11, long r12, long r14, boolean r16, long r17) {
        NewVideoRecordSession r1 = this.a;
        if (r1 != null) goto L5;
        return -1;
    L5:
        return r1.setBackgroundMusic(r11, r12, r14, r16, r17);
    }

    public void x(com.ycloud.toolbox.camera.core.j r2) {
        NewVideoRecordSession r0 = this.a;
        if (r0 == null) goto L6;
        r0.setCameraEventCallback(r2);
        return;
    }

    public void y(CameraDataUtils.CameraFacing r2) {
        this.a.setCameraFacing(r2);
    }

    public void z(int r2, int r3) {
        this.a.setCaptureSize(r2, r3);
    }
}
