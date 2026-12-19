package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class ta extends ak {
    public static final a b = null;
    private final a a;

    public interface a {
        boolean a(int r1, int r2, int r3, int r4, int r5);
    }

    private static final class b {
        private final int a;
        private final boolean b;
        private final int c;

        public b(int r1, boolean r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        static /* synthetic */ int a(b r0) {
            return r0.a;
        }

        static /* synthetic */ int b(b r0) {
            return r0.c;
        }

        static /* synthetic */ boolean c(b r0) {
            return r0.b;
        }
    }

    static {
        b = new q70();
    }

    public ta() {
        this(null);
    }

    public ta(a r1) {
        this.a = r1;
    }

    private static int a(int r1) {
        if (r1 != 0) goto L4;
    L7:
        return 1;
    L4:
        if (r1 == 3) goto L7;
        return 2;
    }

    private static c3 a(yg r15, int r16, int r17, boolean r18, int r19, a r20) {
        int r1 = r15.d();
        int r2 = b(r15.c(), r1);
        String r4 = new String(r15.c(), r1, r2 - r1, "ISO-8859-1");
        r15.f(r2 + 1);
        int r5 = r15.j();
        int r6 = r15.j();
        long r3 = r15.y();
        if (r3 != 4294967295L) goto L5;
        long r11 = -1;
    L6:
        long r7 = r15.y();
        if (r7 != 4294967295L) goto L9;
        long r9 = -1;
    L10:
        ArrayList r8 = new ArrayList();
        int r10 = r1 + r16;
    L12:
        if (r15.d() >= r10) goto L17;
        ua r14 = a(r17, r15, r18, r19, r20);
        if (r14 == null) goto L12;
        r8.add(r14);
        goto L12
    L17:
        return new c3(r4, r5, r6, r11, r9, (ua[]) r8.toArray(new ua[0]));
    L9:
        r9 = r7;
        goto L10
    L5:
        r11 = r3;
        goto L6
    }

    private static g2 a(yg r2, int r3, String r4) {
        byte[] r0 = new byte[r3];
        r2.a(r0, 0, r3);
        return new g2(r4, r0);
    }

    private static s3 a(yg r7, int r8) {
        if (r8 >= 4) goto L6;
        return null;
    L6:
        int r1 = r7.w();
        String r2 = b(r1);
        byte[] r4 = new byte[3];
        r7.a(r4, 0, 3);
        String r6 = new String(r4, 0, 3);
        int r9 = r8 - 4;
        byte[] r0 = new byte[r9];
        r7.a(r0, 0, r9);
        int r10 = b(r0, 0, r1);
        String r11 = new String(r0, 0, r10, r2);
        int r12 = r10 + a(r1);
        return new s3(r6, r11, a(r0, r12, b(r0, r12, r1), r2));
    }

    private static b a(yg r9) {
        if (r9.a() >= 10) goto L7;
        String r10 = "Data too short to be an ID3 tag";
    L5:
        kc.d("Id3Decoder", r10);
        return null;
    L7:
        int r0 = r9.z();
        boolean r4 = false;
        if (r0 == 4801587) goto L11;
        StringBuilder r11 = new StringBuilder();
        r11.append("Unexpected first three bytes of ID3 tag header: 0x");
        r11.append(String.format("%06X", new Object[]{Integer.valueOf(r0)}));
    L10:
        r10 = r11.toString();
        goto L5
    L11:
        int r1 = r9.w();
        r9.g(1);
        int r3 = r9.w();
        int r6 = r9.v();
        if (r1 != 2) goto L17;
        if ((r3 & 64) == 0) goto L28;
        r10 = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
    L28:
        if (r1 >= 4) goto L33;
        if ((r3 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        r4 = true;
    L33:
        return new b(r1, r4, r6);
    L17:
        if (r1 == 3) goto L19;
        if (r1 == 4) goto L23;
        r11 = new StringBuilder();
        r11.append("Skipped ID3 tag with unsupported majorVersion=");
        r11.append(r1);
        goto L10
    L23:
        if ((r3 & 64) == 0) goto L26;
        int r2 = r9.v();
        r9.g(r2 - 4);
        r6 = r6 - r2;
    L26:
        if ((r3 & 16) == 0) goto L28;
        r6 = r6 - 10;
        goto L28
    L19:
        if ((r3 & 64) == 0) goto L28;
        int r5 = r9.j();
        r9.g(r5);
        r6 = r6 - (r5 + 4);
        goto L28
    }

    private static u0 a(yg r7, int r8, int r9) {
        int r0 = r7.w();
        String r1 = b(r0);
        int r10 = r8 - 1;
        byte[] r2 = new byte[r10];
        r7.a(r2, 0, r10);
        if (r9 != 2) goto L8;
        String r11 = "image/" + Ascii.toLowerCase(new String(r2, 0, 3, "ISO-8859-1"));
        if ("image/jpg".equals(r11) == false) goto L7;
        r11 = "image/jpeg";
    L7:
        int r12 = 2;
    L12:
        int r3 = r2[r12 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r13 = r12 + 2;
        int r4 = b(r2, r13, r0);
        return new u0(r11, new String(r2, r13, r4 - r13, r1), r3, a(r2, r4 + a(r0), r10));
    L8:
        r12 = b(r2, 0);
        String r5 = Ascii.toLowerCase(new String(r2, 0, r12, "ISO-8859-1"));
        if (r5.indexOf(47) != (-1)) goto L11;
        r11 = "image/" + r5;
        goto L12
    L11:
        r11 = r5;
        goto L12
    }

    private static ua a(int r19, yg r20, boolean r21, int r22, a r23) {
        int r8 = r20.w();
        int r9 = r20.w();
        int r10 = r20.w();
        if (r19 < 3) goto L5;
        int r13 = r20.w();
    L7:
        if (r19 != 4) goto L12;
        int r1 = r20.A();
        if (r21 == true) goto L11;
        r1 = (((r1 >> 24) & 255) << 21) | (((r1 & 255) | (((r1 >> 8) & 255) << 7)) | (((r1 >> 16) & 255) << 14));
    L11:
        int r15 = r1;
        if (r19 < 3) goto L17;
        int r6 = r20.C();
    L19:
        if (r8 != 0) goto L27;
        if (r9 != 0) goto L27;
        if (r10 != 0) goto L27;
        if (r13 != 0) goto L27;
        if (r15 != 0) goto L27;
        if (r6 != 0) goto L27;
        r20.f(r20.e());
        return null;
    L27:
        int r5 = r20.d() + r15;
        if (r5 <= r20.e()) goto L31;
        kc.d("Id3Decoder", "Frame size exceeds remaining tag data");
        r20.f(r20.e());
        return null;
    L31:
        if (r23 == null) goto L36;
        int r14 = r5;
        if (r23.a(r19, r8, r9, r10, r13) == true) goto L38;
        r20.f(r14);
        return null;
    L38:
        if (r19 != 3) goto L52;
        int r2 = r6;
        if ((r2 & TJ.FLAG_FORCESSE3) == 0) goto L42;
        boolean r3 = true;
    L44:
        if ((r2 & 64) == 0) goto L46;
        boolean r4 = true;
    L48:
        if ((r2 & 32) == 0) goto L50;
        boolean r7 = true;
    L51:
        boolean r17 = r3;
        boolean r11 = r4;
        boolean r12 = false;
        boolean r16 = r7;
        boolean r18 = r17;
    L75:
        if (r18 == true) goto L166;
        if (r11 == true) goto L166;
        if (r16 == false) goto L80;
        r15 = r15 - 1;
        r20.g(1);
    L80:
        if (r17 == false) goto L82;
        r15 = r15 - 4;
        r20.g(4);
    L82:
        if (r12 == false) goto L168;
        r15 = g(r20, r15);
    L168:
        if (r8 != 84) goto L91;
        if (r9 != 88) goto L91;
        if (r10 != 88) goto L91;
        if (r19 == 2) goto L90;
        if (r13 != 88) goto L91;
    L90:
        ua r24 = e(r20, r15);     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
    L157:
        if (r24 != null) goto L159;
        kc.d("Id3Decoder", "Failed to decode frame: id=" + a(r19, r8, r9, r10, r13) + ", frameSize=" + r15);     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
    L159:
        r20.f(r14);
        return r24;
    L91:
        if (r8 != 84) goto L96;
        r24 = b(r20, r15, a(r19, r8, r9, r10, r13));     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
        goto L157
    L96:
        if (r8 != 87) goto L102;
        if (r9 != 88) goto L102;
        if (r10 != 88) goto L102;
        if (r19 == 2) goto L101;
        if (r13 != 88) goto L102;
    L101:
        r24 = f(r20, r15);     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
    L102:
        if (r8 != 87) goto L105;
        r24 = c(r20, r15, a(r19, r8, r9, r10, r13));     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
        goto L157
    L105:
        if (r8 != 80) goto L113;
        if (r9 != 82) goto L113;
        if (r10 != 73) goto L113;
        if (r13 != 86) goto L113;
        r24 = d(r20, r15);     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
    L113:
        if (r8 != 71) goto L122;
        if (r9 != 69) goto L122;
        if (r10 != 79) goto L122;
        if (r13 == 66) goto L120;
        if (r19 != 2) goto L122;
    L120:
        r24 = b(r20, r15);     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
    L122:
        if (r19 != 2) goto L127;
        if (r8 != 80) goto L133;
        if (r9 != 73) goto L133;
        if (r10 != 67) goto L133;
    L131:
        r24 = a(r20, r15, r19);     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
    L133:
        if (r8 != 67) goto L139;
        if (r9 != 79) goto L139;
        if (r10 != 77) goto L139;
        if (r13 == 77) goto L138;
        if (r19 != 2) goto L139;
    L138:
        r24 = a(r20, r15);     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
    L139:
        if (r8 == 67) goto L141;
    L145:
        if (r8 != 67) goto L150;
        if (r9 != 84) goto L150;
        if (r10 != 79) goto L150;
        if (r13 != 67) goto L150;
        r24 = b(r20, r15, r19, r21, r22, r23);     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
    L150:
        if (r8 == 77) goto L152;
    L156:
        r24 = a(r20, r15, a(r19, r8, r9, r10, r13));     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
        goto L157
    L152:
        if (r9 != 76) goto L156;
        if (r10 != 76) goto L156;
        if (r13 != 84) goto L156;
        r24 = c(r20, r15);     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
        goto L157
    L141:
        if (r9 != 72) goto L145;
        if (r10 != 65) goto L145;
        if (r13 != 80) goto L145;
        r24 = a(r20, r15, r19, r21, r22, r23);     // Catch: Throwable -> L93 UnsupportedEncodingException -> L161
        goto L157
    L127:
        if (r8 != 65) goto L133;
        if (r9 != 80) goto L133;
        if (r10 != 73) goto L133;
        if (r13 != 67) goto L133;
    L161:
        kc.d(r4, "Unsupported character encoding");     // Catch: Throwable -> L93
        r20.f(r14);
        return null;
    L93:
        th = move-exception;
        r20.f(r14);
        throw th;
    L166:
        kc.d(r4, "Skipping unsupported compressed or encrypted frame");
        r20.f(r14);
        return null;
    L50:
        r7 = false;
        goto L51
    L46:
        r4 = false;
        goto L48
    L42:
        r3 = false;
        goto L44
    L52:
        int r25 = r6;
        if (r19 == 4) goto L55;
        r16 = false;
        r18 = false;
        r11 = false;
        r12 = false;
    L74:
        r17 = false;
        goto L75
    L55:
        if ((r25 & 64) == 0) goto L57;
        r16 = true;
    L59:
        if ((r25 & 8) == 0) goto L61;
        r18 = true;
    L63:
        if ((r25 & 4) == 0) goto L65;
        r11 = true;
    L67:
        if ((r25 & 2) == 0) goto L69;
        r12 = true;
    L71:
        if ((r25 & 1) == 0) goto L74;
        r17 = true;
        goto L75
    L69:
        r12 = false;
        goto L71
    L65:
        r11 = false;
        goto L67
    L61:
        r18 = false;
        goto L63
    L57:
        r16 = false;
        goto L59
    L36:
        r14 = r5;
        goto L38
    L17:
        r6 = 0;
        goto L19
    L12:
        if (r19 != 3) goto L14;
        r1 = r20.A();
        goto L11
    L14:
        r1 = r20.z();
        goto L11
    L5:
        r13 = 0;
        goto L7
    }

    private static String a(int r5, int r6, int r7, int r8, int r9) {
        if (r5 != 2) goto L6;
        return String.format(Locale.US, "%c%c%c", new Object[]{Integer.valueOf(r6), Integer.valueOf(r7), Integer.valueOf(r8)});
    L6:
        return String.format(Locale.US, "%c%c%c%c", new Object[]{Integer.valueOf(r6), Integer.valueOf(r7), Integer.valueOf(r8), Integer.valueOf(r9)});
    }

    private static String a(byte[] r1, int r2, int r3, String r4) {
        if (r3 > r2) goto L4;
        return "";
    L4:
        if (r3 <= r1.length) goto L7;
        return "";
    L7:
        return new String(r1, r2, r3 - r2, r4);
    }

    private static boolean a(yg r18, int r19, int r20, boolean r21) {
        int r2 = r18.d();
    L62:
        boolean r4 = true;
        if (r18.a() < r20) goto L57;
        if (r19 < 3) goto L8;
        int r7 = r18.j();     // Catch: Throwable -> L59
        long r8 = r18.y();     // Catch: Throwable -> L59
        int r10 = r18.C();     // Catch: Throwable -> L59
    L11:
        if (r7 != 0) goto L18;
        if (r8 != 0) goto L18;
        if (r10 != 0) goto L18;
        r18.f(r2);
        return true;
    L18:
        if (r19 != 4) goto L25;
        if (r21 == true) goto L25;
        if ((8421504 & r8) != 0) goto L22;
        r8 = (((r8 >> 24) & 255) << 21) | (((r8 & 255) | (((r8 >> 8) & 255) << 7)) | (((r8 >> 16) & 255) << 14));
        goto L25
    L22:
        r18.f(r2);
        return false;
    L25:
        if (r19 == 4) goto L27;
        if (r19 == 3) goto L35;
        int r3 = 0;
    L42:
        r4 = false;
    L43:
        if (r4 == false) goto L46;
        r3 = r3 + 4;
    L46:
        if (r8 < r3) goto L47;
        if (r18.a() < r8) goto L52;
        r18.g((int) r8);     // Catch: Throwable -> L59
        goto L62
    L52:
        r18.f(r2);
        return false;
    L47:
        r18.f(r2);
        return false;
    L35:
        if ((r10 & 32) == 0) goto L37;
        r3 = 1;
    L39:
        if ((r10 & TJ.FLAG_FORCESSE3) == 0) goto L42;
    L37:
        r3 = 0;
        goto L39
    L27:
        if ((r10 & 64) == 0) goto L29;
        r3 = 1;
    L31:
        if ((r10 & 1) == 0) goto L42;
    L29:
        r3 = 0;
        goto L31
    L8:
        r7 = r18.z();     // Catch: Throwable -> L59
        r8 = r18.z();     // Catch: Throwable -> L59
        r10 = 0;
        goto L11
    L57:
        r18.f(r2);
        return true;
    L59:
        th = move-exception;
        r18.f(r2);
        throw th;
    }

    private static byte[] a(byte[] r0, int r1, int r2) {
        if (r2 > r1) goto L6;
        return yp.f;
    L6:
        return Arrays.copyOfRange(r0, r1, r2);
    }

    private static int b(byte[] r1, int r2) {
    L3:
        if (r2 >= r1.length) goto L9;
        if (r1[r2] == 0) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r2;
    L9:
        return r1.length;
    }

    private static int b(byte[] r2, int r3, int r4) {
        int r0 = b(r2, r3);
        if (r4 != 0) goto L5;
    L17:
        return r0;
    L5:
        if (r4 == 3) goto L17;
    L8:
        if (r0 >= (r2.length - 1)) goto L16;
        if (((r0 - r3) % 2) != 0) goto L14;
        if (r2[r0 + 1] != 0) goto L14;
        return r0;
    L14:
        r0 = b(r2, r0 + 1);
        goto L8
    L16:
        return r2.length;
    }

    private static ao b(yg r5, int r6, String r7) {
        if (r6 >= 1) goto L5;
        return null;
    L5:
        int r2 = r5.w();
        String r3 = b(r2);
        int r8 = r6 - 1;
        byte[] r1 = new byte[r8];
        r5.a(r1, 0, r8);
        return new ao(r7, null, new String(r1, 0, b(r1, 0, r2), r3));
    }

    private static d3 b(yg r16, int r17, int r18, boolean r19, int r20, a r21) {
        int r1 = r16.d();
        int r2 = b(r16.c(), r1);
        String r3 = new String(r16.c(), r1, r2 - r1, "ISO-8859-1");
        r16.f(r2 + 1);
        int r4 = r16.w();
        if ((r4 & 2) == 0) goto L5;
        boolean r5 = true;
    L7:
        if ((r4 & 1) == 0) goto L9;
        boolean r6 = true;
    L10:
        int r8 = r16.w();
        String[] r9 = new String[r8];
        int r10 = 0;
    L11:
        if (r10 >= r8) goto L13;
        int r11 = r16.d();
        int r12 = b(r16.c(), r11);
        r9[r10] = new String(r16.c(), r11, r12 - r11, "ISO-8859-1");
        r16.f(r12 + 1);
        r10 = r10 + 1;
        goto L11
    L13:
        ArrayList r7 = new ArrayList();
        int r13 = r1 + r17;
    L15:
        if (r16.d() >= r13) goto L19;
        ua r14 = a(r18, r16, r19, r20, r21);
        if (r14 == null) goto L15;
        r7.add(r14);
        goto L15
    L19:
        boolean r110 = r5;
        boolean r111 = r6;
        return new d3(r3, r110, r111, r9, (ua[]) r7.toArray(new ua[0]));
    L9:
        r6 = false;
        goto L10
    L5:
        r5 = false;
        goto L7
    }

    private static y9 b(yg r6, int r7) {
        int r0 = r6.w();
        String r1 = b(r0);
        int r8 = r7 - 1;
        byte[] r2 = new byte[r8];
        r6.a(r2, 0, r8);
        int r9 = b(r2, 0);
        String r4 = new String(r2, 0, r9, "ISO-8859-1");
        int r10 = r9 + 1;
        int r3 = b(r2, r10, r0);
        String r11 = a(r2, r10, r3, r1);
        int r5 = r3 + a(r0);
        int r12 = b(r2, r5, r0);
        return new y9(r4, r11, a(r2, r5, r12, r1), a(r2, r12 + a(r0), r8));
    }

    private static String b(int r1) {
        if (r1 != 1) goto L5;
        return "UTF-16";
    L5:
        if (r1 != 2) goto L7;
        return "UTF-16BE";
    L7:
        if (r1 == 3) goto L10;
        return "ISO-8859-1";
    L10:
        return "UTF-8";
    }

    private static /* synthetic */ boolean b(int r0, int r1, int r2, int r3, int r4) {
        return false;
    }

    private static ef c(yg r10, int r11) {
        int r1 = r10.C();
        int r2 = r10.z();
        int r3 = r10.z();
        int r0 = r10.w();
        int r4 = r10.w();
        xg r5 = new xg();
        r5.a(r10);
        int r12 = ((r11 - 10) * 8) / (r0 + r4);
        int[] r13 = new int[r12];
        int[] r6 = new int[r12];
        int r7 = 0;
    L3:
        if (r7 >= r12) goto L6;
        int r8 = r5.a(r0);
        int r9 = r5.a(r4);
        r13[r7] = r8;
        r6[r7] = r9;
        r7 = r7 + 1;
        goto L3
    L6:
        return new ef(r1, r2, r3, r13, r6);
    }

    private static vp c(yg r3, int r4, String r5) {
        byte[] r0 = new byte[r4];
        r3.a(r0, 0, r4);
        return new vp(r5, null, new String(r0, 0, b(r0, 0), "ISO-8859-1"));
    }

    public static /* synthetic */ boolean c(int r0, int r1, int r2, int r3, int r4) {
        return b(r0, r1, r2, r3, r4);
    }

    private static sh d(yg r4, int r5) {
        byte[] r0 = new byte[r5];
        r4.a(r0, 0, r5);
        int r6 = b(r0, 0);
        return new sh(new String(r0, 0, r6, "ISO-8859-1"), a(r0, r6 + 1, r5));
    }

    private static ao e(yg r4, int r5) {
        if (r5 >= 1) goto L6;
        return null;
    L6:
        int r1 = r4.w();
        String r2 = b(r1);
        int r6 = r5 - 1;
        byte[] r0 = new byte[r6];
        r4.a(r0, 0, r6);
        int r7 = b(r0, 0, r1);
        String r8 = new String(r0, 0, r7, r2);
        int r9 = r7 + a(r1);
        return new ao("TXXX", r8, a(r0, r9, b(r0, r9, r1), r2));
    }

    private static vp f(yg r4, int r5) {
        if (r5 >= 1) goto L6;
        return null;
    L6:
        int r1 = r4.w();
        String r2 = b(r1);
        int r6 = r5 - 1;
        byte[] r0 = new byte[r6];
        r4.a(r0, 0, r6);
        int r7 = b(r0, 0, r1);
        String r8 = new String(r0, 0, r7, r2);
        int r9 = r7 + a(r1);
        return new vp("WXXX", r8, a(r0, r9, b(r0, r9), "ISO-8859-1"));
    }

    private static int g(yg r5, int r6) {
        byte[] r0 = r5.c();
        int r7 = r5.d();
        int r1 = r7;
    L3:
        int r2 = r1 + 1;
        if (r2 >= (r7 + r6)) goto L11;
        if ((r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 255) goto L10;
        if (r0[r2] != 0) goto L10;
        System.arraycopy(r0, r1 + 2, r0, r2, (r6 - (r1 - r7)) - 2);
        r6 = r6 - 1;
    L10:
        r1 = r2;
        goto L3
    L11:
        return r6;
    }

    @Override // com.applovin.impl.ak
    protected we a(ze r1, ByteBuffer r2) {
        return a(r2.array(), r2.limit());
    }

    public we a(byte[] r7, int r8) {
        ArrayList r0 = new ArrayList();
        yg r1 = new yg(r7, r8);
        b r9 = a(r1);
        if (r9 != null) goto L5;
        return null;
    L5:
        int r2 = r1.d();
        if (b.a(r9) != 2) goto L8;
        int r3 = 6;
    L9:
        int r4 = b.b(r9);
        if (b.c(r9) == false) goto L12;
        r4 = g(r1, b.b(r9));
    L12:
        r1.e(r2 + r4);
        boolean r5 = false;
        if (a(r1, b.a(r9), r3, false) == true) goto L22;
        if (b.a(r9) == 4) goto L17;
    L19:
        kc.d("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + b.a(r9));
        return null;
    L17:
        if (a(r1, 4, r3, true) == false) goto L19;
        r5 = true;
    L22:
        if (r1.a() < r3) goto L27;
        ua r10 = a(b.a(r9), r1, r5, r3, this.a);
        if (r10 == null) goto L22;
        r0.add(r10);
        goto L22
    L27:
        return new we(r0);
    L8:
        r3 = 10;
        goto L9
    }
}
