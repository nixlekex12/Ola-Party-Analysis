package com.ycloud.api.process;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaFormat;
import com.ycloud.api.config.h;
import com.ycloud.api.config.i;
import com.ycloud.gpuimagefilter.param.x;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.mediafilters.MemInputFilter;
import com.ycloud.mediaprocess.j;
import com.ycloud.mediaprocess.k;
import com.ycloud.mediarecord.utils.MediaUtils;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private static final String n = "f";
    boolean a;
    private j b;
    private com.ycloud.mediaprocess.f c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;
    private VideoEncoderConfig h;
    private Context i;
    private String j;
    private boolean k;
    private String l;
    private b m;

    static {
        com.ycloud.api.common.g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(n, "load so fail");
        e.printStackTrace();
        if (e.getMessage() != null) goto L9;
        return;
    L9:
        if (e.getMessage().isEmpty() == false) goto L11;
        return;
    L11:
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L18;
        com.ycloud.api.common.g.e(true);
        return;
    }

    @TargetApi(16)
    public f(Context r9, String r10, String r11, k r12, boolean r13) {
        this(r9, r10, r11, r12, r13, false, "");
    }

    @TargetApi(16)
    public f(Context r9, String r10, String r11, k r12, boolean r13, boolean r14, String r15) {
        this.a = true;
        this.d = 540;
        this.e = 960;
        this.k = true;
        if (com.ycloud.api.common.g.f() == false) goto L5;
        return;
    L5:
        b();
        if (this.a == false) goto L60;
        if (r14 == true) goto L60;
        int r0 = com.ycloud.common.d.d().e().t;
        boolean r1 = com.ycloud.toolbox.file.a.d(r10);
        if (r1 == false) goto L14;
        d r2 = MediaUtils.getMediaInfo(r10);
        if (r2 == null) goto L14;
        r0 = (int) (r2.l + 0.5f);
    L14:
        this.k = r1;
        this.c = new com.ycloud.mediaprocess.f(r9, r10, r11, r15);
        VideoEncoderConfig r16 = new VideoEncoderConfig();
        if (com.ycloud.datamanager.b.q().k() == com.ycloud.common.d.d().e().t) goto L17;
        r0 = com.ycloud.datamanager.b.q().k();
    L17:
        com.ycloud.common.d r3 = com.ycloud.common.d.d();
        if (r13 == false) goto L20;
        r3.e();
        r16.setBitRate(h.E);
        r16.setFrameRate(r0);
        com.ycloud.common.d.d().e();
        int r4 = h.G;
    L21:
        r16.setGopSize(r4);
        int r5 = 0;
        r16.setIFrameMode(false);
        r16.setVideoEncoderType(VideoEncoderType.SOFT_ENCODER_X264);
        if (com.ycloud.common.d.d().w() == false) goto L44;
        MediaFormat r6 = com.ycloud.datamanager.b.q().p();
        if (r6 != null) goto L26;
    L55:
        com.ycloud.toolbox.log.c.j(this, "[VideoExport] video size: width-" + this.d + " height-" + this.e + " EncodeWidth - " + r16.getEncodeWidth() + " EncodeHeight - " + r16.getEncodeHeight());
        this.c.t(r16);
        if (r12 == null) goto L58;
        this.c.v(r12.d);
        this.c.n(r12.a(), r12.e);
        this.c.p(r12.b());
        this.c.o(r12.b, r12.c);
    L58:
        this.h = r16;
    L70:
        this.f = r13;
        this.g = r14;
        this.i = r9;
        this.j = r10;
        this.l = r11;
        return;
    L26:
        if (r6.containsKey("width") == false) goto L29;
        this.d = r6.getInteger("width");
    L29:
        if (r6.containsKey("height") == false) goto L32;
        this.e = r6.getInteger("height");
    L32:
        if (r6.containsKey("width") == false) goto L55;
        if (r6.containsKey("height") == false) goto L55;
        int r7 = this.d;
        if ((r7 % 16) != 0) goto L38;
        int r8 = 0;
    L39:
        int r17 = r7 + r8;
        this.d = r17;
        int r18 = this.e;
        if ((r18 % 16) == 0) goto L43;
        r5 = 16 - (r18 % 16);
    L43:
        int r19 = r18 + r5;
        this.e = r19;
        r16.setEncodeSize(r17, r19);
        goto L55
    L38:
        r8 = 16 - (r7 % 16);
        goto L39
    L44:
        d r20 = e.a(r10, false);
        if (r20 == null) goto L55;
        int r21 = r20.j;
        this.d = r21;
        int r22 = r20.k;
        this.e = r22;
        if ((r21 % 16) != 0) goto L49;
        int r23 = 0;
    L50:
        int r24 = r21 + r23;
        this.d = r24;
        if ((r22 % 16) == 0) goto L54;
        r5 = 16 - (r22 % 16);
    L54:
        int r25 = r22 + r5;
        this.e = r25;
        r16.setEncodeSize(r24, r25);
        goto L55
    L49:
        r23 = 16 - (r21 % 16);
        goto L50
    L20:
        r16.setBitRate(r3.e().p);
        r16.setFrameRate(r0);
        r4 = com.ycloud.common.d.d().e().u;
    L60:
        if (com.ycloud.common.d.d().w() == false) goto L63;
        if (r14 == true) goto L63;
        new MemInputFilter(null).exportAVFromMemToMp4(r10);
    L63:
        j r26 = new j(r9, r10, r11, r12, r15);
        this.b = r26;
        com.ycloud.common.d r110 = com.ycloud.common.d.d();
        if (r13 == false) goto L66;
        r110.e();
        r26.w(h.E);
        j r111 = this.b;
        com.ycloud.common.d.d().e();
        r111.u(h.F);
        this.b.y(com.ycloud.common.d.d().e().z);
        j r112 = this.b;
        com.ycloud.common.d.d().e();
        r112.v(h.G);
        j r113 = this.b;
        com.ycloud.common.d.d().e();
        int r27 = h.E;
    L67:
        r113.t(Integer.toString(r27 * 2));
        if (r12 == null) goto L70;
        this.b.s(r12.b, r12.c);
        goto L70
    L66:
        r26.w(r110.e().p);
        this.b.u(com.ycloud.common.d.d().e().o);
        this.b.y(com.ycloud.common.d.d().e().z);
        this.b.v(com.ycloud.common.d.d().e().u);
        r113 = this.b;
        r27 = com.ycloud.common.d.d().e().p;
        goto L67
    }

    private void b() {
        if (x.d().e() == false) goto L7;
        this.a = true;
        com.ycloud.toolbox.log.c.l(n, "isExistTimeEffect  true,  mUserVideoSession = true .");
        return;
    L7:
        if (com.ycloud.api.common.g.d() == false) goto L10;
        this.a = true;
        com.ycloud.toolbox.log.c.l(n, "force use media export session,mUserVideoSession = true .");
        return;
    L10:
        com.ycloud.common.d.d().e();
        if (h.f863J == 1) goto L23;
        com.ycloud.common.d.d().e();
        if (h.f863J == 2) goto L23;
        boolean r0 = new com.ycloud.toolbox.sys.d().c();
        if (r0 == false) goto L19;
        com.ycloud.toolbox.log.c.l(n, "Android isRoot " + r0 + " mUserVideoSession = false .");
        this.a = false;
        return;
    L19:
        String r1 = com.ycloud.toolbox.sys.d.a();
        if (i.d().n(r1) == false) goto L25;
        com.ycloud.toolbox.log.c.l(n, "Android model " + r1 + " in Dynamical BlackList(server config), mUserVideoSession = false .");
        this.a = false;
        return;
    L25:
        return;
    L23:
        this.a = true;
        com.ycloud.toolbox.log.c.l(n, "force use media export session,mUserVideoSession = true .");
    }

    public void a() {
        if (this.a == true) goto L5;
    L11:
        j r0 = this.b;
        if (r0 != null) goto L14;
        return;
    L14:
        r0.cancel();
        return;
    L5:
        if (this.g == true) goto L11;
        com.ycloud.mediaprocess.f r1 = this.c;
        if (r1 != null) goto L10;
        return;
    L10:
        r1.g();
    }

    public void c() {
        this.i = null;
        this.j = null;
        this.l = null;
        this.k = true;
        if (this.a == true) goto L5;
    L11:
        j r0 = this.b;
        if (r0 != null) goto L14;
        return;
    L14:
        r0.n();
        return;
    L5:
        if (this.g == true) goto L11;
        com.ycloud.mediaprocess.f r1 = this.c;
        if (r1 != null) goto L10;
        return;
    L10:
        r1.w();
    }

    public com.ycloud.gpuimagefilter.filter.f d() {
        if (this.a == true) goto L5;
    L12:
        j r0 = this.b;
        if (r0 != null) goto L16;
        return null;
    L16:
        return r0.p();
    L5:
        if (this.g == true) goto L12;
        com.ycloud.mediaprocess.f r1 = this.c;
        if (r1 != null) goto L11;
        return null;
    L11:
        return r1.k();
    }

    public void e() {
        if (this.a == true) goto L5;
    L11:
        j r0 = this.b;
        if (r0 != null) goto L14;
        return;
    L14:
        r0.release();
        this.b = null;
        return;
    L5:
        if (this.g == true) goto L11;
        com.ycloud.mediaprocess.f r1 = this.c;
        if (r1 != null) goto L10;
        return;
    L10:
        r1.l();
        this.c = null;
    }

    public void f(float r4) {
        String r0 = n;
        com.ycloud.toolbox.log.c.l(r0, "setExportVideoQuality " + r4);
        if (r4 >= 15.0f) goto L5;
    L11:
        com.ycloud.toolbox.log.c.v(r0, "quality not available : " + r4);
        return;
    L5:
        if (r4 > 30.0f) goto L11;
        com.ycloud.mediaprocess.f r1 = this.c;
        if (r1 == null) goto L13;
        r1.u(r4);
        return;
    }

    public void g(float r4) {
        com.ycloud.toolbox.log.c.l(n, "setMaxExportBitrate " + r4 + " (Mb)");
        com.ycloud.mediaprocess.f r0 = this.c;
        if (r0 == null) goto L6;
        r0.q((int) ((r4 * 1024.0f) * 1024.0f));
        return;
    }

    public void h(com.ycloud.api.videorecord.d r2) {
        if (this.a == true) goto L5;
    L11:
        j r0 = this.b;
        if (r0 != null) goto L14;
        return;
    L14:
        r0.x(r2);
        return;
    L5:
        if (this.g == true) goto L11;
        com.ycloud.mediaprocess.f r1 = this.c;
        if (r1 != null) goto L10;
        return;
    L10:
        r1.r(r2);
    }

    public void i(b r2) {
        this.m = r2;
        if (this.a == true) goto L5;
    L11:
        j r0 = this.b;
        if (r0 != null) goto L14;
        return;
    L14:
        r0.setMediaListener(r2);
        return;
    L5:
        if (this.g == true) goto L11;
        com.ycloud.mediaprocess.f r1 = this.c;
        if (r1 != null) goto L10;
        return;
    L10:
        r1.s(r2);
    }
}
