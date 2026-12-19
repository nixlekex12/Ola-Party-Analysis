package com.applovin.impl;

import android.util.Pair;
import android.util.SparseArray;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.pushsvc.BuildConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class tc implements i8 {
    public static final m8 b0 = null;
    private static final byte[] c0 = null;
    private static final byte[] d0 = null;
    private static final byte[] e0 = null;
    private static final UUID f0 = null;
    private static final Map g0 = null;
    private long A;
    private long B;
    private mc C;
    private mc D;
    private boolean E;
    private boolean F;
    private int G;
    private long H;
    private long I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f830J;
    private int K;
    private int[] L;
    private int M;
    private int N;
    private int O;
    private int P;
    private boolean Q;
    private int R;
    private int S;
    private int T;
    private boolean U;
    private boolean V;
    private boolean W;
    private int X;
    private byte Y;
    private boolean Z;
    private final n7 a;
    private k8 a0;
    private final aq b;
    private final SparseArray c;
    private final boolean d;
    private final yg e;
    private final yg f;
    private final yg g;
    private final yg h;
    private final yg i;
    private final yg j;
    private final yg k;
    private final yg l;
    private final yg m;
    private final yg n;
    private ByteBuffer o;
    private long p;
    private long q;
    private long r;
    private long s;
    private long t;
    private c u;
    private boolean v;
    private int w;
    private long x;
    private boolean y;
    private long z;

    static /* synthetic */ class a {
    }

    private final class b implements m7 {
        final /* synthetic */ tc a;

        private b(tc r1) {
            this.a = r1;
        }

        /* synthetic */ b(tc r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.impl.m7
        public void a(int r2) {
            this.a.c(r2);
        }

        @Override // com.applovin.impl.m7
        public void a(int r2, double r3) {
            this.a.a(r2, r3);
        }

        @Override // com.applovin.impl.m7
        public void a(int r2, int r3, j8 r4) {
            this.a.a(r2, r3, r4);
        }

        @Override // com.applovin.impl.m7
        public void a(int r2, long r3) {
            this.a.a(r2, r3);
        }

        @Override // com.applovin.impl.m7
        public void a(int r7, long r8, long r10) {
            this.a.a(r7, r8, r10);
        }

        @Override // com.applovin.impl.m7
        public void a(int r2, String r3) {
            this.a.a(r2, r3);
        }

        @Override // com.applovin.impl.m7
        public int b(int r2) {
            return this.a.e(r2);
        }

        @Override // com.applovin.impl.m7
        public boolean c(int r2) {
            return this.a.f(r2);
        }
    }

    private static final class c {
        public int A;
        public int B;
        public int C;
        public float D;
        public float E;
        public float F;
        public float G;
        public float H;
        public float I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public float f831J;
        public float K;
        public float L;
        public float M;
        public byte[] N;
        public int O;
        public int P;
        public int Q;
        public long R;
        public long S;
        public d T;
        public boolean U;
        public boolean V;
        private String W;
        public ro X;
        public int Y;
        public String a;
        public String b;
        public int c;
        public int d;
        public int e;
        public int f;
        private int g;
        public boolean h;
        public byte[] i;
        public ro.a j;
        public byte[] k;
        public w6 l;
        public int m;
        public int n;
        public int o;
        public int p;
        public int q;
        public int r;
        public float s;
        public float t;
        public float u;
        public byte[] v;
        public int w;
        public boolean x;
        public int y;
        public int z;

        private c() {
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = -1;
            this.q = 0;
            this.r = -1;
            this.s = 0.0f;
            this.t = 0.0f;
            this.u = 0.0f;
            this.v = null;
            this.w = -1;
            this.x = false;
            this.y = -1;
            this.z = -1;
            this.A = -1;
            this.B = 1000;
            this.C = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = -1.0f;
            this.H = -1.0f;
            this.I = -1.0f;
            this.f831J = -1.0f;
            this.K = -1.0f;
            this.L = -1.0f;
            this.M = -1.0f;
            this.O = 1;
            this.P = -1;
            this.Q = JosStatusCodes.RTN_CODE_COMMON_ERROR;
            this.R = 0;
            this.S = 0;
            this.V = true;
            this.W = "eng";
        }

        /* synthetic */ c(a r1) {
            this();
        }

        static /* synthetic */ int a(c r0, int r1) {
            r0.g = r1;
            return r1;
        }

        private static Pair a(yg r6) {
            r6.g(16);     // Catch: ArrayIndexOutOfBoundsException -> L31
            long r2 = r6.p();     // Catch: ArrayIndexOutOfBoundsException -> L31
            if (r2 != 1482049860) goto L8;
            return new Pair("video/divx", null);
        L8:
            if (r2 != 859189832) goto L12;
            return new Pair("video/3gpp", null);
        L12:
            if (r2 != 826496599) goto L29;
            int r0 = r6.d() + 20;     // Catch: ArrayIndexOutOfBoundsException -> L31
            byte[] r7 = r6.c();     // Catch: ArrayIndexOutOfBoundsException -> L31
        L15:
            if (r0 >= (r7.length - 4)) goto L28;
            if (r7[r0] != 0) goto L26;
            if (r7[r0 + 1] != 0) goto L26;
            if (r7[r0 + 2] != 1) goto L26;
            if (r7[r0 + 3] != 15) goto L26;
            return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(r7, r0, r7.length)));
        L26:
            r0 = r0 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L31
            goto L15
        L28:
            throw ah.a("Failed to find FourCC VC1 initialization data", null);     // Catch: ArrayIndexOutOfBoundsException -> L31
        L29:
            kc.d("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
            return new Pair("video/x-unknown", null);
        L32:
            throw ah.a("Error parsing FourCC private data", null);
        }

        static /* synthetic */ String a(c r0, String r1) {
            r0.W = r1;
            return r1;
        }

        private static List a(byte[] r10) {
            if (r10[0] != 2) goto L28;
            int r5 = 1;
            int r6 = 0;
        L6:
            int r7 = r10[r5] & 255;     // Catch: ArrayIndexOutOfBoundsException -> L29
            if (r7 != 255) goto L9;
            r6 = r6 + 255;     // Catch: ArrayIndexOutOfBoundsException -> L29
            r5 = r5 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L29
            goto L6
        L9:
            int r8 = r5 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L29
            int r9 = r6 + r7;     // Catch: ArrayIndexOutOfBoundsException -> L29
            int r11 = 0;
        L10:
            int r12 = r10[r8] & 255;     // Catch: ArrayIndexOutOfBoundsException -> L29
            if (r12 != 255) goto L13;
            r11 = r11 + 255;     // Catch: ArrayIndexOutOfBoundsException -> L29
            r8 = r8 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L29
            goto L10
        L13:
            int r13 = r8 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L29
            int r14 = r11 + r12;     // Catch: ArrayIndexOutOfBoundsException -> L29
            if (r10[r13] != 1) goto L26;
            byte[] r3 = new byte[r9];     // Catch: ArrayIndexOutOfBoundsException -> L29
            System.arraycopy(r10, r13, r3, 0, r9);     // Catch: ArrayIndexOutOfBoundsException -> L29
            int r15 = r13 + r9;     // Catch: ArrayIndexOutOfBoundsException -> L29
            if (r10[r15] != 3) goto L24;
            int r16 = r15 + r14;     // Catch: ArrayIndexOutOfBoundsException -> L29
            if (r10[r16] != 5) goto L22;
            byte[] r17 = new byte[r10.length - r16];     // Catch: ArrayIndexOutOfBoundsException -> L29
            System.arraycopy(r10, r16, r17, 0, r10.length - r16);     // Catch: ArrayIndexOutOfBoundsException -> L29
            ArrayList r18 = new ArrayList(2);     // Catch: ArrayIndexOutOfBoundsException -> L29
            r18.add(r3);     // Catch: ArrayIndexOutOfBoundsException -> L29
            r18.add(r17);     // Catch: ArrayIndexOutOfBoundsException -> L29
            return r18;
        L22:
            throw ah.a("Error parsing vorbis codec private", null);     // Catch: ArrayIndexOutOfBoundsException -> L29
        L24:
            throw ah.a("Error parsing vorbis codec private", null);     // Catch: ArrayIndexOutOfBoundsException -> L29
        L26:
            throw ah.a("Error parsing vorbis codec private", null);     // Catch: ArrayIndexOutOfBoundsException -> L29
        L28:
            throw ah.a("Error parsing vorbis codec private", null);     // Catch: ArrayIndexOutOfBoundsException -> L29
        L30:
            throw ah.a("Error parsing vorbis codec private", null);
        }

        private void a() {
            a1.a(this.X);
        }

        static /* synthetic */ void a(c r0) {
            r0.a();
        }

        private byte[] a(String r3) {
            byte[] r0 = this.k;
            if (r0 == null) goto L6;
            return r0;
        L6:
            throw ah.a("Missing CodecPrivate for codec " + r3, null);
        }

        static /* synthetic */ int b(c r0) {
            return r0.g;
        }

        private static boolean b(yg r8) {
            int r0 = r8.r();     // Catch: ArrayIndexOutOfBoundsException -> L16
            if (r0 != 1) goto L6;
            return true;
        L6:
            if (r0 != 65534) goto L15;
            r8.f(24);     // Catch: ArrayIndexOutOfBoundsException -> L16
            if (r8.s() != tc.d().getMostSignificantBits()) goto L13;
            if (r8.s() != tc.d().getLeastSignificantBits()) goto L13;
            return true;
        L13:
            return false;
        L15:
            return false;
        L17:
            throw ah.a("Error parsing MS/ACM codec private", null);
        }

        private byte[] b() {
            if (this.D != (-1.0f)) goto L5;
            return null;
        L5:
            if (this.E != (-1.0f)) goto L7;
            return null;
        L7:
            if (this.F != (-1.0f)) goto L9;
            return null;
        L9:
            if (this.G != (-1.0f)) goto L11;
            return null;
        L11:
            if (this.H != (-1.0f)) goto L13;
            return null;
        L13:
            if (this.I != (-1.0f)) goto L15;
            return null;
        L15:
            if (this.f831J != (-1.0f)) goto L17;
            return null;
        L17:
            if (this.K != (-1.0f)) goto L19;
            return null;
        L19:
            if (this.L != (-1.0f)) goto L21;
            return null;
        L21:
            if (this.M == (-1.0f)) goto L35;
            byte[] r0 = new byte[25];
            ByteBuffer r1 = ByteBuffer.wrap(r0).order(ByteOrder.LITTLE_ENDIAN);
            r1.put((byte) 0);
            r1.putShort((short) ((this.D * 50000.0f) + 0.5f));
            r1.putShort((short) ((this.E * 50000.0f) + 0.5f));
            r1.putShort((short) ((this.F * 50000.0f) + 0.5f));
            r1.putShort((short) ((this.G * 50000.0f) + 0.5f));
            r1.putShort((short) ((this.H * 50000.0f) + 0.5f));
            r1.putShort((short) ((this.I * 50000.0f) + 0.5f));
            r1.putShort((short) ((this.f831J * 50000.0f) + 0.5f));
            r1.putShort((short) ((this.K * 50000.0f) + 0.5f));
            r1.putShort((short) (this.L + 0.5f));
            r1.putShort((short) (this.M + 0.5f));
            r1.putShort((short) this.B);
            r1.putShort((short) this.C);
            return r0;
        L35:
            return null;
        }

        public void a(k8 r20, int r21) {
            String r1 = this.b;
            r1.hashCode();
            int r7 = 4;
            int r8 = 3;
            int r9 = 0;
            switch(r1.hashCode()) {
                case -2095576542: goto L130;
                case -2095575984: goto L126;
                case -1985379776: goto L122;
                case -1784763192: goto L118;
                case -1730367663: goto L114;
                case -1482641358: goto L110;
                case -1482641357: goto L106;
                case -1373388978: goto L102;
                case -933872740: goto L98;
                case -538363189: goto L94;
                case -538363109: goto L90;
                case -425012669: goto L86;
                case -356037306: goto L82;
                case 62923557: goto L78;
                case 62923603: goto L74;
                case 62927045: goto L70;
                case 82318131: goto L66;
                case 82338133: goto L62;
                case 82338134: goto L58;
                case 99146302: goto L54;
                case 444813526: goto L50;
                case 542569478: goto L46;
                case 635596514: goto L42;
                case 725948237: goto L38;
                case 725957860: goto L34;
                case 738597099: goto L30;
                case 855502857: goto L26;
                case 1422270023: goto L22;
                case 1809237540: goto L18;
                case 1950749482: goto L14;
                case 1950789798: goto L10;
                case 1951062397: goto L6;
                default: goto L4;
            };
        L4:
            byte r2 = -1;
        L133:
            String r11 = "text/x-ssa";
            String r16 = "audio/raw";
            switch(r2) {
                case 0: goto L189;
                case 1: goto L189;
                case 2: goto L180;
                case 3: goto L178;
                case 4: goto L176;
                case 5: goto L174;
                case 6: goto L173;
                case 7: goto L171;
                case 8: goto L170;
                case 9: goto L189;
                case 10: goto L168;
                case 11: goto L167;
                case 12: goto L166;
                case 13: goto L165;
                case 14: goto L164;
                case 15: goto L163;
                case 16: goto L162;
                case 17: goto L161;
                case 18: goto L160;
                case 19: goto L159;
                case 20: goto L158;
                case 21: goto L163;
                case 22: goto L153;
                case 23: goto L147;
                case 24: goto L144;
                case 25: goto L143;
                case 26: goto L142;
                case 27: goto L141;
                case 28: goto L140;
                case 29: goto L139;
                case 30: goto L138;
                case 31: goto L137;
                default: goto L136;
            };
        L137:
            int r15 = 5760;
            List r3 = new ArrayList(3);
            r3.add(a(this.b));
            ByteBuffer r4 = ByteBuffer.allocate(8);
            ByteOrder r5 = ByteOrder.LITTLE_ENDIAN;
            r3.add(r4.order(r5).putLong(this.R).array());
            r3.add(ByteBuffer.allocate(8).order(r5).putLong(this.S).array());
            String r6 = "audio/opus";
        L177:
            String r10 = null;
            r7 = -1;
        L196:
            byte[] r12 = this.N;
            if (r12 == null) goto L201;
            v6 r13 = v6.a(new yg(r12));
            if (r13 == null) goto L201;
            r10 = r13.c;
            r6 = "video/dolby-vision";
        L201:
            boolean r14 = this.V;
            if (this.U == false) goto L204;
            int r17 = 2;
        L205:
            int r18 = (r14 ? 1 : 0) | r17;
            d9.b r19 = new d9.b();
            if (df.g(r6) == false) goto L209;
            r19.c(this.O).n(this.Q).j(r7);
            r8 = 1;
        L271:
            if (this.a != null) goto L273;
        L275:
            d9 r22 = r19.h(r21).f(r6).i(r15).e(this.W).o(r18).a(r3).a(r10).a(this.l).a();
            ro r23 = r20.a(this.c, r8);
            this.X = r23;
            r23.a(r22);
            return;
        L273:
            if (tc.c().containsKey(this.a) == true) goto L275;
            r19.d(this.a);
            goto L275
        L209:
            if (df.i(r6) == false) goto L258;
            if (this.q != 0) goto L219;
            int r24 = this.o;
            int r25 = -1;
            if (r24 != (-1)) goto L215;
            r24 = this.m;
        L215:
            this.o = r24;
            int r26 = this.p;
            if (r26 != (-1)) goto L218;
            r26 = this.n;
        L218:
            this.p = r26;
        L220:
            float r27 = -1.0f;
            int r28 = this.o;
            if (r28 == r25) goto L226;
            int r110 = this.p;
            if (r110 == r25) goto L226;
            r27 = (this.n * r28) / (this.m * r110);
        L226:
            if (this.x == false) goto L228;
            p3 r111 = new p3(this.y, this.A, this.z, b());
        L230:
            if (this.a == null) goto L235;
            if (tc.c().containsKey(this.a) == false) goto L235;
            r25 = ((Integer) tc.c().get(this.a)).intValue();
        L235:
            if (this.r == 0) goto L237;
        L255:
            r9 = r25;
        L256:
            r19.q(this.m).g(this.n).b(r27).m(r9).a(this.v).p(this.w).a(r111);
            r8 = 2;
            goto L271
        L237:
            if (Float.compare(this.s, 0.0f) != 0) goto L255;
            if (Float.compare(this.t, 0.0f) != 0) goto L255;
            if (Float.compare(this.u, 0.0f) == 0) goto L256;
            if (Float.compare(this.t, 90.0f) != 0) goto L247;
            r9 = 90;
            goto L256
        L247:
            if (Float.compare(this.t, -180.0f) != 0) goto L249;
        L254:
            r9 = 180;
            goto L256
        L249:
            if (Float.compare(this.t, 180.0f) == 0) goto L254;
            if (Float.compare(this.t, -90.0f) != 0) goto L255;
            r9 = 270;
            goto L256
        L228:
            r111 = null;
            goto L230
        L219:
            r25 = -1;
            goto L220
        L258:
            if ("application/x-subrip".equals(r6) == true) goto L271;
            if (r11.equals(r6) == true) goto L271;
            if ("application/vobsub".equals(r6) == true) goto L271;
            if ("application/pgs".equals(r6) == true) goto L271;
            if ("application/dvbsubs".equals(r6) == true) goto L271;
            throw ah.a("Unexpected MIME type.", null);
        L204:
            r17 = 0;
            goto L205
        L138:
            r11 = "text/x-ssa";
            r3 = Collections.singletonList(a(this.b));
            String r29 = "audio/flac";
        L172:
            r7 = -1;
        L194:
            String r30 = r29;
            String r31 = null;
        L195:
            r15 = -1;
            String r112 = r30;
            r10 = r31;
            r6 = r112;
            goto L196
        L139:
            r11 = "text/x-ssa";
            r16 = "audio/eac3";
        L179:
            r7 = -1;
        L188:
            r29 = r16;
            r3 = null;
            goto L194
        L140:
            r11 = "text/x-ssa";
            r16 = "video/mpeg2";
            goto L179
        L141:
            r11 = "text/x-ssa";
            r16 = "application/x-subrip";
            goto L179
        L142:
            ka r32 = ka.a(new yg(a(this.b)));
            List r33 = r32.a;
            this.Y = r32.b;
            String r34 = r32.c;
            r30 = "video/hevc";
        L169:
            r7 = -1;
            List r113 = r33;
            r31 = r34;
            r3 = r113;
            goto L195
        L143:
            r11 = "text/x-ssa";
            r3 = ab.a(tc.b(), a(this.b));
            r29 = r11;
            goto L172
        L144:
            r11 = "text/x-ssa";
            r7 = yp.d(this.P);
            if (r7 != 0) goto L188;
            StringBuilder r35 = new StringBuilder();
            String r36 = "Unsupported little endian PCM bit depth: ";
        L157:
            r35.append(r36);
            r35.append(this.P);
            r35.append(". Setting mimeType to ");
        L187:
            r35.append("audio/x-unknown");
            kc.d("MatroskaExtractor", r35.toString());
            r16 = "audio/x-unknown";
            goto L179
        L147:
            r11 = "text/x-ssa";
            int r37 = this.P;
            if (r37 != 8) goto L150;
            r7 = 3;
            goto L188
        L150:
            if (r37 != 16) goto L152;
            r7 = 268435456;
            goto L188
        L152:
            r35 = new StringBuilder();
            r36 = "Unsupported big endian PCM bit depth: ";
            goto L157
        L153:
            r11 = "text/x-ssa";
            if (this.P == 32) goto L188;
            r35 = new StringBuilder();
            r36 = "Unsupported floating point PCM bit depth: ";
            goto L157
        L158:
            r11 = "text/x-ssa";
            r16 = "video/x-unknown";
            goto L179
        L159:
            r11 = "text/x-ssa";
            r16 = "application/pgs";
            goto L179
        L160:
            r11 = "text/x-ssa";
            r16 = "video/x-vnd.on2.vp9";
            goto L179
        L161:
            r11 = "text/x-ssa";
            r16 = "video/x-vnd.on2.vp8";
            goto L179
        L162:
            r11 = "text/x-ssa";
            r16 = "video/av01";
            goto L179
        L163:
            r11 = "text/x-ssa";
            r16 = "audio/vnd.dts";
            goto L179
        L164:
            r11 = "text/x-ssa";
            r16 = "audio/ac3";
            goto L179
        L165:
            r11 = "text/x-ssa";
            r3 = Collections.singletonList(a(this.b));
            com.applovin.impl.a.b r38 = com.applovin.impl.a.a(this.k);
            this.Q = r38.a;
            this.O = r38.b;
            r31 = r38.c;
            r30 = "audio/mp4a-latm";
            r7 = -1;
            goto L195
        L166:
            r11 = "text/x-ssa";
            r16 = "audio/vnd.dts.hd";
            goto L179
        L167:
            r11 = "text/x-ssa";
            r3 = ab.a(a(this.b));
            r29 = "application/vobsub";
            goto L172
        L168:
            v1 r39 = v1.b(new yg(a(this.b)));
            r33 = r39.a;
            this.Y = r39.b;
            r34 = r39.f;
            r30 = "video/avc";
            goto L169
        L170:
            r11 = "text/x-ssa";
            byte[] r40 = new byte[4];
            System.arraycopy(a(this.b), 0, r40, 0, 4);
            r3 = ab.a(r40);
            r29 = "application/dvbsubs";
            goto L172
        L171:
            r11 = "text/x-ssa";
            Pair r41 = a(new yg(a(this.b)));
            r29 = (String) r41.first;
            r3 = (List) r41.second;
            goto L172
        L173:
            r6 = "audio/mpeg";
        L175:
            r3 = null;
            r10 = null;
            r7 = -1;
            r15 = 4096;
            goto L196
        L174:
            r6 = "audio/mpeg-L2";
            goto L175
        L176:
            r15 = Segment.SIZE;
            r3 = a(a(this.b));
            r6 = "audio/vorbis";
            goto L177
        L178:
            r11 = "text/x-ssa";
            this.T = new d();
            r16 = "audio/true-hd";
            goto L179
        L180:
            r11 = "text/x-ssa";
            if (b(new yg(a(this.b))) == false) goto L186;
            int r42 = yp.d(this.P);
            if (r42 != 0) goto L185;
            r35 = new StringBuilder();
            r36 = "Unsupported PCM bit depth: ";
            goto L157
        L185:
            r7 = r42;
            goto L188
        L186:
            r35 = new StringBuilder();
            r35.append("Non-PCM MS/ACM is unsupported. Setting mimeType to ");
            goto L187
        L189:
            r11 = "text/x-ssa";
            byte[] r43 = this.k;
            if (r43 != null) goto L192;
            r3 = null;
        L193:
            r29 = "video/mp4v-es";
            goto L172
        L192:
            r3 = Collections.singletonList(r43);
            goto L193
        L136:
            throw ah.a("Unrecognized codec identifier.", null);
        L6:
            if (r1.equals("A_OPUS") == false) goto L4;
            r2 = 31;
            goto L133
        L10:
            if (r1.equals("A_FLAC") == false) goto L4;
            r2 = 30;
            goto L133
        L14:
            if (r1.equals("A_EAC3") == false) goto L4;
            r2 = 29;
            goto L133
        L18:
            if (r1.equals("V_MPEG2") == false) goto L4;
            r2 = 28;
            goto L133
        L22:
            if (r1.equals("S_TEXT/UTF8") == false) goto L4;
            r2 = 27;
            goto L133
        L26:
            if (r1.equals("V_MPEGH/ISO/HEVC") == false) goto L4;
            r2 = 26;
            goto L133
        L30:
            if (r1.equals("S_TEXT/ASS") == false) goto L4;
            r2 = 25;
            goto L133
        L34:
            if (r1.equals("A_PCM/INT/LIT") == false) goto L4;
            r2 = 24;
            goto L133
        L38:
            if (r1.equals("A_PCM/INT/BIG") == false) goto L4;
            r2 = 23;
            goto L133
        L42:
            if (r1.equals("A_PCM/FLOAT/IEEE") == false) goto L4;
            r2 = 22;
            goto L133
        L46:
            if (r1.equals("A_DTS/EXPRESS") == false) goto L4;
            r2 = 21;
            goto L133
        L50:
            if (r1.equals("V_THEORA") == false) goto L4;
            r2 = 20;
            goto L133
        L54:
            if (r1.equals("S_HDMV/PGS") == false) goto L4;
            r2 = 19;
            goto L133
        L58:
            if (r1.equals("V_VP9") == false) goto L4;
            r2 = 18;
            goto L133
        L62:
            if (r1.equals("V_VP8") == false) goto L4;
            r2 = 17;
            goto L133
        L66:
            if (r1.equals("V_AV1") == false) goto L4;
            r2 = 16;
            goto L133
        L70:
            if (r1.equals("A_DTS") == false) goto L4;
            r2 = 15;
            goto L133
        L74:
            if (r1.equals("A_AC3") == false) goto L4;
            r2 = 14;
            goto L133
        L78:
            if (r1.equals("A_AAC") == false) goto L4;
            r2 = 13;
            goto L133
        L82:
            if (r1.equals("A_DTS/LOSSLESS") == false) goto L4;
            r2 = 12;
            goto L133
        L86:
            if (r1.equals("S_VOBSUB") == false) goto L4;
            r2 = 11;
            goto L133
        L90:
            if (r1.equals("V_MPEG4/ISO/AVC") == false) goto L4;
            r2 = 10;
            goto L133
        L94:
            if (r1.equals("V_MPEG4/ISO/ASP") == false) goto L4;
            r2 = 9;
            goto L133
        L98:
            if (r1.equals("S_DVBSUB") == false) goto L4;
            r2 = 8;
            goto L133
        L102:
            if (r1.equals("V_MS/VFW/FOURCC") == false) goto L4;
            r2 = 7;
            goto L133
        L106:
            if (r1.equals("A_MPEG/L3") == false) goto L4;
            r2 = 6;
            goto L133
        L110:
            if (r1.equals("A_MPEG/L2") == false) goto L4;
            r2 = 5;
            goto L133
        L114:
            if (r1.equals("A_VORBIS") == false) goto L4;
            r2 = 4;
            goto L133
        L118:
            if (r1.equals("A_TRUEHD") == false) goto L4;
            r2 = 3;
            goto L133
        L122:
            if (r1.equals("A_MS/ACM") == false) goto L4;
            r2 = 2;
            goto L133
        L126:
            if (r1.equals("V_MPEG4/ISO/SP") == false) goto L4;
            r2 = 1;
            goto L133
        L130:
            if (r1.equals("V_MPEG4/ISO/AP") == false) goto L4;
            r2 = 0;
            goto L133
        }

        public void c() {
            d r0 = this.T;
            if (r0 == null) goto L6;
            r0.a(this);
            return;
        }

        public void d() {
            d r0 = this.T;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    private static final class d {
        private final byte[] a;
        private boolean b;
        private int c;
        private long d;
        private int e;
        private int f;
        private int g;

        public d() {
            this.a = new byte[10];
        }

        public void a() {
            this.b = false;
            this.c = 0;
        }

        public void a(j8 r4) {
            if (this.b == false) goto L5;
            return;
        L5:
            r4.c(this.a, 0, 10);
            r4.b();
            if (k.b(this.a) != 0) goto L8;
            return;
        L8:
            this.b = true;
        }

        public void a(c r9) {
            if (this.c <= 0) goto L6;
            r9.X.a(this.d, this.e, this.f, this.g, r9.j);
            this.c = 0;
            return;
        }

        public void a(c r3, long r4, int r6, int r7, int r8) {
            if (this.b == true) goto L5;
            return;
        L5:
            int r0 = this.c;
            int r1 = r0 + 1;
            this.c = r1;
            if (r0 != 0) goto L8;
            this.d = r4;
            this.e = r6;
            this.f = 0;
        L8:
            this.f += r7;
            this.g = r8;
            if (r1 < 16) goto L12;
            a(r3);
            return;
        }
    }

    static {
        b0 = new r70();
        c0 = new byte[]{49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
        d0 = yp.c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        e0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap r0 = new HashMap();
        r0.put("htc_video_rotA-000", 0);
        r0.put("htc_video_rotA-090", 90);
        r0.put("htc_video_rotA-180", 180);
        r0.put("htc_video_rotA-270", 270);
        g0 = Collections.unmodifiableMap(r0);
    }

    public tc() {
        this(0);
    }

    public tc(int r2) {
        this(new y5(), r2);
    }

    tc(n7 r5, int r6) {
        this.q = -1;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.z = -1;
        this.A = -1;
        this.B = -9223372036854775807L;
        this.a = r5;
        r5.a(new b(this, null));
        if ((r6 & 1) != 0) goto L5;
        boolean r7 = true;
    L6:
        this.d = r7;
        this.b = new aq();
        this.c = new SparseArray();
        this.g = new yg(4);
        this.h = new yg(ByteBuffer.allocate(4).putInt(-1).array());
        this.i = new yg(4);
        this.e = new yg(uf.a);
        this.f = new yg(4);
        this.j = new yg();
        this.k = new yg();
        this.l = new yg(8);
        this.m = new yg();
        this.n = new yg();
        this.L = new int[1];
        return;
    L5:
        r7 = false;
        goto L6
    }

    private int a(j8 r2, ro r3, int r4) {
        int r0 = this.j.a();
        if (r0 <= 0) goto L6;
        int r5 = Math.min(r4, r0);
        r3.a(this.j, r5);
        return r5;
    L6:
        return r3.a(r2, r4, false);
    }

    private int a(j8 r11, c r12, int r13) {
        if ("S_TEXT/UTF8".equals(r12.b) == false) goto L8;
        a(r11, c0, r13);
    L6:
        return f();
    L8:
        if ("S_TEXT/ASS".equals(r12.b) == false) goto L10;
        a(r11, e0, r13);
        goto L6
    L10:
        ro r0 = r12.X;
        boolean r4 = true;
        if (this.U == false) goto L13;
    L63:
        int r14 = r13 + this.j.e();
        if ("V_MPEG4/ISO/AVC".equals(r12.b) == false) goto L66;
    L78:
        byte[] r1 = this.f.c();
        r1[0] = 0;
        r1[1] = 0;
        r1[2] = 0;
        int r3 = r12.Y;
        int r5 = 4 - r3;
    L80:
        if (this.R >= r14) goto L86;
        int r6 = this.T;
        if (r6 == 0) goto L83;
        int r7 = a(r11, r0, r6);
        this.R += r7;
        this.S += r7;
        this.T -= r7;
        goto L80
    L83:
        a(r11, r1, r5, r3);
        this.R += r3;
        this.f.f(0);
        this.T = this.f.A();
        this.e.f(0);
        r0.a(this.e, 4);
        this.S += 4;
    L86:
        if ("A_VORBIS".equals(r12.b) == false) goto L89;
        this.h.f(0);
        r0.a(this.h, 4);
        this.S += 4;
    L89:
        return f();
    L66:
        if ("V_MPEGH/ISO/HEVC".equals(r12.b) == true) goto L78;
        if (r12.T == null) goto L75;
        if (this.j.e() == 0) goto L74;
        r4 = false;
    L74:
        a1.b(r4);
        r12.T.a(r11);
    L75:
        int r2 = this.R;
        if (r2 >= r14) goto L86;
        int r8 = a(r11, r0, r14 - r2);
        this.R += r8;
        this.S += r8;
        goto L75
    L13:
        if (r12.h == false) goto L56;
        this.O &= -1073741825;
        boolean r9 = this.V;
        int r10 = TJ.FLAG_FORCESSE3;
        if (r9 == true) goto L21;
        r11.d(this.g.c(), 0, 1);
        this.R++;
        if ((this.g.c()[0] & 128) == 128) goto L20;
        this.Y = this.g.c()[0];
        this.V = true;
        goto L21
    L20:
        throw ah.a("Extension bit is set in signal byte", null);
    L21:
        byte r15 = this.Y;
        if ((r15 & 1) != 1) goto L60;
        if ((r15 & 2) != 2) goto L26;
        boolean r16 = true;
    L27:
        this.O |= 1073741824;
        if (this.Z == true) goto L34;
        r11.d(this.l.c(), 0, 8);
        this.R += 8;
        this.Z = true;
        byte[] r17 = this.g.c();
        if (r16 == true) goto L33;
        r10 = 0;
    L33:
        r17[0] = (byte) (r10 | 8);
        this.g.f(0);
        r0.a(this.g, 1, 1);
        this.S++;
        this.l.f(0);
        r0.a(this.l, 8, 1);
        this.S += 8;
    L34:
        if (r16 == false) goto L60;
        if (this.W == true) goto L38;
        r11.d(this.g.c(), 0, 1);
        this.R++;
        this.g.f(0);
        this.X = this.g.w();
        this.W = true;
    L38:
        int r18 = this.X * 4;
        this.g.d(r18);
        r11.d(this.g.c(), 0, r18);
        this.R += r18;
        short r19 = (short) ((this.X / 2) + 1);
        int r20 = (r19 * 6) + 2;
        ByteBuffer r21 = this.o;
        if (r21 != null) goto L41;
    L42:
        this.o = ByteBuffer.allocate(r20);
    L43:
        this.o.position(0);
        this.o.putShort(r19);
        int r22 = 0;
        int r23 = 0;
    L44:
        int r24 = this.X;
        if (r22 >= r24) goto L51;
        int r25 = this.g.A();
        if ((r22 % 2) != 0) goto L49;
        this.o.putShort((short) (r25 - r23));
    L50:
        r22 = r22 + 1;
        r23 = r25;
        goto L44
    L49:
        this.o.putInt(r25 - r23);
        goto L50
    L51:
        int r26 = (r13 - this.R) - r23;
        int r27 = r24 % 2;
        ByteBuffer r28 = this.o;
        if (r27 != 1) goto L54;
        r28.putInt(r26);
    L55:
        this.m.a(this.o.array(), r20);
        r0.a(this.m, r20, 1);
        this.S += r20;
        goto L60
    L54:
        r28.putShort((short) r26);
        this.o.putInt(0);
        goto L55
    L41:
        if (r21.capacity() >= r20) goto L43;
    L26:
        r16 = false;
    L60:
        if (r12.f <= 0) goto L62;
        this.O |= 268435456;
        this.n.d(0);
        this.g.d(4);
        this.g.c()[0] = (byte) ((r13 >> 24) & 255);
        this.g.c()[1] = (byte) ((r13 >> 16) & 255);
        this.g.c()[2] = (byte) ((r13 >> 8) & 255);
        this.g.c()[3] = (byte) (r13 & 255);
        r0.a(this.g, 4, 2);
        this.S += 4;
    L62:
        this.U = true;
        goto L63
    L56:
        byte[] r29 = r12.i;
        if (r29 == null) goto L60;
        this.j.a(r29, r29.length);
        goto L60
    }

    private long a(long r7) {
        long r2 = this.r;
        if (r2 == (-9223372036854775807L)) goto L7;
        return yp.c(r7, r2, 1000);
    L7:
        throw ah.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private ej a(mc r12, mc r13) {
        if (this.q == (-1)) goto L25;
        if (this.t == (-9223372036854775807L)) goto L25;
        if (r12 == null) goto L25;
        if (r12.a() == 0) goto L25;
        if (r13 == null) goto L25;
        if (r13.a() != r12.a()) goto L25;
        int r0 = r12.a();
        int[] r1 = new int[r0];
        long[] r2 = new long[r0];
        long[] r3 = new long[r0];
        long[] r4 = new long[r0];
        int r5 = 0;
        int r6 = 0;
    L14:
        if (r6 >= r0) goto L16;
        r4[r6] = r12.a(r6);
        r2[r6] = this.q + r13.a(r6);
        r6 = r6 + 1;
    L16:
        int r14 = r0 - 1;
        if (r5 >= r14) goto L19;
        int r15 = r5 + 1;
        r1[r5] = (int) (r2[r15] - r2[r5]);
        r3[r5] = r4[r15] - r4[r5];
        r5 = r15;
        goto L16
    L19:
        r1[r14] = (int) ((this.q + this.p) - r2[r14]);
        long r7 = this.t - r4[r14];
        r3[r14] = r7;
        if (r7 > 0) goto L23;
        kc.d("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + r7);
        r1 = Arrays.copyOf(r1, r14);
        r2 = Arrays.copyOf(r2, r14);
        r3 = Arrays.copyOf(r3, r14);
        r4 = Arrays.copyOf(r4, r14);
    L23:
        return new e3(r1, r2, r3, r4);
    L25:
        return new ej.b(this.t);
    }

    private void a(int r3) {
        if (this.C == null) goto L8;
        if (this.D == null) goto L8;
        return;
    L8:
        throw ah.a("Element " + r3 + " must be in a Cues", null);
    }

    private void a(j8 r4, int r5) {
        if (this.g.e() < r5) goto L6;
        return;
    L6:
        if (this.g.b() >= r5) goto L8;
        yg r0 = this.g;
        r0.a(Math.max(r0.b() * 2, r5));
    L8:
        r4.d(this.g.c(), this.g.e(), r5 - this.g.e());
        this.g.e(r5);
    }

    private void a(j8 r5, byte[] r6, int r7) {
        int r0 = r6.length + r7;
        if (this.k.b() >= r0) goto L5;
        this.k.a(Arrays.copyOf(r6, r0 + r7));
    L6:
        r5.d(this.k.c(), r6.length, r7);
        this.k.f(0);
        this.k.e(r0);
        return;
    L5:
        System.arraycopy(r6, 0, this.k.c(), 0, r6.length);
        goto L6
    }

    private void a(j8 r3, byte[] r4, int r5, int r6) {
        int r0 = Math.min(r6, this.j.a());
        r3.d(r4, r5 + r0, r6 - r0);
        if (r0 <= 0) goto L6;
        this.j.a(r4, r5, r0);
        return;
    }

    private void a(c r9, long r10, int r12, int r13, int r14) {
        d r0 = r9.T;
        if (r0 == null) goto L6;
        r0.a(r9, r10, r12, r13, r14);
    L31:
        this.F = true;
        return;
    L6:
        if ("S_TEXT/UTF8".equals(r9.b) == true) goto L10;
        if ("S_TEXT/ASS".equals(r9.b) == true) goto L10;
    L25:
        if ((268435456 & r12) != 0) goto L27;
    L30:
        ro r1 = r9.X;
        r1.a(r10, r12, r13, r14, r9.j);
        goto L31
    L27:
        if (this.K <= 1) goto L29;
        r12 = r12 & (-268435457);
        goto L30
    L29:
        int r2 = this.n.e();
        r9.X.a(this.n, r2, 2);
        r13 = r13 + r2;
    L10:
        if (this.K <= 1) goto L13;
        String r3 = "Skipping subtitle sample in laced block.";
    L12:
        kc.d("MatroskaExtractor", r3);
        goto L25
    L13:
        long r4 = this.I;
        if (r4 != (-9223372036854775807L)) goto L16;
        r3 = "Skipping subtitle sample with no duration.";
        goto L12
    L16:
        a(r9.b, r4, this.k.c());
        int r5 = this.k.d();
    L18:
        if (r5 >= this.k.e()) goto L23;
        if (this.k.c()[r5] == 0) goto L21;
        r5 = r5 + 1;
        goto L18
    L21:
        this.k.e(r5);
    L23:
        ro r6 = r9.X;
        yg r7 = this.k;
        r6.a(r7, r7.e());
        r13 = r13 + this.k.e();
        goto L25
    }

    private static void a(String r2, long r3, byte[] r5) {
        r2.hashCode();
        if (r2.equals("S_TEXT/ASS") == false) goto L5;
        byte[] r4 = a(r3, "%01d:%02d:%02d:%02d", 10000);
        int r6 = 21;
    L10:
        System.arraycopy(r4, 0, r5, r6, r4.length);
        return;
    L5:
        if (r2.equals("S_TEXT/UTF8") == false) goto L8;
        r4 = a(r3, "%02d:%02d:%02d,%03d", 1000);
        r6 = 19;
        goto L10
    L8:
        throw new IllegalArgumentException();
    }

    private boolean a(qh r6, long r7) {
        if (this.y == false) goto L7;
        this.A = r7;
        r6.a = this.z;
        this.y = false;
        return true;
    L7:
        if (this.v == false) goto L12;
        long r8 = this.A;
        if (r8 == (-1)) goto L12;
        r6.a = r8;
        this.A = -1;
        return true;
    L12:
        return false;
    }

    private static boolean a(String r4) {
        r4.hashCode();
        byte r3 = -1;
        switch(r4.hashCode()) {
            case -2095576542: goto L130;
            case -2095575984: goto L126;
            case -1985379776: goto L122;
            case -1784763192: goto L118;
            case -1730367663: goto L114;
            case -1482641358: goto L110;
            case -1482641357: goto L106;
            case -1373388978: goto L102;
            case -933872740: goto L98;
            case -538363189: goto L94;
            case -538363109: goto L90;
            case -425012669: goto L86;
            case -356037306: goto L82;
            case 62923557: goto L78;
            case 62923603: goto L74;
            case 62927045: goto L70;
            case 82318131: goto L66;
            case 82338133: goto L62;
            case 82338134: goto L58;
            case 99146302: goto L54;
            case 444813526: goto L50;
            case 542569478: goto L46;
            case 635596514: goto L42;
            case 725948237: goto L38;
            case 725957860: goto L34;
            case 738597099: goto L30;
            case 855502857: goto L26;
            case 1422270023: goto L22;
            case 1809237540: goto L18;
            case 1950749482: goto L14;
            case 1950789798: goto L10;
            case 1951062397: goto L6;
            default: goto L133;
        };
    L133:
        switch(r3) {
            case 0: goto L135;
            case 1: goto L135;
            case 2: goto L135;
            case 3: goto L135;
            case 4: goto L135;
            case 5: goto L135;
            case 6: goto L135;
            case 7: goto L135;
            case 8: goto L135;
            case 9: goto L135;
            case 10: goto L135;
            case 11: goto L135;
            case 12: goto L135;
            case 13: goto L135;
            case 14: goto L135;
            case 15: goto L135;
            case 16: goto L135;
            case 17: goto L135;
            case 18: goto L135;
            case 19: goto L135;
            case 20: goto L135;
            case 21: goto L135;
            case 22: goto L135;
            case 23: goto L135;
            case 24: goto L135;
            case 25: goto L135;
            case 26: goto L135;
            case 27: goto L135;
            case 28: goto L135;
            case 29: goto L135;
            case 30: goto L135;
            case 31: goto L135;
            default: goto L134;
        };
    L134:
        return false;
    L135:
        return true;
    L6:
        if (r4.equals("A_OPUS") == false) goto L133;
        r3 = 31;
        goto L133
    L10:
        if (r4.equals("A_FLAC") == false) goto L133;
        r3 = 30;
        goto L133
    L14:
        if (r4.equals("A_EAC3") == false) goto L133;
        r3 = 29;
        goto L133
    L18:
        if (r4.equals("V_MPEG2") == false) goto L133;
        r3 = 28;
        goto L133
    L22:
        if (r4.equals("S_TEXT/UTF8") == false) goto L133;
        r3 = 27;
        goto L133
    L26:
        if (r4.equals("V_MPEGH/ISO/HEVC") == false) goto L133;
        r3 = 26;
        goto L133
    L30:
        if (r4.equals("S_TEXT/ASS") == false) goto L133;
        r3 = 25;
        goto L133
    L34:
        if (r4.equals("A_PCM/INT/LIT") == false) goto L133;
        r3 = 24;
        goto L133
    L38:
        if (r4.equals("A_PCM/INT/BIG") == false) goto L133;
        r3 = 23;
        goto L133
    L42:
        if (r4.equals("A_PCM/FLOAT/IEEE") == false) goto L133;
        r3 = 22;
        goto L133
    L46:
        if (r4.equals("A_DTS/EXPRESS") == false) goto L133;
        r3 = 21;
        goto L133
    L50:
        if (r4.equals("V_THEORA") == false) goto L133;
        r3 = 20;
        goto L133
    L54:
        if (r4.equals("S_HDMV/PGS") == false) goto L133;
        r3 = 19;
        goto L133
    L58:
        if (r4.equals("V_VP9") == false) goto L133;
        r3 = 18;
        goto L133
    L62:
        if (r4.equals("V_VP8") == false) goto L133;
        r3 = 17;
        goto L133
    L66:
        if (r4.equals("V_AV1") == false) goto L133;
        r3 = 16;
        goto L133
    L70:
        if (r4.equals("A_DTS") == false) goto L133;
        r3 = 15;
        goto L133
    L74:
        if (r4.equals("A_AC3") == false) goto L133;
        r3 = 14;
        goto L133
    L78:
        if (r4.equals("A_AAC") == false) goto L133;
        r3 = 13;
        goto L133
    L82:
        if (r4.equals("A_DTS/LOSSLESS") == false) goto L133;
        r3 = 12;
        goto L133
    L86:
        if (r4.equals("S_VOBSUB") == false) goto L133;
        r3 = 11;
        goto L133
    L90:
        if (r4.equals("V_MPEG4/ISO/AVC") == false) goto L133;
        r3 = 10;
        goto L133
    L94:
        if (r4.equals("V_MPEG4/ISO/ASP") == false) goto L133;
        r3 = 9;
        goto L133
    L98:
        if (r4.equals("S_DVBSUB") == false) goto L133;
        r3 = 8;
        goto L133
    L102:
        if (r4.equals("V_MS/VFW/FOURCC") == false) goto L133;
        r3 = 7;
        goto L133
    L106:
        if (r4.equals("A_MPEG/L3") == false) goto L133;
        r3 = 6;
        goto L133
    L110:
        if (r4.equals("A_MPEG/L2") == false) goto L133;
        r3 = 5;
        goto L133
    L114:
        if (r4.equals("A_VORBIS") == false) goto L133;
        r3 = 4;
        goto L133
    L118:
        if (r4.equals("A_TRUEHD") == false) goto L133;
        r3 = 3;
        goto L133
    L122:
        if (r4.equals("A_MS/ACM") == false) goto L133;
        r3 = 2;
        goto L133
    L126:
        if (r4.equals("V_MPEG4/ISO/SP") == false) goto L133;
        r3 = 1;
        goto L133
    L130:
        if (r4.equals("V_MPEG4/ISO/AP") == false) goto L133;
        r3 = 0;
        goto L133
    }

    private static byte[] a(long r10, String r12, long r13) {
        if (r10 == (-9223372036854775807L)) goto L5;
        boolean r2 = true;
    L6:
        a1.a(r2);
        int r3 = (int) (r10 / 3600000000L);
        long r11 = r10 - (((long) (r3 * BuildConfig.VERSION_CODE)) * 1000000);
        int r4 = (int) (r11 / 60000000);
        long r14 = r11 - (((long) (r4 * 60)) * 1000000);
        int r5 = (int) (r14 / 1000000);
        int r15 = (int) ((r14 - (((long) r5) * 1000000)) / r13);
        return yp.c(String.format(Locale.US, r12, new Object[]{Integer.valueOf(r3), Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r15)}));
    L5:
        r2 = false;
        goto L6
    }

    private static int[] a(int[] r1, int r2) {
        if (r1 != null) goto L6;
        return new int[r2];
    L6:
        if (r1.length < r2) goto L9;
        return r1;
    L9:
        return new int[Math.max(r1.length * 2, r2)];
    }

    private void b(int r3) {
        if (this.u == null) goto L6;
        return;
    L6:
        throw ah.a("Element " + r3 + " must be in a TrackEntry", null);
    }

    static /* synthetic */ byte[] b() {
        return d0;
    }

    static /* synthetic */ Map c() {
        return g0;
    }

    private c d(int r1) {
        b(r1);
        return this.u;
    }

    static /* synthetic */ UUID d() {
        return f0;
    }

    private void e() {
        a1.b(this.a0);
    }

    private int f() {
        int r0 = this.S;
        h();
        return r0;
    }

    private static /* synthetic */ i8[] g() {
        return new i8[]{new tc()};
    }

    private void h() {
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = 0;
        this.Y = 0;
        this.Z = false;
        this.j.d(0);
    }

    public static /* synthetic */ i8[] i() {
        return g();
    }

    @Override // com.applovin.impl.i8
    public final int a(j8 r6, qh r7) {
        int r0 = 0;
        this.F = false;
        boolean r2 = true;
    L3:
        if (r2 == false) goto L11;
        if (this.F == true) goto L11;
        r2 = this.a.a(r6);
        if (r2 == false) goto L3;
        if (a(r7, r6.f()) == false) goto L3;
        return 1;
    L11:
        if (r2 == false) goto L13;
        return 0;
    L13:
        if (r0 >= this.c.size()) goto L15;
        c r8 = (c) this.c.valueAt(r0);
        c.a(r8);
        r8.c();
        r0 = r0 + 1;
        goto L13
    L15:
        return -1;
    }

    @Override // com.applovin.impl.i8
    public final void a() {
    }

    protected void a(int r2, double r3) {
        if (r2 != 181) goto L5;
        int r4 = (int) r3;
        d(r2).Q = r4;
        return;
    L5:
        if (r2 == 17545) goto L22;
        switch(r2) {
            case 21969: goto L18;
            case 21970: goto L17;
            case 21971: goto L16;
            case 21972: goto L15;
            case 21973: goto L14;
            case 21974: goto L13;
            case 21975: goto L12;
            case 21976: goto L11;
            case 21977: goto L10;
            case 21978: goto L9;
            default: goto L7;
        };
    L7:
        switch(r2) {
            case 30323: goto L21;
            case 30324: goto L20;
            case 30325: goto L19;
            default: goto L39;
        };
    L19:
        float r5 = (float) r3;
        d(r2).u = r5;
        return;
    L20:
        float r6 = (float) r3;
        d(r2).t = r6;
        return;
    L21:
        float r7 = (float) r3;
        d(r2).s = r7;
        return;
    L39:
        return;
    L9:
        float r8 = (float) r3;
        d(r2).M = r8;
        return;
    L10:
        float r9 = (float) r3;
        d(r2).L = r9;
        return;
    L11:
        float r10 = (float) r3;
        d(r2).K = r10;
        return;
    L12:
        float r11 = (float) r3;
        d(r2).f831J = r11;
        return;
    L13:
        float r12 = (float) r3;
        d(r2).I = r12;
        return;
    L14:
        float r13 = (float) r3;
        d(r2).H = r13;
        return;
    L15:
        float r14 = (float) r3;
        d(r2).G = r14;
        return;
    L16:
        float r15 = (float) r3;
        d(r2).F = r15;
        return;
    L17:
        float r16 = (float) r3;
        d(r2).E = r16;
        return;
    L18:
        float r17 = (float) r3;
        d(r2).D = r17;
        return;
    L22:
        this.s = (long) r3;
    }

    protected void a(int r21, int r22, j8 r23) {
        Throwable r4 = null;
        int r9 = 1;
        int r10 = 0;
        if (r21 == 161) goto L32;
        if (r21 == 163) goto L32;
        if (r21 == 165) goto L28;
        if (r21 != 16877) goto L10;
        a(d(r21), r23, r22);
        return;
    L10:
        if (r21 != 16981) goto L12;
        b(r21);
        byte[] r2 = new byte[r22];
        this.u.i = r2;
        r23.d(r2, 0, r22);
        return;
    L12:
        if (r21 != 18402) goto L14;
        byte[] r3 = new byte[r22];
        r23.d(r3, 0, r22);
        d(r21).j = new ro.a(1, r3, 0, 0);
        return;
    L14:
        if (r21 != 21419) goto L16;
        Arrays.fill(this.i.c(), (byte) 0);
        r23.d(this.i.c(), 4 - r22, r22);
        this.i.f(0);
        this.w = (int) this.i.y();
        return;
    L16:
        if (r21 != 25506) goto L18;
        b(r21);
        byte[] r5 = new byte[r22];
        this.u.k = r5;
        r23.d(r5, 0, r22);
        return;
    L18:
        if (r21 != 30322) goto L21;
        b(r21);
        byte[] r6 = new byte[r22];
        this.u.v = r6;
        r23.d(r6, 0, r22);
        return;
    L21:
        throw ah.a("Unexpected id: " + r21, null);
    L28:
        if (this.G == 2) goto L30;
        return;
    L30:
        a((c) this.c.get(this.M), this.P, r23, r22);
        return;
    L32:
        if (this.G != 0) goto L34;
        this.M = (int) this.b.a(r23, false, true, 8);
        this.N = this.b.a();
        this.I = -9223372036854775807L;
        this.G = 1;
        this.g.d(0);
    L34:
        c r11 = (c) this.c.get(this.M);
        if (r11 != null) goto L38;
        r23.a(r22 - this.N);
        this.G = 0;
        return;
    L38:
        c.a(r11);
        if (this.G != 1) goto L104;
        a(r23, 3);
        int r12 = (this.g.c()[2] & 6) >> 1;
        if (r12 != 0) goto L44;
        this.K = 1;
        int[] r7 = a(this.L, 1);
        this.L = r7;
        r7[0] = (r22 - this.N) - 3;
    L43:
        c r19 = r11;
    L92:
        this.H = this.B + a((this.g.c()[0] << 8) | (this.g.c()[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        c r13 = r19;
        if (r13.d != 2) goto L95;
    L100:
        int r1 = 1;
    L101:
        this.O = r1;
        this.G = 2;
        this.f830J = 0;
    L106:
        if (r21 != 163) goto L111;
    L107:
        int r0 = this.f830J;
        if (r0 >= this.K) goto L110;
        c r8 = r13;
        a(r8, ((long) ((this.f830J * r13.e) / 1000)) + this.H, this.O, a(r23, r13, this.L[r0]), 0);
        this.f830J++;
        goto L107
    L110:
        this.G = 0;
        return;
    L111:
        int r14 = this.f830J;
        if (r14 >= this.K) goto L135;
        int[] r15 = this.L;
        r15[r14] = a(r23, r13, r15[r14]);
        this.f830J++;
        goto L111
    L135:
        return;
    L95:
        if (r21 == 163) goto L97;
    L99:
        r1 = 0;
        goto L101
    L97:
        if ((this.g.c()[2] & 128) != 128) goto L99;
    L44:
        int r16 = 4;
        a(r23, 4);
        int r17 = (this.g.c()[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 1;
        this.K = r17;
        int[] r18 = a(this.L, r17);
        this.L = r18;
        if (r12 != 2) goto L47;
        int r20 = (r22 - this.N) - 4;
        int r24 = this.K;
        Arrays.fill(r18, 0, r24, r20 / r24);
        goto L43
    L47:
        if (r12 != 1) goto L57;
        int r25 = 0;
        int r26 = 0;
    L49:
        int r27 = this.K - 1;
        if (r25 >= r27) goto L56;
        this.L[r25] = 0;
    L52:
        int r28 = r16 + 1;
        a(r23, r28);
        int r110 = this.g.c()[r16] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int[] r111 = this.L;
        int r112 = r111[r25] + r110;
        r111[r25] = r112;
        if (r110 != 255) goto L54;
        r16 = r28;
        goto L52
    L54:
        r26 = r26 + r112;
        r25 = r25 + 1;
        r16 = r28;
        goto L49
    L56:
        this.L[r27] = ((r22 - this.N) - r16) - r26;
        goto L43
    L57:
        if (r12 != 3) goto L103;
        int r29 = 0;
        int r30 = 0;
    L59:
        int r113 = this.K - r9;
        if (r29 >= r113) goto L91;
        this.L[r29] = r10;
        int r114 = r16 + 1;
        a(r23, r114);
        if (this.g.c()[r16] == 0) goto L90;
        long r115 = 0;
        int r116 = 0;
    L64:
        if (r116 >= 8) goto L76;
        int r31 = r9 << (7 - r116);
        if ((this.g.c()[r16] & r31) != 0) goto L67;
        r116 = r116 + 1;
        r9 = 1;
        goto L64
    L67:
        int r32 = r114 + r116;
        a(r23, r32);
        long r33 = (~r31) & (this.g.c()[r16] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L68:
        r115 = r33;
        if (r114 >= r32) goto L71;
        long r34 = r115 << 8;
        r33 = r34 | ((long) (this.g.c()[r114] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r114 = r114 + 1;
        r11 = r11;
        goto L68
    L71:
        c r117 = r11;
        if (r29 <= 0) goto L74;
        r115 = r115 - ((1 << ((r116 * 7) + 6)) - 1);
        r16 = r32;
    L78:
        long r35 = r115;
        if (r35 < (-2147483648L)) goto L88;
        if (r35 > 2147483647L) goto L88;
        int r36 = (int) r35;
        int[] r37 = this.L;
        if (r29 == 0) goto L86;
        r36 = r36 + r37[r29 - 1];
    L86:
        r37[r29] = r36;
        r30 = r30 + r36;
        r29 = r29 + 1;
        r11 = r117;
        r4 = null;
        r9 = 1;
        r10 = 0;
    L88:
        throw ah.a("EBML lacing sample size out of range.", null);
    L74:
        r114 = r32;
    L77:
        r16 = r114;
        goto L78
    L76:
        r117 = r11;
        goto L77
    L90:
        throw ah.a("No valid varint length mask found", r4);
    L91:
        r19 = r11;
        this.L[r113] = ((r22 - this.N) - r16) - r30;
        goto L92
    L103:
        throw ah.a("Unexpected lacing value: " + r12, null);
    L104:
        r13 = r11;
        goto L106
    }

    protected void a(int r9, long r10) {
        if (r9 == 20529) goto L111;
        if (r9 == 20530) goto L106;
        boolean r0 = false;
        switch(r9) {
            case 131: goto L104;
            case 136: goto L100;
            case 155: goto L99;
            case 159: goto L98;
            case 176: goto L97;
            case 179: goto L96;
            case 186: goto L95;
            case 215: goto L94;
            case 231: goto L93;
            case 238: goto L92;
            case 241: goto L90;
            case 251: goto L88;
            case 16871: goto L87;
            case 16980: goto L83;
            case 17029: goto L76;
            case 17143: goto L71;
            case 18401: goto L66;
            case 18408: goto L61;
            case 21420: goto L59;
            case 21432: goto L48;
            case 21680: goto L47;
            case 21682: goto L46;
            case 21690: goto L45;
            case 21930: goto L41;
            case 21998: goto L40;
            case 22186: goto L39;
            case 22203: goto L38;
            case 25188: goto L37;
            case 30321: goto L27;
            case 2352003: goto L26;
            case 2807729: goto L25;
            default: goto L9;
        };
    L25:
        this.r = r10;
        return;
    L26:
        d(r9).e = (int) r10;
        return;
    L27:
        b(r9);
        int r11 = (int) r10;
        if (r11 == 0) goto L36;
        if (r11 == 1) goto L35;
        if (r11 == 2) goto L34;
        if (r11 != 3) goto L158;
        this.u.r = 3;
        return;
    L158:
        return;
    L34:
        this.u.r = 2;
        return;
    L35:
        this.u.r = 1;
        return;
    L36:
        this.u.r = 0;
        return;
    L37:
        d(r9).P = (int) r10;
        return;
    L38:
        d(r9).S = r10;
        return;
    L39:
        d(r9).R = r10;
        return;
    L40:
        d(r9).f = (int) r10;
        return;
    L41:
        c r12 = d(r9);
        if (r10 != 1) goto L44;
        r0 = true;
    L44:
        r12.U = r0;
        return;
    L45:
        d(r9).p = (int) r10;
        return;
    L46:
        d(r9).q = (int) r10;
        return;
    L47:
        d(r9).o = (int) r10;
        return;
    L48:
        int r13 = (int) r10;
        b(r9);
        if (r13 == 0) goto L58;
        if (r13 == 1) goto L57;
        if (r13 != 3) goto L53;
        this.u.w = 1;
        return;
    L53:
        if (r13 != 15) goto L159;
        this.u.w = 3;
        return;
    L159:
        return;
    L57:
        this.u.w = 2;
        return;
    L58:
        this.u.w = 0;
        return;
    L59:
        this.x = r10 + this.q;
        return;
    L87:
        c.a(d(r9), (int) r10);
        return;
    L88:
        this.Q = true;
        return;
    L92:
        this.P = (int) r10;
        return;
    L93:
        this.B = a(r10);
        return;
    L94:
        d(r9).c = (int) r10;
        return;
    L95:
        d(r9).n = (int) r10;
        return;
    L96:
        a(r9);
        this.C.a(a(r10));
        return;
    L97:
        d(r9).m = (int) r10;
        return;
    L98:
        d(r9).O = (int) r10;
        return;
    L99:
        this.I = a(r10);
        return;
    L100:
        c r14 = d(r9);
        if (r10 != 1) goto L103;
        r0 = true;
    L103:
        r14.V = r0;
        return;
    L104:
        d(r9).d = (int) r10;
        return;
    L9:
        switch(r9) {
            case 21945: goto L19;
            case 21946: goto L16;
            case 21947: goto L13;
            case 21948: goto L12;
            case 21949: goto L11;
            default: goto L156;
        };
    L11:
        d(r9).C = (int) r10;
        return;
    L12:
        d(r9).B = (int) r10;
        return;
    L13:
        b(r9);
        this.u.x = true;
        int r15 = p3.a((int) r10);
        if (r15 == (-1)) goto L116;
        this.u.y = r15;
        return;
    L116:
        return;
    L16:
        b(r9);
        int r16 = p3.b((int) r10);
        if (r16 == (-1)) goto L118;
        this.u.z = r16;
        return;
    L118:
        return;
    L19:
        b(r9);
        int r17 = (int) r10;
        if (r17 == 1) goto L24;
        if (r17 != 2) goto L157;
        this.u.A = 1;
        return;
    L157:
        return;
    L24:
        this.u.A = 2;
        return;
    L156:
        return;
    L61:
        if (r10 != 1) goto L64;
        return;
    L64:
        throw ah.a("AESSettingsCipherMode " + r10 + " not supported", null);
    L66:
        if (r10 != 5) goto L69;
        return;
    L69:
        throw ah.a("ContentEncAlgo " + r10 + " not supported", null);
    L71:
        if (r10 != 1) goto L74;
        return;
    L74:
        throw ah.a("EBMLReadVersion " + r10 + " not supported", null);
    L76:
        if (r10 < 1) goto L81;
        if (r10 > 2) goto L81;
        return;
    L81:
        throw ah.a("DocTypeReadVersion " + r10 + " not supported", null);
    L83:
        if (r10 != 3) goto L86;
        return;
    L86:
        throw ah.a("ContentCompAlgo " + r10 + " not supported", null);
    L90:
        if (this.E == true) goto L143;
        a(r9);
        this.D.a(r10);
        this.E = true;
        return;
    L143:
        return;
    L106:
        if (r10 != 1) goto L109;
        return;
    L109:
        throw ah.a("ContentEncodingScope " + r10 + " not supported", null);
    L111:
        if (r10 != 0) goto L114;
        return;
    L114:
        throw ah.a("ContentEncodingOrder " + r10 + " not supported", null);
    }

    protected void a(int r6, long r7, long r9) {
        e();
        if (r6 == 160) goto L43;
        a r2 = null;
        if (r6 != 174) goto L7;
        this.u = new c(r2);
        return;
    L7:
        if (r6 != 187) goto L9;
        this.E = false;
        return;
    L9:
        if (r6 != 19899) goto L11;
        this.w = -1;
        this.x = -1;
        return;
    L11:
        if (r6 != 20533) goto L13;
        d(r6).h = true;
        return;
    L13:
        if (r6 != 21968) goto L15;
        d(r6).x = true;
        return;
    L15:
        if (r6 != 408125543) goto L17;
        long r0 = this.q;
        if (r0 != (-1)) goto L33;
    L37:
        this.q = r7;
        this.p = r9;
        return;
    L33:
        if (r0 == r7) goto L37;
        throw ah.a("Multiple Segment elements not supported", null);
    L17:
        if (r6 != 475249515) goto L19;
        this.C = new mc();
        this.D = new mc();
        return;
    L19:
        if (r6 == 524531317) goto L22;
        return;
    L22:
        if (this.v == false) goto L24;
        return;
    L24:
        if (this.d == true) goto L26;
    L28:
        this.a0.a(new ej.b(this.t));
        this.v = true;
        return;
    L26:
        if (this.z == (-1)) goto L28;
        this.y = true;
        return;
    L43:
        this.Q = false;
    }

    protected void a(int r2, String r3) {
        if (r2 != 134) goto L5;
        d(r2).b = r3;
        return;
    L5:
        if (r2 == 17026) goto L14;
        if (r2 != 21358) goto L9;
        d(r2).a = r3;
        return;
    L9:
        if (r2 != 2274716) goto L25;
        c.a(d(r2), r3);
        return;
    L25:
        return;
    L14:
        if ("webm".equals(r3) == false) goto L16;
        return;
    L16:
        if ("matroska".equals(r3) == false) goto L19;
        return;
    L19:
        throw ah.a("DocType " + r3 + " not supported", null);
    }

    @Override // com.applovin.impl.i8
    public void a(long r1, long r3) {
        this.B = -9223372036854775807L;
        int r2 = 0;
        this.G = 0;
        this.a.reset();
        this.b.b();
        h();
    L4:
        if (r2 >= this.c.size()) goto L6;
        ((c) this.c.valueAt(r2)).d();
        r2 = r2 + 1;
        goto L4
    }

    @Override // com.applovin.impl.i8
    public final void a(k8 r1) {
        this.a0 = r1;
    }

    protected void a(c r2, int r3, j8 r4, int r5) {
        if (r3 == 4) goto L5;
    L7:
        r4.a(r5);
        return;
    L5:
        if ("V_VP9".equals(r2.b) == false) goto L7;
        this.n.d(r5);
        r4.d(this.n.c(), 0, r5);
    }

    protected void a(c r3, j8 r4, int r5) {
        if (c.b(r3) != 1685485123) goto L5;
    L8:
        byte[] r0 = new byte[r5];
        r3.N = r0;
        r4.d(r0, 0, r5);
        return;
    L5:
        if (c.b(r3) == 1685480259) goto L8;
        r4.a(r5);
    }

    @Override // com.applovin.impl.i8
    public final boolean a(j8 r2) {
        return new jk().b(r2);
    }

    protected void c(int r11) {
        e();
        if (r11 == 160) goto L64;
        if (r11 != 174) goto L7;
        c r12 = (c) a1.b(this.u);
        String r0 = r12.b;
        if (r0 == null) goto L62;
        if (a(r0) == false) goto L60;
        r12.a(this.a0, r12.c);
        this.c.put(r12.c, r12);
    L60:
        this.u = null;
        return;
    L62:
        throw ah.a("CodecId is missing in TrackEntry element", null);
    L7:
        if (r11 != 19899) goto L9;
        int r13 = this.w;
        if (r13 == (-1)) goto L54;
        long r1 = this.x;
        if (r1 == (-1)) goto L54;
        if (r13 != 475249515) goto L93;
        this.z = r1;
        return;
    L93:
        return;
    L54:
        throw ah.a("Mandatory element SeekID or SeekPosition not found", null);
    L9:
        if (r11 != 25152) goto L11;
        b(r11);
        c r14 = this.u;
        if (r14.h == true) goto L43;
        return;
    L43:
        if (r14.j == null) goto L46;
        r14.l = new w6(new w6.b[]{new w6.b(r2.a, "video/webm", this.u.j.b)});
        return;
    L46:
        throw ah.a("Encrypted Track found but ContentEncKeyID was not found", null);
    L11:
        if (r11 != 28032) goto L13;
        b(r11);
        c r15 = this.u;
        if (r15.h == true) goto L36;
        return;
    L36:
        if (r15.i != null) goto L39;
        return;
    L39:
        throw ah.a("Combining encryption and compression is not supported", null);
    L13:
        if (r11 == 357149030) goto L28;
        if (r11 == 374648427) goto L23;
        if (r11 == 475249515) goto L19;
        return;
    L19:
        if (this.v == true) goto L21;
        this.a0.a(a(this.C, this.D));
        this.v = true;
    L21:
        this.C = null;
        this.D = null;
        return;
    L23:
        if (this.c.size() == 0) goto L26;
        this.a0.c();
        return;
    L26:
        throw ah.a("No valid tracks were found", null);
    L28:
        if (this.r != (-9223372036854775807L)) goto L30;
        this.r = 1000000;
    L30:
        long r2 = this.s;
        if (r2 == (-9223372036854775807L)) goto L88;
        this.t = a(r2);
        return;
    L88:
        return;
    L64:
        if (this.G == 2) goto L66;
        return;
    L66:
        int r16 = 0;
        int r3 = 0;
    L68:
        if (r16 >= this.K) goto L70;
        r3 = r3 + this.L[r16];
        r16 = r16 + 1;
        goto L68
    L70:
        c r17 = (c) this.c.get(this.M);
        c.a(r17);
        int r9 = 0;
    L72:
        if (r9 >= this.K) goto L79;
        long r4 = ((long) ((r17.e * r9) / 1000)) + this.H;
        int r5 = this.O;
        if (r9 != 0) goto L78;
        if (this.Q == true) goto L78;
        r5 = r5 | 1;
    L78:
        int r7 = this.L[r9];
        r3 = r3 - r7;
        a(r17, r4, r5, r7, r3);
        r9 = r9 + 1;
        goto L72
    L79:
        this.G = 0;
    }

    protected int e(int r1) {
        switch(r1) {
            case 131: goto L13;
            case 134: goto L11;
            case 136: goto L13;
            case 155: goto L13;
            case 159: goto L13;
            case 160: goto L9;
            case 161: goto L7;
            case 163: goto L7;
            case 165: goto L7;
            case 166: goto L9;
            case 174: goto L9;
            case 176: goto L13;
            case 179: goto L13;
            case 181: goto L5;
            case 183: goto L9;
            case 186: goto L13;
            case 187: goto L9;
            case 215: goto L13;
            case 224: goto L9;
            case 225: goto L9;
            case 231: goto L13;
            case 238: goto L13;
            case 241: goto L13;
            case 251: goto L13;
            case 16868: goto L9;
            case 16871: goto L13;
            case 16877: goto L7;
            case 16980: goto L13;
            case 16981: goto L7;
            case 17026: goto L11;
            case 17029: goto L13;
            case 17143: goto L13;
            case 17545: goto L5;
            case 18401: goto L13;
            case 18402: goto L7;
            case 18407: goto L9;
            case 18408: goto L13;
            case 19899: goto L9;
            case 20529: goto L13;
            case 20530: goto L13;
            case 20532: goto L9;
            case 20533: goto L9;
            case 21358: goto L11;
            case 21419: goto L7;
            case 21420: goto L13;
            case 21432: goto L13;
            case 21680: goto L13;
            case 21682: goto L13;
            case 21690: goto L13;
            case 21930: goto L13;
            case 21936: goto L9;
            case 21945: goto L13;
            case 21946: goto L13;
            case 21947: goto L13;
            case 21948: goto L13;
            case 21949: goto L13;
            case 21968: goto L9;
            case 21969: goto L5;
            case 21970: goto L5;
            case 21971: goto L5;
            case 21972: goto L5;
            case 21973: goto L5;
            case 21974: goto L5;
            case 21975: goto L5;
            case 21976: goto L5;
            case 21977: goto L5;
            case 21978: goto L5;
            case 21998: goto L13;
            case 22186: goto L13;
            case 22203: goto L13;
            case 25152: goto L9;
            case 25188: goto L13;
            case 25506: goto L7;
            case 28032: goto L9;
            case 30113: goto L9;
            case 30320: goto L9;
            case 30321: goto L13;
            case 30322: goto L7;
            case 30323: goto L5;
            case 30324: goto L5;
            case 30325: goto L5;
            case 2274716: goto L11;
            case 2352003: goto L13;
            case 2807729: goto L13;
            case 290298740: goto L9;
            case 357149030: goto L9;
            case 374648427: goto L9;
            case 408125543: goto L9;
            case 440786851: goto L9;
            case 475249515: goto L9;
            case 524531317: goto L9;
            default: goto L3;
        };
    L3:
        return 0;
    L5:
        return 5;
    L7:
        return 4;
    L9:
        return 1;
    L11:
        return 3;
    L13:
        return 2;
    }

    protected boolean f(int r2) {
        if (r2 != 357149030) goto L5;
    L12:
        return true;
    L5:
        if (r2 == 524531317) goto L12;
        if (r2 == 475249515) goto L12;
        if (r2 == 374648427) goto L12;
        return false;
    }
}
