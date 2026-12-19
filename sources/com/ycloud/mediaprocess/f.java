package com.ycloud.mediaprocess;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Looper;
import com.ycloud.api.common.SampleType;
import com.ycloud.gpuimagefilter.filter.q;
import com.ycloud.mediacodec.MeidacodecConfig;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediacodec.engine.InterLeaveSyncer;
import com.ycloud.mediafilters.AbstractInputFilter;
import com.ycloud.mediafilters.AbstractYYMediaFilter;
import com.ycloud.mediafilters.AudioFileMixer;
import com.ycloud.mediafilters.AudioFilterContext;
import com.ycloud.mediafilters.IMediaSession;
import com.ycloud.mediafilters.MP4InputFilter;
import com.ycloud.mediafilters.MediaBufferQueue;
import com.ycloud.mediafilters.MediaFilterContext;
import com.ycloud.mediafilters.MediaFormatAdapterFilter;
import com.ycloud.mediafilters.MediaMuxerFilter;
import com.ycloud.mediafilters.MemInputFilter;
import com.ycloud.mediafilters.RawMp4Dumper;
import com.ycloud.mediafilters.TimeEffectFilter;
import com.ycloud.mediafilters.VideoDecoderGroupFilter;
import com.ycloud.mediafilters.VideoEncoderGroupFilter;
import com.ycloud.mediafilters.VideoEndPointFilter;
import com.ycloud.mediafilters.YYMediaFilterListener;
import com.ycloud.mediarecord.RecordConfig;
import com.ycloud.mediarecord.utils.MediaUtils;
import com.ycloud.svplayer.MediaExtractor;
import com.ycloud.svplayer.MediaExtractorCompositor;
import com.ycloud.svplayer.UriSourceCompositor;
import com.ycloud.ymrmodel.YYMediaSample;
import com.ycloud.ymrmodel.YYMediaSampleAlloc;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class f implements IMediaSession, YYMediaFilterListener {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f866J = "f";
    private String A;
    private Object B;
    private UriSourceCompositor C;
    private MediaExtractor D;
    private int E;
    private boolean F;
    private boolean G;
    private YYMediaSampleAlloc H;
    private com.ycloud.mediaprocess.i I;
    protected Context a;
    private com.ycloud.gpuimagefilter.filter.f b;
    private q c;
    VideoEncoderGroupFilter d;
    VideoDecoderGroupFilter f;
    VideoEndPointFilter g;
    MediaFilterContext h;
    AudioFilterContext i;
    MediaMuxerFilter j;
    AbstractInputFilter k;
    MediaBufferQueue<YYMediaSample> l;
    AudioFileMixer m;
    MediaFormatAdapterFilter n;
    TimeEffectFilter o;
    protected RecordConfig p;
    InterLeaveSyncer q;
    private long r;
    private int s;
    private String t;
    private AtomicBoolean u;
    private AtomicBoolean v;
    private AtomicBoolean w;
    protected AtomicReference<com.ycloud.api.process.b> x;
    boolean y;
    private long z;

    class a implements Runnable {
        final /* synthetic */ com.ycloud.api.process.b a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ f d;

        a(f r1, com.ycloud.api.process.b r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onError(this.b, this.c);
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ f b;

        b(f r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.m == null) goto L16;
            com.ycloud.common.d.d().e();
            if (com.ycloud.api.config.h.L == true) goto L7;
        L14:
            this.b.m.mix();
            return;
        L7:
            if (f.a(this.b) == null) goto L14;
            if (f.a(this.b).getCompositorSize() <= 1) goto L14;
            f r0 = this.b;
            r0.m.setDuration((r0.j() / 1000.0d) / 1000.0d);
            String r1 = this.a + "pureAudio.wav";
            boolean r2 = f.a(this.b).exportAudio(r1);
            com.ycloud.api.process.d r3 = MediaUtils.getMediaInfo(r1);
            if (r3 == null) goto L14;
            if (r2 == false) goto L14;
            this.b.m.setDuration(r3.q);
            this.b.m.setPureAudioPath(r1);
            goto L14
        }
    }

    class c implements Runnable {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ycloud.toolbox.gles.utils.d.a("MediaExportSession.startExport begin");
            f r0 = this.a;
            f.b(r0, r0.h.getVideoEncoderConfig());
            this.a.j.init();
            this.a.d.init();
            f r1 = this.a;
            if (r1.d.startEncode(r1.h.getVideoEncoderConfig()) == true) goto L7;
            com.ycloud.api.process.b r2 = this.a.x.get();
            if (r2 == null) goto L7;
            r2.onError(-9, "create video encoder failed.");
        L7:
            com.ycloud.toolbox.gles.utils.d.a("MediaExportSession.startExport end");
        }
    }

    class d implements Runnable {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ycloud.toolbox.gles.utils.d.a("MediaExportSession.stopEncode begin");
            this.a.d.stopEncode();
            com.ycloud.toolbox.gles.utils.d.a("MediaExportSession.stopEncode end");
        }
    }

    class e implements Runnable {
        final /* synthetic */ VideoEncoderConfig a;
        final /* synthetic */ f b;

        e(f r1, VideoEncoderConfig r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.encodeParameterEmpty();
            this.b.h.setVideoEncodeConfig(this.a);
            com.ycloud.toolbox.log.c.j(this, "setEncoderConfig:" + this.a.toString());
        }
    }

    /* JADX INFO: renamed from: com.ycloud.mediaprocess.f$f, reason: collision with other inner class name */
    class RunnableC0713f implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ f b;

        RunnableC0713f(f r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.h.getVideoEncoderConfig().setBitRate(this.a);
        }
    }

    class g implements Runnable {
        final /* synthetic */ float a;
        final /* synthetic */ f b;

        g(f r1, float r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.h.getVideoEncoderConfig().setQuality(this.a);
        }
    }

    class h implements Runnable {
        final /* synthetic */ MediaFormat a;
        final /* synthetic */ f b;

        h(f r1, MediaFormat r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.c(this.b) == null) goto L6;
            com.ycloud.toolbox.gles.utils.d.a("MediaExportSession.setInputVideoFormat");
            f.c(this.b).X(this.a);
            f.c(this.b).Q();
            return;
        }
    }

    class i implements Runnable {
        final /* synthetic */ f a;

        i(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.c(this.a).destroy();
            com.ycloud.gpuimagefilter.filter.h.r().H(f.c(this.a), f.e(this.a).b());
            f.d(this.a, null);
            f.f(this.a, null);
        }
    }

    static {
    }

    public f(Context r9, String r10, String r11, String r12) {
        this.u = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
        this.w = new AtomicBoolean(false);
        this.x = new AtomicReference(null);
        this.y = false;
        this.z = 0;
        this.B = new Object();
        this.C = null;
        this.D = null;
        this.E = -1;
        this.H = null;
        this.I = null;
        com.ycloud.toolbox.log.c.j(this, "MediaExportSession begin, mp4file=" + r10 + " targeFile: " + r11);
        com.ycloud.gpuimagefilter.filter.h.r();
        this.p = new RecordConfig();
        this.H = new YYMediaSampleAlloc();
        this.a = r9;
        this.o = new TimeEffectFilter();
        this.i = new AudioFilterContext(this.H);
        MediaFilterContext r0 = new MediaFilterContext(r9, this.H);
        this.h = r0;
        r0.getMediaStats().n(System.currentTimeMillis());
        this.h.setRecordConfig(this.p);
        this.i.setRecordConfig(this.p);
        this.A = r11;
        this.p.setOutputPath(r11);
        InterLeaveSyncer r13 = new InterLeaveSyncer();
        this.q = r13;
        this.h.setInterLeaveSyncer(r13);
        this.i.setInterleaveSyncer(this.q);
        String r14 = f866J;
        com.ycloud.toolbox.log.c.l(r14, "GlobalConfig.getInstance().isStoreDataInMemory() " + com.ycloud.common.d.d().w());
        String r1 = com.ycloud.toolbox.file.a.k(r9) + File.separator;
        this.y = new File("/sdcard/dumpsodamp4.txt").exists();
        AudioFileMixer r2 = new AudioFileMixer(r1, this.i);
        this.m = r2;
        this.t = r10;
        r2.enableDumpRawMp4(this.y);
        this.b = new com.ycloud.gpuimagefilter.filter.f();
        this.c = new q(this.h, this.b.b(), this.h.getGLManager().getLooper(), this.h.getMediaStats(), r12);
        this.F = false;
        if (com.ycloud.common.d.d().w() == true) goto L13;
        MP4InputFilter r15 = new MP4InputFilter(r10, this.h);
        this.k = r15;
        r15.setMediaSession(this);
        com.ycloud.common.d.d().e();
        if (com.ycloud.api.config.h.L == true) goto L19;
    L14:
        this.d = new VideoEncoderGroupFilter(this.h, false);
        this.g = new VideoEndPointFilter(this.h);
        this.f = new VideoDecoderGroupFilter(this.h, this);
        MediaMuxerFilter r16 = new MediaMuxerFilter(this.h, false);
        this.j = r16;
        r16.setVideoAudioSync(false);
        this.j.setInterleaveSync(this.q);
        this.j.setSingleStreamOfEndMode(false);
        this.j.init();
        this.w.set(true);
        this.n = new MediaFormatAdapterFilter(this.h);
        AudioFileMixer r17 = this.m;
        if (r17 == null) goto L17;
        r17.setMediaMuxer(this.j);
    L17:
        this.n.setNAL3ValidNAL4(false);
        this.h.getGLManager().registerFilter(this.c);
        this.h.getGLManager().registerFilter(this.d);
        this.h.getGLManager().registerFilter(this.g);
        this.h.getGLManager().registerFilter(this.j);
        MediaBufferQueue<YYMediaSample> r18 = new MediaBufferQueue(5, 16, SampleType.VIDEO);
        this.l = r18;
        this.k.setVideoOutputQueue(r18);
        this.f.setInputBufferQueue(this.l);
        this.f.getOutputFilter().addDownStream(this.c);
        this.c.Y(this.d);
        this.d.getOutputFilter().addDownStream(this.n.addDownStream(this.o.addDownStream(this.j)));
        this.h.getGLManager().setMediaSession(this);
        this.i.getAudioManager().setMediaSession(this);
        MeidacodecConfig.loadConfig(this.a);
        this.k.setFilterListener(this);
        this.j.setFilterListener(this);
        this.f.setFilterListener(this);
        com.ycloud.mediaprocess.i r19 = new com.ycloud.mediaprocess.i();
        this.I = r19;
        this.h.mStateMonitor = r19;
        r19.setFilterListener(this);
        this.I.N(this.h);
        this.I.M(10);
        com.ycloud.toolbox.log.c.j(this, "[tracer] MediaExportSession end 2.8.2feature.====swdecoder===, phone model:" + com.ycloud.toolbox.sys.d.a());
        return;
    L19:
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L14
    L7:
        if (Looper.myLooper() != null) goto L9;
        Looper.prepare();     // Catch: IOException -> L11
        this.F = true;     // Catch: IOException -> L11
    L9:
        UriSourceCompositor r110 = new UriSourceCompositor(r9, Uri.parse(this.t), this.b.b());     // Catch: IOException -> L11
        this.C = r110;     // Catch: IOException -> L11
        MediaExtractor r20 = r110.getVideoExtractor();     // Catch: IOException -> L11
        this.D = r20;     // Catch: IOException -> L11
        ((MP4InputFilter) this.k).setExtractor(r20);     // Catch: IOException -> L11
        this.E = i(this.D, "video/");     // Catch: IOException -> L11
        ((MP4InputFilter) this.k).open_stream();     // Catch: IOException -> L11
        goto L14
    L13:
        com.ycloud.toolbox.log.c.l(r14, "use Mem Input filter ...");
        MemInputFilter r21 = new MemInputFilter(this.h);
        this.k = r21;
        r21.setMediaSession(this);
        goto L14
    }

    static /* synthetic */ UriSourceCompositor a(f r0) {
        return r0.C;
    }

    static /* synthetic */ void b(f r0, VideoEncoderConfig r1) {
        r0.y(r1);
    }

    static /* synthetic */ q c(f r0) {
        return r0.c;
    }

    static /* synthetic */ q d(f r0, q r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ com.ycloud.gpuimagefilter.filter.f e(f r0) {
        return r0.b;
    }

    static /* synthetic */ com.ycloud.gpuimagefilter.filter.f f(f r0, com.ycloud.gpuimagefilter.filter.f r1) {
        r0.b = r1;
        return r1;
    }

    private int i(MediaExtractor r6, String r7) {
        if (r6 != null) goto L5;
        return -1;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r6.getTrackCount()) goto L14;
        MediaFormat r2 = r6.getTrackFormat(r1);
        if (r2 == null) goto L13;
        com.ycloud.toolbox.log.c.l(f866J, r2.toString());
        if (r2.getString("mime").startsWith(r7) == false) goto L13;
        return r1;
    L13:
        r1 = r1 + 1;
        goto L7
    L14:
        return -1;
    }

    private void y(VideoEncoderConfig r4) {
        com.ycloud.a.c().h("yyveryfast");
        com.ycloud.a.c().g(r4.mFrameRate);
        com.ycloud.a.c().e((int) r4.mQuality);
        com.ycloud.a.c().i(r4.getEncodeWidth() + "x" + r4.getEncodeHeight());
        com.ycloud.a.c().f(new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss").format(new Date(System.currentTimeMillis())));
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void audioMgrCleanup() {
        if (this.v.get() == false) goto L6;
        com.ycloud.toolbox.log.c.l(f866J, "MediaExportSession audioMgrCleanup");
        return;
    }

    public void g() {
        l();
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void glMgrCleanup() {
        Object r0 = this.B;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.v.get() == false) goto L13;
        this.d = null;     // Catch: Throwable -> L15
        this.g = null;     // Catch: Throwable -> L15
        this.h = null;     // Catch: Throwable -> L15
        this.f = null;     // Catch: Throwable -> L15
        this.k = null;     // Catch: Throwable -> L15
        if (this.w.get() == false) goto L12;
        com.ycloud.toolbox.log.c.l(f866J, "glMgrCleanup set MediaMuxFilter null");     // Catch: Throwable -> L15
        MediaMuxerFilter r2 = this.j;     // Catch: Throwable -> L15
        if (r2 == null) goto L11;
        r2.deInit();     // Catch: Throwable -> L15
    L11:
        this.j = null;     // Catch: Throwable -> L15
        this.w.set(false);     // Catch: Throwable -> L15
    L12:
        this.a = null;     // Catch: Throwable -> L15
        com.ycloud.toolbox.log.c.l(f866J, "MediaExportSession glMgrCleanup");     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
    }

    public void h() {
        com.ycloud.api.process.b r0 = this.x.get();
        if (r0 == null) goto L6;
        r0.b(0, "input file decode change:" + this.t);
        return;
    }

    protected long j() {
        com.ycloud.common.d.d().e();
        if (com.ycloud.api.config.h.L == false) goto L18;
        if (this.D == null) goto L18;
        UriSourceCompositor r0 = this.C;
        if (r0 == null) goto L18;
        if (r0.getCompositorSize() == (-1)) goto L18;
        MediaFormat r1 = this.D.getTrackFormat(this.E);
        if (r1 != null) goto L14;
        return 0;
    L14:
        if (r1.containsKey("durationUs") == true) goto L16;
        return 0;
    L16:
        return r1.getLong("durationUs");
    L18:
        return this.r;
    }

    public com.ycloud.gpuimagefilter.filter.f k() {
        return this.b;
    }

    public void l() {
        if (this.v.getAndSet(true) == false) goto L6;
        com.ycloud.toolbox.log.c.j(this, "[tracer] release already!!");
        return;
    L6:
        com.ycloud.mediaprocess.i r0 = this.I;
        if (r0 == null) goto L9;
        r0.stop();
    L9:
        this.I = null;
        com.ycloud.api.config.i.d().i(this.G);
        UriSourceCompositor r1 = this.C;
        if (r1 == null) goto L12;
        r1.destroy();
        this.C = null;
    L12:
        com.ycloud.toolbox.log.c.j(this, "[tracer] export release begin");
        x();
        com.ycloud.toolbox.log.c.j(this, "[tracer] export stop");
        Object r2 = this.B;
        monitor-enter(r2);
        MediaFilterContext r3 = this.h;     // Catch: Throwable -> L25
        if (r3 == null) goto L17;
        r3.getGLManager().post(new i(this));     // Catch: Throwable -> L25
        this.h.getGLManager().quit();     // Catch: Throwable -> L25
    L17:
        monitor-exit(r2);     // Catch: Throwable -> L25
        AudioFileMixer r4 = this.m;
        if (r4 == null) goto L21;
        r4.stop();
    L21:
        this.i.getAudioManager().quit();
        this.i = null;
        com.ycloud.toolbox.log.c.j(this, "[tracer] export audio quit");
        this.p.setRecordListener(null);
        this.p.setAudioRecordListener(null);
        this.p = null;
        com.ycloud.toolbox.log.c.j(this, "[tracer] MediaExportSession release end !!");
        MeidacodecConfig.unLoadConfig();
        MediaBufferQueue<YYMediaSample> r5 = this.l;
        if (r5 == null) goto L30;
        r5.clear();
        this.l = null;
        return;
    L30:
        return;
    L25:
        th = move-exception;
        throw th;
    }

    public void m() {
        AbstractInputFilter r0 = this.k;
        if (r0 == null) goto L6;
        r0.videoSeekTo(0);
        return;
    }

    public void n(String r2, float r3) {
        AudioFileMixer r0 = this.m;
        if (r0 == null) goto L6;
        r0.setBgmMusicPath(r2, r3);
        return;
    }

    public void o(String r2, int r3) {
        this.c.P(r2, r3);
    }

    @Override // com.ycloud.mediafilters.YYMediaFilterListener
    public void onFilterDeInit(AbstractYYMediaFilter r1) {
    }

    @Override // com.ycloud.mediafilters.YYMediaFilterListener
    public void onFilterEndOfStream(AbstractYYMediaFilter r5) {
        if ((r5 instanceof MediaMuxerFilter) == false) goto L10;
        this.h.getMediaStats().o(System.currentTimeMillis());
        this.h.getMediaStats().h();
        com.ycloud.toolbox.log.c.j(this, "MediaExportSession finished!!! Cost Time : " + (System.currentTimeMillis() - this.z));
        com.ycloud.api.process.b r6 = this.x.get();
        if (this.y == false) goto L7;
        new RawMp4Dumper().exportAVFromMemToMp4("/sdcard/raw.mp4");
        com.ycloud.toolbox.file.a.e(this.p.getRecordFilePath(), "/sdcard/soda.mp4");
    L7:
        if (r6 == null) goto L11;
        r6.a();
        return;
    L11:
        return;
    }

    @Override // com.ycloud.mediafilters.YYMediaFilterListener
    public void onFilterError(AbstractYYMediaFilter r4, int r5, String r6) {
        com.ycloud.toolbox.log.c.j(this, "onFilterError:" + r5 + " " + r6);
        com.ycloud.api.process.b r0 = this.x.get();
        if (r0 == null) goto L11;
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(new a(this, r0, r5, r6), "\u200bcom.ycloud.mediaprocess.MediaExportSession", "com.ycloud.mediaprocess.MediaExportSession#onFilterError"), "\u200bcom.ycloud.mediaprocess.MediaExportSession").start();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(f866J, "Exception: " + e.getMessage());
        return;
    }

    @Override // com.ycloud.mediafilters.YYMediaFilterListener
    public void onFilterInit(AbstractYYMediaFilter r1) {
    }

    @Override // com.ycloud.mediafilters.YYMediaFilterListener
    public void onFilterProcessMediaSample(AbstractYYMediaFilter r7, SampleType r8, long r9) {
        if (this.r != 0) goto L5;
        return;
    L5:
        if (r8 != SampleType.VIDEO) goto L22;
        long r0 = j();
        if ((r7 instanceof MediaMuxerFilter) == false) goto L20;
        int r10 = this.s;
        this.s = r10 + 1;
        if ((r10 % 30) == 0) goto L12;
        return;
    L12:
        float r11 = (((r9 * 1000.0f) * 100.0f) / r0) / 90.0f;
        if (r11 < 1.0d) goto L15;
        r11 = 1.0f;
    L15:
        com.ycloud.toolbox.log.c.j(this, "========================percent:" + r11 + " ptsMs:" + r9 + " duration:" + r0);
        com.ycloud.api.process.b r12 = this.x.get();
        if (r12 == null) goto L21;
        r12.onProgress(r11);
        return;
    L21:
        return;
    L20:
        return;
    }

    public void p(String r2) {
        AudioFileMixer r0 = this.m;
        if (r0 == null) goto L6;
        r0.setMagicAudioPath(r2);
        return;
    }

    public void q(int r4) {
        Object r0 = this.B;
        monitor-enter(r0);
        MediaFilterContext r1 = this.h;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.getGLManager().post(new RunnableC0713f(this, r4));     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void r(com.ycloud.api.videorecord.d r2) {
        q r0 = this.c;
        if (r0 == null) goto L6;
        r0.N(r2);
        return;
    }

    public void s(com.ycloud.api.process.b r2) {
        this.x = new AtomicReference(r2);
        this.k.setMediaListener(r2);
        MediaMuxerFilter r0 = this.j;
        if (r0 == null) goto L5;
        r0.setMediaListener(r2);
    L5:
        VideoDecoderGroupFilter r1 = this.f;
        if (r1 == null) goto L8;
        r1.setMediaListener(r2);
    L8:
        AudioFileMixer r3 = this.m;
        if (r3 == null) goto L12;
        r3.setMediaListener(r2);
        return;
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    public void setInputAudioFormat(MediaFormat r1) {
    }

    @Override // com.ycloud.mediafilters.IMediaSession
    @TargetApi(16)
    public void setInputVideoFormat(MediaFormat r4) {
        if (r4 != null) goto L4;
    L6:
        if (r4 == null) goto L17;
        Object r0 = this.B;
        monitor-enter(r0);
        MediaFilterContext r1 = this.h;     // Catch: Throwable -> L14
        if (r1 == null) goto L12;
        r1.getGLManager().post(new h(this, r4));     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    L17:
        return;
    L4:
        if (r4.containsKey("durationUs") == false) goto L6;
        this.r = r4.getLong("durationUs");
        goto L6
    }

    public void t(VideoEncoderConfig r4) {
        Object r0 = this.B;
        monitor-enter(r0);
        MediaFilterContext r1 = this.h;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.getGLManager().post(new e(this, r4));     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void u(float r4) {
        Object r0 = this.B;
        monitor-enter(r0);
        MediaFilterContext r1 = this.h;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.getGLManager().post(new g(this, r4));     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void v(float r2) {
        AudioFileMixer r0 = this.m;
        if (r0 == null) goto L6;
        r0.setVideoVolume(r2);
        return;
    }

    public void w() {
        if (com.ycloud.toolbox.file.a.a(this.A) == true) goto L9;
        com.ycloud.toolbox.log.c.d(f866J, "outputPath file dir not exist:" + this.A);
        com.ycloud.api.process.b r0 = this.x.get();
        if (r0 == null) goto L66;
        r0.onError(-1, "outputPath file dir not exist:" + this.A);
        return;
    L66:
        return;
    L9:
        if (this.v.get() == false) goto L12;
        com.ycloud.toolbox.log.c.j(this, "MediaExportSession is released");
        return;
    L12:
        com.ycloud.mediaprocess.i r1 = this.I;
        if (r1 == null) goto L15;
        r1.start();
    L15:
        this.z = System.currentTimeMillis();
        this.o.init();
        this.n.init();
        String r2 = com.ycloud.toolbox.file.a.k(this.a) + File.separator;
        String r7 = null;
        if (com.ycloud.common.d.d().w() == false) goto L22;
        String r3 = r2 + "pureAudio.mp4";
        if (com.ycloud.datamanager.a.n().d(r3) != (-1)) goto L21;
        r3 = null;
    L21:
        double r4 = com.ycloud.datamanager.b.q().i() / 1000000.0d;
        boolean r8 = false;
    L23:
        com.ycloud.common.d.d().e();
        if (com.ycloud.api.config.h.L == false) goto L33;
        UriSourceCompositor r9 = this.C;
        if (r9 == null) goto L33;
        if (r9.getCompositorSize() <= 1) goto L33;
        this.G = com.ycloud.api.config.i.d().b();
        Point r10 = ((MediaExtractorCompositor) this.D).getClipSize();
        if (r10 == null) goto L32;
        this.c.a0(r10.x, r10.y);
    L32:
        com.ycloud.api.config.i.d().i(false);
    L33:
        if (r3 != null) goto L42;
        com.ycloud.common.d.d().e();
        if (com.ycloud.api.config.h.L == false) goto L55;
        UriSourceCompositor r5 = this.C;
        if (r5 == null) goto L55;
        if (r5.getCompositorSize() == (-1)) goto L42;
        if (this.C.getCompositorSize() == 1) goto L42;
    L55:
        this.m.setDuration(r4);
        this.m.setPureAudioPath(r7);
        com.ycloud.toolbox.log.c.j(this, "MediaExportSession.startExport");
        this.i.getAudioManager().post(new b(this, r2));
        Object r6 = this.B;
        monitor-enter(r6);
        this.h.getGLManager().post(new c(this));     // Catch: Throwable -> L61
        monitor-exit(r6);     // Catch: Throwable -> L61
        this.k.start();
        return;
    L61:
        th = move-exception;
        throw th;
    L42:
        com.ycloud.api.process.d r11 = MediaUtils.getMediaInfo(r3);
        if (r11 == null) goto L55;
        if (r11.p == null) goto L52;
        String r12 = r2 + "pureAudio.wav";
        if (new com.ycloud.mediaprocess.b().h(r3, r12) == true) goto L51;
        com.ycloud.toolbox.log.c.e(f866J, "extract audio track from video failed! video path: " + r3);
        com.ycloud.api.process.b r13 = this.x.get();
        if (r13 == null) goto L52;
        r13.onError(-12, "extract audio track from video failed!");
        goto L52
    L51:
        r7 = r12;
    L52:
        if (r8 == false) goto L54;
        r4 = r11.o;
        goto L55
    L54:
        r4 = r11.q;
        goto L55
    L22:
        r8 = true;
        r3 = this.t;
        r4 = 0.0d;
        goto L23
    }

    public void x() {
        this.k.stop();
        this.f.stopDecode();
        this.c.stop();
        com.ycloud.api.config.i.d().i(this.G);
        Object r0 = this.B;
        monitor-enter(r0);
        MediaFilterContext r1 = this.h;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.getGLManager().post(new d(this));     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
