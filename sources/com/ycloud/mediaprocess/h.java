package com.ycloud.mediaprocess;

import android.media.MediaFormat;
import android.os.Environment;
import com.ycloud.api.common.SampleType;
import com.ycloud.mediafilters.AbstractYYMediaFilter;
import com.ycloud.mediafilters.FFmpegDemuxDecodeFilter;
import com.ycloud.mediafilters.IMediaSession;
import com.ycloud.mediafilters.MediaFilterContext;
import com.ycloud.mediafilters.YYMediaFilterListener;
import com.ycloud.mediafilters.YuvClipFilter;
import com.ycloud.ymrmodel.YYMediaSampleAlloc;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class h implements YYMediaFilterListener, IMediaSession, d {
    private FFmpegDemuxDecodeFilter a;
    private YuvClipFilter b;
    private MediaFilterContext c;
    private int d;
    private int f;
    private AtomicBoolean g;
    private Object h;
    private String i;
    private String j;
    private String k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private YYMediaSampleAlloc r;
    protected AtomicReference<com.ycloud.api.process.b> s;

    class a implements Runnable {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ycloud.toolbox.gles.utils.d.a("MediaSnapshotSession.start. ");
            h.m(this.a).init(h.g(this.a), h.h(this.a), h.j(this.a), h.k(this.a), h.l(this.a));
            com.ycloud.toolbox.gles.utils.d.a("MediaSnapshotSession.start end");
            if (h.n(this.a) == null) goto L6;
            h.n(this.a).init(h.o(this.a), h.g(this.a), h.h(this.a), h.p(this.a));
            h.n(this.a).setSnapshotRange(h.q(this.a), h.i(this.a));
            h.n(this.a).start();
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ycloud.toolbox.gles.utils.d.a("MediaSnapshotSession.stop begin");
            h.n(this.a).deInit();
            com.ycloud.toolbox.gles.utils.d.a("MediaSnapshotSession.stop end");
        }
    }

    public h() {
        this.g = new AtomicBoolean(false);
        this.h = new Object();
        this.i = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Movies/1.mp4";
        this.j = Environment.getExternalStorageDirectory().getAbsolutePath() + "/YYImage";
        this.k = "videoSnapshot";
        this.l = 50;
        this.m = TJ.FLAG_FORCESSE3;
        this.n = 160;
        this.o = 13;
        this.p = 0;
        this.q = 0;
        this.r = null;
        this.s = new AtomicReference(null);
        YYMediaSampleAlloc r1 = new YYMediaSampleAlloc();
        this.r = r1;
        MediaFilterContext r2 = new MediaFilterContext(null, r1);
        this.c = r2;
        r2.getMediaStats().n(System.currentTimeMillis());
        this.a = new FFmpegDemuxDecodeFilter(this.c);
        this.b = new YuvClipFilter(this.c);
        this.c.getGLManager().registerFilter(this.b);
        this.c.getGLManager().setMediaSession(this);
        this.a.addDownStream(this.b);
        this.b.setFilterListener(this);
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "[tracer] MediaSnapshotSession, phone model:" + com.ycloud.toolbox.sys.d.a());
    }

    static /* synthetic */ int g(h r0) {
        return r0.m;
    }

    static /* synthetic */ int h(h r0) {
        return r0.n;
    }

    static /* synthetic */ int i(h r0) {
        return r0.q;
    }

    static /* synthetic */ String j(h r0) {
        return r0.j;
    }

    static /* synthetic */ String k(h r0) {
        return r0.k;
    }

    static /* synthetic */ int l(h r0) {
        return r0.l;
    }

    static /* synthetic */ YuvClipFilter m(h r0) {
        return r0.b;
    }

    static /* synthetic */ FFmpegDemuxDecodeFilter n(h r0) {
        return r0.a;
    }

    static /* synthetic */ String o(h r0) {
        return r0.i;
    }

    static /* synthetic */ int p(h r0) {
        return r0.o;
    }

    static /* synthetic */ int q(h r0) {
        return r0.p;
    }

    private void r() {
        if (this.g.get() == false) goto L6;
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "MediaSnapshotSession is released");
        return;
    L6:
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "MediaSnapshotSession startSnapshot .");
        this.c.getGLManager().post(new a(this));
    }

    private void s() {
        this.c.getGLManager().post(new b(this));
    }

    @Override // com.ycloud.mediaprocess.d
    public void a(int r1, int r2) {
        if (r1 <= 0) goto L6;
        if (r2 <= 0) goto L7;
        this.m = r1;
        this.n = r2;
        return;
    L7:
        return;
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void audioMgrCleanup() {
        if (this.g.get() == false) goto L6;
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "MediaSnapshotSession audioMgrCleanup");
        return;
    }

    @Override // com.ycloud.mediaprocess.d
    public void b(String r1) {
        this.k = r1;
    }

    @Override // com.ycloud.mediaprocess.d
    public void c(int r3, int r4) {
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "snapshotEx startTime " + r3 + " duration " + r4);
        this.p = r3;
        this.q = r4;
        r();
    }

    @Override // com.ycloud.mediaprocess.d
    public void cancel() {
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "Cancel start.");
        release();
    }

    @Override // com.ycloud.mediaprocess.d
    public void d(e r2) {
        this.b.setPictureListListener(r2);
    }

    @Override // com.ycloud.mediaprocess.d
    public void e(int r1) {
        this.l = r1;
    }

    @Override // com.ycloud.mediaprocess.d
    public void f(int r1) {
        this.o = r1;
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void glMgrCleanup() {
        Object r0 = this.h;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.g.get() == false) goto L7;
        this.c = null;     // Catch: Throwable -> L9
        this.a = null;     // Catch: Throwable -> L9
        this.h.notify();     // Catch: Throwable -> L9
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "MediaSnapshotSession glMgrCleanup");     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    @Override // com.ycloud.mediafilters.YYMediaFilterListener
    public void onFilterDeInit(AbstractYYMediaFilter r1) {
    }

    @Override // com.ycloud.mediafilters.YYMediaFilterListener
    public void onFilterEndOfStream(AbstractYYMediaFilter r4) {
        Object r5 = this.h;
        monitor-enter(r5);
        MediaFilterContext r0 = this.c;     // Catch: Throwable -> L14
        if (r0 == null) goto L7;
        r0.getMediaStats().o(System.currentTimeMillis());     // Catch: Throwable -> L14
        this.c.getMediaStats().h();     // Catch: Throwable -> L14
    L7:
        monitor-exit(r5);     // Catch: Throwable -> L14
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "MediaSnapshotSession finished!!!");
        AtomicReference<com.ycloud.api.process.b> r6 = this.s;
        if (r6 == null) goto L19;
        com.ycloud.api.process.b r7 = r6.get();
        if (r7 == null) goto L20;
        r7.a();
        return;
    L20:
        return;
    L19:
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediafilters.YYMediaFilterListener
    public void onFilterError(AbstractYYMediaFilter r1, int r2, String r3) {
        if (this.d == 0) goto L10;
        this.d = 0;
        AtomicReference<com.ycloud.api.process.b> r4 = this.s;
        if (r4 == null) goto L11;
        com.ycloud.api.process.b r5 = r4.get();
        if (r5 == null) goto L12;
        r5.onError(r2, r3);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.ycloud.mediafilters.YYMediaFilterListener
    public void onFilterInit(AbstractYYMediaFilter r1) {
    }

    @Override // com.ycloud.mediafilters.YYMediaFilterListener
    public void onFilterProcessMediaSample(AbstractYYMediaFilter r3, SampleType r4, long r5) {
        if (r4 == SampleType.VIDEO) goto L6;
        return;
    L6:
        if ((r3 instanceof YuvClipFilter) == false) goto L16;
        int r6 = this.f + 1;
        this.f = r6;
        float r7 = r6 / this.o;
        if (r7 < 1.0d) goto L10;
        r7 = 1.0f;
    L10:
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "========================percent:" + r7);
        AtomicReference<com.ycloud.api.process.b> r8 = this.s;
        if (r8 == null) goto L17;
        com.ycloud.api.process.b r9 = r8.get();
        if (r9 == null) goto L18;
        r9.onProgress(r7);
        return;
    L18:
        return;
    L17:
        return;
    }

    @Override // com.ycloud.mediaprocess.d
    public void release() {
        Object r0 = this.h;
        monitor-enter(r0);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (this.g.getAndSet(true) == false) goto L9;
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "[tracer] release already!!");     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L9:
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "[tracer] MediaSnapshotSession release begin");     // Catch: Throwable -> L19
        s();     // Catch: Throwable -> L19
        MediaFilterContext r1 = this.c;     // Catch: Throwable -> L19
        if (r1 == null) goto L23;
        r1.getGLManager().quit();     // Catch: Throwable -> L19
        this.c = null;     // Catch: Throwable -> L19
    L23:
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "mCancelLock.wait()");     // Catch: Exception -> L14 Throwable -> L19
        this.h.wait();     // Catch: Exception -> L14 Throwable -> L19
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L19
        this.s = null;
        com.ycloud.toolbox.log.c.l("MediaSnapshotSession", "[tracer] MediaSnapshotSession release end !!");
        return;
    L14:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("MediaSnapshotSession", "Exception: " + e.getMessage());     // Catch: Throwable -> L19
        goto L16
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void setInputAudioFormat(MediaFormat r1) {
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void setInputVideoFormat(MediaFormat r1) {
    }

    @Override // com.ycloud.mediaprocess.d
    public void setMediaListener(com.ycloud.api.process.b r2) {
        this.s = new AtomicReference(r2);
    }

    @Override // com.ycloud.mediaprocess.d
    public void setPath(String r1, String r2) {
        this.i = r1;
        this.j = r2;
    }
}
