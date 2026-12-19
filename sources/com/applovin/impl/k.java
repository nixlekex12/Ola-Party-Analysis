package com.applovin.impl;

import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import okio.Utf8;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    private static final int[] a = null;
    private static final int[] b = null;
    private static final int[] c = null;
    private static final int[] d = null;
    private static final int[] e = null;
    private static final int[] f = null;

    static /* synthetic */ class a {
    }

    public static final class b {
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        private b(String r1, int r2, int r3, int r4, int r5, int r6) {
            this.a = r1;
            this.b = r2;
            this.d = r3;
            this.c = r4;
            this.e = r5;
            this.f = r6;
        }

        /* synthetic */ b(String r1, int r2, int r3, int r4, int r5, int r6, a r7) {
            this(r1, r2, r3, r4, r5, r6);
        }
    }

    static {
        a = new int[]{1, 2, 3, 6};
        b = new int[]{48000, 44100, 32000};
        c = new int[]{24000, 22050, 16000};
        d = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
        e = new int[]{32, 40, 48, 56, 64, 80, 96, 112, TJ.FLAG_FORCESSE3, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
        f = new int[]{69, 87, LocationRequest.PRIORITY_LOW_POWER, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    }

    private static int a(int r4, int r5) {
        int r0 = r5 / 2;
        if (r4 < 0) goto L20;
        int[] r1 = b;
        if (r4 >= r1.length) goto L22;
        if (r5 < 0) goto L23;
        int[] r2 = f;
        if (r0 >= r2.length) goto L24;
        int r6 = r1[r4];
        if (r6 == 44100) goto L13;
        int r7 = e[r0];
        if (r6 != 32000) goto L19;
        return r7 * 6;
    L19:
        return r7 * 4;
    L13:
        return (r2[r0] + (r5 % 2)) * 2;
    L24:
        return -1;
    L23:
        return -1;
    L22:
        return -1;
    L20:
        return -1;
    }

    public static int a(ByteBuffer r5) {
        int r0 = r5.position();
        int r1 = r5.limit() - 10;
        int r2 = r0;
    L3:
        if (r2 > r1) goto L9;
        if ((yp.a(r5, r2 + 4) & (-2)) == (-126718022)) goto L7;
        r2 = r2 + 1;
        goto L3
    L7:
        return r2 - r0;
    L9:
        return -1;
    }

    public static int a(ByteBuffer r3, int r4) {
        if ((r3.get((r3.position() + r4) + 7) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 187) goto L5;
        boolean r0 = true;
    L6:
        int r2 = r3.position() + r4;
        if (r0 == false) goto L9;
        int r5 = 9;
    L11:
        return 40 << ((r3.get(r2 + r5) >> 4) & 7);
    L9:
        r5 = 8;
        goto L11
    L5:
        r0 = false;
        goto L6
    }

    public static int a(byte[] r4) {
        if (r4.length >= 6) goto L7;
        return -1;
    L7:
        if (((r4[5] & 248) >> 3) <= 10) goto L10;
        int r1 = (r4[2] & 7) << 8;
        return (((r4[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r1) + 1) * 2;
    L10:
        byte r5 = r4[4];
        return a((r5 & 192) >> 6, r5 & Utf8.REPLACEMENT_BYTE);
    }

    public static d9 a(yg r3, String r4, String r5, w6 r6) {
        int r0 = (r3.w() & 192) >> 6;
        int r1 = b[r0];
        int r7 = r3.w();
        int r2 = d[(r7 & 56) >> 3];
        if ((r7 & 4) == 0) goto L6;
        r2 = r2 + 1;
    L6:
        return new d9.b().c(r4).f("audio/ac3").c(r2).n(r1).a(r6).e(r5).a();
    }

    public static b a(xg r27) {
        int r1 = r27.e();
        r27.d(40);
        if (r27.a(5) <= 10) goto L5;
        boolean r3 = true;
    L6:
        r27.c(r1);
        int r2 = -1;
        if (r3 == false) goto L157;
        r27.d(16);
        int r11 = r27.a(2);
        if (r11 == 0) goto L15;
        if (r11 == 1) goto L14;
        if (r11 != 2) goto L16;
        r2 = 2;
    L16:
        r27.d(3);
        int r12 = (r27.a(11) + 1) * 2;
        int r13 = r27.a(2);
        if (r13 != 3) goto L19;
        int r15 = c[r27.a(2)];
        int r14 = 3;
        int r16 = 6;
    L20:
        int r5 = r16 * 256;
        int r8 = r27.a(3);
        boolean r17 = r27.f();
        int r18 = d[r8] + (r17 ? 1 : 0);
        r27.d(10);
        if (r27.f() == false) goto L23;
        r27.d(8);
    L23:
        if (r8 != 0) goto L27;
        r27.d(5);
        if (r27.f() == false) goto L27;
        r27.d(8);
    L27:
        if (r2 != 1) goto L32;
        if (r27.f() == false) goto L32;
        r27.d(16);
    L32:
        if (r27.f() == false) goto L123;
        if (r8 <= 2) goto L36;
        r27.d(2);
    L36:
        if ((r8 & 1) == 0) goto L39;
        if (r8 <= 2) goto L39;
        int r4 = 6;
        r27.d(6);
    L41:
        if ((r8 & 4) == 0) goto L43;
        r27.d(r4);
    L43:
        if (r17 == true) goto L45;
    L47:
        if (r2 != 0) goto L123;
        if (r27.f() == false) goto L51;
        int r6 = 6;
        r27.d(6);
    L52:
        if (r8 != 0) goto L57;
        if (r27.f() == false) goto L57;
        r27.d(r6);
    L57:
        if (r27.f() == false) goto L59;
        r27.d(r6);
    L59:
        int r7 = r27.a(2);
        if (r7 != 1) goto L62;
        r27.d(5);
    L104:
        if (r8 >= 2) goto L113;
        if (r27.f() == false) goto L108;
        r27.d(14);
    L108:
        if (r8 != 0) goto L113;
        if (r27.f() == false) goto L113;
        r27.d(14);
    L113:
        if (r27.f() == false) goto L123;
        if (r14 != 0) goto L116;
        r27.d(5);
        goto L123
    L116:
        int r9 = 0;
    L117:
        if (r9 >= r16) goto L123;
        if (r27.f() == false) goto L121;
        r27.d(5);
    L121:
        r9 = r9 + 1;
        goto L117
    L62:
        if (r7 != 2) goto L64;
        r27.d(12);
        goto L104
    L64:
        if (r7 != 3) goto L104;
        int r10 = r27.a(5);
        if (r27.f() == false) goto L97;
        r27.d(5);
        if (r27.f() == false) goto L71;
        r27.d(4);
    L71:
        if (r27.f() == false) goto L74;
        r27.d(4);
    L74:
        if (r27.f() == false) goto L77;
        r27.d(4);
    L77:
        if (r27.f() == false) goto L80;
        r27.d(4);
    L80:
        if (r27.f() == false) goto L83;
        r27.d(4);
    L83:
        if (r27.f() == false) goto L86;
        r27.d(4);
    L86:
        if (r27.f() == false) goto L89;
        r27.d(4);
    L89:
        if (r27.f() == false) goto L97;
        if (r27.f() == false) goto L94;
        r27.d(4);
    L94:
        if (r27.f() == false) goto L97;
        r27.d(4);
    L97:
        if (r27.f() == false) goto L103;
        r27.d(5);
        if (r27.f() == false) goto L103;
        r27.d(7);
        if (r27.f() == false) goto L103;
        r27.d(8);
    L103:
        r27.d((r10 + 2) * 8);
        r27.c();
        goto L104
    L51:
        r6 = 6;
        goto L52
    L45:
        if (r27.f() == false) goto L47;
        r27.d(5);
    L39:
        r4 = 6;
    L123:
        if (r27.f() == false) goto L139;
        r27.d(5);
        if (r8 != 2) goto L128;
        r27.d(4);
    L128:
        if (r8 < 6) goto L131;
        r27.d(2);
    L131:
        if (r27.f() == false) goto L133;
        r27.d(8);
    L133:
        if (r8 == 0) goto L135;
    L137:
        if (r13 >= 3) goto L139;
        r27.g();
        goto L139
    L135:
        if (r27.f() == false) goto L137;
        r27.d(8);
    L139:
        if (r2 != 0) goto L142;
        if (r14 == 3) goto L142;
        r27.g();
    L142:
        if (r2 != 2) goto L147;
        if (r14 != 3) goto L145;
    L146:
        int r19 = 6;
        r27.d(6);
    L149:
        if (r27.f() == true) goto L151;
    L155:
        String r0 = "audio/eac3";
    L156:
        String r20 = r0;
        int r21 = r2;
        int r25 = r5;
        int r24 = r12;
        int r23 = r15;
        int r22 = r18;
    L177:
        return new b(r20, r21, r22, r23, r24, r25, null);
    L151:
        if (r27.a(r19) != 1) goto L155;
        if (r27.a(8) != 1) goto L155;
        r0 = "audio/eac3-joc";
        goto L156
    L145:
        if (r27.f() == true) goto L146;
    L147:
        r19 = 6;
        goto L149
    L19:
        r14 = r27.a(2);
        r16 = a[r14];
        r15 = b[r13];
        goto L20
    L14:
        r2 = 1;
        goto L16
    L15:
        r2 = 0;
        goto L16
    L157:
        r27.d(32);
        int r26 = r27.a(2);
        if (r26 != 3) goto L160;
        String r28 = null;
    L161:
        int r110 = a(r26, r27.a(6));
        r27.d(8);
        int r29 = r27.a(3);
        if ((r29 & 1) == 0) goto L167;
        if (r29 == 1) goto L167;
        r27.d(2);
    L167:
        if ((r29 & 4) == 0) goto L169;
        r27.d(2);
    L169:
        if (r29 != 2) goto L171;
        r27.d(2);
    L171:
        int[] r30 = b;
        if (r26 >= r30.length) goto L174;
        int r111 = r30[r26];
    L175:
        boolean r31 = r27.f();
        r20 = r28;
        r24 = r110;
        r23 = r111;
        r22 = d[r29] + (r31 ? 1 : 0);
        r21 = -1;
        r25 = 1536;
        goto L177
    L174:
        r111 = -1;
        goto L175
    L160:
        r28 = "audio/ac3";
        goto L161
    L5:
        r3 = false;
        goto L6
    }

    public static int b(ByteBuffer r3) {
        int r1 = 3;
        if (((r3.get(r3.position() + 5) & 248) >> 3) > 10) goto L5;
        return 1536;
    L5:
        if (((r3.get(r3.position() + 4) & 192) >> 6) == 3) goto L9;
        r1 = (r3.get(r3.position() + 4) & 48) >> 4;
    L9:
        return a[r1] * 256;
    }

    public static int b(byte[] r6) {
        boolean r2 = false;
        if (r6[4] == (-8)) goto L5;
    L20:
        return 0;
    L5:
        if (r6[5] != 114) goto L20;
        if (r6[6] != 111) goto L20;
        byte r3 = r6[7];
        if ((r3 & 254) != 186) goto L20;
        if ((r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 187) goto L15;
        r2 = true;
    L15:
        if (r2 == false) goto L17;
        char r4 = '\t';
    L19:
        return 40 << ((r6[r4] >> 4) & 7);
    L17:
        r4 = '\b';
        goto L19
    }

    public static d9 b(yg r5, String r6, String r7, w6 r8) {
        r5.g(2);
        int r1 = (r5.w() & 192) >> 6;
        int r2 = b[r1];
        int r3 = r5.w();
        int r4 = d[(r3 & 14) >> 1];
        if ((r3 & 1) == 0) goto L6;
        r4 = r4 + 1;
    L6:
        if (((r5.w() & 30) >> 1) <= 0) goto L11;
        if ((2 & r5.w()) == 0) goto L11;
        r4 = r4 + 2;
    L11:
        if (r5.a() > 0) goto L13;
    L15:
        String r9 = "audio/eac3";
    L17:
        return new d9.b().c(r6).f(r9).c(r4).n(r2).a(r8).e(r7).a();
    L13:
        if ((r5.w() & 1) == 0) goto L15;
        r9 = "audio/eac3-joc";
        goto L17
    }
}
