package com.applovin.impl;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public class kd extends gd {
    private static final int[] s1 = null;
    private static boolean t1;
    private static boolean u1;
    private final Context J0;
    private final wq K0;
    private final xq.a L0;
    private final long M0;
    private final int N0;
    private final boolean O0;
    private a P0;
    private boolean Q0;
    private boolean R0;
    private Surface S0;
    private f7 T0;
    private boolean U0;
    private int V0;
    private boolean W0;
    private boolean X0;
    private boolean Y0;
    private long Z0;
    private long a1;
    private long b1;
    private int c1;
    private int d1;
    private int e1;
    private long f1;
    private long g1;
    private long h1;
    private int i1;
    private int j1;
    private int k1;
    private int l1;
    private float m1;
    private yq n1;
    private boolean o1;
    private int p1;
    b q1;
    private vq r1;

    protected static final class a {
        public final int a;
        public final int b;
        public final int c;

        public a(int r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    private final class b implements cd.c, Handler.Callback {
        private final Handler a;
        final /* synthetic */ kd b;

        public b(kd r1, cd r2) {
            this.b = r1;
            Handler r3 = yp.a(this);
            this.a = r3;
            r2.a(this, r3);
        }

        private void a(long r5) {
            kd r0 = this.b;
            if (this == r0.q1) goto L6;
            return;
        L6:
            if (r5 != Long.MAX_VALUE) goto L13;
            kd.a(r0);
            return;
        L13:
            r0.i(r5);     // Catch: y7 -> L10
            return;
        L10:
            e = move-exception;
            kd.a(this.b, e);
        }

        @Override // com.applovin.impl.cd.c
        public void a(cd r1, long r2, long r4) {
            if (yp.a >= 30) goto L5;
            Message r3 = Message.obtain(this.a, 0, (int) (r2 >> 32), (int) r2);
            this.a.sendMessageAtFrontOfQueue(r3);
            return;
        L5:
            a(r2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            if (r3.what == 0) goto L6;
            return false;
        L6:
            a(yp.c(r3.arg1, r3.arg2));
            return true;
        }
    }

    static {
        s1 = new int[]{1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    }

    public kd(Context r7, cd.b r8, hd r9, long r10, boolean r12, Handler r13, xq r14, int r15) {
        super(2, r8, r9, r12, 30.0f);
        this.M0 = r10;
        this.N0 = r15;
        Context r11 = r7.getApplicationContext();
        this.J0 = r11;
        this.K0 = new wq(r11);
        this.L0 = new xq.a(r13, r14);
        this.O0 = e0();
        this.a1 = -9223372036854775807L;
        this.j1 = -1;
        this.k1 = -1;
        this.m1 = -1.0f;
        this.V0 = 1;
        this.p1 = 0;
        d0();
    }

    public kd(Context r11, hd r12, long r13, boolean r15, Handler r16, xq r17, int r18) {
        this(r11, cd.b.a, r12, r13, r15, r16, r17, r18);
    }

    private static int a(fd r10, d9 r11) {
        int r0 = r11.r;
        int r1 = r11.s;
        if (r0 == (-1)) goto L62;
        if (r1 == (-1)) goto L62;
        String r3 = r11.m;
        byte r6 = 1;
        if ("video/dolby-vision".equals(r3) == false) goto L16;
        Pair r12 = id.a(r11);
        if (r12 == null) goto L15;
        int r13 = ((Integer) r12.first).intValue();
        if (r13 == 512) goto L14;
        if (r13 == 1) goto L14;
        if (r13 != 2) goto L15;
    L14:
        r3 = "video/avc";
    L15:
        r3 = "video/hevc";
    L16:
        r3.hashCode();
        int r4 = 4;
        switch(r3.hashCode()) {
            case -1664118616: goto L39;
            case -1662541442: goto L36;
            case 1187890754: goto L32;
            case 1331836730: goto L28;
            case 1599127256: goto L24;
            case 1599127257: goto L20;
            default: goto L18;
        };
    L18:
        r6 = -1;
    L42:
        switch(r6) {
            case 0: goto L58;
            case 1: goto L57;
            case 2: goto L58;
            case 3: goto L44;
            case 4: goto L58;
            case 5: goto L57;
            default: goto L43;
        };
    L43:
        return -1;
    L44:
        String r14 = yp.d;
        if ("BRAVIA 4K 2015".equals(r14) == false) goto L47;
    L56:
        return -1;
    L47:
        if ("Amazon".equals(yp.c) == true) goto L49;
    L55:
        int r15 = (yp.a(r0, 16) * yp.a(r1, 16)) * 256;
    L59:
        r4 = 2;
    L61:
        return (r15 * 3) / (r4 * 2);
    L49:
        if ("KFSOWI".equals(r14) == true) goto L56;
        if ("AFTS".equals(r14) == false) goto L55;
        if (r10.g == false) goto L55;
    L57:
        r15 = r0 * r1;
        goto L61
    L58:
        r15 = r0 * r1;
        goto L59
    L20:
        if (r3.equals("video/x-vnd.on2.vp9") == false) goto L18;
        r6 = 5;
        goto L42
    L24:
        if (r3.equals("video/x-vnd.on2.vp8") == false) goto L18;
        r6 = 4;
        goto L42
    L28:
        if (r3.equals("video/avc") == false) goto L18;
        r6 = 3;
        goto L42
    L32:
        if (r3.equals("video/mp4v-es") == false) goto L18;
        r6 = 2;
        goto L42
    L36:
        if (r3.equals("video/hevc") == true) goto L42;
    L39:
        if (r3.equals("video/3gpp") == false) goto L18;
        r6 = 0;
    L62:
        return -1;
    }

    private static List a(hd r3, d9 r4, boolean r5, boolean r6) {
        String r0 = r4.m;
        if (r0 == null) goto L5;
        List r1 = id.a(r3.a(r0, r5, r6), r4);
        if ("video/dolby-vision".equals(r0) == false) goto L21;
        Pair r7 = id.a(r4);
        if (r7 == null) goto L21;
        int r8 = ((Integer) r7.first).intValue();
        if (r8 != 16) goto L13;
    L18:
        String r9 = "video/hevc";
    L19:
        r1.addAll(r3.a(r9, r5, r6));
        goto L21
    L13:
        if (r8 == 256) goto L18;
        if (r8 != 512) goto L21;
        r9 = "video/avc";
    L21:
        return Collections.unmodifiableList(r1);
    L5:
        return Collections.emptyList();
    }

    private void a(long r8, long r10, d9 r12) {
        vq r0 = this.r1;
        if (r0 == null) goto L6;
        r0.a(r8, r10, r12, L());
        return;
    }

    private static void a(MediaFormat r2, int r3) {
        r2.setFeatureEnabled("tunneled-playback", true);
        r2.setInteger("audio-session-id", r3);
    }

    private static void a(cd r2, byte[] r3) {
        Bundle r0 = new Bundle();
        r0.putByteArray("hdr10-plus-info", r3);
        r2.a(r0);
    }

    static /* synthetic */ void a(kd r0) {
        r0.m0();
    }

    static /* synthetic */ void a(kd r0, y7 r1) {
        r0.a(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.applovin.impl.wq] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.applovin.impl.d2, com.applovin.impl.gd, com.applovin.impl.kd] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.applovin.impl.f7] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void a(Object r5) {
        if ((r5 instanceof Surface) == false) goto L5;
        ?? r6 = (Surface) r5;
    L6:
        if (r6 != 0) goto L16;
        f7 r0 = this.T0;
        if (r0 == null) goto L10;
        r6 = r0;
        goto L16
    L10:
        fd r1 = J();
        if (r1 == null) goto L16;
        if (c(r1) == false) goto L16;
        r6 = f7.a(this.J0, r1.g);
        this.T0 = r6;
    L16:
        if (this.S0 == r6) goto L33;
        this.S0 = r6;
        this.K0.a(r6);
        this.U0 = false;
        int r2 = b();
        cd r3 = I();
        if (r3 != null) goto L20;
    L26:
        if (r6 != 0) goto L28;
    L32:
        d0();
        c0();
        return;
    L28:
        if (r6 == this.T0) goto L32;
        l0();
        c0();
        if (r2 != 2) goto L38;
        n0();
        return;
    L38:
        return;
    L20:
        if (yp.a < 23) goto L25;
        if (r6 == 0) goto L25;
        if (this.Q0 == true) goto L25;
        a(r3, r6);
    L25:
        U();
        P();
        goto L26
    L33:
        if (r6 != 0) goto L35;
        return;
    L35:
        if (r6 == this.T0) goto L42;
        l0();
        k0();
        return;
    L42:
        return;
    L5:
        r6 = 0;
        goto L6
    }

    private static Point b(fd r13, d9 r14) {
        int r0 = r14.s;
        int r1 = r14.r;
        int r2 = 0;
        if (r0 <= r1) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        int r4 = r0;
    L9:
        if (r3 == false) goto L11;
        r0 = r1;
    L11:
        float r5 = r0 / r4;
        int[] r6 = s1;
        int r7 = r6.length;
    L13:
        if (r2 >= r7) goto L42;
        int r8 = r6[r2];
        int r9 = (int) (r8 * r5);
        if (r8 <= r4) goto L42;
        if (r9 <= r0) goto L42;
        if (yp.a < 21) goto L44;
        if (r3 == false) goto L22;
        int r10 = r9;
    L23:
        if (r3 == true) goto L26;
        r8 = r9;
    L26:
        Point r11 = r13.a(r10, r8);
        if (r13.a(r11.x, r11.y, r14.t) == false) goto L41;
        return r11;
    L41:
        r2 = r2 + 1;
        goto L13
    L22:
        r10 = r8;
        goto L23
    L44:
        int r12 = yp.a(r8, 16) * 16;     // Catch: id.c -> L43
        int r15 = yp.a(r9, 16) * 16;     // Catch: id.c -> L43
        if ((r12 * r15) > id.b()) goto L41;
        if (r3 == false) goto L35;
        int r16 = r15;
    L36:
        if (r3 == true) goto L39;
        r12 = r15;
    L39:
        return new Point(r16, r12);
    L35:
        r16 = r12;
    L42:
        return null;
    L8:
        r4 = r1;
        goto L9
    L5:
        r3 = false;
        goto L6
    }

    protected static int c(fd r3, d9 r4) {
        if (r4.n == (-1)) goto L10;
        int r5 = r4.o.size();
        int r0 = 0;
        int r1 = 0;
    L5:
        if (r0 >= r5) goto L8;
        r1 = r1 + ((byte[]) r4.o.get(r0)).length;
        r0 = r0 + 1;
        goto L5
    L8:
        return r4.n + r1;
    L10:
        return a(r3, r4);
    }

    private boolean c(fd r3) {
        if (yp.a >= 23) goto L5;
    L13:
        return false;
    L5:
        if (this.o1 == true) goto L13;
        if (h(r3.a) == true) goto L13;
        if (r3.g == true) goto L11;
    L12:
        return true;
    L11:
        if (f7.b(this.J0) == false) goto L13;
        goto L12
    }

    private void c0() {
        this.W0 = false;
        if (yp.a >= 23) goto L5;
        return;
    L5:
        if (this.o1 == false) goto L11;
        cd r0 = I();
        if (r0 == null) goto L12;
        this.q1 = new b(this, r0);
        return;
    L12:
        return;
    }

    private void d0() {
        this.n1 = null;
    }

    private static boolean e0() {
        return "NVIDIA".equals(yp.c);
    }

    private static boolean f0() {
        int r0 = yp.a;
        byte r1 = 6;
        byte r6 = 2;
        if (r0 > 28) goto L39;
        String r10 = yp.b;
        r10.hashCode();
        switch(r10.hashCode()) {
            case -1339091551: goto L32;
            case -1220081023: goto L28;
            case -1220066608: goto L24;
            case -1012436106: goto L20;
            case -64886864: goto L16;
            case 3415681: goto L12;
            case 825323514: goto L8;
            default: goto L6;
        };
    L6:
        byte r11 = -1;
    L35:
        switch(r11) {
            case 0: goto L37;
            case 1: goto L37;
            case 2: goto L37;
            case 3: goto L37;
            case 4: goto L37;
            case 5: goto L37;
            case 6: goto L37;
            default: goto L39;
        };
    L37:
        return true;
    L8:
        if (r10.equals("machuca") == false) goto L6;
        r11 = 6;
        goto L35
    L12:
        if (r10.equals("once") == false) goto L6;
        r11 = 5;
        goto L35
    L16:
        if (r10.equals("magnolia") == false) goto L6;
        r11 = 4;
        goto L35
    L20:
        if (r10.equals("oneday") == false) goto L6;
        r11 = 3;
        goto L35
    L24:
        if (r10.equals("dangalUHD") == false) goto L6;
        r11 = 2;
        goto L35
    L28:
        if (r10.equals("dangalFHD") == false) goto L6;
        r11 = 1;
        goto L35
    L32:
        if (r10.equals("dangal") == false) goto L6;
        r11 = 0;
    L39:
        if (r0 > 27) goto L44;
        if ("HWEML".equals(yp.b) == false) goto L44;
        return true;
    L44:
        if (r0 > 26) goto L625;
        String r2 = yp.b;
        r2.hashCode();
        switch(r2.hashCode()) {
            case -2144781245: goto L604;
            case -2144781185: goto L600;
            case -2144781160: goto L596;
            case -2097309513: goto L592;
            case -2022874474: goto L588;
            case -1978993182: goto L584;
            case -1978990237: goto L581;
            case -1936688988: goto L577;
            case -1936688066: goto L573;
            case -1936688065: goto L569;
            case -1931988508: goto L565;
            case -1885099851: goto L561;
            case -1696512866: goto L557;
            case -1680025915: goto L553;
            case -1615810839: goto L549;
            case -1600724499: goto L545;
            case -1554255044: goto L541;
            case -1481772737: goto L537;
            case -1481772730: goto L533;
            case -1481772729: goto L529;
            case -1320080169: goto L525;
            case -1217592143: goto L521;
            case -1180384755: goto L517;
            case -1139198265: goto L513;
            case -1052835013: goto L509;
            case -993250464: goto L505;
            case -993250458: goto L501;
            case -965403638: goto L497;
            case -958336948: goto L493;
            case -879245230: goto L489;
            case -842500323: goto L485;
            case -821392978: goto L481;
            case -797483286: goto L477;
            case -794946968: goto L473;
            case -788334647: goto L469;
            case -782144577: goto L465;
            case -575125681: goto L461;
            case -521118391: goto L457;
            case -430914369: goto L453;
            case -290434366: goto L449;
            case -282781963: goto L445;
            case -277133239: goto L441;
            case -173639913: goto L437;
            case -56598463: goto L433;
            case 2126: goto L429;
            case 2564: goto L425;
            case 2715: goto L421;
            case 2719: goto L417;
            case 3091: goto L413;
            case 3483: goto L409;
            case 73405: goto L405;
            case 75537: goto L401;
            case 75739: goto L397;
            case 76779: goto L393;
            case 78669: goto L389;
            case 79305: goto L385;
            case 80618: goto L381;
            case 88274: goto L377;
            case 98846: goto L373;
            case 98848: goto L369;
            case 99329: goto L365;
            case 101481: goto L361;
            case 1513190: goto L357;
            case 1514184: goto L353;
            case 1514185: goto L349;
            case 2133089: goto L345;
            case 2133091: goto L341;
            case 2133120: goto L337;
            case 2133151: goto L333;
            case 2133182: goto L329;
            case 2133184: goto L325;
            case 2436959: goto L321;
            case 2463773: goto L317;
            case 2464648: goto L313;
            case 2689555: goto L309;
            case 3154429: goto L305;
            case 3284551: goto L301;
            case 3351335: goto L297;
            case 3386211: goto L293;
            case 41325051: goto L289;
            case 51349633: goto L285;
            case 51350594: goto L281;
            case 55178625: goto L277;
            case 61542055: goto L273;
            case 65355429: goto L269;
            case 66214468: goto L265;
            case 66214470: goto L261;
            case 66214473: goto L257;
            case 66215429: goto L253;
            case 66215431: goto L249;
            case 66215433: goto L245;
            case 66216390: goto L241;
            case 76402249: goto L237;
            case 76404105: goto L233;
            case 76404911: goto L229;
            case 80963634: goto L225;
            case 82882791: goto L221;
            case 98715550: goto L217;
            case 101370885: goto L213;
            case 102844228: goto L209;
            case 165221241: goto L205;
            case 182191441: goto L201;
            case 245388979: goto L197;
            case 287431619: goto L193;
            case 307593612: goto L189;
            case 308517133: goto L185;
            case 316215098: goto L181;
            case 316215116: goto L177;
            case 316246811: goto L173;
            case 316246818: goto L169;
            case 407160593: goto L165;
            case 507412548: goto L161;
            case 793982701: goto L157;
            case 794038622: goto L153;
            case 794040393: goto L149;
            case 835649806: goto L145;
            case 917340916: goto L141;
            case 958008161: goto L137;
            case 1060579533: goto L133;
            case 1150207623: goto L129;
            case 1176899427: goto L125;
            case 1280332038: goto L121;
            case 1306947716: goto L117;
            case 1349174697: goto L113;
            case 1522194893: goto L109;
            case 1691543273: goto L105;
            case 1691544261: goto L101;
            case 1709443163: goto L97;
            case 1865889110: goto L93;
            case 1906253259: goto L89;
            case 1977196784: goto L85;
            case 2006372676: goto L81;
            case 2019281702: goto L77;
            case 2029784656: goto L73;
            case 2030379515: goto L69;
            case 2033393791: goto L65;
            case 2047190025: goto L61;
            case 2047252157: goto L57;
            case 2048319463: goto L53;
            case 2048855701: goto L49;
            default: goto L47;
        };
    L47:
        r1 = -1;
    L607:
        switch(r1) {
            case 0: goto L624;
            case 1: goto L624;
            case 2: goto L624;
            case 3: goto L624;
            case 4: goto L624;
            case 5: goto L624;
            case 6: goto L624;
            case 7: goto L624;
            case 8: goto L624;
            case 9: goto L624;
            case 10: goto L624;
            case 11: goto L624;
            case 12: goto L624;
            case 13: goto L624;
            case 14: goto L624;
            case 15: goto L624;
            case 16: goto L624;
            case 17: goto L624;
            case 18: goto L624;
            case 19: goto L624;
            case 20: goto L624;
            case 21: goto L624;
            case 22: goto L624;
            case 23: goto L624;
            case 24: goto L624;
            case 25: goto L624;
            case 26: goto L624;
            case 27: goto L624;
            case 28: goto L624;
            case 29: goto L624;
            case 30: goto L624;
            case 31: goto L624;
            case 32: goto L624;
            case 33: goto L624;
            case 34: goto L624;
            case 35: goto L624;
            case 36: goto L624;
            case 37: goto L624;
            case 38: goto L624;
            case 39: goto L624;
            case 40: goto L624;
            case 41: goto L624;
            case 42: goto L624;
            case 43: goto L624;
            case 44: goto L624;
            case 45: goto L624;
            case 46: goto L624;
            case 47: goto L624;
            case 48: goto L624;
            case 49: goto L624;
            case 50: goto L624;
            case 51: goto L624;
            case 52: goto L624;
            case 53: goto L624;
            case 54: goto L624;
            case 55: goto L624;
            case 56: goto L624;
            case 57: goto L624;
            case 58: goto L624;
            case 59: goto L624;
            case 60: goto L624;
            case 61: goto L624;
            case 62: goto L624;
            case 63: goto L624;
            case 64: goto L624;
            case 65: goto L624;
            case 66: goto L624;
            case 67: goto L624;
            case 68: goto L624;
            case 69: goto L624;
            case 70: goto L624;
            case 71: goto L624;
            case 72: goto L624;
            case 73: goto L624;
            case 74: goto L624;
            case 75: goto L624;
            case 76: goto L624;
            case 77: goto L624;
            case 78: goto L624;
            case 79: goto L624;
            case 80: goto L624;
            case 81: goto L624;
            case 82: goto L624;
            case 83: goto L624;
            case 84: goto L624;
            case 85: goto L624;
            case 86: goto L624;
            case 87: goto L624;
            case 88: goto L624;
            case 89: goto L624;
            case 90: goto L624;
            case 91: goto L624;
            case 92: goto L624;
            case 93: goto L624;
            case 94: goto L624;
            case 95: goto L624;
            case 96: goto L624;
            case 97: goto L624;
            case 98: goto L624;
            case 99: goto L624;
            case 100: goto L624;
            case 101: goto L624;
            case 102: goto L624;
            case 103: goto L624;
            case 104: goto L624;
            case 105: goto L624;
            case 106: goto L624;
            case 107: goto L624;
            case 108: goto L624;
            case 109: goto L624;
            case 110: goto L624;
            case 111: goto L624;
            case 112: goto L624;
            case 113: goto L624;
            case 114: goto L624;
            case 115: goto L624;
            case 116: goto L624;
            case 117: goto L624;
            case 118: goto L624;
            case 119: goto L624;
            case 120: goto L624;
            case 121: goto L624;
            case 122: goto L624;
            case 123: goto L624;
            case 124: goto L624;
            case 125: goto L624;
            case 126: goto L624;
            case 127: goto L624;
            case 128: goto L624;
            case 129: goto L624;
            case 130: goto L624;
            case 131: goto L624;
            case 132: goto L624;
            case 133: goto L624;
            case 134: goto L624;
            case 135: goto L624;
            case 136: goto L624;
            case 137: goto L624;
            case 138: goto L624;
            case 139: goto L624;
            default: goto L608;
        };
    L608:
        String r3 = yp.d;
        r3.hashCode();
        switch(r3.hashCode()) {
            case -594534941: goto L619;
            case 2006354: goto L615;
            case 2006367: goto L612;
            default: goto L610;
        };
    L610:
        r6 = -1;
    L622:
        switch(r6) {
            case 0: goto L624;
            case 1: goto L624;
            case 2: goto L624;
            default: goto L625;
        };
    L612:
        if (r3.equals("AFTN") == true) goto L622;
    L615:
        if (r3.equals("AFTA") == false) goto L610;
        r6 = 1;
        goto L622
    L619:
        if (r3.equals("JSN-L21") == false) goto L610;
        r6 = 0;
    L624:
        return true;
    L49:
        if (r2.equals("HWWAS-H") == false) goto L47;
        r1 = 139;
        goto L607
    L53:
        if (r2.equals("HWVNS-H") == false) goto L47;
        r1 = 138;
        goto L607
    L57:
        if (r2.equals("ELUGA_Prim") == false) goto L47;
        r1 = 137;
        goto L607
    L61:
        if (r2.equals("ELUGA_Note") == false) goto L47;
        r1 = 136;
        goto L607
    L65:
        if (r2.equals("ASUS_X00AD_2") == false) goto L47;
        r1 = 135;
        goto L607
    L69:
        if (r2.equals("HWCAM-H") == false) goto L47;
        r1 = 134;
        goto L607
    L73:
        if (r2.equals("HWBLN-H") == false) goto L47;
        r1 = 133;
        goto L607
    L77:
        if (r2.equals("DM-01K") == false) goto L47;
        r1 = 132;
        goto L607
    L81:
        if (r2.equals("BRAVIA_ATV3_4K") == false) goto L47;
        r1 = 131;
        goto L607
    L85:
        if (r2.equals("Infinix-X572") == false) goto L47;
        r1 = 130;
        goto L607
    L89:
        if (r2.equals("PB2-670M") == false) goto L47;
        r1 = 129;
        goto L607
    L93:
        if (r2.equals("santoni") == false) goto L47;
        r1 = 128;
        goto L607
    L97:
        if (r2.equals("iball8735_9806") == false) goto L47;
        r1 = 127;
        goto L607
    L101:
        if (r2.equals("CPH1715") == false) goto L47;
        r1 = 126;
        goto L607
    L105:
        if (r2.equals("CPH1609") == false) goto L47;
        r1 = 125;
        goto L607
    L109:
        if (r2.equals("woods_f") == false) goto L47;
        r1 = 124;
        goto L607
    L113:
        if (r2.equals("htc_e56ml_dtul") == false) goto L47;
        r1 = 123;
        goto L607
    L117:
        if (r2.equals("EverStar_S") == false) goto L47;
        r1 = 122;
        goto L607
    L121:
        if (r2.equals("hwALE-H") == false) goto L47;
        r1 = 121;
        goto L607
    L125:
        if (r2.equals("itel_S41") == false) goto L47;
        r1 = 120;
        goto L607
    L129:
        if (r2.equals("LS-5017") == false) goto L47;
        r1 = 119;
        goto L607
    L133:
        if (r2.equals("panell_d") == false) goto L47;
        r1 = 118;
        goto L607
    L137:
        if (r2.equals("j2xlteins") == false) goto L47;
        r1 = 117;
        goto L607
    L141:
        if (r2.equals("A7000plus") == false) goto L47;
        r1 = 116;
        goto L607
    L145:
        if (r2.equals("manning") == false) goto L47;
        r1 = 115;
        goto L607
    L149:
        if (r2.equals("GIONEE_WBL7519") == false) goto L47;
        r1 = 114;
        goto L607
    L153:
        if (r2.equals("GIONEE_WBL7365") == false) goto L47;
        r1 = 113;
        goto L607
    L157:
        if (r2.equals("GIONEE_WBL5708") == false) goto L47;
        r1 = 112;
        goto L607
    L161:
        if (r2.equals("QM16XE_U") == false) goto L47;
        r1 = 111;
        goto L607
    L165:
        if (r2.equals("Pixi5-10_4G") == false) goto L47;
        r1 = 110;
        goto L607
    L169:
        if (r2.equals("TB3-850M") == false) goto L47;
        r1 = 109;
        goto L607
    L173:
        if (r2.equals("TB3-850F") == false) goto L47;
        r1 = 108;
        goto L607
    L177:
        if (r2.equals("TB3-730X") == false) goto L47;
        r1 = 107;
        goto L607
    L181:
        if (r2.equals("TB3-730F") == false) goto L47;
        r1 = 106;
        goto L607
    L185:
        if (r2.equals("A7020a48") == false) goto L47;
        r1 = 105;
        goto L607
    L189:
        if (r2.equals("A7010a48") == false) goto L47;
        r1 = 104;
        goto L607
    L193:
        if (r2.equals("griffin") == false) goto L47;
        r1 = 103;
        goto L607
    L197:
        if (r2.equals("marino_f") == false) goto L47;
        r1 = 102;
        goto L607
    L201:
        if (r2.equals("CPY83_I00") == false) goto L47;
        r1 = 101;
        goto L607
    L205:
        if (r2.equals("A2016a40") == false) goto L47;
        r1 = 100;
        goto L607
    L209:
        if (r2.equals("le_x6") == false) goto L47;
        r1 = 99;
        goto L607
    L213:
        if (r2.equals("l5460") == false) goto L47;
        r1 = 98;
        goto L607
    L217:
        if (r2.equals("i9031") == false) goto L47;
        r1 = 97;
        goto L607
    L221:
        if (r2.equals("X3_HK") == false) goto L47;
        r1 = 96;
        goto L607
    L225:
        if (r2.equals("V23GB") == false) goto L47;
        r1 = 95;
        goto L607
    L229:
        if (r2.equals("Q4310") == false) goto L47;
        r1 = 94;
        goto L607
    L233:
        if (r2.equals("Q4260") == false) goto L47;
        r1 = 93;
        goto L607
    L237:
        if (r2.equals("PRO7S") == false) goto L47;
        r1 = 92;
        goto L607
    L241:
        if (r2.equals("F3311") == false) goto L47;
        r1 = 91;
        goto L607
    L245:
        if (r2.equals("F3215") == false) goto L47;
        r1 = 90;
        goto L607
    L249:
        if (r2.equals("F3213") == false) goto L47;
        r1 = 89;
        goto L607
    L253:
        if (r2.equals("F3211") == false) goto L47;
        r1 = 88;
        goto L607
    L257:
        if (r2.equals("F3116") == false) goto L47;
        r1 = 87;
        goto L607
    L261:
        if (r2.equals("F3113") == false) goto L47;
        r1 = 86;
        goto L607
    L265:
        if (r2.equals("F3111") == false) goto L47;
        r1 = 85;
        goto L607
    L269:
        if (r2.equals("E5643") == false) goto L47;
        r1 = 84;
        goto L607
    L273:
        if (r2.equals("A1601") == false) goto L47;
        r1 = 83;
        goto L607
    L277:
        if (r2.equals("Aura_Note_2") == false) goto L47;
        r1 = 82;
        goto L607
    L281:
        if (r2.equals("602LV") == false) goto L47;
        r1 = 81;
        goto L607
    L285:
        if (r2.equals("601LV") == false) goto L47;
        r1 = 80;
        goto L607
    L289:
        if (r2.equals("MEIZU_M5") == false) goto L47;
        r1 = 79;
        goto L607
    L293:
        if (r2.equals("p212") == false) goto L47;
        r1 = 78;
        goto L607
    L297:
        if (r2.equals("mido") == false) goto L47;
        r1 = 77;
        goto L607
    L301:
        if (r2.equals("kate") == false) goto L47;
        r1 = 76;
        goto L607
    L305:
        if (r2.equals("fugu") == false) goto L47;
        r1 = 75;
        goto L607
    L309:
        if (r2.equals("XE2X") == false) goto L47;
        r1 = 74;
        goto L607
    L313:
        if (r2.equals("Q427") == false) goto L47;
        r1 = 73;
        goto L607
    L317:
        if (r2.equals("Q350") == false) goto L47;
        r1 = 72;
        goto L607
    L321:
        if (r2.equals("P681") == false) goto L47;
        r1 = 71;
        goto L607
    L325:
        if (r2.equals("F04J") == false) goto L47;
        r1 = 70;
        goto L607
    L329:
        if (r2.equals("F04H") == false) goto L47;
        r1 = 69;
        goto L607
    L333:
        if (r2.equals("F03H") == false) goto L47;
        r1 = 68;
        goto L607
    L337:
        if (r2.equals("F02H") == false) goto L47;
        r1 = 67;
        goto L607
    L341:
        if (r2.equals("F01J") == false) goto L47;
        r1 = 66;
        goto L607
    L345:
        if (r2.equals("F01H") == false) goto L47;
        r1 = 65;
        goto L607
    L349:
        if (r2.equals("1714") == false) goto L47;
        r1 = 64;
        goto L607
    L353:
        if (r2.equals("1713") == false) goto L47;
        r1 = Utf8.REPLACEMENT_BYTE;
        goto L607
    L357:
        if (r2.equals("1601") == false) goto L47;
        r1 = 62;
        goto L607
    L361:
        if (r2.equals("flo") == false) goto L47;
        r1 = 61;
        goto L607
    L365:
        if (r2.equals("deb") == false) goto L47;
        r1 = 60;
        goto L607
    L369:
        if (r2.equals("cv3") == false) goto L47;
        r1 = 59;
        goto L607
    L373:
        if (r2.equals("cv1") == false) goto L47;
        r1 = 58;
        goto L607
    L377:
        if (r2.equals("Z80") == false) goto L47;
        r1 = 57;
        goto L607
    L381:
        if (r2.equals("QX1") == false) goto L47;
        r1 = 56;
        goto L607
    L385:
        if (r2.equals("PLE") == false) goto L47;
        r1 = 55;
        goto L607
    L389:
        if (r2.equals("P85") == false) goto L47;
        r1 = 54;
        goto L607
    L393:
        if (r2.equals("MX6") == false) goto L47;
        r1 = 53;
        goto L607
    L397:
        if (r2.equals("M5c") == false) goto L47;
        r1 = 52;
        goto L607
    L401:
        if (r2.equals("M04") == false) goto L47;
        r1 = 51;
        goto L607
    L405:
        if (r2.equals("JGZ") == false) goto L47;
        r1 = 50;
        goto L607
    L409:
        if (r2.equals("mh") == false) goto L47;
        r1 = 49;
        goto L607
    L413:
        if (r2.equals("b5") == false) goto L47;
        r1 = 48;
        goto L607
    L417:
        if (r2.equals("V5") == false) goto L47;
        r1 = 47;
        goto L607
    L421:
        if (r2.equals("V1") == false) goto L47;
        r1 = 46;
        goto L607
    L425:
        if (r2.equals("Q5") == false) goto L47;
        r1 = 45;
        goto L607
    L429:
        if (r2.equals("C1") == false) goto L47;
        r1 = 44;
        goto L607
    L433:
        if (r2.equals("woods_fn") == false) goto L47;
        r1 = 43;
        goto L607
    L437:
        if (r2.equals("ELUGA_A3_Pro") == false) goto L47;
        r1 = 42;
        goto L607
    L441:
        if (r2.equals("Z12_PRO") == false) goto L47;
        r1 = 41;
        goto L607
    L445:
        if (r2.equals("BLACK-1X") == false) goto L47;
        r1 = 40;
        goto L607
    L449:
        if (r2.equals("taido_row") == false) goto L47;
        r1 = 39;
        goto L607
    L453:
        if (r2.equals("Pixi4-7_3G") == false) goto L47;
        r1 = 38;
        goto L607
    L457:
        if (r2.equals("GIONEE_GBL7360") == false) goto L47;
        r1 = 37;
        goto L607
    L461:
        if (r2.equals("GiONEE_CBL7513") == false) goto L47;
        r1 = 36;
        goto L607
    L465:
        if (r2.equals("OnePlus5T") == false) goto L47;
        r1 = 35;
        goto L607
    L469:
        if (r2.equals("whyred") == false) goto L47;
        r1 = 34;
        goto L607
    L473:
        if (r2.equals("watson") == false) goto L47;
        r1 = 33;
        goto L607
    L477:
        if (r2.equals("SVP-DTV15") == false) goto L47;
        r1 = 32;
        goto L607
    L481:
        if (r2.equals("A7000-a") == false) goto L47;
        r1 = 31;
        goto L607
    L485:
        if (r2.equals("nicklaus_f") == false) goto L47;
        r1 = 30;
        goto L607
    L489:
        if (r2.equals("tcl_eu") == false) goto L47;
        r1 = 29;
        goto L607
    L493:
        if (r2.equals("ELUGA_Ray_X") == false) goto L47;
        r1 = 28;
        goto L607
    L497:
        if (r2.equals("s905x018") == false) goto L47;
        r1 = 27;
        goto L607
    L501:
        if (r2.equals("A10-70L") == false) goto L47;
        r1 = 26;
        goto L607
    L505:
        if (r2.equals("A10-70F") == false) goto L47;
        r1 = 25;
        goto L607
    L509:
        if (r2.equals("namath") == false) goto L47;
        r1 = 24;
        goto L607
    L513:
        if (r2.equals("Slate_Pro") == false) goto L47;
        r1 = 23;
        goto L607
    L517:
        if (r2.equals("iris60") == false) goto L47;
        r1 = 22;
        goto L607
    L521:
        if (r2.equals("BRAVIA_ATV2") == false) goto L47;
        r1 = 21;
        goto L607
    L525:
        if (r2.equals("GiONEE_GBL7319") == false) goto L47;
        r1 = 20;
        goto L607
    L529:
        if (r2.equals("panell_dt") == false) goto L47;
        r1 = 19;
        goto L607
    L533:
        if (r2.equals("panell_ds") == false) goto L47;
        r1 = 18;
        goto L607
    L537:
        if (r2.equals("panell_dl") == false) goto L47;
        r1 = 17;
        goto L607
    L541:
        if (r2.equals("vernee_M5") == false) goto L47;
        r1 = 16;
        goto L607
    L545:
        if (r2.equals("pacificrim") == false) goto L47;
        r1 = 15;
        goto L607
    L549:
        if (r2.equals("Phantom6") == false) goto L47;
        r1 = 14;
        goto L607
    L553:
        if (r2.equals("ComioS1") == false) goto L47;
        r1 = 13;
        goto L607
    L557:
        if (r2.equals("XT1663") == false) goto L47;
        r1 = 12;
        goto L607
    L561:
        if (r2.equals("RAIJIN") == false) goto L47;
        r1 = 11;
        goto L607
    L565:
        if (r2.equals("AquaPowerM") == false) goto L47;
        r1 = 10;
        goto L607
    L569:
        if (r2.equals("PGN611") == false) goto L47;
        r1 = 9;
        goto L607
    L573:
        if (r2.equals("PGN610") == false) goto L47;
        r1 = 8;
        goto L607
    L577:
        if (r2.equals("PGN528") == false) goto L47;
        r1 = 7;
        goto L607
    L581:
        if (r2.equals("NX573J") == true) goto L607;
    L584:
        if (r2.equals("NX541J") == false) goto L47;
        r1 = 5;
        goto L607
    L588:
        if (r2.equals("CP8676_I02") == false) goto L47;
        r1 = 4;
        goto L607
    L592:
        if (r2.equals("K50a40") == false) goto L47;
        r1 = 3;
        goto L607
    L596:
        if (r2.equals("GIONEE_SWW1631") == false) goto L47;
        r1 = 2;
        goto L607
    L600:
        if (r2.equals("GIONEE_SWW1627") == false) goto L47;
        r1 = 1;
        goto L607
    L604:
        if (r2.equals("GIONEE_SWW1609") == false) goto L47;
        r1 = 0;
    L625:
        return false;
    }

    private static boolean g(long r3) {
        if (r3 >= (-30000)) goto L5;
        return true;
    L5:
        return false;
    }

    private void g0() {
        if (this.c1 <= 0) goto L6;
        long r0 = SystemClock.elapsedRealtime();
        long r2 = r0 - this.b1;
        this.L0.a(this.c1, r2);
        this.c1 = 0;
        this.b1 = r0;
        return;
    }

    private static boolean h(long r3) {
        if (r3 >= (-500000)) goto L5;
        return true;
    L5:
        return false;
    }

    private void i0() {
        int r0 = this.i1;
        if (r0 == 0) goto L6;
        this.L0.b(this.h1, r0);
        this.h1 = 0;
        this.i1 = 0;
        return;
    }

    private void j0() {
        int r0 = this.j1;
        if (r0 == (-1)) goto L5;
    L6:
        yq r1 = this.n1;
        if (r1 != null) goto L9;
    L16:
        yq r2 = new yq(this.j1, this.k1, this.l1, this.m1);
        this.n1 = r2;
        this.L0.b(r2);
        return;
    L9:
        if (r1.a != r0) goto L16;
        if (r1.b != this.k1) goto L16;
        if (r1.c != this.l1) goto L16;
        if (r1.d != this.m1) goto L16;
        return;
    L5:
        if (this.k1 != (-1)) goto L6;
    }

    private void k0() {
        if (this.U0 == false) goto L6;
        this.L0.a(this.S0);
        return;
    }

    private void l0() {
        yq r0 = this.n1;
        if (r0 == null) goto L6;
        this.L0.b(r0);
        return;
    }

    private void m0() {
        a0();
    }

    private void n0() {
        if (this.M0 <= 0) goto L5;
        long r0 = SystemClock.elapsedRealtime() + this.M0;
    L6:
        this.a1 = r0;
        return;
    L5:
        r0 = -9223372036854775807L;
        goto L6
    }

    @Override // com.applovin.impl.gd
    protected boolean K() {
        if (this.o1 == true) goto L5;
    L7:
        return false;
    L5:
        if (yp.a >= 23) goto L7;
        return true;
    }

    @Override // com.applovin.impl.gd
    protected void Q() {
        super.Q();
        c0();
    }

    @Override // com.applovin.impl.gd
    protected void W() {
        super.W();
        this.e1 = 0;
    }

    @Override // com.applovin.impl.gd
    protected float a(float r6, d9 r7, d9[] r8) {
        int r9 = r8.length;
        int r1 = 0;
        float r2 = -1.0f;
    L3:
        if (r1 >= r9) goto L9;
        float r3 = r8[r1].t;
        if (r3 == (-1.0f)) goto L7;
        r2 = Math.max(r2, r3);
    L7:
        r1 = r1 + 1;
        goto L3
    L9:
        if (r2 != (-1.0f)) goto L12;
        return -1.0f;
    L12:
        return r2 * r6;
    }

    @Override // com.applovin.impl.gd
    protected int a(hd r6, d9 r7) {
        int r1 = 0;
        if (df.i(r7.m) == true) goto L7;
        return a00.a(0);
    L7:
        if (r7.p == null) goto L9;
        boolean r0 = true;
    L10:
        List r3 = a(r6, r7, r0, false);
        if (r0 == false) goto L16;
        if (r3.isEmpty() == false) goto L16;
        r3 = a(r6, r7, false, false);
    L16:
        if (r3.isEmpty() == false) goto L20;
        return a00.a(1);
    L20:
        if (gd.d(r7) == false) goto L22;
        fd r4 = (fd) r3.get(0);
        boolean r5 = r4.b(r7);
        if (r4.c(r7) == false) goto L26;
        int r8 = 16;
    L27:
        if (r5 == false) goto L35;
        List r9 = a(r6, r7, r0, true);
        if (r9.isEmpty() == true) goto L35;
        fd r10 = (fd) r9.get(0);
        if (r10.b(r7) == false) goto L35;
        if (r10.c(r7) == false) goto L35;
        r1 = 32;
    L35:
        if (r5 == false) goto L37;
        int r11 = 4;
    L39:
        return a00.b(r11, r8, r1);
    L37:
        r11 = 3;
        goto L39
    L26:
        r8 = 8;
        goto L27
    L22:
        return a00.a(2);
    L9:
        r0 = false;
        goto L10
    }

    protected MediaFormat a(d9 r3, String r4, a r5, float r6, boolean r7, int r8) {
        MediaFormat r0 = new MediaFormat();
        r0.setString("mime", r4);
        r0.setInteger("width", r3.r);
        r0.setInteger("height", r3.s);
        nd.a(r0, r3.o);
        nd.a(r0, "frame-rate", r3.t);
        nd.a(r0, "rotation-degrees", r3.u);
        nd.a(r0, r3.y);
        if ("video/dolby-vision".equals(r3.m) == false) goto L7;
        Pair r9 = id.a(r3);
        if (r9 == null) goto L7;
        nd.a(r0, "profile", ((Integer) r9.first).intValue());
    L7:
        r0.setInteger("max-width", r5.a);
        r0.setInteger("max-height", r5.b);
        nd.a(r0, "max-input-size", r5.c);
        if (yp.a < 23) goto L12;
        r0.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
        if (r6 == (-1.0f)) goto L12;
        r0.setFloat("operating-rate", r6);
    L12:
        if (r7 == false) goto L14;
        r0.setInteger("no-post-process", 1);
        r0.setInteger("auto-frc", 0);
    L14:
        if (r8 == 0) goto L16;
        a(r0, r8);
    L16:
        return r0;
    }

    @Override // com.applovin.impl.gd
    protected cd.a a(fd r9, d9 r10, MediaCrypto r11, float r12) {
        f7 r0 = this.T0;
        if (r0 != null) goto L5;
    L7:
        String r3 = r9.c;
        a r4 = a(r9, r10, t());
        this.P0 = r4;
        boolean r6 = this.O0;
        if (this.o1 == false) goto L10;
        int r7 = this.p1;
    L11:
        MediaFormat r13 = a(r10, r3, r4, r12, r6, r7);
        if (this.S0 != null) goto L22;
        if (c(r9) == false) goto L20;
        if (this.T0 != null) goto L18;
        this.T0 = f7.a(this.J0, r9.g);
    L18:
        this.S0 = this.T0;
        goto L22
    L20:
        throw new IllegalStateException();
    L22:
        return cd.a.a(r9, r13, r10, this.S0, r11);
    L10:
        r7 = 0;
        goto L11
    L5:
        if (r0.a == r9.g) goto L7;
        r0.release();
        this.T0 = null;
        goto L7
    }

    @Override // com.applovin.impl.gd
    protected ed a(Throwable r3, fd r4) {
        return new jd(r3, r4, this.S0);
    }

    protected a a(fd r13, d9 r14, d9[] r15) {
        int r0 = r14.r;
        int r1 = r14.s;
        int r2 = c(r13, r14);
        if (r15.length != 1) goto L10;
        if (r2 == (-1)) goto L9;
        int r16 = a(r13, r14);
        if (r16 == (-1)) goto L9;
        r2 = Math.min((int) (r2 * 1.5f), r16);
    L9:
        return new a(r0, r1, r2);
    L10:
        int r3 = r15.length;
        int r7 = 0;
        boolean r8 = false;
    L11:
        if (r7 >= r3) goto L28;
        d9 r9 = r15[r7];
        if (r14.y == null) goto L18;
        if (r9.y != null) goto L18;
        r9 = r9.a().a(r14.y).a();
    L18:
        if (r13.a(r14, r9).d == 0) goto L27;
        int r10 = r9.r;
        if (r10 != (-1)) goto L22;
    L25:
        boolean r11 = true;
    L26:
        r8 = r8 | r11;
        r0 = Math.max(r0, r10);
        r1 = Math.max(r1, r9.s);
        r2 = Math.max(r2, c(r13, r9));
        goto L27
    L22:
        if (r9.s == (-1)) goto L25;
        r11 = false;
    L27:
        r7 = r7 + 1;
        goto L11
    L28:
        if (r8 == false) goto L33;
        kc.d("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + r0 + "x" + r1);
        Point r17 = b(r13, r14);
        if (r17 == null) goto L33;
        r0 = Math.max(r0, r17.x);
        r1 = Math.max(r1, r17.y);
        r2 = Math.max(r2, a(r13, r14.a().q(r0).g(r1).a()));
        kc.d("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + r0 + "x" + r1);
    L33:
        return new a(r0, r1, r2);
    }

    @Override // com.applovin.impl.gd
    protected o5 a(e9 r3) {
        o5 r0 = super.a(r3);
        this.L0.a(r3.b, r0);
        return r0;
    }

    @Override // com.applovin.impl.gd
    protected o5 a(fd r9, d9 r10, d9 r11) {
        o5 r0 = r9.a(r10, r11);
        int r1 = r0.e;
        int r2 = r11.r;
        a r3 = this.P0;
        if (r2 <= r3.a) goto L5;
    L6:
        r1 = r1 | 256;
    L8:
        if (c(r9, r11) <= this.P0.c) goto L10;
        r1 = r1 | 64;
    L10:
        int r7 = r1;
        String r4 = r9.a;
        if (r7 == 0) goto L13;
        int r6 = 0;
    L15:
        return new o5(r4, r10, r11, r6, r7);
    L13:
        r6 = r0.d;
        goto L15
    L5:
        if (r11.s <= r3.b) goto L8;
        goto L6
    }

    @Override // com.applovin.impl.gd
    protected List a(hd r2, d9 r3, boolean r4) {
        return a(r2, r3, r4, this.o1);
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2, com.applovin.impl.li
    public void a(float r1, float r2) {
        super.a(r1, r2);
        this.K0.b(r1);
    }

    @Override // com.applovin.impl.d2, com.applovin.impl.oh.b
    public void a(int r2, Object r3) {
        if (r2 != 1) goto L5;
        a(r3);
        return;
    L5:
        if (r2 != 7) goto L7;
        this.r1 = (vq) r3;
        return;
    L7:
        if (r2 != 10) goto L9;
        int r4 = ((Integer) r3).intValue();
        if (this.p1 == r4) goto L29;
        this.p1 = r4;
        if (this.o1 == false) goto L30;
        U();
        return;
    L30:
        return;
    L29:
        return;
    L9:
        if (r2 != 4) goto L11;
        this.V0 = ((Integer) r3).intValue();
        cd r5 = I();
        if (r5 == null) goto L27;
        r5.c(this.V0);
        return;
    L27:
        return;
    L11:
        if (r2 == 5) goto L13;
        super.a(r2, r3);
        return;
    L13:
        this.K0.a(((Integer) r3).intValue());
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void a(long r2, boolean r4) {
        super.a(r2, r4);
        c0();
        this.K0.d();
        this.f1 = -9223372036854775807L;
        this.Z0 = -9223372036854775807L;
        this.d1 = 0;
        if (r4 == false) goto L5;
        n0();
        return;
    L5:
        this.a1 = -9223372036854775807L;
    }

    protected void a(cd r1, int r2, long r3) {
        lo.a("dropVideoBuffer");
        r1.a(r2, false);
        lo.a();
        f(1);
    }

    protected void a(cd r1, int r2, long r3, long r5) {
        j0();
        lo.a("releaseOutputBuffer");
        r1.a(r2, r5);
        lo.a();
        this.g1 = SystemClock.elapsedRealtime() * 1000;
        this.E0.e++;
        this.d1 = 0;
        h0();
    }

    protected void a(cd r1, Surface r2) {
        r1.a(r2);
    }

    @Override // com.applovin.impl.gd
    protected void a(d9 r7, MediaFormat r8) {
        cd r0 = I();
        if (r0 == null) goto L6;
        r0.c(this.V0);
    L6:
        if (this.o1 == false) goto L8;
        this.j1 = r7.r;
        this.k1 = r7.s;
    L26:
        float r9 = r7.v;
        this.m1 = r9;
        if (yp.a < 21) goto L33;
        int r1 = r7.u;
        if (r1 != 90) goto L31;
    L32:
        int r2 = this.j1;
        this.j1 = this.k1;
        this.k1 = r2;
        this.m1 = 1.0f / r9;
    L34:
        this.K0.a(r7.t);
        return;
    L31:
        if (r1 != 270) goto L34;
    L33:
        this.l1 = r7.u;
        goto L34
    L8:
        a1.a(r8);
        if (r8.containsKey("crop-right") == true) goto L11;
    L17:
        boolean r3 = false;
    L18:
        if (r3 == false) goto L20;
        int r4 = (r8.getInteger("crop-right") - r8.getInteger("crop-left")) + 1;
    L21:
        this.j1 = r4;
        if (r3 == false) goto L24;
        int r5 = (r8.getInteger("crop-bottom") - r8.getInteger("crop-top")) + 1;
    L25:
        this.k1 = r5;
        goto L26
    L24:
        r5 = r8.getInteger("height");
        goto L25
    L20:
        r4 = r8.getInteger("width");
        goto L21
    L11:
        if (r8.containsKey("crop-left") == false) goto L17;
        if (r8.containsKey("crop-bottom") == false) goto L17;
        if (r8.containsKey("crop-top") == false) goto L17;
        r3 = true;
        goto L18
    }

    @Override // com.applovin.impl.gd
    protected void a(n5 r8) {
        if (this.R0 == true) goto L5;
        return;
    L5:
        ByteBuffer r9 = (ByteBuffer) a1.a(r8.g);
        if (r9.remaining() < 7) goto L18;
        byte r0 = r9.get();
        short r1 = r9.getShort();
        short r2 = r9.getShort();
        byte r3 = r9.get();
        byte r4 = r9.get();
        r9.position(0);
        if (r0 == (-75)) goto L10;
        return;
    L10:
        if (r1 == 60) goto L12;
        return;
    L12:
        if (r2 == 1) goto L14;
        return;
    L14:
        if (r3 != 4) goto L22;
        if (r4 != 0) goto L23;
        byte[] r5 = new byte[r9.remaining()];
        r9.get(r5);
        r9.position(0);
        a(I(), r5);
        return;
    L23:
        return;
    L22:
        return;
    }

    @Override // com.applovin.impl.gd
    protected void a(Exception r3) {
        kc.a("MediaCodecVideoRenderer", "Video codec error", r3);
        this.L0.b(r3);
    }

    @Override // com.applovin.impl.gd
    protected void a(String r7, long r8, long r10) {
        this.L0.a(r7, r8, r10);
        this.Q0 = h(r7);
        this.R0 = ((fd) a1.a(J())).b();
        if (yp.a >= 23) goto L5;
        return;
    L5:
        if (this.o1 == false) goto L9;
        this.q1 = new b(this, (cd) a1.a(I()));
        return;
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void a(boolean r3, boolean r4) {
        super.a(r3, r4);
        boolean r5 = q().a;
        if (r5 == true) goto L5;
    L8:
        boolean r1 = true;
    L9:
        a1.b(r1);
        if (this.o1 == r5) goto L12;
        this.o1 = r5;
        U();
    L12:
        this.L0.b(this.E0);
        this.K0.c();
        this.X0 = r4;
        this.Y0 = false;
        return;
    L5:
        if (this.p1 != 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.applovin.impl.gd
    protected boolean a(long r23, long r25, cd r27, ByteBuffer r28, int r29, int r30, int r31, long r32, boolean r34, boolean r35, d9 r36) {
        a1.a(r27);
        if (this.Z0 != (-9223372036854775807L)) goto L6;
        this.Z0 = r23;
    L6:
        if (r32 == this.f1) goto L8;
        this.K0.b(r32);
        this.f1 = r32;
    L8:
        long r2 = M();
        long r11 = r32 - r2;
        if (r34 == false) goto L13;
        if (r35 == true) goto L13;
        c(r27, r29, r11);
        return true;
    L13:
        double r14 = N();
        if (b() != 2) goto L16;
        boolean r4 = true;
    L17:
        long r17 = SystemClock.elapsedRealtime() * 1000;
        long r0 = (long) ((r32 - r23) / r14);
        if (r4 == false) goto L21;
        r0 = r0 - (r17 - r25);
    L21:
        if (this.S0 == this.T0) goto L23;
        long r15 = r17 - this.g1;
        if (this.Y0 == true) goto L34;
        if (r4 == false) goto L31;
    L35:
        boolean r5 = true;
    L38:
        if (this.a1 == (-9223372036854775807L)) goto L40;
    L50:
        if (r4 == true) goto L52;
    L86:
        return false;
    L52:
        if (r23 == this.Z0) goto L86;
        long r3 = System.nanoTime();
        long r13 = this.K0.a((r0 * 1000) + r3);
        long r6 = (r13 - r3) / 1000;
        if (this.a1 == (-9223372036854775807L)) goto L57;
        boolean r7 = true;
    L58:
        boolean r16 = r7;
        if (a(r6, r25, r35) == false) goto L64;
        if (b(r23, r16) == false) goto L64;
        return false;
    L64:
        if (b(r6, r25, r35) == false) goto L69;
        if (r16 == false) goto L67;
        c(r27, r29, r11);
    L68:
        r0 = r6;
    L48:
        j(r0);
        return true;
    L67:
        a(r27, r29, r11);
        goto L68
    L69:
        r0 = r6;
        if (yp.a < 21) goto L76;
        if (r0 >= 50000) goto L86;
        kd r33 = this;
        r33.a(r11, r13, r36);
        long r37 = r13;
    L74:
        r33.a(r27, r29, r11, r37);
        goto L48
    L76:
        if (r0 >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L86;
        if (r0 > 11000) goto L87;
    L84:
        a(r11, r13, r36);
    L85:
        b(r27, r29, r11);
        goto L48
    L87:
        Thread.sleep((r0 - 10000) / 1000);     // Catch: InterruptedException -> L82
    L82:
        Thread.currentThread().interrupt();
        return false;
    L57:
        r7 = false;
        goto L58
    L40:
        if (r23 < r2) goto L50;
        if (r5 == true) goto L45;
        if (r4 == false) goto L50;
        if (d(r0, r15) == false) goto L50;
    L45:
        long r8 = System.nanoTime();
        a(r11, r8, r36);
        if (yp.a < 21) goto L85;
        r33 = this;
        r37 = r8;
        goto L74
    L31:
        if (this.X0 == true) goto L35;
    L36:
        r5 = false;
        goto L38
    L34:
        if (this.W0 == true) goto L36;
    L23:
        if (g(r0) == false) goto L26;
        c(r27, r29, r11);
        j(r0);
        return true;
    L26:
        return false;
    L16:
        r4 = false;
        goto L17
    }

    protected boolean a(long r1, long r3, boolean r5) {
        if (h(r1) == false) goto L6;
        if (r5 == true) goto L6;
        return true;
    L6:
        return false;
    }

    protected void b(cd r3, int r4, long r5) {
        j0();
        lo.a("releaseOutputBuffer");
        r3.a(r4, true);
        lo.a();
        this.g1 = SystemClock.elapsedRealtime() * 1000;
        this.E0.e++;
        this.d1 = 0;
        h0();
    }

    @Override // com.applovin.impl.gd
    protected void b(n5 r4) {
        boolean r0 = this.o1;
        if (r0 == true) goto L6;
        this.e1++;
    L6:
        if (yp.a >= 23) goto L10;
        if (r0 == false) goto L11;
        i(r4.f);
        return;
    L11:
        return;
    }

    protected boolean b(long r1, long r3, boolean r5) {
        if (g(r1) == false) goto L6;
        if (r5 == true) goto L6;
        return true;
    L6:
        return false;
    }

    protected boolean b(long r3, boolean r5) {
        int r4 = b(r3);
        if (r4 != 0) goto L6;
        return false;
    L6:
        l5 r6 = this.E0;
        r6.i++;
        int r0 = this.e1 + r4;
        if (r5 == false) goto L9;
        r6.f += r0;
    L10:
        G();
        return true;
    L9:
        f(r0);
        goto L10
    }

    @Override // com.applovin.impl.gd
    protected boolean b(fd r2) {
        if (this.S0 == null) goto L5;
    L8:
        return true;
    L5:
        if (c(r2) == true) goto L8;
        return false;
    }

    protected void c(cd r1, int r2, long r3) {
        lo.a("skipVideoBuffer");
        r1.a(r2, false);
        lo.a();
        this.E0.f++;
    }

    @Override // com.applovin.impl.gd
    protected void d(long r1) {
        super.d(r1);
        if (this.o1 == true) goto L6;
        this.e1--;
        return;
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.li
    public boolean d() {
        if (super.d() == false) goto L17;
        if (this.W0 == true) goto L14;
        f7 r0 = this.T0;
        if (r0 == null) goto L11;
        if (this.S0 == r0) goto L14;
    L11:
        if (I() == null) goto L14;
        if (this.o1 == false) goto L17;
    L14:
        this.a1 = -9223372036854775807L;
        return true;
    L17:
        if (this.a1 != (-9223372036854775807L)) goto L20;
        return false;
    L20:
        if (SystemClock.elapsedRealtime() >= this.a1) goto L22;
        return true;
    L22:
        this.a1 = -9223372036854775807L;
        return false;
    }

    protected boolean d(long r2, long r4) {
        if (g(r2) == true) goto L5;
    L7:
        return false;
    L5:
        if (r4 <= 100000) goto L7;
        return true;
    }

    protected void f(int r3) {
        l5 r0 = this.E0;
        r0.g += r3;
        this.c1 += r3;
        int r1 = this.d1 + r3;
        this.d1 = r1;
        r0.h = Math.max(r1, r0.h);
        int r4 = this.N0;
        if (r4 > 0) goto L5;
        return;
    L5:
        if (this.c1 < r4) goto L9;
        g0();
        return;
    }

    @Override // com.applovin.impl.gd
    protected void g(String r2) {
        this.L0.a(r2);
    }

    @Override // com.applovin.impl.li, com.applovin.impl.mi
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    protected boolean h(String r2) {
        if (r2.startsWith("OMX.google") == false) goto L7;
        return false;
    L7:
        monitor-enter(kd.class);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (t1 == true) goto L11;
        u1 = f0();     // Catch: Throwable -> L14
        t1 = true;     // Catch: Throwable -> L14
    L11:
        monitor-exit(kd.class);     // Catch: Throwable -> L14
        return u1;
    }

    void h0() {
        this.Y0 = true;
        if (this.W0 == true) goto L6;
        this.W0 = true;
        this.L0.a(this.S0);
        this.U0 = true;
        return;
    }

    protected void i(long r3) {
        f(r3);
        j0();
        this.E0.e++;
        h0();
        d(r3);
    }

    protected void j(long r3) {
        this.E0.a(r3);
        this.h1 += r3;
        this.i1++;
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void v() {
        d0();
        c0();
        this.U0 = false;
        this.K0.b();
        this.q1 = null;
        super.v();     // Catch: Throwable -> L6
        this.L0.a(this.E0);
        return;
    L6:
        th = move-exception;
        this.L0.a(this.E0);
        throw th;
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void w() {
        super.w();     // Catch: Throwable -> L11
        f7 r1 = this.T0;
        if (r1 != null) goto L7;
        return;
    L7:
        if (this.S0 != r1) goto L9;
        this.S0 = null;
    L9:
        r1.release();
        this.T0 = null;
        return;
    L11:
        th = move-exception;
        if (this.T0 == null) goto L18;
        Surface r2 = this.S0;
        f7 r3 = this.T0;
        if (r2 != r3) goto L17;
        this.S0 = null;
    L17:
        r3.release();
        this.T0 = null;
    L18:
        throw th;
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void x() {
        super.x();
        this.c1 = 0;
        this.b1 = SystemClock.elapsedRealtime();
        this.g1 = SystemClock.elapsedRealtime() * 1000;
        this.h1 = 0;
        this.i1 = 0;
        this.K0.e();
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void y() {
        this.a1 = -9223372036854775807L;
        g0();
        i0();
        this.K0.f();
        super.y();
    }
}
