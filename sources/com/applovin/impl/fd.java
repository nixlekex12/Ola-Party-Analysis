package com.applovin.impl;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class fd {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    private final boolean k;

    fd(String r1, String r2, String r3, MediaCodecInfo.CodecCapabilities r4, boolean r5, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10) {
        this.a = (String) a1.a(r1);
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.h = r5;
        this.i = r6;
        this.j = r7;
        this.e = r8;
        this.f = r9;
        this.g = r10;
        this.k = df.i(r2);
    }

    private static int a(String r2, String r3, int r4) {
        if (r4 <= 1) goto L5;
    L40:
        return r4;
    L5:
        if (yp.a < 26) goto L9;
        if (r4 > 0) goto L40;
    L9:
        if ("audio/mpeg".equals(r3) == true) goto L40;
        if ("audio/3gpp".equals(r3) == true) goto L40;
        if ("audio/amr-wb".equals(r3) == true) goto L40;
        if ("audio/mp4a-latm".equals(r3) == true) goto L40;
        if ("audio/vorbis".equals(r3) == true) goto L40;
        if ("audio/opus".equals(r3) == true) goto L40;
        if ("audio/raw".equals(r3) == true) goto L40;
        if ("audio/flac".equals(r3) == true) goto L40;
        if ("audio/g711-alaw".equals(r3) == true) goto L40;
        if ("audio/g711-mlaw".equals(r3) == true) goto L40;
        if ("audio/gsm".equals(r3) == true) goto L40;
        if ("audio/ac3".equals(r3) == false) goto L35;
        int r5 = 6;
    L38:
        kc.d("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + r2 + ", [" + r4 + " to " + r5 + "]");
        return r5;
    L35:
        if ("audio/eac3".equals(r3) == false) goto L37;
        r5 = 16;
        goto L38
    L37:
        r5 = 30;
        goto L38
    }

    private static Point a(MediaCodecInfo.VideoCapabilities r2, int r3, int r4) {
        int r0 = r2.getWidthAlignment();
        int r5 = r2.getHeightAlignment();
        return new Point(yp.a(r3, r0) * r0, yp.a(r4, r5) * r5);
    }

    public static fd a(String r12, String r13, String r14, MediaCodecInfo.CodecCapabilities r15, boolean r16, boolean r17, boolean r18, boolean r19, boolean r20) {
        if (r19 == true) goto L10;
        if (r15 == null) goto L10;
        if (b(r15) == false) goto L10;
        if (e(r12) == true) goto L10;
        boolean r8 = true;
    L11:
        if (r15 != null) goto L13;
    L15:
        boolean r9 = false;
    L16:
        if (r20 == true) goto L22;
        if (r15 != null) goto L19;
    L21:
        boolean r10 = false;
    L24:
        return new fd(r12, r13, r14, r15, r16, r17, r18, r8, r9, r10);
    L19:
        if (d(r15) == false) goto L21;
    L22:
        r10 = true;
        goto L24
    L13:
        if (f(r15) == false) goto L15;
        r9 = true;
    L10:
        r8 = false;
        goto L11
    }

    private void a(String r3) {
        kc.a("MediaCodecInfo", "AssumedSupport [" + r3 + "] [" + this.a + ", " + this.b + "] [" + yp.e + "]");
    }

    private static boolean a(MediaCodecInfo.VideoCapabilities r3, int r4, int r5, double r6) {
        Point r7 = a(r3, r4, r5);
        int r8 = r7.x;
        int r9 = r7.y;
        if (r6 == (-1.0d)) goto L10;
        if (r6 < 1.0d) goto L10;
        return r3.areSizeAndRateSupported(r8, r9, Math.floor(r6));
    L10:
        return r3.isSizeSupported(r8, r9);
    }

    private static MediaCodecInfo.CodecProfileLevel[] a(MediaCodecInfo.CodecCapabilities r3) {
        if (r3 == null) goto L7;
        MediaCodecInfo.VideoCapabilities r4 = r3.getVideoCapabilities();
        if (r4 == null) goto L7;
        int r5 = ((Integer) r4.getBitrateRange().getUpper()).intValue();
    L9:
        if (r5 < 180000000) goto L12;
        int r6 = Segment.SHARE_MINIMUM;
    L39:
        MediaCodecInfo.CodecProfileLevel r1 = new MediaCodecInfo.CodecProfileLevel();
        r1.profile = 1;
        r1.level = r6;
        return new MediaCodecInfo.CodecProfileLevel[]{r1};
    L12:
        if (r5 < 120000000) goto L15;
        r6 = 512;
        goto L39
    L15:
        if (r5 < 60000000) goto L18;
        r6 = 256;
        goto L39
    L18:
        if (r5 < 30000000) goto L21;
        r6 = TJ.FLAG_FORCESSE3;
        goto L39
    L21:
        if (r5 < 18000000) goto L24;
        r6 = 64;
        goto L39
    L24:
        if (r5 < 12000000) goto L27;
        r6 = 32;
        goto L39
    L27:
        if (r5 < 7200000) goto L30;
        r6 = 16;
        goto L39
    L30:
        if (r5 < 3600000) goto L33;
        r6 = 8;
        goto L39
    L33:
        if (r5 < 1800000) goto L36;
        r6 = 4;
        goto L39
    L36:
        if (r5 < 800000) goto L38;
        r6 = 2;
        goto L39
    L38:
        r6 = 1;
    L7:
        r5 = 0;
        goto L9
    }

    private void b(String r3) {
        kc.a("MediaCodecInfo", "NoSupport [" + r3 + "] [" + this.a + ", " + this.b + "] [" + yp.e + "]");
    }

    private static boolean b(MediaCodecInfo.CodecCapabilities r2) {
        if (yp.a >= 19) goto L5;
    L7:
        return false;
    L5:
        if (c(r2) == false) goto L7;
        return true;
    }

    private static boolean c(MediaCodecInfo.CodecCapabilities r1) {
        return r1.isFeatureSupported("adaptive-playback");
    }

    private static boolean c(String r1) {
        return "audio/opus".equals(r1);
    }

    private static boolean d(MediaCodecInfo.CodecCapabilities r2) {
        if (yp.a >= 21) goto L5;
    L7:
        return false;
    L5:
        if (e(r2) == false) goto L7;
        return true;
    }

    private static boolean d(String r2) {
        if (yp.d.startsWith("SM-T230") == true) goto L5;
    L7:
        return false;
    L5:
        if ("OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(r2) == false) goto L7;
        return true;
    }

    private static boolean e(MediaCodecInfo.CodecCapabilities r1) {
        return r1.isFeatureSupported("secure-playback");
    }

    private static boolean e(String r2) {
        if (yp.a > 22) goto L13;
        String r0 = yp.d;
        if ("ODROID-XU3".equals(r0) == true) goto L9;
        if ("Nexus 10".equals(r0) == false) goto L13;
    L9:
        if ("OMX.Exynos.AVC.Decoder".equals(r2) == false) goto L11;
    L12:
        return true;
    L11:
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r2) == true) goto L12;
    L13:
        return false;
    }

    private static boolean f(MediaCodecInfo.CodecCapabilities r2) {
        if (yp.a >= 21) goto L5;
    L7:
        return false;
    L5:
        if (g(r2) == false) goto L7;
        return true;
    }

    private static final boolean f(String r1) {
        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(r1) == true) goto L5;
        return true;
    L5:
        if ("mcv5a".equals(yp.b) == false) goto L10;
        return false;
    L10:
        return true;
    }

    private static boolean g(MediaCodecInfo.CodecCapabilities r1) {
        return r1.isFeatureSupported("tunneled-playback");
    }

    public Point a(int r3, int r4) {
        MediaCodecInfo.CodecCapabilities r0 = this.d;
        if (r0 != null) goto L5;
        return null;
    L5:
        MediaCodecInfo.VideoCapabilities r1 = r0.getVideoCapabilities();
        if (r1 != null) goto L9;
        return null;
    L9:
        return a(r1, r3, r4);
    }

    public o5 a(d9 r14, d9 r15) {
        if (yp.a(r14.m, r15.m) == true) goto L5;
        int r0 = 8;
    L7:
        if (this.k == false) goto L35;
        if (r14.u == r15.u) goto L12;
        r0 = r0 | Segment.SHARE_MINIMUM;
    L12:
        if (this.e == true) goto L19;
        if (r14.r == r15.r) goto L16;
    L17:
        r0 = r0 | 512;
        goto L19
    L16:
        if (r14.s != r15.s) goto L17;
    L19:
        if (yp.a(r14.y, r15.y) == true) goto L22;
        r0 = r0 | 2048;
    L22:
        if (d(this.a) == true) goto L24;
    L26:
        if (r0 != 0) goto L33;
        String r2 = this.a;
        if (r14.a(r15) == false) goto L30;
        int r5 = 3;
    L32:
        return new o5(r2, r14, r15, r5, 0);
    L30:
        r5 = 2;
    L33:
        int r12 = r0;
        return new o5(this.a, r14, r15, 0, r12);
    L24:
        if (r14.a(r15) == true) goto L26;
        r0 = r0 | 2;
        goto L26
    L35:
        if (r14.z == r15.z) goto L38;
        r0 = r0 | 4096;
    L38:
        if (r14.A == r15.A) goto L41;
        r0 = r0 | Segment.SIZE;
    L41:
        if (r14.B == r15.B) goto L43;
        r0 = r0 | 16384;
    L43:
        if (r0 != 0) goto L55;
        if ("audio/mp4a-latm".equals(this.b) == false) goto L55;
        Pair r1 = id.a(r14);
        Pair r3 = id.a(r15);
        if (r1 == null) goto L55;
        if (r3 == null) goto L55;
        int r4 = ((Integer) r1.first).intValue();
        int r6 = ((Integer) r3.first).intValue();
        if (r4 != 42) goto L55;
        if (r6 != 42) goto L55;
        return new o5(this.a, r14, r15, 3, 0);
    L55:
        if (r14.a(r15) == true) goto L58;
        r0 = r0 | 32;
    L58:
        if (c(this.b) == false) goto L60;
        r0 = r0 | 2;
    L60:
        if (r0 != 0) goto L33;
        return new o5(this.a, r14, r15, 1, 0);
    L5:
        r0 = 0;
        goto L7
    }

    public boolean a(int r5) {
        MediaCodecInfo.CodecCapabilities r0 = this.d;
        if (r0 != null) goto L7;
        String r6 = "channelCount.caps";
    L5:
        b(r6);
        return false;
    L7:
        MediaCodecInfo.AudioCapabilities r1 = r0.getAudioCapabilities();
        if (r1 != null) goto L11;
        r6 = "channelCount.aCaps";
        goto L5
    L11:
        if (a(this.a, this.b, r1.getMaxInputChannelCount()) >= r5) goto L13;
        r6 = "channelCount.support, " + r5;
        goto L5
    L13:
        return true;
    }

    public boolean a(int r5, int r6, double r7) {
        MediaCodecInfo.CodecCapabilities r0 = this.d;
        if (r0 != null) goto L7;
        String r8 = "sizeAndRate.caps";
    L5:
        b(r8);
        return false;
    L7:
        MediaCodecInfo.VideoCapabilities r1 = r0.getVideoCapabilities();
        if (r1 != null) goto L11;
        r8 = "sizeAndRate.vCaps";
        goto L5
    L11:
        if (a(r1, r5, r6, r7) == false) goto L13;
        return true;
    L13:
        if (r5 < r6) goto L15;
    L20:
        r8 = "sizeAndRate.support, " + r5 + "x" + r6 + "x" + r7;
        goto L5
    L15:
        if (f(this.a) == false) goto L20;
        if (a(r1, r6, r5, r7) == false) goto L20;
        a("sizeAndRate.rotated, " + r5 + "x" + r6 + "x" + r7);
        return true;
    }

    public boolean a(d9 r12) {
        String r0 = r12.j;
        if (r0 != null) goto L5;
    L39:
        return true;
    L5:
        if (this.b == null) goto L39;
        String r1 = df.b(r0);
        if (r1 != null) goto L11;
        return true;
    L11:
        if (this.b.equals(r1) == true) goto L15;
        StringBuilder r2 = new StringBuilder();
        String r3 = "codec.mime ";
    L13:
        r2.append(r3);
        r2.append(r12.j);
        r2.append(", ");
        r2.append(r1);
        b(r2.toString());
        return false;
    L15:
        Pair r4 = id.a(r12);
        if (r4 != null) goto L18;
        return true;
    L18:
        int r5 = ((Integer) r4.first).intValue();
        int r6 = ((Integer) r4.second).intValue();
        if (this.k == false) goto L21;
    L23:
        MediaCodecInfo.CodecProfileLevel[] r7 = a();
        if (yp.a <= 23) goto L26;
    L30:
        int r8 = r7.length;
        int r9 = 0;
    L31:
        if (r9 >= r8) goto L38;
        MediaCodecInfo.CodecProfileLevel r10 = r7[r9];
        if (r10.profile != r5) goto L37;
        if (r10.level < r6) goto L37;
        return true;
    L37:
        r9 = r9 + 1;
        goto L31
    L38:
        r2 = new StringBuilder();
        r3 = "codec.profileLevel, ";
        goto L13
    L26:
        if ("video/x-vnd.on2.vp9".equals(this.b) == false) goto L30;
        if (r7.length != 0) goto L30;
        r7 = a(this.d);
        goto L30
    L21:
        if (r5 == 42) goto L23;
        return true;
    }

    public MediaCodecInfo.CodecProfileLevel[] a() {
        MediaCodecInfo.CodecCapabilities r0 = this.d;
        if (r0 == null) goto L7;
        MediaCodecInfo.CodecProfileLevel[] r1 = r0.profileLevels;
        if (r1 == null) goto L7;
        return r1;
    L7:
        return new MediaCodecInfo.CodecProfileLevel[0];
    }

    public boolean b() {
        if (yp.a >= 29) goto L5;
    L13:
        return false;
    L5:
        if ("video/x-vnd.on2.vp9".equals(this.b) == false) goto L13;
        MediaCodecInfo.CodecProfileLevel[] r0 = a();
        int r2 = r0.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L13;
        if (r0[r3].profile == 16384) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return true;
    }

    public boolean b(int r4) {
        MediaCodecInfo.CodecCapabilities r0 = this.d;
        if (r0 != null) goto L7;
        String r5 = "sampleRate.caps";
    L5:
        b(r5);
        return false;
    L7:
        MediaCodecInfo.AudioCapabilities r1 = r0.getAudioCapabilities();
        if (r1 != null) goto L11;
        r5 = "sampleRate.aCaps";
        goto L5
    L11:
        if (r1.isSampleRateSupported(r4) == true) goto L13;
        r5 = "sampleRate.support, " + r4;
        goto L5
    L13:
        return true;
    }

    public boolean b(d9 r7) {
        boolean r1 = false;
        if (a(r7) == true) goto L6;
        return false;
    L6:
        if (this.k == false) goto L24;
        int r0 = r7.r;
        if (r0 <= 0) goto L22;
        int r4 = r7.s;
        if (r4 <= 0) goto L22;
        if (yp.a < 21) goto L17;
        return a(r0, r4, r7.t);
    L17:
        if ((r0 * r4) > id.b()) goto L19;
        r1 = true;
    L19:
        if (r1 == true) goto L21;
        b("legacyFrameSize, " + r7.r + "x" + r7.s);
    L21:
        return r1;
    L22:
        return true;
    L24:
        if (yp.a < 21) goto L33;
        int r2 = r7.A;
        if (r2 != (-1)) goto L28;
    L29:
        int r8 = r7.z;
        if (r8 == (-1)) goto L33;
        if (a(r8) == true) goto L33;
        return false;
    L28:
        if (b(r2) == true) goto L29;
        return false;
    L33:
        return true;
    }

    public boolean c(d9 r2) {
        if (this.k == true) goto L5;
        Pair r3 = id.a(r2);
        if (r3 != null) goto L9;
    L11:
        return false;
    L9:
        if (((Integer) r3.first).intValue() != 42) goto L11;
        return true;
    L5:
        return this.e;
    }

    public String toString() {
        return this.a;
    }
}
