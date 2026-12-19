package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class gd extends d2 {
    private static final byte[] I0 = null;
    private final long[] A;
    private boolean A0;
    private d9 B;
    private boolean B0;
    private d9 C;
    private boolean C0;
    private x6 D;
    private y7 D0;
    private x6 E;
    protected l5 E0;
    private MediaCrypto F;
    private long F0;
    private boolean G;
    private long G0;
    private long H;
    private int H0;
    private float I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float f821J;
    private cd K;
    private d9 L;
    private MediaFormat M;
    private boolean N;
    private float O;
    private ArrayDeque P;
    private a Q;
    private fd R;
    private int S;
    private boolean T;
    private boolean U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private boolean a0;
    private boolean b0;
    private boolean c0;
    private q2 d0;
    private long e0;
    private int f0;
    private int g0;
    private ByteBuffer h0;
    private boolean i0;
    private boolean j0;
    private boolean k0;
    private boolean l0;
    private boolean m0;
    private final cd.b n;
    private boolean n0;
    private final hd o;
    private int o0;
    private final boolean p;
    private int p0;
    private final float q;
    private int q0;
    private final n5 r;
    private boolean r0;
    private final n5 s;
    private boolean s0;
    private final n5 t;
    private boolean t0;
    private final f2 u;
    private long u0;
    private final fo v;
    private long v0;
    private final ArrayList w;
    private boolean w0;
    private final MediaCodec.BufferInfo x;
    private boolean x0;
    private final long[] y;
    private boolean y0;
    private final long[] z;
    private boolean z0;

    public static class a extends Exception {
        public final String a;
        public final boolean b;
        public final fd c;
        public final String d;
        public final a f;

        public a(d9 r11, Throwable r12, boolean r13, int r14) {
            this("Decoder init failed: [" + r14 + "], " + r11, r12, r11.m, r13, null, a(r14), null);
        }

        public a(d9 r11, Throwable r12, boolean r13, fd r14) {
            String r3 = "Decoder init failed: " + r14.a + ", " + r11;
            String r5 = r11.m;
            if (yp.a < 21) goto L5;
            String r15 = a(r12);
        L6:
            this(r3, r12, r5, r13, r14, r15, null);
            return;
        L5:
            r15 = null;
            goto L6
        }

        private a(String r1, Throwable r2, String r3, boolean r4, fd r5, String r6, a r7) {
            super(r1, r2);
            this.a = r3;
            this.b = r4;
            this.c = r5;
            this.d = r6;
            this.f = r7;
        }

        private a a(a r10) {
            return new a(getMessage(), getCause(), this.a, this.b, this.c, this.d, r10);
        }

        static /* synthetic */ a a(a r0, a r1) {
            return r0.a(r1);
        }

        private static String a(int r3) {
            if (r3 >= 0) goto L4;
            String r0 = "neg_";
        L6:
            return "com.applovin.exoplayer2.mediacodec.MediaCodecRenderer_" + r0 + Math.abs(r3);
        L4:
            r0 = "";
            goto L6
        }

        private static String a(Throwable r1) {
            if ((r1 instanceof MediaCodec.CodecException) == true) goto L5;
            return null;
        L5:
            return ((MediaCodec.CodecException) r1).getDiagnosticInfo();
        }
    }

    static {
        I0 = new byte[]{0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    }

    public gd(int r2, cd.b r3, hd r4, boolean r5, float r6) {
        super(r2);
        this.n = r3;
        this.o = (hd) a1.a(r4);
        this.p = r5;
        this.q = r6;
        this.r = n5.i();
        this.s = new n5(0);
        this.t = new n5(2);
        f2 r7 = new f2();
        this.u = r7;
        this.v = new fo();
        this.w = new ArrayList();
        this.x = new MediaCodec.BufferInfo();
        this.I = 1.0f;
        this.f821J = 1.0f;
        this.H = -9223372036854775807L;
        this.y = new long[10];
        this.z = new long[10];
        this.A = new long[10];
        this.F0 = -9223372036854775807L;
        this.G0 = -9223372036854775807L;
        r7.g(0);
        r7.c.order(ByteOrder.nativeOrder());
        this.O = -1.0f;
        this.S = 0;
        this.o0 = 0;
        this.f0 = -1;
        this.g0 = -1;
        this.e0 = -9223372036854775807L;
        this.u0 = -9223372036854775807L;
        this.v0 = -9223372036854775807L;
        this.p0 = 0;
        this.q0 = 0;
    }

    private void A() {
        this.m0 = false;
        this.u.b();
        this.t.b();
        this.l0 = false;
        this.k0 = false;
    }

    private boolean B() {
        if (this.r0 == false) goto L12;
        this.p0 = 1;
        if (this.U == false) goto L7;
    L10:
        this.q0 = 3;
        return false;
    L7:
        if (this.W == true) goto L10;
        this.q0 = 1;
    L12:
        return true;
    }

    private void C() {
        if (this.r0 == false) goto L5;
        this.p0 = 1;
        this.q0 = 3;
        return;
    L5:
        T();
    }

    private boolean D() {
        if (this.r0 == false) goto L12;
        this.p0 = 1;
        if (this.U == false) goto L7;
    L10:
        this.q0 = 3;
        return false;
    L7:
        if (this.W == true) goto L10;
        this.q0 = 2;
    L13:
        return true;
    L12:
        b0();
        goto L13
    }

    private boolean E() {
        cd r0 = this.K;
        if (r0 != null) goto L5;
    L108:
        return false;
    L5:
        if (this.p0 == 2) goto L108;
        if (this.w0 == true) goto L108;
        if (this.f0 >= 0) goto L16;
        int r1 = r0.d();
        this.f0 = r1;
        if (r1 >= 0) goto L14;
        return false;
    L14:
        this.s.c = this.K.a(r1);
        this.s.b();
    L16:
        if (this.p0 != 1) goto L24;
        if (this.c0 == true) goto L21;
        this.s0 = true;
        this.K.a(this.f0, 0, 0, 0, 4);
        Y();
    L21:
        this.p0 = 2;
        return false;
    L24:
        if (this.a0 == false) goto L28;
        this.a0 = false;
        ByteBuffer r2 = this.s.c;
        byte[] r3 = I0;
        r2.put(r3);
        this.K.a(this.f0, 0, r3.length, 0, 0);
        Y();
        this.r0 = true;
        return true;
    L28:
        if (this.o0 != 1) goto L34;
        int r4 = 0;
    L31:
        if (r4 >= this.L.o.size()) goto L33;
        this.s.c.put((byte[]) this.L.o.get(r4));
        r4 = r4 + 1;
        goto L31
    L33:
        this.o0 = 2;
    L34:
        int r5 = this.s.c.position();
        e9 r6 = r();
        int r7 = a(r6, this.s, 0);     // Catch: n5.a -> L105
        if (j() == false) goto L40;
        this.v0 = this.u0;
    L40:
        if (r7 != (-3)) goto L43;
        return false;
    L43:
        if (r7 != (-5)) goto L50;
        if (this.o0 != 2) goto L47;
        this.s.b();
        this.o0 = 1;
    L47:
        a(r6);
        return true;
    L50:
        if (this.s.e() == false) goto L67;
        if (this.o0 != 2) goto L54;
        this.s.b();
        this.o0 = 1;
    L54:
        this.w0 = true;
        if (this.r0 == true) goto L109;
        R();
        return false;
    L109:
    L63:
        e = move-exception;
        throw a(e, this.B, r2.a(e.getErrorCode()));
    L59:
        if (this.c0 == true) goto L62;
        this.s0 = true;     // Catch: MediaCodec.CryptoException -> L63
        this.K.a(this.f0, 0, 0, 0, 4);     // Catch: MediaCodec.CryptoException -> L63
        Y();     // Catch: MediaCodec.CryptoException -> L63
    L62:
        return false;
    L67:
        if (this.r0 == false) goto L69;
    L74:
        boolean r8 = this.s.h();
        if (r8 == false) goto L78;
        this.s.b.a(r5);
    L78:
        if (this.T == false) goto L84;
        if (r8 == true) goto L84;
        uf.a(this.s.c);
        if (this.s.c.position() != 0) goto L83;
        return true;
    L83:
        this.T = false;
    L84:
        n5 r9 = this.s;
        long r10 = r9.f;
        q2 r11 = this.d0;
        if (r11 == null) goto L87;
        r10 = r11.a(this.B, r9);
        this.u0 = Math.max(this.u0, this.d0.a(this.B));
    L87:
        long r12 = r10;
        if (this.s.d() == false) goto L91;
        this.w.add(Long.valueOf(r12));
    L91:
        if (this.y0 == false) goto L93;
        this.v.a(r12, this.B);
        this.y0 = false;
    L93:
        this.u0 = Math.max(this.u0, r12);
        this.s.g();
        if (this.s.c() == false) goto L96;
        a(this.s);
    L96:
        b(this.s);
        if (r8 == false) goto L99;
        this.K.a(this.f0, 0, this.s.b, r12, 0);     // Catch: MediaCodec.CryptoException -> L102
    L100:
        Y();
        this.r0 = true;
        this.o0 = 0;
        this.E0.c++;
        return true;
    L99:
        this.K.a(this.f0, 0, this.s.c.limit(), r12, 0);     // Catch: MediaCodec.CryptoException -> L102
    L102:
        e = move-exception;
        throw a(e, this.B, r2.a(e.getErrorCode()));
    L69:
        if (this.s.f() == true) goto L74;
        this.s.b();
        if (this.o0 != 2) goto L73;
        this.o0 = 1;
    L73:
        return true;
    L105:
        e = move-exception;
        a(e);
        e(0);
        F();
        return true;
    }

    private void F() {
        this.K.b();     // Catch: Throwable -> L5
        W();
        return;
    L5:
        th = move-exception;
        W();
        throw th;
    }

    private boolean O() {
        if (this.g0 < 0) goto L5;
        return true;
    L5:
        return false;
    }

    private void R() {
        int r0 = this.q0;
        if (r0 != 1) goto L5;
        F();
        return;
    L5:
        if (r0 != 2) goto L7;
        F();
        b0();
        return;
    L7:
        if (r0 == 3) goto L9;
        this.x0 = true;
        V();
        return;
    L9:
        T();
    }

    private void S() {
        this.t0 = true;
        MediaFormat r1 = this.K.e();
        if (this.S == 0) goto L11;
        if (r1.getInteger("width") != 32) goto L11;
        if (r1.getInteger("height") != 32) goto L11;
        this.b0 = true;
        return;
    L11:
        if (this.Z == false) goto L13;
        r1.setInteger("channel-count", 1);
    L13:
        this.M = r1;
        this.N = true;
    }

    private void T() {
        U();
        P();
    }

    private void Y() {
        this.f0 = -1;
        this.s.c = null;
    }

    private void Z() {
        this.g0 = -1;
        this.h0 = null;
    }

    private int a(String r4) {
        int r0 = yp.a;
        if (r0 > 25) goto L17;
        if ("OMX.Exynos.avc.dec.secure".equals(r4) == false) goto L17;
        String r1 = yp.d;
        if (r1.startsWith("SM-T585") == false) goto L9;
        return 2;
    L9:
        if (r1.startsWith("SM-A510") == false) goto L11;
        return 2;
    L11:
        if (r1.startsWith("SM-A520") == false) goto L13;
        return 2;
    L13:
        if (r1.startsWith("SM-J700") == false) goto L17;
        return 2;
    L17:
        if (r0 < 24) goto L19;
        return 0;
    L19:
        if ("OMX.Nvidia.h264.decode".equals(r4) == false) goto L21;
    L22:
        String r5 = yp.b;
        if ("flounder".equals(r5) == false) goto L25;
        return 1;
    L25:
        if ("flounder_lte".equals(r5) == false) goto L27;
        return 1;
    L27:
        if ("grouper".equals(r5) == false) goto L29;
        return 1;
    L29:
        if ("tilapia".equals(r5) == false) goto L41;
        return 1;
    L41:
        return 0;
    L21:
        if ("OMX.Nvidia.h264.decode.secure".equals(r4) == true) goto L22;
        return 0;
    }

    private j9 a(x6 r4) {
        x4 r5 = r4.f();
        if (r5 == null) goto L10;
        if ((r5 instanceof j9) == true) goto L10;
        throw a(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + r5), this.B, 6001);
    L10:
        return (j9) r5;
    }

    private void a(MediaCrypto r6, boolean r7) {
        if (this.P != null) goto L16;
        List r0 = d(r7);     // Catch: id.c -> L12
        ArrayDeque r2 = new ArrayDeque();     // Catch: id.c -> L12
        this.P = r2;     // Catch: id.c -> L12
        if (this.p == false) goto L8;
        r2.addAll(r0);     // Catch: id.c -> L12
    L10:
        this.Q = null;     // Catch: id.c -> L12
        goto L16
    L8:
        if (r0.isEmpty() == true) goto L10;
        this.P.add((fd) r0.get(0));     // Catch: id.c -> L12
    L12:
        e = move-exception;
        throw new a(this.B, e, r7, -49998);
    L16:
        if (this.P.isEmpty() == true) goto L37;
    L18:
        if (this.K != null) goto L34;
        fd r1 = (fd) this.P.peekFirst();
        if (b(r1) == false) goto L21;
        a(r1, r6);     // Catch: Exception -> L24
    L24:
        e = move-exception;
        kc.c("MediaCodecRenderer", "Failed to initialize decoder: " + r1, e);
        this.P.removeFirst();
        a r3 = new a(this.B, e, r7, r1);
        a(r3);
        if (this.Q != null) goto L28;
        this.Q = r3;
    L30:
        if (this.P.isEmpty() == false) goto L18;
        throw this.Q;
    L28:
        this.Q = a.a(this.Q, r3);
        goto L30
    L21:
        return;
    L34:
        this.P = null;
        return;
    L37:
        throw new a(this.B, null, r7, -49999);
    }

    private void a(fd r11, MediaCrypto r12) {
        String r1 = r11.a;
        int r0 = yp.a;
        float r2 = -1.0f;
        if (r0 >= 23) goto L5;
        float r4 = -1.0f;
    L7:
        if (r4 <= this.q) goto L10;
        r2 = r4;
    L10:
        long r5 = SystemClock.elapsedRealtime();
        lo.a("createCodec:" + r1);
        cd.a r13 = a(r11, this.B, r12, r2);
        if (this.A0 == false) goto L14;
        if (r0 < 23) goto L14;
        cd r14 = new f1.b(e(), this.B0, this.C0).b(r13);
    L15:
        long r6 = SystemClock.elapsedRealtime();
        this.K = r14;
        this.R = r11;
        this.O = r2;
        this.L = this.B;
        this.S = a(r1);
        this.T = a(r1, this.L);
        this.U = e(r1);
        this.V = f(r1);
        this.W = c(r1);
        this.X = d(r1);
        this.Y = b(r1);
        this.Z = b(r1, this.L);
        boolean r3 = false;
        if (a(r11) == false) goto L18;
    L21:
        boolean r7 = true;
    L22:
        this.c0 = r7;
        if (r14.c() == false) goto L29;
        this.n0 = true;
        this.o0 = 1;
        if (this.S == 0) goto L27;
        r3 = true;
    L27:
        this.a0 = r3;
    L29:
        if ("c2.android.mp3.decoder".equals(r11.a) == false) goto L32;
        this.d0 = new q2();
    L32:
        if (b() != 2) goto L34;
        this.e0 = SystemClock.elapsedRealtime() + 1000;
    L34:
        this.E0.a++;
        a(r1, r6, r6 - r5);
        return;
    L18:
        if (K() == true) goto L21;
        r7 = false;
    L14:
        r14 = this.n.a(r13);
        goto L15
    L5:
        r4 = a(this.f821J, this.B, t());
        goto L7
    }

    private static boolean a(fd r3) {
        String r0 = r3.a;
        int r1 = yp.a;
        if (r1 > 25) goto L7;
        if ("OMX.rk.video_decoder.avc".equals(r0) == false) goto L7;
    L22:
        return true;
    L7:
        if (r1 > 17) goto L11;
        if ("OMX.allwinner.video.decoder.avc".equals(r0) == true) goto L22;
    L11:
        if (r1 > 29) goto L17;
        if ("OMX.broadcom.video_decoder.tunnel".equals(r0) == true) goto L22;
        if ("OMX.broadcom.video_decoder.tunnel.secure".equals(r0) == true) goto L22;
    L17:
        if ("Amazon".equals(yp.c) == true) goto L19;
    L23:
        return false;
    L19:
        if ("AFTS".equals(yp.d) == false) goto L23;
        if (r3.g == false) goto L23;
        goto L22
    }

    private boolean a(fd r5, d9 r6, x6 r7, x6 r8) {
        if (r7 != r8) goto L6;
        return false;
    L6:
        if (r8 == null) goto L29;
        if (r7 == null) goto L29;
        if (yp.a >= 23) goto L12;
        return true;
    L12:
        UUID r2 = r2.e;
        if (r2.equals(r7.e()) == true) goto L29;
        if (r2.equals(r8.e()) == true) goto L29;
        j9 r9 = a(r8);
        if (r9 != null) goto L21;
        return true;
    L21:
        if (r9.c == false) goto L23;
        boolean r10 = false;
    L25:
        if (r5.g == true) goto L28;
        if (r10 == false) goto L28;
        return true;
    L28:
        return false;
    L23:
        r10 = r8.a(r6.m);
    L29:
        return true;
    }

    private static boolean a(IllegalStateException r3) {
        if (yp.a >= 21) goto L5;
    L7:
        StackTraceElement[] r4 = r3.getStackTrace();
        if (r4.length > 0) goto L10;
    L12:
        return false;
    L10:
        if (r4[0].getClassName().equals("android.media.MediaCodec") == false) goto L12;
        return true;
    L5:
        if (b(r3) == false) goto L7;
        return true;
    }

    private static boolean a(String r2, d9 r3) {
        if (yp.a < 21) goto L5;
    L9:
        return false;
    L5:
        if (r3.o.isEmpty() == false) goto L9;
        if ("OMX.MTK.VIDEO.DECODER.AVC".equals(r2) == false) goto L9;
        return true;
    }

    private void b(d9 r3) {
        A();
        String r4 = r3.m;
        if ("audio/mp4a-latm".equals(r4) == false) goto L5;
    L9:
        this.u.i(32);
    L10:
        this.k0 = true;
        return;
    L5:
        if ("audio/mpeg".equals(r4) == true) goto L9;
        if ("audio/opus".equals(r4) == true) goto L9;
        this.u.i(1);
        goto L10
    }

    private void b(x6 r2) {
        t90.a(this.D, r2);
        this.D = r2;
    }

    private boolean b(long r20, long r22) {
        a1.b(!this.x0);
        if (this.u.m() == false) goto L10;
        f2 r0 = this.u;
        if (a(r20, r22, null, r0.c, this.g0, 0, r0.l(), this.u.j(), this.u.d(), this.u.e(), this.C) == false) goto L7;
        d(this.u.k());
        this.u.b();
        goto L10
    L7:
        return false;
    L10:
        if (this.w0 == false) goto L14;
        this.x0 = true;
        return false;
    L14:
        if (this.l0 == false) goto L17;
        a1.b(this.u.a(this.t));
        this.l0 = false;
    L17:
        if (this.m0 == true) goto L19;
    L24:
        z();
        if (this.u.m() == false) goto L28;
        this.u.g();
    L28:
        if (this.u.m() == false) goto L30;
    L35:
        return true;
    L30:
        if (this.w0 == true) goto L35;
        if (this.m0 == true) goto L35;
        return false;
    L19:
        if (this.u.m() == false) goto L21;
        return true;
    L21:
        A();
        this.m0 = false;
        P();
        if (this.k0 == true) goto L24;
        return false;
    }

    private static boolean b(IllegalStateException r0) {
        return r0 instanceof MediaCodec.CodecException;
    }

    private static boolean b(String r2) {
        if (yp.a < 21) goto L5;
    L21:
        return false;
    L5:
        if ("OMX.SEC.mp3.dec".equals(r2) == false) goto L21;
        if ("samsung".equals(yp.c) == false) goto L21;
        String r3 = yp.b;
        if (r3.startsWith("baffin") == false) goto L11;
    L20:
        return true;
    L11:
        if (r3.startsWith("grand") == true) goto L20;
        if (r3.startsWith("fortuna") == true) goto L20;
        if (r3.startsWith("gprimelte") == true) goto L20;
        if (r3.startsWith("j2y18lte") == true) goto L20;
        if (r3.startsWith("ms01") == false) goto L21;
        goto L20
    }

    private static boolean b(String r3, d9 r4) {
        if (yp.a <= 18) goto L5;
    L9:
        return false;
    L5:
        if (r4.z != 1) goto L9;
        if ("OMX.MTK.AUDIO.DECODER.MP3".equals(r3) == false) goto L9;
        return true;
    }

    private void b0() {
        sx.a(this.F, a(this.E).b);     // Catch: MediaCryptoException -> L5
        b(this.E);
        this.p0 = 0;
        this.q0 = 0;
        return;
    L5:
        e = move-exception;
        throw a(e, this.B, AuthCode.StatusCode.PERMISSION_EXPIRED);
    }

    private void c(x6 r2) {
        t90.a(this.E, r2);
        this.E = r2;
    }

    private boolean c(long r7) {
        int r0 = this.w.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (((Long) this.w.get(r2)).longValue() == r7) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        this.w.remove(r2);
        return true;
    L9:
        return false;
    }

    private boolean c(long r20, long r22) {
        if (O() == true) goto L56;
        if (this.X == true) goto L7;
    L14:
        int r0 = this.K.a(this.x);
    L15:
        if (r0 >= 0) goto L29;
        if (r0 != (-2)) goto L21;
        S();
        return true;
    L21:
        if (this.c0 == true) goto L23;
    L27:
        return false;
    L23:
        if (this.w0 == false) goto L25;
    L26:
        R();
        goto L27
    L25:
        if (this.p0 != 2) goto L27;
    L29:
        if (this.b0 == false) goto L32;
        this.b0 = false;
        this.K.a(r0, false);
        return true;
    L32:
        MediaCodec.BufferInfo r1 = this.x;
        if (r1.size == 0) goto L35;
    L38:
        this.g0 = r0;
        ByteBuffer r2 = this.K.b(r0);
        this.h0 = r2;
        if (r2 == null) goto L42;
        r2.position(this.x.offset);
        ByteBuffer r3 = this.h0;
        MediaCodec.BufferInfo r4 = this.x;
        r3.limit(r4.offset + r4.size);
    L42:
        if (this.Y == false) goto L50;
        MediaCodec.BufferInfo r5 = this.x;
        if (r5.presentationTimeUs != 0) goto L50;
        if ((r5.flags & 4) == 0) goto L50;
        long r6 = this.u0;
        if (r6 == (-9223372036854775807L)) goto L50;
        r5.presentationTimeUs = r6;
    L50:
        this.i0 = c(this.x.presentationTimeUs);
        long r7 = this.v0;
        long r8 = this.x.presentationTimeUs;
        if (r7 != r8) goto L53;
        boolean r9 = true;
    L54:
        this.j0 = r9;
        f(r8);
        goto L56
    L53:
        r9 = false;
        goto L54
    L35:
        if ((r1.flags & 4) == 0) goto L38;
        R();
        return false;
    L7:
        if (this.s0 == false) goto L14;
        r0 = this.K.a(this.x);     // Catch: IllegalStateException -> L10
    L10:
        R();
        if (this.x0 == false) goto L13;
        U();
    L13:
        return false;
    L56:
        if (this.X == true) goto L58;
    L68:
        boolean r18 = false;
        cd r10 = this.K;
        ByteBuffer r11 = this.h0;
        int r12 = this.g0;
        MediaCodec.BufferInfo r13 = this.x;
        boolean r14 = a(r20, r22, r10, r11, r12, r13.flags, 1, r13.presentationTimeUs, this.i0, this.j0, this.C);
    L69:
        if (r14 == false) goto L78;
        d(this.x.presentationTimeUs);
        if ((this.x.flags & 4) == 0) goto L73;
        boolean r15 = true;
    L74:
        Z();
        if (r15 == true) goto L77;
        return true;
    L77:
        R();
        goto L78
    L73:
        r15 = false;
    L78:
        return r18;
    L58:
        if (this.s0 == false) goto L68;
        cd r16 = this.K;     // Catch: IllegalStateException -> L63
        ByteBuffer r17 = this.h0;     // Catch: IllegalStateException -> L63
        int r19 = this.g0;     // Catch: IllegalStateException -> L63
        MediaCodec.BufferInfo r21 = this.x;     // Catch: IllegalStateException -> L63
        r18 = false;
        r14 = a(r20, r22, r16, r17, r19, r21.flags, 1, r21.presentationTimeUs, this.i0, this.j0, this.C);     // Catch: IllegalStateException -> L79
    L64:
        R();
        if (this.x0 == false) goto L67;
        U();
    L67:
        return r18;
    L63:
        r18 = false;
        goto L64
    }

    private static boolean c(IllegalStateException r1) {
        if ((r1 instanceof MediaCodec.CodecException) == true) goto L5;
        return false;
    L5:
        return ((MediaCodec.CodecException) r1).isRecoverable();
    }

    private static boolean c(String r2) {
        int r0 = yp.a;
        if (r0 > 23) goto L7;
        if ("OMX.google.vorbis.decoder".equals(r2) == false) goto L7;
    L16:
        return true;
    L7:
        if (r0 > 19) goto L17;
        String r1 = yp.b;
        if ("hb2000".equals(r1) == true) goto L13;
        if ("stvm8".equals(r1) == false) goto L17;
    L13:
        if ("OMX.amlogic.avc.decoder.awesome".equals(r2) == true) goto L16;
        if ("OMX.amlogic.avc.decoder.awesome.secure".equals(r2) == true) goto L16;
    L17:
        return false;
    }

    private List d(boolean r3) {
        List r0 = a(this.o, this.B, r3);
        if (r0.isEmpty() == false) goto L8;
        if (r3 == false) goto L8;
        r0 = a(this.o, this.B, false);
        if (r0.isEmpty() == true) goto L8;
        kc.d("MediaCodecRenderer", "Drm session requires secure decoder for " + this.B.m + ", but no secure decoder available. Trying to proceed with " + r0 + ".");
    L8:
        return r0;
    }

    protected static boolean d(d9 r1) {
        int r2 = r1.F;
        if (r2 != 0) goto L5;
    L8:
        return true;
    L5:
        if (r2 == 2) goto L8;
        return false;
    }

    private static boolean d(String r2) {
        if (yp.a == 21) goto L5;
    L7:
        return false;
    L5:
        if ("OMX.google.aac.decoder".equals(r2) == false) goto L7;
        return true;
    }

    private boolean e(int r4) {
        e9 r0 = r();
        this.r.b();
        int r5 = a(r0, this.r, r4 | 4);
        if (r5 != (-5)) goto L7;
        a(r0);
        return true;
    L7:
        if (r5 == (-4)) goto L9;
        return false;
    L9:
        if (this.r.e() == false) goto L14;
        this.w0 = true;
        R();
        return false;
    L14:
        return false;
    }

    private boolean e(long r6) {
        if (this.H != (-9223372036854775807L)) goto L5;
    L8:
        return true;
    L5:
        if ((SystemClock.elapsedRealtime() - r6) < this.H) goto L8;
        return false;
    }

    private boolean e(d9 r5) {
        if (yp.a >= 23) goto L6;
        return true;
    L6:
        if (this.K != null) goto L8;
    L26:
        return true;
    L8:
        if (this.q0 == 3) goto L26;
        if (b() == 0) goto L26;
        float r6 = a(this.f821J, r5, t());
        float r0 = this.O;
        if (r0 != r6) goto L16;
        return true;
    L16:
        if (r6 != (-1.0f)) goto L20;
        C();
        return false;
    L20:
        if (r0 == (-1.0f)) goto L22;
    L25:
        Bundle r1 = new Bundle();
        r1.putFloat("operating-rate", r6);
        this.K.a(r1);
        this.O = r6;
        goto L26
    L22:
        if (r6 > this.q) goto L25;
        return true;
    }

    private static boolean e(String r2) {
        int r0 = yp.a;
        if (r0 < 18) goto L19;
        if (r0 != 18) goto L10;
        if ("OMX.SEC.avc.dec".equals(r2) == true) goto L19;
        if ("OMX.SEC.avc.dec.secure".equals(r2) == true) goto L19;
    L10:
        if (r0 == 19) goto L12;
    L18:
        return false;
    L12:
        if (yp.d.startsWith("SM-G800") == false) goto L18;
        if ("OMX.Exynos.avc.dec".equals(r2) == true) goto L19;
        if ("OMX.Exynos.avc.dec.secure".equals(r2) == false) goto L18;
    L19:
        return true;
    }

    private static boolean f(String r2) {
        if (yp.a == 29) goto L5;
    L7:
        return false;
    L5:
        if ("c2.android.aac.decoder".equals(r2) == false) goto L7;
        return true;
    }

    private void z() {
        a1.b(!this.w0);
        e9 r0 = r();
        this.t.b();
    L3:
        this.t.b();
        int r2 = a(r0, this.t, 0);
        if (r2 == (-5)) goto L23;
        if (r2 != (-4)) goto L8;
        if (this.t.e() == true) goto L14;
        if (this.y0 == false) goto L19;
        d9 r3 = (d9) a1.a(this.B);
        this.C = r3;
        a(r3, null);
        this.y0 = false;
    L19:
        this.t.g();
        if (this.u.a(this.t) == true) goto L3;
        this.l0 = true;
        return;
    L14:
        this.w0 = true;
        return;
    L8:
        if (r2 != (-3)) goto L11;
        return;
    L11:
        throw new IllegalStateException();
    L23:
        a(r0);
    }

    protected final boolean G() {
        boolean r0 = H();
        if (r0 == false) goto L5;
        P();
    L5:
        return r0;
    }

    protected boolean H() {
        if (this.K != null) goto L6;
        return false;
    L6:
        if (this.q0 != 3) goto L8;
    L20:
        U();
        return true;
    L8:
        if (this.U == true) goto L20;
        if (this.V == false) goto L14;
        if (this.t0 == false) goto L20;
    L14:
        if (this.W == true) goto L16;
    L18:
        F();
        return false;
    L16:
        if (this.s0 == false) goto L18;
        goto L18
    }

    protected final cd I() {
        return this.K;
    }

    protected final fd J() {
        return this.R;
    }

    protected boolean K() {
        return false;
    }

    protected final MediaFormat L() {
        return this.M;
    }

    protected final long M() {
        return this.G0;
    }

    protected float N() {
        return this.I;
    }

    protected final void P() {
        if (this.K == null) goto L5;
        return;
    L5:
        if (this.k0 == true) goto L55;
        d9 r0 = this.B;
        if (r0 != null) goto L10;
        return;
    L10:
        if (this.E == null) goto L12;
    L15:
        b(this.E);
        String r1 = this.B.m;
        x6 r2 = this.D;
        if (r2 != null) goto L18;
    L51:
        a(this.F, this.G);     // Catch: a -> L47
        return;
    L47:
        e = move-exception;
        throw a(e, this.B, 4001);
    L18:
        if (this.F != null) goto L37;
        j9 r3 = a(r2);
        if (r3 == null) goto L22;
        MediaCrypto r4 = new MediaCrypto(r3.a, r3.b);     // Catch: MediaCryptoException -> L33
        this.F = r4;     // Catch: MediaCryptoException -> L33
        if (r3.c == false) goto L29;
    L31:
        boolean r5 = false;
    L32:
        this.G = r5;
        goto L37
    L29:
        if (r4.requiresSecureDecoderComponent(r1) == false) goto L31;
        r5 = true;
    L33:
        e = move-exception;
        throw a(e, this.B, AuthCode.StatusCode.PERMISSION_EXPIRED);
    L22:
        if (this.D.getError() != null) goto L37;
        return;
    L37:
        if (j9.d == false) goto L51;
        int r6 = this.D.b();
        if (r6 != 1) goto L41;
        x6.a r7 = (x6.a) a1.a(this.D.getError());
        throw a(r7, this.B, r7.a);
    L41:
        if (r6 == 4) goto L51;
        return;
    L12:
        if (c(r0) == false) goto L15;
        b(this.B);
        return;
    }

    protected void Q() {
    }

    protected void U() {
        cd r1 = this.K;     // Catch: Throwable -> L15
        if (r1 == null) goto L6;
        r1.a();     // Catch: Throwable -> L15
        this.E0.b++;     // Catch: Throwable -> L15
        g(this.R.a);     // Catch: Throwable -> L15
    L6:
        this.K = null;
        MediaCrypto r2 = this.F;     // Catch: Throwable -> L12
        if (r2 == null) goto L10;
        r2.release();     // Catch: Throwable -> L12
    L10:
        this.F = null;
        b(null);
        X();
        return;
    L12:
        th = move-exception;
        this.F = null;
        b(null);
        X();
        throw th;
    L15:
        th = move-exception;
        this.K = null;
        MediaCrypto r3 = this.F;     // Catch: Throwable -> L22
        if (r3 == null) goto L20;
        r3.release();     // Catch: Throwable -> L22
    L20:
        this.F = null;
        b(null);
        X();
        throw th;
    L22:
        th = move-exception;
        this.F = null;
        b(null);
        X();
        throw th;
    }

    protected void V() {
    }

    protected void W() {
        Y();
        Z();
        this.e0 = -9223372036854775807L;
        this.s0 = false;
        this.r0 = false;
        this.a0 = false;
        this.b0 = false;
        this.i0 = false;
        this.j0 = false;
        this.w.clear();
        this.u0 = -9223372036854775807L;
        this.v0 = -9223372036854775807L;
        q2 r0 = this.d0;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.p0 = 0;
        this.q0 = 0;
        this.o0 = this.n0 ? 1 : 0;
    }

    protected void X() {
        W();
        this.D0 = null;
        this.d0 = null;
        this.P = null;
        this.R = null;
        this.L = null;
        this.M = null;
        this.N = false;
        this.t0 = false;
        this.O = -1.0f;
        this.S = 0;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.c0 = false;
        this.n0 = false;
        this.o0 = 0;
        this.G = false;
    }

    protected abstract float a(float r1, d9 r2, d9[] r3);

    @Override // com.applovin.impl.mi
    public final int a(d9 r3) {
        return a(this.o, r3);
    L4:
        e = move-exception;
        throw a(e, r3, 4002);
    }

    protected abstract int a(hd r1, d9 r2);

    protected abstract cd.a a(fd r1, d9 r2, MediaCrypto r3, float r4);

    protected ed a(Throwable r2, fd r3) {
        return new ed(r2, r3);
    }

    protected o5 a(e9 r12) {
        boolean r0 = true;
        this.y0 = true;
        d9 r5 = (d9) a1.a(r12.b);
        if (r5.m == null) goto L81;
        c(r12.a);
        this.B = r5;
        if (this.k0 == false) goto L8;
        this.m0 = true;
        return null;
    L8:
        cd r13 = this.K;
        if (r13 != null) goto L12;
        this.P = null;
        P();
        return null;
    L12:
        fd r1 = this.R;
        d9 r4 = this.L;
        if (a(r1, r5, this.D, this.E) == false) goto L17;
        C();
        return new o5(r1.a, r4, r5, 0, TJ.FLAG_FORCESSE3);
    L17:
        if (this.E == this.D) goto L19;
        boolean r2 = true;
    L20:
        if (r2 == true) goto L22;
    L25:
        boolean r3 = true;
    L26:
        a1.b(r3);
        o5 r6 = a(r1, r4, r5);
        int r7 = r6.d;
        if (r7 == 0) goto L69;
        if (r7 == 1) goto L59;
        if (r7 == 2) goto L42;
        if (r7 != 3) goto L40;
        if (e(r5) == false) goto L60;
        this.L = r5;
        if (r2 == true) goto L37;
    L70:
        int r8 = 0;
    L72:
        if (r6.d != 0) goto L74;
    L79:
        return r6;
    L74:
        if (this.K != r13) goto L78;
        if (this.q0 != 3) goto L79;
    L78:
        return new o5(r1.a, r4, r5, 0, r8);
    L37:
        if (D() == true) goto L70;
    L68:
        r8 = 2;
    L60:
        r8 = 16;
        goto L72
    L40:
        throw new IllegalStateException();
    L42:
        if (e(r5) == false) goto L60;
        this.n0 = true;
        this.o0 = 1;
        int r9 = this.S;
        if (r9 == 2) goto L53;
        if (r9 == 1) goto L48;
    L52:
        r0 = false;
        goto L53
    L48:
        if (r5.r != r4.r) goto L52;
        if (r5.s != r4.s) goto L52;
    L53:
        this.a0 = r0;
        this.L = r5;
        if (r2 == false) goto L70;
        if (D() == true) goto L70;
    L59:
        if (e(r5) == false) goto L60;
        this.L = r5;
        if (r2 == false) goto L67;
        if (D() == true) goto L70;
    L67:
        if (B() == true) goto L70;
    L69:
        C();
        goto L70
    L22:
        if (yp.a >= 23) goto L25;
        r3 = false;
        goto L26
    L19:
        r2 = false;
        goto L20
    L81:
        throw a(new IllegalArgumentException(), r5, 4005);
    }

    protected abstract o5 a(fd r1, d9 r2, d9 r3);

    protected abstract List a(hd r1, d9 r2, boolean r3);

    @Override // com.applovin.impl.d2, com.applovin.impl.li
    public void a(float r1, float r2) {
        this.I = r1;
        this.f821J = r2;
        e(this.L);
    }

    @Override // com.applovin.impl.li
    public void a(long r6, long r8) {
        boolean r1 = false;
        if (this.z0 == false) goto L5;
        this.z0 = false;
        R();
    L5:
        y7 r0 = this.D0;
        if (r0 == null) goto L55;
        this.D0 = null;
        throw r0;
    L55:
    L40:
        e = move-exception;
        if (a(e) == false) goto L52;
        a(e);
        if (yp.a >= 21) goto L46;
    L48:
        if (r1 == false) goto L51;
        U();
    L51:
        throw a(a(e, J()), this.B, r1, 4003);
    L46:
        if (c(e) == false) goto L48;
        r1 = true;
        goto L48
    L52:
        throw e;
    L9:
        if (this.x0 == false) goto L13;
        V();     // Catch: IllegalStateException -> L40
        return;
    L13:
        if (this.B == null) goto L15;
    L17:
        P();     // Catch: IllegalStateException -> L40
        if (this.k0 == false) goto L25;
        lo.a("bypassRender");     // Catch: IllegalStateException -> L40
    L21:
        if (b(r6, r8) == true) goto L21;
    L23:
        lo.a();     // Catch: IllegalStateException -> L40
    L38:
        this.E0.a();     // Catch: IllegalStateException -> L40
        return;
    L25:
        if (this.K == null) goto L37;
        long r2 = SystemClock.elapsedRealtime();     // Catch: IllegalStateException -> L40
        lo.a("drainAndFeed");     // Catch: IllegalStateException -> L40
    L28:
        if (c(r6, r8) == false) goto L33;
        if (e(r2) == true) goto L28;
    L33:
        if (E() == false) goto L23;
        if (e(r2) == false) goto L23;
    L37:
        this.E0.d += b(r6);     // Catch: IllegalStateException -> L40
        e(1);     // Catch: IllegalStateException -> L40
        goto L38
    L15:
        if (e(2) == true) goto L17;
    }

    @Override // com.applovin.impl.d2
    protected void a(long r4, boolean r6) {
        this.w0 = false;
        this.x0 = false;
        this.z0 = false;
        if (this.k0 == false) goto L5;
        this.u.b();
        this.t.b();
        this.l0 = false;
    L7:
        if (this.v.e() <= 0) goto L9;
        this.y0 = true;
    L9:
        this.v.a();
        int r5 = this.H0;
        if (r5 == 0) goto L13;
        int r7 = r5 - 1;
        this.G0 = this.z[r7];
        this.F0 = this.y[r7];
        this.H0 = 0;
        return;
    L13:
        return;
    L5:
        G();
        goto L7
    }

    protected abstract void a(d9 r1, MediaFormat r2);

    protected void a(n5 r1) {
    }

    protected final void a(y7 r1) {
        this.D0 = r1;
    }

    protected abstract void a(Exception r1);

    protected abstract void a(String r1, long r2, long r4);

    public void a(boolean r1) {
        this.A0 = r1;
    }

    @Override // com.applovin.impl.d2
    protected void a(boolean r1, boolean r2) {
        this.E0 = new l5();
    }

    @Override // com.applovin.impl.d2
    protected void a(d9[] r6, long r7, long r9) {
        boolean r8 = true;
        if (this.G0 == (-9223372036854775807L)) goto L5;
        int r0 = this.H0;
        if (r0 != this.z.length) goto L12;
        kc.d("MediaCodecRenderer", "Too many stream changes, so dropping offset: " + this.z[this.H0 - 1]);
    L13:
        long[] r1 = this.y;
        int r2 = this.H0 - 1;
        r1[r2] = r7;
        this.z[r2] = r9;
        this.A[r2] = this.u0;
        return;
    L12:
        this.H0 = r0 + 1;
        goto L13
    L5:
        if (this.F0 == (-9223372036854775807L)) goto L8;
        r8 = false;
    L8:
        a1.b(r8);
        this.F0 = r7;
        this.G0 = r9;
    }

    protected abstract boolean a(long r1, long r3, cd r5, ByteBuffer r6, int r7, int r8, int r9, long r10, boolean r12, boolean r13, d9 r14);

    protected final void a0() {
        this.z0 = true;
    }

    protected abstract void b(n5 r1);

    public void b(boolean r1) {
        this.B0 = r1;
    }

    protected boolean b(fd r1) {
        return true;
    }

    public void c(boolean r1) {
        this.C0 = r1;
    }

    @Override // com.applovin.impl.li
    public boolean c() {
        return this.x0;
    }

    protected boolean c(d9 r1) {
        return false;
    }

    protected void d(long r7) {
    L2:
        int r0 = this.H0;
        if (r0 == 0) goto L7;
        if (r7 < this.A[0]) goto L10;
        long[] r1 = this.y;
        this.F0 = r1[0];
        this.G0 = this.z[0];
        int r2 = r0 - 1;
        this.H0 = r2;
        System.arraycopy(r1, 1, r1, 0, r2);
        long[] r3 = this.z;
        System.arraycopy(r3, 1, r3, 0, this.H0);
        long[] r4 = this.A;
        System.arraycopy(r4, 1, r4, 0, this.H0);
        Q();
        goto L2
    L10:
        return;
    }

    @Override // com.applovin.impl.li
    public boolean d() {
        if (this.B != null) goto L5;
    L13:
        return false;
    L5:
        if (u() == false) goto L7;
    L12:
        return true;
    L7:
        if (O() == true) goto L12;
        if (this.e0 == (-9223372036854775807L)) goto L13;
        if (SystemClock.elapsedRealtime() >= this.e0) goto L13;
        goto L12
    }

    protected final void f(long r2) {
        d9 r3 = (d9) this.v.c(r2);
        if (r3 == null) goto L5;
    L7:
        if (r3 == null) goto L10;
        this.C = r3;
    L13:
        a(this.C, this.M);
        this.N = false;
        return;
    L10:
        if (this.N == true) goto L12;
        return;
    L12:
        if (this.C != null) goto L13;
        return;
    L5:
        if (this.N == false) goto L7;
        r3 = (d9) this.v.c();
        goto L7
    }

    protected abstract void g(String r1);

    @Override // com.applovin.impl.d2, com.applovin.impl.mi
    public final int m() {
        return 8;
    }

    @Override // com.applovin.impl.d2
    protected void v() {
        this.B = null;
        this.F0 = -9223372036854775807L;
        this.G0 = -9223372036854775807L;
        this.H0 = 0;
        H();
    }

    @Override // com.applovin.impl.d2
    protected void w() {
        A();     // Catch: Throwable -> L6
        U();     // Catch: Throwable -> L6
        c(null);
        return;
    L6:
        th = move-exception;
        c(null);
        throw th;
    }

    @Override // com.applovin.impl.d2
    protected void x() {
    }

    @Override // com.applovin.impl.d2
    protected void y() {
    }
}
