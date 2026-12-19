package com.ycloud.mediaprocess;

import android.content.Context;
import android.text.TextUtils;
import com.ycloud.mediarecord.MediaBase;
import com.ycloud.mediarecord.MediaNative;
import com.ycloud.mediarecord.VideoGpuFilter;
import com.ycloud.mediarecord.utils.MediaUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class j extends MediaBase {
    public static final String t = "j";
    public boolean a;
    private k b;
    private long c;
    private int d;
    private int f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private Context m;
    private VideoGpuFilter n;
    private com.ycloud.gpuimagefilter.filter.f o;
    private int p;
    private int q;
    private int r;
    private boolean s;

    class a implements Runnable {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.g(this.a);
        }
    }

    class b implements com.ycloud.api.process.b {
        final /* synthetic */ j a;

        b(j r1) {
            this.a = r1;
        }

        @Override // com.ycloud.api.process.b
        public void a() {
        }

        @Override // com.ycloud.api.process.b
        public void b(int r1, String r2) {
        }

        @Override // com.ycloud.api.process.b
        public void onError(int r4, String r5) {
            if (j.h(this.a) == null) goto L6;
            j.i(this.a).onError(1, "audioToWav error," + r5 + ", ffmpeg:" + MediaNative.mediaIsFFmpegRunningNative());
            return;
        }

        @Override // com.ycloud.api.process.b
        public void onProgress(float r1) {
        }
    }

    static {
    }

    public j(Context r23, String r24, String r25, k r26, String r27) {
        this.p = com.ycloud.common.d.d().e().t;
        this.q = 0;
        this.r = 0;
        this.s = false;
        this.m = r23;
        this.i = r24;
        this.g = r25;
        this.h = r25;
        this.b = r26;
        setExcuteCmdId(8);
        this.j = com.ycloud.toolbox.file.a.k(r23) + File.separator;
        this.o = new com.ycloud.gpuimagefilter.filter.f();
        com.ycloud.api.process.d r2 = MediaUtils.getMediaInfo(r24);
        if (r2 == null) goto L30;
        setTotalFrame(r2.m);
        com.ycloud.a.c().g((int) r2.l);
        float r1 = r2.l;
        if (((int) r1) >= 25) goto L7;
    L8:
        this.a = true;
    L9:
        double r4 = r2.n;
        List<com.ycloud.api.common.h> r3 = null;
        if (r4 != 90.0d) goto L12;
    L22:
        int r5 = r2.k;
        int r6 = r2.j;
        Context r7 = this.m;
        int r19 = this.o.b();
        if (r26 == null) goto L25;
        r3 = r26.d();
    L25:
        VideoGpuFilter r8 = new VideoGpuFilter(r5, r6, r7, r19, r3, r27);
    L26:
        this.n = r8;
        if (r26 == null) goto L29;
        this.n.setBgmMusicRhythmInfo(r26.b, r26.c);
    L29:
        setVideoGpuFilter(this.n);
    L31:
        com.ycloud.toolbox.log.c.j(this, "VideoExportInternal end!");
        return;
    L12:
        if (r4 == (-270.0d)) goto L22;
        if (r4 == (-90.0d)) goto L22;
        if (r4 == 270.0d) goto L22;
        int r10 = r2.j;
        int r11 = r2.k;
        Context r12 = this.m;
        int r13 = this.o.b();
        if (r26 == null) goto L21;
        r3 = r26.d();
    L21:
        r8 = new VideoGpuFilter(r10, r11, r12, r13, r3, r27);
        goto L26
    L7:
        if (((int) r1) <= 60) goto L9;
    L30:
        com.ycloud.toolbox.log.c.d(t, "mediaInfo is null sourcePath:" + r24);
        goto L31
    }

    static /* synthetic */ boolean g(j r0) {
        return r0.m();
    }

    static /* synthetic */ com.ycloud.api.process.b h(j r0) {
        return r0.mMediaListener;
    }

    static /* synthetic */ com.ycloud.api.process.b i(j r0) {
        return r0.mMediaListener;
    }

    private static void j(StringBuilder r9, k r10) {
        if (r10.d() == null) goto L31;
        int r0 = 0;
        int r1 = 0;
    L5:
        int r4 = 1;
        if (r1 >= r10.d().size()) goto L17;
        if (r1 != 0) goto L11;
        StringBuilder r5 = new StringBuilder();
        r5.append("[");
        r5.append(r1);
        String r2 = ":v]setpts=PTS-STARTPTS[v";
    L10:
        r5.append(r2);
        r5.append(r1);
        r5.append("];");
        r9.append(r5.toString());
        r1 = r1 + 1;
        goto L5
    L11:
        float r6 = 0.0f;
    L12:
        if (r4 > r1) goto L14;
        r6 = (r6 + r10.d().get(r4 - 1).b) - r10.d().get(r4).c;
        r4 = r4 + 1;
        goto L12
    L14:
        r5 = new StringBuilder();
        r5.append("[");
        r5.append(r1);
        r5.append(":v]setpts=PTS-STARTPTS+");
        r5.append(r6);
        r2 = "/TB[v";
    L17:
        if (r0 >= r10.d().size()) goto L38;
        r9.append("[v" + r0 + "]");
        String r3 = ",";
        if (r0 != 1) goto L24;
        r9.append("overlay,format=yuv420p");
        if (r0 >= (r10.d().size() - 1)) goto L23;
        r3 = "[ov0];";
    L23:
        r9.append(r3);
    L30:
        r0 = r0 + 1;
        goto L17
    L24:
        if (r0 <= 1) goto L30;
        if (r0 == (r10.d().size() - 1)) goto L30;
        StringBuilder r7 = new StringBuilder();
        r7.append("[ov");
        r7.append(r0 - 2);
        r7.append("]");
        r9.append(r7.toString());
        r9.append("overlay,format=yuv420p");
        if (r0 >= (r10.d().size() - 1)) goto L23;
        StringBuilder r8 = new StringBuilder();
        r8.append("[ov");
        r8.append(r0 - 1);
        r8.append("];");
        r3 = r8.toString();
        goto L23
    L38:
        return;
    }

    private boolean k(String r3, String r4, double r5) {
        c r0 = new c();
        r0.setMediaListener(new b(this));
        r0.setPath(r3, r4);
        r0.h(0.0d, r5);
        return r0.g();
    }

    private boolean l(int r5, int r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("ffmpeg -y ");
        r0.append("-i " + this.h + " ");
        r0.append("-vf scale=" + r5 + ":" + r6 + " ");
        r0.append("-c:v libx264 ");
        r0.append(this.g);
        return executeCmd(r0.toString());
    }

    private boolean m() {
        com.ycloud.api.process.b r0 = this.mMediaListener;
        if (this.s == false) goto L7;
        setMediaListener(null);
        int r1 = this.g.lastIndexOf("/");
        if (r1 < 0) goto L7;
        this.h = this.g.substring(0, r1);
        this.h += "/tempOutput.mp4";
    L7:
        boolean r2 = o();
        if (this.s == false) goto L10;
        setVideoGpuFilter(null);
        setMediaListener(r0);
        l(this.q, this.r);
        com.ycloud.toolbox.file.a.h(this.h);
    L10:
        this.s = false;
        return r2;
    }

    private boolean o() {
        if (com.ycloud.toolbox.file.a.a(this.h) == true) goto L8;
        com.ycloud.toolbox.log.c.d(t, "outputPath file dir not exist:" + this.h);
        com.ycloud.api.process.b r0 = this.mMediaListener;
        if (r0 == null) goto L7;
        r0.onError(-1, "outputPath file dir not exist:" + this.h);
    L7:
        return false;
    L8:
        com.ycloud.toolbox.file.a.g(this.h);
        com.ycloud.api.process.d r1 = MediaUtils.getMediaInfo(this.i);
        if (r1 != null) goto L14;
        com.ycloud.toolbox.log.c.e(t, "filterVideoExport media probe return null, mInputPath:" + this.i);
        com.ycloud.api.process.b r2 = this.mMediaListener;
        if (r2 == null) goto L13;
        r2.onError(1, "media probe returns null:" + this.i + ", ffmpeg:" + MediaNative.mediaIsFFmpegRunningNative());
    L13:
        return false;
    L14:
        r(r1);
        k r3 = this.b;
        if (r3 != null) goto L17;
    L22:
        String r4 = "ffmpeg -y -i \"" + this.i + "\" ";
    L23:
        k r5 = this.b;
        if (r5 != null) goto L26;
    L28:
        com.ycloud.a.c().f(new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss").format(new Date(System.currentTimeMillis())));
        StringBuilder r6 = new StringBuilder();
        r6.append(" -movflags faststart");
        k r7 = this.b;
        if (r7 != null) goto L31;
    L33:
        r6.append(" -strict -2 -vcodec libx264 -c:a libfdk_aac -ar 44100 -profile:v high");
        if (this.f <= 0) goto L36;
        r6.append(" -g " + this.f);
    L36:
        r6.append(" -maxrate " + this.c);
        r6.append(" -bufsize " + this.l);
        r6.append(" -crf " + this.d);
        r6.append(" -preset " + this.k);
        String r8 = (com.ycloud.a.c().b() + "[ffmpeg_export]") + "[sdkend]";
        com.ycloud.a.c().d();
        if (r8 == null) goto L39;
        r6.append(" -metadata comment=" + r8);
    L39:
        r6.append(" -max_muxing_queue_size 9999");
        if (this.a == false) goto L42;
        r6.append(" -r " + this.p);
    L42:
        r6.append(" \"" + this.h + "\"");
        String r9 = r6.toString();
        k r10 = this.b;
        if (r10 != null) goto L45;
        StringBuilder r11 = new StringBuilder();
    L55:
        r11.append(r4);
        r11.append(r9);
        String r12 = r11.toString();
    L57:
        return executeCmd(r12);
    L45:
        if (TextUtils.isEmpty(r10.a()) == true) goto L47;
        r9 = " -map 1:a -map 0:v " + r9;
    L50:
        String r13 = q();
        if (r13 == null) goto L53;
        r12 = r4 + r13 + r9;
        goto L57
    L53:
        r11 = new StringBuilder();
        goto L55
    L47:
        int r14 = (int) (this.b.e() * 100.0f);
        if (r14 == 100) goto L50;
        r4 = r4 + " -vol " + r14;
        goto L50
    L31:
        if (r7.f() == false) goto L33;
        r6.append(" -an");
        goto L33
    L26:
        if (TextUtils.isEmpty(r5.a()) == true) goto L28;
        r4 = r4 + "-i \"" + this.b.a() + "\" ";
        goto L28
    L17:
        if (r3.d() == null) goto L22;
        Iterator<com.ycloud.api.common.h> r15 = this.b.d().iterator();
        r4 = "ffmpeg -y ";
    L20:
        if (r15.hasNext() == false) goto L23;
        r4 = r4 + "-i \"" + r15.next().a + "\" ";
        goto L20
    }

    private String q() {
        StringBuilder r0 = new StringBuilder();
        j(r0, this.b);
        String r1 = r0.toString();
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return null;
    L6:
        int r2 = r1.lastIndexOf(",");
        if ((-1) == r2) goto L10;
        r1 = r1.substring(0, r2);
    L10:
        return " -filter_complex \"" + r1 + "\" ";
    }

    private void r(com.ycloud.api.process.d r17) {
        String r2 = this.j + "pureAudio.wav";
        k r3 = this.b;
        if (r3 == null) goto L5;
        String r4 = r3.a();
        String r5 = this.b.b();
        String r7 = r4;
    L6:
        if (r7 != null) goto L9;
        if (r5 != null) goto L9;
        return;
    L9:
        boolean r6 = false;
        if (r7 == null) goto L12;
        int r8 = 1;
    L13:
        if (r5 == null) goto L16;
        r8 = r8 + 1;
    L16:
        if (r17.p != null) goto L18;
        String r10 = null;
    L23:
        this.b.j(null);
        String r9 = this.j + "transcodeAudio.wav";
        if (r8 <= 1) goto L40;
        com.ycloud.mediaprocess.a r11 = new com.ycloud.mediaprocess.a();
        String r12 = this.j + "mixAudio.wav";
        r11.l(r12);
        if (r10 == null) goto L28;
        r11.h(r10, 0.0d, 0.0d, this.b.d * 2.0f);
    L29:
        if (r7 == null) goto L32;
        r11.h(r7, 0.0d, 0.0d, this.b.e);
    L32:
        if (r5 == null) goto L35;
        r11.h(r5, 0.0d, 0.0d, 1.0f);
    L35:
        if (r11.i() == true) goto L37;
        com.ycloud.toolbox.log.c.e(t, "AudioMixInternal fail!");
        return;
    L37:
        if (r6 == false) goto L39;
        k(r12, r9, r17.o);
    L45:
        this.b.j(r9);
        return;
    L39:
        this.b.j(r12);
        return;
    L28:
        r6 = true;
        goto L29
    L40:
        if (r7 == null) goto L42;
        r6 = k(r7, r9, r17.o);
    L42:
        if (r5 == null) goto L44;
        r6 = k(r5, r9, r17.o);
    L44:
        if (r6 == true) goto L45;
        return;
    L18:
        if (new com.ycloud.mediaprocess.b().h(this.i, r2) == false) goto L20;
        r8 = r8 + 1;
    L21:
        r10 = r2;
        goto L23
    L20:
        r2 = null;
        goto L21
    L12:
        r8 = 0;
        goto L13
    L5:
        r5 = null;
        r7 = null;
        goto L6
    }

    public void n() {
        com.ycloud.toolbox.thread.a.a(t).execute(new a(this));
    }

    public com.ycloud.gpuimagefilter.filter.f p() {
        return this.o;
    }

    @Override // com.ycloud.mediarecord.MediaBase
    public void release() {
        super.release();
        this.o = null;
    }

    public void s(String r2, int r3) {
        if (this.n == null) goto L9;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.isEmpty() == true) goto L11;
        this.n.setBgmMusicRhythmInfo(r2, r3);
        return;
    L11:
        return;
    }

    public void t(String r1) {
        this.l = r1;
    }

    public void u(int r2) {
        com.ycloud.a.c().e(r2);
        this.d = r2;
    }

    public void v(int r1) {
        this.f = r1;
    }

    public void w(int r3) {
        this.c = r3;
    }

    public void x(com.ycloud.api.videorecord.d r2) {
        VideoGpuFilter r0 = this.n;
        if (r0 == null) goto L6;
        r0.setMediaInfoRequireListener(r2);
        return;
    }

    public void y(String r2) {
        this.k = r2;
        com.ycloud.a.c().h(this.k);
    }
}
