package com.applovin.impl;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class id {
    private static final Pattern a = null;
    private static final HashMap b = null;
    private static int c;

    static /* synthetic */ class a {
    }

    private static final class b {
        public final String a;
        public final boolean b;
        public final boolean c;

        public b(String r1, boolean r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L19:
            return false;
        L8:
            if (r5.getClass() != b.class) goto L19;
            b r6 = (b) r5;
            if (TextUtils.equals(this.a, r6.a) == true) goto L13;
        L17:
            return false;
        L13:
            if (this.b != r6.b) goto L17;
            if (this.c != r6.c) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = (this.a.hashCode() + 31) * 31;
            int r2 = 1231;
            if (this.b == false) goto L5;
            int r1 = 1231;
        L6:
            int r3 = (r0 + r1) * 31;
            if (this.c == true) goto L11;
            r2 = 1237;
        L11:
            return r3 + r2;
        L5:
            r1 = 1237;
            goto L6
        }
    }

    public static class c extends Exception {
        private c(Throwable r2) {
            super("Failed to query underlying media codecs", r2);
        }

        /* synthetic */ c(Throwable r1, a r2) {
            this(r1);
        }
    }

    private interface d {
        int a();

        MediaCodecInfo a(int r1);

        boolean a(String r1, String r2, MediaCodecInfo.CodecCapabilities r3);

        boolean b();

        boolean b(String r1, String r2, MediaCodecInfo.CodecCapabilities r3);
    }

    private static final class e implements d {
        private e() {
        }

        /* synthetic */ e(a r1) {
            this();
        }

        @Override // com.applovin.impl.id.d
        public int a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.applovin.impl.id.d
        public MediaCodecInfo a(int r1) {
            return MediaCodecList.getCodecInfoAt(r1);
        }

        @Override // com.applovin.impl.id.d
        public boolean a(String r1, String r2, MediaCodecInfo.CodecCapabilities r3) {
            return false;
        }

        @Override // com.applovin.impl.id.d
        public boolean b() {
            return false;
        }

        @Override // com.applovin.impl.id.d
        public boolean b(String r1, String r2, MediaCodecInfo.CodecCapabilities r3) {
            if ("secure-playback".equals(r1) == true) goto L5;
        L7:
            return false;
        L5:
            if ("video/avc".equals(r2) == false) goto L7;
            return true;
        }
    }

    private static final class f implements d {
        private final int a;
        private MediaCodecInfo[] b;

        public f(boolean r1, boolean r2) {
            if (r1 == true) goto L7;
            if (r2 == true) goto L7;
            int r3 = 0;
        L8:
            this.a = r3;
            return;
        L7:
            r3 = 1;
            goto L8
        }

        private void c() {
            if (this.b != null) goto L6;
            this.b = new MediaCodecList(this.a).getCodecInfos();
            return;
        }

        @Override // com.applovin.impl.id.d
        public int a() {
            c();
            return this.b.length;
        }

        @Override // com.applovin.impl.id.d
        public MediaCodecInfo a(int r2) {
            c();
            return this.b[r2];
        }

        @Override // com.applovin.impl.id.d
        public boolean a(String r1, String r2, MediaCodecInfo.CodecCapabilities r3) {
            return r3.isFeatureRequired(r1);
        }

        @Override // com.applovin.impl.id.d
        public boolean b() {
            return true;
        }

        @Override // com.applovin.impl.id.d
        public boolean b(String r1, String r2, MediaCodecInfo.CodecCapabilities r3) {
            return r3.isFeatureSupported(r1);
        }
    }

    private interface g {
        int a(Object r1);
    }

    static {
        a = Pattern.compile("^\\D?(\\d+)$");
        b = new HashMap();
        c = -1;
    }

    private static int a(int r0) {
        switch(r0) {
            case 0: goto L51;
            case 1: goto L49;
            case 2: goto L47;
            case 3: goto L45;
            case 4: goto L43;
            case 5: goto L41;
            case 6: goto L39;
            case 7: goto L37;
            case 8: goto L35;
            case 9: goto L33;
            case 10: goto L31;
            case 11: goto L29;
            case 12: goto L27;
            case 13: goto L25;
            case 14: goto L23;
            case 15: goto L21;
            case 16: goto L19;
            case 17: goto L17;
            case 18: goto L15;
            case 19: goto L13;
            case 20: goto L11;
            case 21: goto L9;
            case 22: goto L7;
            case 23: goto L5;
            default: goto L3;
        };
    L3:
        return -1;
    L5:
        return 8388608;
    L7:
        return 4194304;
    L9:
        return 2097152;
    L11:
        return 1048576;
    L13:
        return 524288;
    L15:
        return 262144;
    L17:
        return 131072;
    L19:
        return 65536;
    L21:
        return 32768;
    L23:
        return 16384;
    L25:
        return Segment.SIZE;
    L27:
        return 4096;
    L29:
        return 2048;
    L31:
        return Segment.SHARE_MINIMUM;
    L33:
        return 512;
    L35:
        return 256;
    L37:
        return TJ.FLAG_FORCESSE3;
    L39:
        return 64;
    L41:
        return 32;
    L43:
        return 16;
    L45:
        return 8;
    L47:
        return 4;
    L49:
        return 2;
    L51:
        return 1;
    }

    private static /* synthetic */ int a(d9 r0, fd r1) {
        return r1.b(r0) ? 1 : 0;
    L4:
        return -1;
    }

    private static /* synthetic */ int a(fd r2) {
        String r3 = r2.a;
        if (r3.startsWith("OMX.google") == false) goto L5;
        return 1;
    L5:
        if (r3.startsWith("c2.android") == false) goto L8;
        return 1;
    L8:
        if (yp.a < 26) goto L10;
        return 0;
    L10:
        if (r3.equals("OMX.MTK.AUDIO.DECODER.RAW") == false) goto L17;
        return -1;
    L17:
        return 0;
    }

    private static /* synthetic */ int a(g r0, Object r1, Object r2) {
        return r0.a(r2) - r0.a(r1);
    }

    public static Pair a(d9 r6) {
        String r0 = r6.j;
        if (r0 != null) goto L5;
        return null;
    L5:
        String[] r1 = r0.split("\\.");
        if ("video/dolby-vision".equals(r6.m) == true) goto L8;
        byte r2 = 0;
        String r3 = r1[0];
        r3.hashCode();
        switch(r3.hashCode()) {
            case 3004662: goto L37;
            case 3006243: goto L33;
            case 3006244: goto L29;
            case 3199032: goto L25;
            case 3214780: goto L21;
            case 3356560: goto L17;
            case 3624515: goto L13;
            default: goto L11;
        };
    L11:
        r2 = -1;
    L39:
        switch(r2) {
            case 0: goto L50;
            case 1: goto L48;
            case 2: goto L48;
            case 3: goto L46;
            case 4: goto L46;
            case 5: goto L44;
            case 6: goto L42;
            default: goto L40;
        };
    L40:
        return null;
    L42:
        return e(r6.j, r1);
    L44:
        return a(r6.j, r1);
    L46:
        return d(r6.j, r1);
    L48:
        return b(r6.j, r1);
    L50:
        return a(r6.j, r1, r6.y);
    L13:
        if (r3.equals("vp09") == false) goto L11;
        r2 = 6;
        goto L39
    L17:
        if (r3.equals("mp4a") == false) goto L11;
        r2 = 5;
        goto L39
    L21:
        if (r3.equals("hvc1") == false) goto L11;
        r2 = 4;
        goto L39
    L25:
        if (r3.equals("hev1") == false) goto L11;
        r2 = 3;
        goto L39
    L29:
        if (r3.equals("avc2") == false) goto L11;
        r2 = 2;
        goto L39
    L33:
        if (r3.equals("avc1") == false) goto L11;
        r2 = 1;
        goto L39
    L37:
        if (r3.equals("av01") == true) goto L39;
    L8:
        return c(r6.j, r1);
    }

    private static Pair a(String r5, String[] r6) {
        if (r6.length == 3) goto L15;
        kc.d("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + r5);
        return null;
    L15:
    L13:
        kc.d("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + r5);
    L14:
        return null;
    L8:
        if ("audio/mp4a-latm".equals(df.a(Integer.parseInt(r6[1], 16))) == false) goto L14;
        int r7 = e(Integer.parseInt(r6[2]));     // Catch: NumberFormatException -> L13
        if (r7 == (-1)) goto L14;
        return new Pair(Integer.valueOf(r7), 0);
    }

    private static Pair a(String r8, String[] r9, p3 r10) {
        if (r9.length >= 4) goto L9;
        StringBuilder r11 = new StringBuilder();
    L5:
        r11.append("Ignoring malformed AV1 codec string: ");
        r11.append(r8);
    L6:
        String r12 = r11.toString();
    L7:
        kc.d("MediaCodecUtil", r12);
        return null;
    L9:
        int r0 = 1;
        int r4 = Integer.parseInt(r9[1]);     // Catch: NumberFormatException -> L35
        int r6 = Integer.parseInt(r9[2].substring(0, 2));     // Catch: NumberFormatException -> L35
        int r13 = Integer.parseInt(r9[3]);     // Catch: NumberFormatException -> L35
        if (r4 == 0) goto L15;
        StringBuilder r14 = new StringBuilder();
        r14.append("Unknown AV1 profile: ");
        r14.append(r4);
    L13:
        r12 = r14.toString();
        goto L7
    L15:
        if (r13 != 8) goto L17;
    L19:
        if (r13 == 8) goto L30;
        if (r10 != null) goto L23;
    L29:
        r0 = 2;
        goto L30
    L23:
        if (r10.d != null) goto L28;
        int r15 = r10.c;
        if (r15 == 7) goto L28;
        if (r15 != 6) goto L29;
    L28:
        r0 = 4096;
    L30:
        int r16 = a(r6);
        if (r16 != (-1)) goto L34;
        r14 = new StringBuilder();
        r14.append("Unknown AV1 level: ");
        r14.append(r6);
        goto L13
    L34:
        return new Pair(Integer.valueOf(r0), Integer.valueOf(r16));
    L17:
        if (r13 == 10) goto L19;
        r11 = new StringBuilder();
        r11.append("Unknown AV1 bit depth: ");
        r11.append(r13);
    L35:
        r11 = new StringBuilder();
        goto L5
    }

    public static fd a() {
        return a("audio/raw", false, false);
    }

    public static fd a(String r0, boolean r1, boolean r2) {
        List r3 = b(r0, r1, r2);
        if (r3.isEmpty() == false) goto L6;
        return null;
    L6:
        return (fd) r3.get(0);
    }

    private static Integer a(String r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        byte r1 = -1;
        switch(r7.hashCode()) {
            case 1537: goto L57;
            case 1538: goto L53;
            case 1539: goto L49;
            case 1540: goto L45;
            case 1541: goto L41;
            case 1542: goto L37;
            case 1543: goto L33;
            case 1544: goto L29;
            case 1545: goto L25;
            case 1567: goto L21;
            case 1568: goto L17;
            case 1569: goto L13;
            case 1570: goto L9;
            default: goto L60;
        };
    L60:
        switch(r1) {
            case 0: goto L80;
            case 1: goto L78;
            case 2: goto L76;
            case 3: goto L74;
            case 4: goto L72;
            case 5: goto L71;
            case 6: goto L70;
            case 7: goto L69;
            case 8: goto L68;
            case 9: goto L67;
            case 10: goto L66;
            case 11: goto L65;
            case 12: goto L62;
            default: goto L61;
        };
    L61:
        return null;
    L62:
        int r8 = 4096;
    L64:
        return Integer.valueOf(r8);
    L65:
        r8 = 2048;
        goto L64
    L66:
        r8 = Segment.SHARE_MINIMUM;
        goto L64
    L67:
        r8 = 512;
        goto L64
    L68:
        r8 = 256;
        goto L64
    L69:
        r8 = TJ.FLAG_FORCESSE3;
        goto L64
    L70:
        r8 = 64;
        goto L64
    L71:
        r8 = 32;
        goto L64
    L72:
        r8 = 16;
        goto L64
    L74:
        return 8;
    L76:
        return 4;
    L78:
        return 2;
    L80:
        return 1;
    L9:
        if (r7.equals("13") == false) goto L60;
        r1 = 12;
        goto L60
    L13:
        if (r7.equals("12") == false) goto L60;
        r1 = 11;
        goto L60
    L17:
        if (r7.equals("11") == false) goto L60;
        r1 = 10;
        goto L60
    L21:
        if (r7.equals("10") == false) goto L60;
        r1 = 9;
        goto L60
    L25:
        if (r7.equals("09") == false) goto L60;
        r1 = 8;
        goto L60
    L29:
        if (r7.equals("08") == false) goto L60;
        r1 = 7;
        goto L60
    L33:
        if (r7.equals("07") == false) goto L60;
        r1 = 6;
        goto L60
    L37:
        if (r7.equals("06") == false) goto L60;
        r1 = 5;
        goto L60
    L41:
        if (r7.equals("05") == false) goto L60;
        r1 = 4;
        goto L60
    L45:
        if (r7.equals("04") == false) goto L60;
        r1 = 3;
        goto L60
    L49:
        if (r7.equals("03") == false) goto L60;
        r1 = 2;
        goto L60
    L53:
        if (r7.equals("02") == false) goto L60;
        r1 = 1;
        goto L60
    L57:
        if (r7.equals(HiAnalyticsConstant.KeyAndValue.NUMBER_01) == false) goto L60;
        r1 = 0;
        goto L60
    }

    private static String a(MediaCodecInfo r4, String r5, String r6) {
        String[] r7 = r4.getSupportedTypes();
        int r0 = r7.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        String r2 = r7[r1];
        if (r2.equalsIgnoreCase(r6) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L9:
        if (r6.equals("video/dolby-vision") == false) goto L21;
        if ("OMX.MS.HEVCDV.Decoder".equals(r5) == false) goto L15;
        return "video/hevcdv";
    L15:
        if ("OMX.RTK.video.decoder".equals(r5) == false) goto L17;
        return "video/dv_hevc";
    L17:
        if ("OMX.realtek.video.decoder.tunneled".equals(r5) == true) goto L36;
        return null;
    L36:
        return "video/dv_hevc";
    L21:
        if (r6.equals("audio/alac") == false) goto L27;
        if ("OMX.lge.alac.decoder".equals(r5) == false) goto L27;
        return "audio/x-lg-alac";
    L27:
        if (r6.equals("audio/flac") == true) goto L29;
        return null;
    L29:
        if ("OMX.lge.flac.decoder".equals(r5) == false) goto L38;
        return "audio/x-lg-flac";
    L38:
        return null;
    }

    private static ArrayList a(b r24, d r25) {
        b r1 = r24;
        ArrayList r5 = new ArrayList();     // Catch: Exception -> L64
        String r15 = r1.a;     // Catch: Exception -> L64
        int r14 = r25.a();     // Catch: Exception -> L64
        boolean r13 = r25.b();     // Catch: Exception -> L64
        int r12 = 0;
    L4:
        if (r12 >= r14) goto L63;
        MediaCodecInfo r0 = r25.a(r12);     // Catch: Exception -> L64
        if (a(r0) == false) goto L8;
    L7:
        int r22 = r12;
        boolean r23 = r13;
        int r18 = r14;
    L60:
        r12 = r22 + 1;     // Catch: Exception -> L64
        r1 = r24;
        r14 = r18;
        r13 = r23;
        goto L4
    L8:
        String r11 = r0.getName();     // Catch: Exception -> L64
        if (a(r0, r11, r13, r15) == false) goto L7;
        String r10 = a(r0, r11, r15);     // Catch: Exception -> L64
        if (r10 == null) goto L7;
        MediaCodecInfo.CodecCapabilities r9 = r0.getCapabilitiesForType(r10);     // Catch: Exception -> L52
        boolean r6 = r25.b("tunneled-playback", r10, r9);     // Catch: Exception -> L52
        boolean r7 = r25.a("tunneled-playback", r10, r9);     // Catch: Exception -> L52
        boolean r8 = r1.c;     // Catch: Exception -> L52
        if (r8 == true) goto L17;
        if (r7 == true) goto L7;
    L17:
        if (r8 == false) goto L20;
        if (r6 == false) goto L7;
    L20:
        boolean r16 = r25.b("secure-playback", r10, r9);     // Catch: Exception -> L52
        boolean r17 = r25.a("secure-playback", r10, r9);     // Catch: Exception -> L52
        boolean r19 = r1.b;     // Catch: Exception -> L52
        if (r19 == true) goto L23;
        if (r17 == true) goto L7;
    L23:
        if (r19 == false) goto L26;
        if (r16 == false) goto L7;
    L26:
        boolean r110 = c(r0);     // Catch: Exception -> L52
        boolean r111 = e(r0);     // Catch: Exception -> L52
        boolean r2 = g(r0);     // Catch: Exception -> L52
        if (r13 == false) goto L30;
        if (r1.b != r16) goto L30;
    L33:
        String r20 = r10;
        r22 = r12;
        r23 = r13;
        r18 = r14;
        r5.add(fd.a(r11, r15, r10, r9, r110, r111, r2, false, false));     // Catch: Exception -> L35
    L35:
        e = e;
        String r3 = r11;
    L56:
        if (yp.a > 23) goto L61;
        if (r5.isEmpty() == true) goto L61;
        kc.b("MediaCodecUtil", "Skipping codec " + r3 + " (failed to query capabilities)");     // Catch: Exception -> L64
    L61:
        kc.b("MediaCodecUtil", "Failed to query codec " + r3 + " (" + r20 + ")");     // Catch: Exception -> L64
        throw e;     // Catch: Exception -> L64
    L30:
        if (r13 == false) goto L75;
    L39:
        r20 = r10;
        r22 = r12;
        r23 = r13;
        r18 = r14;
        if (r23 == true) goto L60;
        if (r16 == false) goto L60;
        StringBuilder r21 = new StringBuilder();     // Catch: Exception -> L35
        r21.append(r11);     // Catch: Exception -> L50
        r21.append(".secure");     // Catch: Exception -> L50
        r3 = r11;
        r5.add(fd.a(r21.toString(), r15, r20, r9, r110, r111, r2, false, true));     // Catch: Exception -> L48
        return r5;
    L48:
        e = e;
    L50:
        e = e;
        r3 = r11;
        goto L56
    L75:
        if (r1.b == true) goto L39;
    L37:
        e = e;
        r20 = r10;
        r22 = r12;
        r23 = r13;
        r18 = r14;
        r3 = r11;
    L52:
        e = e;
        r20 = r10;
        r3 = r11;
        r22 = r12;
        r23 = r13;
        r18 = r14;
        goto L56
    L63:
        return r5;
    L64:
        e = move-exception;
        throw new c(e, null);
    }

    public static List a(List r1, final d9 r2) {
        ArrayList r0 = new ArrayList(r1);
        a(r0, new oy(r2));
        return r0;
    }

    private static void a(String r11, List r12) {
        if ("audio/raw".equals(r11) == true) goto L5;
    L14:
        int r13 = yp.a;
        if (r13 >= 21) goto L26;
        if (r12.size() <= 1) goto L26;
        String r2 = ((fd) r12.get(0)).a;
        if ("OMX.SEC.mp3.dec".equals(r2) == false) goto L21;
    L24:
        a(r12, new ny());
        goto L26
    L21:
        if ("OMX.SEC.MP3.Decoder".equals(r2) == true) goto L24;
        if ("OMX.brcm.audio.mp3.decoder".equals(r2) == true) goto L24;
    L26:
        if (r13 < 32) goto L28;
        return;
    L28:
        if (r12.size() > 1) goto L30;
        return;
    L30:
        if ("OMX.qti.audio.decoder.flac".equals(((fd) r12.get(0)).a) == false) goto L35;
        r12.add((fd) r12.remove(0));
        return;
    L35:
        return;
    L5:
        if (yp.a < 26) goto L7;
    L13:
        a(r12, new my());
        goto L14
    L7:
        if (yp.b.equals("R9") == false) goto L13;
        if (r12.size() != 1) goto L13;
        if (((fd) r12.get(0)).a.equals("OMX.MTK.AUDIO.DECODER.RAW") == false) goto L13;
        r12.add(fd.a("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
        goto L13
    }

    private static void a(List r1, final g r2) {
        Collections.sort(r1, new ly(r2));
    }

    private static boolean a(MediaCodecInfo r2) {
        if (yp.a >= 29) goto L5;
    L7:
        return false;
    L5:
        if (b(r2) == false) goto L7;
        return true;
    }

    private static boolean a(MediaCodecInfo r4, String r5, boolean r6, String r7) {
        if (r4.isEncoder() == true) goto L130;
        if (r6 == false) goto L6;
    L8:
        int r8 = yp.a;
        if (r8 >= 21) goto L24;
        if ("CIPAACDecoder".equals(r5) == false) goto L13;
    L22:
        return false;
    L13:
        if ("CIPMP3Decoder".equals(r5) == true) goto L22;
        if ("CIPVorbisDecoder".equals(r5) == true) goto L22;
        if ("CIPAMRNBDecoder".equals(r5) == true) goto L22;
        if ("AACDecoder".equals(r5) == true) goto L22;
        if ("MP3Decoder".equals(r5) == true) goto L22;
    L24:
        if (r8 >= 18) goto L35;
        if ("OMX.MTK.AUDIO.DECODER.AAC".equals(r5) == false) goto L35;
        String r9 = yp.b;
        if ("a70".equals(r9) == false) goto L30;
    L33:
        return false;
    L30:
        if ("Xiaomi".equals(yp.c) == false) goto L35;
        if (r9.startsWith("HM") == true) goto L33;
    L35:
        if (r8 == 16) goto L37;
    L63:
        if (r8 != 16) goto L76;
        if ("OMX.qcom.audio.decoder.aac".equals(r5) == false) goto L76;
        String r10 = yp.b;
        if ("C1504".equals(r10) == false) goto L69;
    L74:
        return false;
    L69:
        if ("C1505".equals(r10) == true) goto L74;
        if ("C1604".equals(r10) == true) goto L74;
        if ("C1605".equals(r10) == true) goto L74;
    L76:
        if (r8 >= 24) goto L101;
        if ("OMX.SEC.aac.dec".equals(r5) == true) goto L82;
        if ("OMX.Exynos.AAC.Decoder".equals(r5) == false) goto L101;
    L82:
        if ("samsung".equals(yp.c) == false) goto L101;
        String r11 = yp.b;
        if (r11.startsWith("zeroflte") == false) goto L86;
    L99:
        return false;
    L86:
        if (r11.startsWith("zerolte") == true) goto L99;
        if (r11.startsWith("zenlte") == true) goto L99;
        if ("SC-05G".equals(r11) == true) goto L99;
        if ("marinelteatt".equals(r11) == true) goto L99;
        if ("404SC".equals(r11) == true) goto L99;
        if ("SC-04G".equals(r11) == true) goto L99;
        if ("SCV31".equals(r11) == true) goto L99;
    L101:
        if (r8 <= 19) goto L103;
    L117:
        if (r8 > 19) goto L124;
        if (yp.b.startsWith("jflte") == false) goto L124;
        if ("OMX.qcom.video.decoder.vp8".equals(r5) == false) goto L124;
        return false;
    L124:
        if ("audio/eac3-joc".equals(r7) == true) goto L126;
        return true;
    L126:
        if ("OMX.MTK.AUDIO.DECODER.DSPAC3".equals(r5) == false) goto L131;
        return false;
    L131:
        return true;
    L103:
        if ("OMX.SEC.vp8.dec".equals(r5) == false) goto L117;
        if ("samsung".equals(yp.c) == false) goto L117;
        String r1 = yp.b;
        if (r1.startsWith("d2") == false) goto L109;
    L116:
        return false;
    L109:
        if (r1.startsWith("serrano") == true) goto L116;
        if (r1.startsWith("jflte") == true) goto L116;
        if (r1.startsWith("santos") == true) goto L116;
        if (r1.startsWith("t0") == false) goto L117;
    L37:
        if ("OMX.qcom.audio.decoder.mp3".equals(r5) == false) goto L63;
        String r2 = yp.b;
        if ("dlxu".equals(r2) == false) goto L41;
    L62:
        return false;
    L41:
        if ("protou".equals(r2) == true) goto L62;
        if ("ville".equals(r2) == true) goto L62;
        if ("villeplus".equals(r2) == true) goto L62;
        if ("villec2".equals(r2) == true) goto L62;
        if (r2.startsWith("gee") == true) goto L62;
        if ("C6602".equals(r2) == true) goto L62;
        if ("C6603".equals(r2) == true) goto L62;
        if ("C6606".equals(r2) == true) goto L62;
        if ("C6616".equals(r2) == true) goto L62;
        if ("L36h".equals(r2) == true) goto L62;
        if ("SO-02E".equals(r2) == false) goto L63;
    L6:
        if (r5.endsWith(".secure") == false) goto L8;
    L130:
        return false;
    }

    public static int b() {
        if (c != (-1)) goto L16;
        int r1 = 0;
        fd r0 = a("video/avc", false, false);
        if (r0 == null) goto L14;
        MediaCodecInfo.CodecProfileLevel[] r2 = r0.a();
        int r3 = r2.length;
        int r4 = 0;
    L7:
        if (r1 >= r3) goto L10;
        r4 = Math.max(c(r2[r1].level), r4);
        r1 = r1 + 1;
        goto L7
    L10:
        if (yp.a < 21) goto L12;
        int r5 = 345600;
    L13:
        r1 = Math.max(r4, r5);
        goto L14
    L12:
        r5 = 172800;
    L14:
        c = r1;
    L16:
        return c;
    }

    private static int b(int r0) {
        switch(r0) {
            case 10: goto L39;
            case 11: goto L37;
            case 12: goto L35;
            case 13: goto L33;
            default: goto L3;
        };
    L3:
        switch(r0) {
            case 20: goto L31;
            case 21: goto L29;
            case 22: goto L27;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 30: goto L25;
            case 31: goto L23;
            case 32: goto L21;
            default: goto L5;
        };
    L5:
        switch(r0) {
            case 40: goto L19;
            case 41: goto L17;
            case 42: goto L15;
            default: goto L6;
        };
    L6:
        switch(r0) {
            case 50: goto L13;
            case 51: goto L11;
            case 52: goto L9;
            default: goto L7;
        };
    L7:
        return -1;
    L9:
        return 65536;
    L11:
        return 32768;
    L13:
        return 16384;
    L15:
        return Segment.SIZE;
    L17:
        return 4096;
    L19:
        return 2048;
    L21:
        return Segment.SHARE_MINIMUM;
    L23:
        return 512;
    L25:
        return 256;
    L27:
        return TJ.FLAG_FORCESSE3;
    L29:
        return 64;
    L31:
        return 32;
    L33:
        return 16;
    L35:
        return 8;
    L37:
        return 4;
    L39:
        return 1;
    }

    public static /* synthetic */ int b(d9 r0, fd r1) {
        return a(r0, r1);
    }

    private static /* synthetic */ int b(fd r1) {
        return r1.a.startsWith("OMX.google") ? 1 : 0;
    }

    private static Pair b(String r7, String[] r8) {
        if (r8.length >= 2) goto L28;
        StringBuilder r9 = new StringBuilder();
    L5:
        r9.append("Ignoring malformed AVC codec string: ");
        r9.append(r7);
    L6:
        String r10 = r9.toString();
    L7:
        kc.d("MediaCodecUtil", r10);
        return null;
    L28:
    L27:
        r9 = new StringBuilder();
        goto L5
    L11:
        if (r8[1].length() != 6) goto L14;
        int r2 = Integer.parseInt(r8[1].substring(0, 2), 16);     // Catch: NumberFormatException -> L27
        int r11 = Integer.parseInt(r8[1].substring(4), 16);     // Catch: NumberFormatException -> L27
    L17:
        int r12 = d(r2);
        if (r12 != (-1)) goto L20;
        r10 = "Unknown AVC profile: " + r2;
        goto L7
    L20:
        int r1 = b(r11);
        if (r1 != (-1)) goto L24;
        r9 = new StringBuilder();
        r9.append("Unknown AVC level: ");
        r9.append(r11);
        goto L6
    L24:
        return new Pair(Integer.valueOf(r12), Integer.valueOf(r1));
    L14:
        if (r8.length < 3) goto L25;
        int r0 = Integer.parseInt(r8[1]);     // Catch: NumberFormatException -> L27
        r11 = Integer.parseInt(r8[2]);     // Catch: NumberFormatException -> L27
        r2 = r0;
        goto L17
    L25:
        kc.d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + r7);     // Catch: NumberFormatException -> L27
        return null;
    }

    private static Integer b(String r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        byte r1 = -1;
        switch(r7.hashCode()) {
            case 1536: goto L45;
            case 1537: goto L41;
            case 1538: goto L37;
            case 1539: goto L33;
            case 1540: goto L29;
            case 1541: goto L25;
            case 1542: goto L21;
            case 1543: goto L17;
            case 1544: goto L13;
            case 1545: goto L9;
            default: goto L48;
        };
    L48:
        switch(r1) {
            case 0: goto L65;
            case 1: goto L63;
            case 2: goto L61;
            case 3: goto L59;
            case 4: goto L57;
            case 5: goto L56;
            case 6: goto L55;
            case 7: goto L54;
            case 8: goto L53;
            case 9: goto L50;
            default: goto L49;
        };
    L49:
        return null;
    L50:
        int r8 = 512;
    L52:
        return Integer.valueOf(r8);
    L53:
        r8 = 256;
        goto L52
    L54:
        r8 = TJ.FLAG_FORCESSE3;
        goto L52
    L55:
        r8 = 64;
        goto L52
    L56:
        r8 = 32;
        goto L52
    L57:
        r8 = 16;
        goto L52
    L59:
        return 8;
    L61:
        return 4;
    L63:
        return 2;
    L65:
        return 1;
    L9:
        if (r7.equals("09") == false) goto L48;
        r1 = 9;
        goto L48
    L13:
        if (r7.equals("08") == false) goto L48;
        r1 = 8;
        goto L48
    L17:
        if (r7.equals("07") == false) goto L48;
        r1 = 7;
        goto L48
    L21:
        if (r7.equals("06") == false) goto L48;
        r1 = 6;
        goto L48
    L25:
        if (r7.equals("05") == false) goto L48;
        r1 = 5;
        goto L48
    L29:
        if (r7.equals("04") == false) goto L48;
        r1 = 4;
        goto L48
    L33:
        if (r7.equals("03") == false) goto L48;
        r1 = 3;
        goto L48
    L37:
        if (r7.equals("02") == false) goto L48;
        r1 = 2;
        goto L48
    L41:
        if (r7.equals(HiAnalyticsConstant.KeyAndValue.NUMBER_01) == false) goto L48;
        r1 = 1;
        goto L48
    L45:
        if (r7.equals("00") == false) goto L48;
        r1 = 0;
        goto L48
    }

    public static synchronized List b(String r7, boolean r8, boolean r9) {
        monitor-enter(id.class);
        b r1 = new b(r7, r8, r9);     // Catch: Throwable -> L25
        HashMap r2 = b;     // Catch: Throwable -> L25
        List r3 = (List) r2.get(r1);     // Catch: Throwable -> L25
        if (r3 == null) goto L8;
        monitor-exit(id.class);
        return r3;
    L8:
        int r4 = yp.a;     // Catch: Throwable -> L25
        a r5 = null;
        if (r4 < 21) goto L11;
        d r6 = new f(r8, r9);     // Catch: Throwable -> L25
    L12:
        ArrayList r10 = a(r1, r6);     // Catch: Throwable -> L25
        if (r8 == true) goto L15;
    L22:
        a(r7, r10);     // Catch: Throwable -> L25
        List r11 = Collections.unmodifiableList(r10);     // Catch: Throwable -> L25
        r2.put(r1, r11);     // Catch: Throwable -> L25
        monitor-exit(id.class);
        return r11;
    L15:
        if (r10.isEmpty() == false) goto L22;
        if (21 > r4) goto L22;
        if (r4 > 23) goto L22;
        r10 = a(r1, new e(r5));     // Catch: Throwable -> L25
        if (r10.isEmpty() == true) goto L22;
        kc.d("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + r7 + ". Assuming: " + ((fd) r10.get(0)).a);     // Catch: Throwable -> L25
        goto L22
    L11:
        r6 = new e(r5);     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    private static boolean b(MediaCodecInfo r0) {
        return iy.a(r0);
    }

    private static int c(int r1) {
        if (r1 != 1) goto L5;
        return 25344;
    L5:
        if (r1 == 2) goto L31;
        switch(r1) {
            case 8: goto L27;
            case 16: goto L27;
            case 32: goto L27;
            case 64: goto L25;
            case 128: goto L23;
            case 256: goto L23;
            case 512: goto L21;
            case 1024: goto L19;
            case 2048: goto L17;
            case 4096: goto L17;
            case 8192: goto L15;
            case 16384: goto L13;
            case 32768: goto L11;
            case 65536: goto L11;
            case 131072: goto L9;
            case 262144: goto L9;
            case 524288: goto L9;
            default: goto L7;
        };
    L7:
        return -1;
    L9:
        return 35651584;
    L11:
        return 9437184;
    L13:
        return 5652480;
    L15:
        return 2228224;
    L17:
        return 2097152;
    L19:
        return 1310720;
    L21:
        return 921600;
    L23:
        return 414720;
    L25:
        return 202752;
    L27:
        return 101376;
    L31:
        return 25344;
    }

    public static /* synthetic */ int c(fd r0) {
        return a(r0);
    }

    private static Pair c(String r6, String[] r7) {
        if (r7.length >= 3) goto L8;
        StringBuilder r8 = new StringBuilder();
    L5:
        r8.append("Ignoring malformed Dolby Vision codec string: ");
    L6:
        r8.append(r6);
        kc.d("MediaCodecUtil", r8.toString());
        return null;
    L8:
        Matcher r0 = a.matcher(r7[1]);
        if (r0.matches() == true) goto L11;
        r8 = new StringBuilder();
        goto L5
    L11:
        r6 = r0.group(1);
        Integer r1 = b(r6);
        if (r1 != null) goto L15;
        r8 = new StringBuilder();
        String r2 = "Unknown Dolby Vision profile string: ";
    L14:
        r8.append(r2);
        goto L6
    L15:
        r6 = r7[2];
        Integer r9 = a(r6);
        if (r9 != null) goto L19;
        r8 = new StringBuilder();
        r2 = "Unknown Dolby Vision level string: ";
        goto L14
    L19:
        return new Pair(r1, r9);
    }

    private static Integer c(String r8) {
        if (r8 != null) goto L5;
        return null;
    L5:
        byte r1 = -1;
        switch(r8.hashCode()) {
            case 70821: goto L109;
            case 70914: goto L105;
            case 70917: goto L101;
            case 71007: goto L97;
            case 71010: goto L93;
            case 74665: goto L89;
            case 74758: goto L85;
            case 74761: goto L81;
            case 74851: goto L77;
            case 74854: goto L73;
            case 2193639: goto L69;
            case 2193642: goto L65;
            case 2193732: goto L61;
            case 2193735: goto L57;
            case 2193738: goto L53;
            case 2193825: goto L49;
            case 2193828: goto L45;
            case 2193831: goto L41;
            case 2312803: goto L37;
            case 2312806: goto L33;
            case 2312896: goto L29;
            case 2312899: goto L25;
            case 2312902: goto L21;
            case 2312989: goto L17;
            case 2312992: goto L13;
            case 2312995: goto L9;
            default: goto L112;
        };
    L112:
        switch(r1) {
            case 0: goto L146;
            case 1: goto L144;
            case 2: goto L142;
            case 3: goto L141;
            case 4: goto L140;
            case 5: goto L139;
            case 6: goto L137;
            case 7: goto L135;
            case 8: goto L133;
            case 9: goto L132;
            case 10: goto L131;
            case 11: goto L130;
            case 12: goto L129;
            case 13: goto L128;
            case 14: goto L127;
            case 15: goto L126;
            case 16: goto L125;
            case 17: goto L124;
            case 18: goto L123;
            case 19: goto L122;
            case 20: goto L121;
            case 21: goto L120;
            case 22: goto L119;
            case 23: goto L118;
            case 24: goto L117;
            case 25: goto L114;
            default: goto L113;
        };
    L113:
        return null;
    L114:
        int r9 = 16777216;
    L116:
        return Integer.valueOf(r9);
    L117:
        r9 = 4194304;
        goto L116
    L118:
        r9 = 1048576;
        goto L116
    L119:
        r9 = 262144;
        goto L116
    L120:
        r9 = 65536;
        goto L116
    L121:
        r9 = 16384;
        goto L116
    L122:
        r9 = 4096;
        goto L116
    L123:
        r9 = Segment.SHARE_MINIMUM;
        goto L116
    L124:
        r9 = 33554432;
        goto L116
    L125:
        r9 = 8388608;
        goto L116
    L126:
        r9 = 2097152;
        goto L116
    L127:
        r9 = 524288;
        goto L116
    L128:
        r9 = 131072;
        goto L116
    L129:
        r9 = 32768;
        goto L116
    L130:
        r9 = Segment.SIZE;
        goto L116
    L131:
        r9 = 2048;
        goto L116
    L132:
        r9 = 256;
        goto L116
    L133:
        r9 = 64;
        goto L116
    L140:
        r9 = 512;
        goto L116
    L141:
        r9 = TJ.FLAG_FORCESSE3;
        goto L116
    L142:
        r9 = 32;
        goto L116
    L135:
        return 16;
    L137:
        return 4;
    L139:
        return 1;
    L144:
        return 8;
    L146:
        return 2;
    L9:
        if (r8.equals("L186") == false) goto L112;
        r1 = 25;
        goto L112
    L13:
        if (r8.equals("L183") == false) goto L112;
        r1 = 24;
        goto L112
    L17:
        if (r8.equals("L180") == false) goto L112;
        r1 = 23;
        goto L112
    L21:
        if (r8.equals("L156") == false) goto L112;
        r1 = 22;
        goto L112
    L25:
        if (r8.equals("L153") == false) goto L112;
        r1 = 21;
        goto L112
    L29:
        if (r8.equals("L150") == false) goto L112;
        r1 = 20;
        goto L112
    L33:
        if (r8.equals("L123") == false) goto L112;
        r1 = 19;
        goto L112
    L37:
        if (r8.equals("L120") == false) goto L112;
        r1 = 18;
        goto L112
    L41:
        if (r8.equals("H186") == false) goto L112;
        r1 = 17;
        goto L112
    L45:
        if (r8.equals("H183") == false) goto L112;
        r1 = 16;
        goto L112
    L49:
        if (r8.equals("H180") == false) goto L112;
        r1 = 15;
        goto L112
    L53:
        if (r8.equals("H156") == false) goto L112;
        r1 = 14;
        goto L112
    L57:
        if (r8.equals("H153") == false) goto L112;
        r1 = 13;
        goto L112
    L61:
        if (r8.equals("H150") == false) goto L112;
        r1 = 12;
        goto L112
    L65:
        if (r8.equals("H123") == false) goto L112;
        r1 = 11;
        goto L112
    L69:
        if (r8.equals("H120") == false) goto L112;
        r1 = 10;
        goto L112
    L73:
        if (r8.equals("L93") == false) goto L112;
        r1 = 9;
        goto L112
    L77:
        if (r8.equals("L90") == false) goto L112;
        r1 = 8;
        goto L112
    L81:
        if (r8.equals("L63") == false) goto L112;
        r1 = 7;
        goto L112
    L85:
        if (r8.equals("L60") == false) goto L112;
        r1 = 6;
        goto L112
    L89:
        if (r8.equals("L30") == false) goto L112;
        r1 = 5;
        goto L112
    L93:
        if (r8.equals("H93") == false) goto L112;
        r1 = 4;
        goto L112
    L97:
        if (r8.equals("H90") == false) goto L112;
        r1 = 3;
        goto L112
    L101:
        if (r8.equals("H63") == false) goto L112;
        r1 = 2;
        goto L112
    L105:
        if (r8.equals("H60") == false) goto L112;
        r1 = 1;
        goto L112
    L109:
        if (r8.equals("H30") == false) goto L112;
        r1 = 0;
        goto L112
    }

    private static boolean c(MediaCodecInfo r2) {
        if (yp.a < 29) goto L7;
        return d(r2);
    L7:
        return !e(r2);
    }

    private static int d(int r1) {
        if (r1 != 66) goto L5;
        return 1;
    L5:
        if (r1 != 77) goto L7;
        return 2;
    L7:
        if (r1 != 88) goto L9;
        return 4;
    L9:
        if (r1 != 100) goto L11;
        return 8;
    L11:
        if (r1 != 110) goto L13;
        return 16;
    L13:
        if (r1 != 122) goto L15;
        return 32;
    L15:
        if (r1 == 244) goto L18;
        return -1;
    L18:
        return 64;
    }

    public static /* synthetic */ int d(fd r0) {
        return b(r0);
    }

    private static Pair d(String r6, String[] r7) {
        if (r7.length >= 4) goto L8;
        StringBuilder r8 = new StringBuilder();
    L5:
        r8.append("Ignoring malformed HEVC codec string: ");
    L6:
        r8.append(r6);
        kc.d("MediaCodecUtil", r8.toString());
        return null;
    L8:
        int r4 = 1;
        Matcher r0 = a.matcher(r7[1]);
        if (r0.matches() == true) goto L11;
        r8 = new StringBuilder();
        goto L5
    L11:
        r6 = r0.group(1);
        if ("1".equals(r6) == false) goto L15;
    L17:
        r6 = r7[3];
        Integer r9 = c(r6);
        if (r9 != null) goto L22;
        r8 = new StringBuilder();
        String r1 = "Unknown HEVC level string: ";
    L20:
        r8.append(r1);
        goto L6
    L22:
        return new Pair(Integer.valueOf(r4), r9);
    L15:
        if ("2".equals(r6) == false) goto L23;
        r4 = 2;
        goto L17
    L23:
        r8 = new StringBuilder();
        r1 = "Unknown HEVC profile string: ";
        goto L20
    }

    private static boolean d(MediaCodecInfo r0) {
        return hy.a(r0);
    }

    private static int e(int r1) {
        int r0 = 17;
        if (r1 == 17) goto L29;
        r0 = 20;
        if (r1 == 20) goto L29;
        r0 = 23;
        if (r1 == 23) goto L29;
        r0 = 29;
        if (r1 == 29) goto L29;
        r0 = 39;
        if (r1 == 39) goto L29;
        r0 = 42;
        if (r1 == 42) goto L29;
        switch(r1) {
            case 1: goto L27;
            case 2: goto L25;
            case 3: goto L23;
            case 4: goto L21;
            case 5: goto L19;
            case 6: goto L17;
            default: goto L15;
        };
    L15:
        return -1;
    L17:
        return 6;
    L19:
        return 5;
    L21:
        return 4;
    L23:
        return 3;
    L25:
        return 2;
    L27:
        return 1;
    L29:
        return r0;
    }

    public static /* synthetic */ int e(g r0, Object r1, Object r2) {
        return a(r0, r1, r2);
    }

    private static Pair e(String r5, String[] r6) {
        if (r6.length >= 3) goto L20;
        StringBuilder r7 = new StringBuilder();
    L5:
        r7.append("Ignoring malformed VP9 codec string: ");
        r7.append(r5);
    L6:
        String r8 = r7.toString();
    L7:
        kc.d("MediaCodecUtil", r8);
        return null;
    L20:
        int r0 = Integer.parseInt(r6[1]);     // Catch: NumberFormatException -> L19
        int r9 = Integer.parseInt(r6[2]);     // Catch: NumberFormatException -> L19
        int r10 = g(r0);
        if (r10 != (-1)) goto L14;
        r8 = "Unknown VP9 profile: " + r0;
        goto L7
    L14:
        int r1 = f(r9);
        if (r1 != (-1)) goto L18;
        r7 = new StringBuilder();
        r7.append("Unknown VP9 level: ");
        r7.append(r9);
        goto L6
    L18:
        return new Pair(Integer.valueOf(r10), Integer.valueOf(r1));
    L19:
        r7 = new StringBuilder();
        goto L5
    }

    private static boolean e(MediaCodecInfo r2) {
        if (yp.a >= 29) goto L5;
        String r3 = Ascii.toLowerCase(r2.getName());
        if (r3.startsWith("arc.") == false) goto L10;
        return false;
    L10:
        if (r3.startsWith("omx.google.") == false) goto L12;
    L27:
        return true;
    L12:
        if (r3.startsWith("omx.ffmpeg.") == true) goto L27;
        if (r3.startsWith("omx.sec.") == false) goto L18;
        if (r3.contains(".sw.") == true) goto L27;
    L18:
        if (r3.equals("omx.qcom.video.decoder.hevcswvdec") == true) goto L27;
        if (r3.startsWith("c2.android.") == true) goto L27;
        if (r3.startsWith("c2.google.") == true) goto L27;
        if (r3.startsWith("omx.") == false) goto L26;
        return false;
    L26:
        if (r3.startsWith("c2.") == false) goto L27;
        return false;
    L5:
        return f(r2);
    }

    private static int f(int r1) {
        if (r1 != 10) goto L5;
        return 1;
    L5:
        if (r1 != 11) goto L7;
        return 2;
    L7:
        if (r1 != 20) goto L9;
        return 4;
    L9:
        if (r1 != 21) goto L11;
        return 8;
    L11:
        if (r1 != 30) goto L13;
        return 16;
    L13:
        if (r1 != 31) goto L15;
        return 32;
    L15:
        if (r1 != 40) goto L17;
        return 64;
    L17:
        if (r1 != 41) goto L19;
        return TJ.FLAG_FORCESSE3;
    L19:
        if (r1 != 50) goto L21;
        return 256;
    L21:
        if (r1 == 51) goto L31;
        switch(r1) {
            case 60: goto L29;
            case 61: goto L27;
            case 62: goto L25;
            default: goto L23;
        };
    L23:
        return -1;
    L25:
        return Segment.SIZE;
    L27:
        return 4096;
    L29:
        return 2048;
    L31:
        return 512;
    }

    private static boolean f(MediaCodecInfo r0) {
        return jy.a(r0);
    }

    private static int g(int r2) {
        if (r2 != 0) goto L5;
        return 1;
    L5:
        if (r2 == 1) goto L15;
        if (r2 != 2) goto L8;
        return 4;
    L8:
        if (r2 == 3) goto L11;
        return -1;
    L11:
        return 8;
    L15:
        return 2;
    }

    private static boolean g(MediaCodecInfo r2) {
        if (yp.a >= 29) goto L5;
        String r3 = Ascii.toLowerCase(r2.getName());
        if (r3.startsWith("omx.google.") == false) goto L9;
    L13:
        return false;
    L9:
        if (r3.startsWith("c2.android.") == true) goto L13;
        if (r3.startsWith("c2.google.") == true) goto L13;
        return true;
    L5:
        return h(r2);
    }

    private static boolean h(MediaCodecInfo r0) {
        return ky.a(r0);
    }
}
