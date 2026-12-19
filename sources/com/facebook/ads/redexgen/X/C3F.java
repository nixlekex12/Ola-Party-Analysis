package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.DummySurface;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3F extends AbstractC30916j {
    public static boolean A0b;
    public static boolean A0c;
    public static byte[] A0d;
    public static String[] A0e;
    public static final int[] A0f = null;
    public IQ A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public Surface A0N;
    public Surface A0O;
    public IP A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public final int A0T;
    public final long A0U;
    public final Context A0V;
    public final IT A0W;
    public final C3364Ic A0X;
    public final boolean A0Y;
    public final long[] A0Z;
    public final long[] A0a;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Point A02(DG r12, Format r13) throws DP {
        int r9 = 0;
        if (r13.A08 <= r13.A0F) goto L38;
        boolean r11 = true;
    L5:
        if (r11 == false) goto L37;
        int r8 = r13.A08;
    L7:
        if (r11 == false) goto L36;
        int r7 = r13.A0F;
    L9:
        float r6 = r7 / r8;
        int[] r5 = A0f;
        int r4 = r5.length;
    L11:
        if (r9 >= r4) goto L39;
        int r3 = r5[r9];
        int r2 = (int) (r3 * r6);
        if (r3 <= r8) goto L15;
        if (r2 <= r7) goto L15;
        if (IF.A02 < 21) goto L26;
        if (r11 == false) goto L25;
        int r0 = r2;
    L20:
        if (r11 == false) goto L24;
    L21:
        Point r10 = r12.A0E(r0, r3);
        if (r12.A0H(r10.x, r10.y, r13.A01) == false) goto L35;
        return r10;
    L35:
        r9 = r9 + 1;
        goto L11
    L24:
        r3 = r2;
        goto L21
    L25:
        r0 = r3;
        goto L20
    L26:
        int r14 = IF.A04(r3, 16) * 16;
        int r15 = IF.A04(r2, 16) * 16;
        if ((r14 * r15) > DR.A00()) goto L35;
        if (r11 == false) goto L34;
        int r1 = r15;
    L30:
        if (r11 == true) goto L32;
        r14 = r15;
    L32:
        return new Point(r1, r14);
    L34:
        r1 = r14;
    L15:
        return null;
    L39:
        return null;
    L36:
        r7 = r13.A08;
        goto L9
    L37:
        r8 = r13.A0F;
        goto L7
    L38:
        r11 = false;
        goto L5
    }

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0d, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 89);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0D() {
        A0d = new byte[]{10, 13, 11, 10, 93, 91, 93, 95, 112, 118, 112, 117, 6, 118, 119, 106, 112, 119, 1, 108, 28, 27, 29, 28, 126, 13, 15, 14, 9, 94, 11, 15, 76, 58, 61, 61, 61, 32, 108, 49, 71, 64, 64, 64, 0, 28, 5, 3, 64, 54, 49, 48, 49, 96, 53, 57, 64, 54, 49, 51, 49, 96, 53, 57, 81, 86, 68, 81, 82, 85, 71, 93, 88, 95, 77, 74, 74, 102, 106, 113, 100, 101, 24, 40, 44, 56, 9, 54, 46, 60, 43, 20, 80, 100, 99, 112, 78, 95, 126, 101, 116, 78, 35, 9, 7, 10, 8, 0, 102, 122, 19, 35, 51, 32, 55, 40, 32, 65, 85, 42, 65, 83, 81, 80, 84, 61, 45, 62, 41, 54, 62, 32, 62, 43, 41, 77, 51, 65, 55, 36, 76, 66, 67, 66, 43, 61, 68, 70, 103, 116, 108, 21, 18, 20, 29, 85, 70, 79, 46, 37, 73, 95, 38, 38, 81, 125, 118, 119, 113, 50, 127, 115, 106, 50, 96, 119, 97, 125, 126, 103, 102, 123, 125, 124, 50, 115, 118, 120, 103, 97, 102, 119, 118, 50, 102, 125, 40, 50, 104, 68, 70, 66, 68, 120, 26, 15, 127, 124, 126, 121, 122, 115, 106, 120, 126, 96, 126, 12, 96, 111, 77, 80, 124, 117, 108, 126, 120, 102, 119, 86, 77, 92, 43, 34, 59, 41, 47, 49, 62, 28, 7, 3, 44, 37, 60, 46, 40, 54, 59, 8, 16, 54, 49, 67, 112, 99, 116, 85, 114, 103, 116, 89, 85, 30, 107, 105, 105, 105, 43, 94, 92, 92, 94, 11, 126, 124, 124, 123, 127, 10, 11, 8, 8, 64, 53, 52, 55, 53, 90, 47, 46, 45, 41, 30, 107, 107, 105, 105, 25, 62, 51, 44, 58, 28, 55, 58, 60, 52, 127, 4, 51, 58, 56, 62, 60, 38, 25, 45, 62, 50, 58, 12, 54, 37, 58, 115, 127, 40, 38, 32, 33, 42, 42, 48, 40, 45, 35, 88, 92, 89, 95, 42, 36, 34, 35, 40, 40, 50, 62, 58, 58, 92, 91, 93, 84, 33, 47, 41, 40, 35, 35, 57, 53, 49, 49, 87, 80, 84, 81, 22, 24, 30, 31, 20, 20, 14, 2, 6, 6, 96, 103, 98, 96, 84, 90, 92, 93, 86, 86, 76, 68, 81, 95, 38, 36, 35, 43, 127, 113, 119, 118, 125, 125, 103, 111, 122, 116, 15, 11, 14, 13, 58, 52, 50, 51, 56, 56, 34, 42, Utf8.REPLACEMENT_BYTE, 49, 74, 72, 76, 68, 12, 34, 4, 5, 14, 14, 20, 8, 9, 7, 124, 126, 122, 120, 75, 101, 67, 66, 73, 73, 83, 75, 78, 64, 59, Utf8.REPLACEMENT_BYTE, 61, 53, 44, 51, 38, 40, 42, 73, 44, 97, 126, 106, 104, 100, 4, 97, 9, 22, 23, 15, 18, 108, 9, 119, 80, 88, 87, 80, 87, 70, 19, 102, 11, 9, 12, 0, 13, 16, 72, 54, 51, 98, 55, 51, 22, 27, 14, 18, 10, 20, 4, 27, 101, 125, 120, 121, 127, 8, 112, 38, 62, 54, 58, 41, 38, 44, 62, 70, 76, 89, 55, 53, 29, 28, 17, 25, 59, 23, 28, 29, 27, 46, 17, 28, 29, 23, 42, 29, 22, 28, 29, 10, 29, 10, 114, 106, 117, 120, 117, 125, 30, 8, 101, 100, 97, 26, 115, 101, 8, 10, 14, 119, 40, 42, Utf8.REPLACEMENT_BYTE, 73, 0, 8, 8, 0, 11, 2, 44, 13, 6, 51, 15, 22, 16, 86, 55, 41, 79, 65, 72, 96, 8, 5, 50, 32, 80, 79, 84, 85, 82, 47, 35, 52, 61, 70, 65, 75, 42, 61, 52, 76, 75, 74, 55, 32, 41, 81, 86, 86, 69, 89, 80, 124, 126, 99, 27, 127, 16, 40, 33, 46, 52, 47, 45, 118, 88, 97, 112, 97, 60, 37, Utf8.REPLACEMENT_BYTE, 87, 59, 79, 45, 20, 5, 20, 72, 80, 76, 77, 34, 73, 58, 3, 97, 103, 98, 109, 8, 14, 10, 12, 52, 81, 87, 82, 120, 29, 26, 24, 25, 119, 19, 81, 77, 49, 54, 88, 69, 95, 85, 25, 16, 121, 118, 65, 87, 75, 72, 81, 80, 77, 75, 74, 87, 4, 81, 74, 79, 74, 75, 83, 74, 10, 4, 103, 75, 64, 65, 71, 4, 73, 69, 92, 4, 86, 65, 87, 75, 72, 81, 80, 77, 75, 74, 30, 4, 27, 30, 24, 101, 12, 28, 30, 121, 125, 68, 123, 118, 99, 114, 72, 71, 101, 120, 107, 125, 12, 18, 8, 12, 15, 121, 1, 23, 102, 120, 98, 102, 101, 13, 51, 37, 84, 74, 95, 82, 87, 33, 68, 82, 35, 61, 40, 37, 32, 93, 15, 52, 52, 123, 54, 58, 53, 34, 123, 40, 47, 41, 62, 58, 54, 123, 56, 51, 58, 53, 60, 62, 40, 119, 123, 40, 52, 123, Utf8.REPLACEMENT_BYTE, 41, 52, 43, 43, 50, 53, 60, 123, 52, 61, 61, 40, 62, 47, 97, 123, 67, 36, 64, 36, 37, 81, 84, 55, 84, 44, 71, 43, 60, Utf8.REPLACEMENT_BYTE, 12, 17, 102, 12, 27, 23, 114, 117, 117, 112, 86, 61, 62, 83, 92, 94, 67, 14, 108, 100, 25, 93, 32, 91, 66, 86, 71, 74, 76, 14, 80, 70, 80, 80, 74, 76, 77, 14, 74, 71, 9, 29, 28, 7, 69, 14, 26, 11, 29, 12, 17, 14, 83, 28, 17, 10, 10, 17, 19, 11, 26, 7, 24, 69, 4, 13, 14, 28, 32, 49, 44, 51, 110, 49, 42, 36, 43, 55, 95, 78, 83, 76, 17, 72, 83, 76, 103, 114, 53, 58, 47, 106, 30, 31, 24, 96, 118, 107, 116, 82, 109, 96, 97, 107, 70, 113, 98, 98, 97, 118, 107, 97, 98, 10, 3, 31, 24, 9, 30, 45, 57, 42, 38, 46, 102, 57, 42, Utf8.REPLACEMENT_BYTE, 46, 126, 107, 112, 127, 127, 112, 119, 43, 38, 42, 36, 43, 55, 54, 42, 61, 1, 59, 107, 104, 51, 50, 1, 58, 42, 43, 50, 59, 36, 18, 31, 22, 126, 27, 120, 115, 
        112, 125, 125, 41, 38, 34, 36, 78, 40, 41, 33, 39, 84, 79, 84, 78, 11, 13, 13, 16, 1, 8, 59, 55, 80, 85, 64, 24, 82, 70, 94, 79, 67, 68, 89, 111, 102, 92, 123, 53, 55, 59, 52, 52, 51, 52, 61, 123, 119, 100, 127, 120, 121, 73, 112, 57, 53, 44, 121, 60, 49, 61, 51, 60, 32, 19, 31, 6, 83, 23, 16, 14, 11, 10, 83, 13, 23, 4, 27, 45, 33, 56, 109, 55, 41, 36, 52, 40, 54, 51, 109, 105, 100, 111, 76, 72, 76, 68, 96, 111, 99, 111, 122, 102, 18, 21, 31, 23, 16, 29, 9, 15, 35, 26, 79, 13, 14, 13, 56, 41, 38, 45, 36, 36, 23, 44, 50, 35, 44, 39, 46, 46, 29, 38, 46, 90, 75, 68, 79, 70, 70, 117, 78, 89, 112, 97, 110, 101, 108, 108, 95, 100, 116, 83, 81, 74, 76, 81, 74, 87, 90, 70, 81, 88, 81, 85, 71, 81, 123, 65, 64, 68, 65, 64, 118, 65, 82, 82, 81, 70, 27, 6, 29, 8, 29, 0, 6, 7, 68, 13, 12, 14, 27, 12, 12, 26, 113, 59, 50, 55, 122, 50, 51, 58, 65, 83, 92, 70, 93, 92, 91, 110, 118, 116, 109, 75, 116, 121, 120, 114, 95, 104, 123, 123, 120, 111, 71, 82, 90, 87, 92, 108, 65, 92, 68, 74, 93, 82, 97, 91, 75, 12, 13, 22, 22, 29, 20, 29, 28, 85, 8, 20, 25, 1, 26, 25, 27, 19, 29, 14, 25, 5, 14, 14, 52, 38, 94, 62, 33, 44, 45, 39, 103, 123, 47, 56, 56, 55, 40, 37, 36, 46, 110, 32, 55, 34, 0, 31, 18, 19, 25, 89, 30, 19, 0, 21, 38, 57, 52, 53, Utf8.REPLACEMENT_BYTE, 127, 61, 32, 100, 38, 125, 53, 35, 68, 91, 86, 87, 93, 29, 74, 31, 68, 92, 86, 28, 93, 92, 0, 28, 68, 66, 10, 50, 45, 32, 33, 43, 107, 60, 105, 50, 42, 32, 106, 43, 42, 118, 106, 50, 52, 125, 97, 119, 98, 101, 121, 120, 110, 113, 96, 107, 124, 125, 61, 35, 46, 62, 34, 15, 23, 23, 28, 11, 39, 30, 115, 107, 107, 96, 119, 91, 98, 106, 67};
    }

    static {
        A0e = new String[]{"1acRM6Cf6EhxOJODmj0H0eP8VC35ZmTt", "cV9GjlkLQwwiHa", "i1c6IC1hwgIn8DthxqNi0XpoGO8BN4qE", "gFn4mUSFpSKHUauCdH5nTsZh8y8bn5UZ", "9nkQNk0PAkkX03QPU4alH8fTsKo9h28D", "s2uNxYIY6duU338ylAtcR72UhbPyFCsP", "VOm8bC2ft6X0ZlQ", "HWs0n0OHt4vGmZ"};
        A0D();
        A0f = new int[]{1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C3F(Context r3, DM r4, long r5, InterfaceC3202Bc<FrameworkMediaCrypto> r7, boolean r8, Handler r9, InterfaceC3365Id r10, int r11) {
        super(2, r4, r7, r8);
        this.A0U = r5;
        this.A0T = r11;
        Context r1 = r3.getApplicationContext();
        this.A0V = r1;
        this.A0W = new IT(r1);
        this.A0X = new C3364Ic(r9, r10);
        this.A0Y = A0M();
        this.A0Z = new long[10];
        this.A0a = new long[10];
        this.A0M = -9223372036854775807L;
        this.A0K = -9223372036854775807L;
        this.A0J = -9223372036854775807L;
        this.A08 = -1;
        this.A06 = -1;
        this.A01 = -1.0f;
        this.A02 = -1.0f;
        this.A0F = 1;
        A07();
    }

    public static int A00(DG r4, Format r5) {
        if (r5.A09 == (-1)) goto L14;
        int r6 = 0;
        int i = r5.A0P.size();
        int initializationDataCount = 0;
    L5:
        if (initializationDataCount >= i) goto L7;
        int totalInitializationDataSize = r5.A0P.get(initializationDataCount).length;
        r6 = r6 + totalInitializationDataSize;
        initializationDataCount = initializationDataCount + 1;
        goto L5
    L7:
        int r3 = r5.A09;
        int initializationDataCount2 = A0e[4].charAt(25);
        if (initializationDataCount2 == 101) goto L12;
        A0e[5] = "PFjSJxahL7zuosjl0ltO07DmFDIUFrxC";
        return r3 + r6;
    L12:
        throw new RuntimeException();
    L14:
        return A01(r4, r5.A0O, r5.A0F, r5.A08);
    }

    public static int A01(DG r5, String r6, int r7, int r8) {
        if (r7 == (-1)) goto L5;
        if (r8 == (-1)) goto L5;
        switch(r6.hashCode()) {
            case -1664118616: goto L27;
            case -1662541442: goto L24;
            case 1187890754: goto L21;
            case 1331836730: goto L18;
            case 1599127256: goto L15;
            case 1599127257: goto L12;
            default: goto L8;
        };
    L8:
        byte r0 = -1;
    L9:
        switch(r0) {
            case 0: goto L47;
            case 1: goto L47;
            case 2: goto L32;
            case 3: goto L30;
            case 4: goto L29;
            case 5: goto L29;
            default: goto L10;
        };
    L10:
        return -1;
    L29:
        int r9 = r7 * r8;
        int maxPixels = 4;
    L48:
        int minCompressionRatio = r9 * 3;
        return minCompressionRatio / (maxPixels * 2);
    L30:
        r9 = r7 * r8;
        maxPixels = 2;
        goto L48
    L47:
        r9 = r7 * r8;
        maxPixels = 2;
        goto L48
    L32:
        if (A05(111, 14, 56).equals(IF.A06) == true) goto L41;
        String r3 = IF.A05;
        if (A05(76, 6, 82).equals(r3) == false) goto L42;
        String r4 = IF.A06;
        if (A05(495, 6, 4).equals(r4) == true) goto L41;
        String r10 = IF.A06;
        if (A05(72, 4, 64).equals(r10) == false) goto L42;
        if (r5.A05 == true) goto L41;
    L42:
        int r11 = IF.A04(r7, 16);
        int r12 = IF.A04(r8, 16);
        if (A0e[6].length() == 11) goto L46;
        String[] r2 = A0e;
        r2[0] = "x2yMHKGTgYRqVR8BBJa50R3gpwcpbPk7";
        r2[2] = "MDbyzLCCUwawERMs5O7i0Z9U5SWznnDD";
        r9 = ((r11 * r12) * 16) * 16;
        maxPixels = 2;
        goto L48
    L46:
        throw new RuntimeException();
    L41:
        return -1;
    L12:
        if (r6.equals(A05(1328, 19, 29)) == false) goto L8;
        r0 = 5;
        goto L9
    L15:
        if (r6.equals(A05(1309, 19, 107)) == false) goto L8;
        r0 = 3;
        goto L9
    L18:
        if (r6.equals(A05(1277, 9, 24)) == false) goto L8;
        r0 = 2;
        goto L9
    L21:
        if (r6.equals(A05(1296, 13, 9)) == false) goto L8;
        r0 = 1;
        goto L9
    L24:
        if (r6.equals(A05(1286, 10, 47)) == false) goto L8;
        r0 = 4;
        goto L9
    L27:
        if (r6.equals(A05(1267, 10, 17)) == false) goto L8;
        r0 = 0;
    L5:
        return -1;
    }

    private final MediaFormat A03(Format r7, IP r8, boolean r9, int r10) {
        MediaFormat r4 = new MediaFormat();
        r4.setString(A05(1094, 4, 120), r7.A0O);
        r4.setInteger(A05(1359, 5, 19), r7.A0F);
        r4.setInteger(A05(971, 6, 26), r7.A08);
        DS.A06(r4, r7.A0P);
        DS.A03(r4, A05(954, 10, 18), r7.A01);
        DS.A04(r4, A05(1180, 16, 48), r7.A0B);
        DS.A02(r4, r7.A0J);
        r4.setInteger(A05(1079, 9, 25), r8.A02);
        r4.setInteger(A05(1055, 10, 13), r8.A00);
        DS.A04(r4, A05(1065, 14, 39), r8.A01);
        if (IF.A02 < 23) goto L5;
        r4.setInteger(A05(1153, 8, 122), 0);
    L5:
        if (r9 == false) goto L11;
        String r3 = A05(875, 8, 49);
        if (A0e[5].charAt(18) != 't') goto L9;
        A0e[5] = "LIFMuRLmQz6XdmDBeptCblAg9hMw0FnF";
        r4.setInteger(r3, 0);
        goto L11
    L9:
        throw new RuntimeException();
    L11:
        if (r10 == 0) goto L13;
        A0K(r4, r10);
    L13:
        return r4;
    }

    private final IP A04(DG r10, Format r11, Format[] r12) throws DP {
        int r5 = r11.A0F;
        int r4 = r11.A08;
        int r3 = A00(r10, r11);
        int maxHeight = r12.length;
        if (maxHeight == 1) goto L5;
        int r8 = 0;
        int r6 = r12.length;
        int maxInputSize = 0;
    L7:
        if (maxInputSize >= r6) goto L18;
        Format r7 = r12[maxInputSize];
        if (A0V(r10.A03, r11, r7) == false) goto L16;
        int maxWidth = r7.A0F;
        if (maxWidth == (-1)) goto L14;
        int maxWidth2 = r7.A08;
        if (maxWidth2 == (-1)) goto L14;
        int maxWidth3 = 0;
    L15:
        r8 = r8 | maxWidth3;
        int maxWidth4 = r7.A0F;
        r5 = Math.max(r5, maxWidth4);
        int maxWidth5 = r7.A08;
        r4 = Math.max(r4, maxWidth5);
        int maxWidth6 = A00(r10, r7);
        r3 = Math.max(r3, maxWidth6);
    L14:
        maxWidth3 = 1;
    L16:
        maxInputSize = maxInputSize + 1;
        goto L7
    L18:
        if (r8 == 0) goto L23;
        StringBuilder r9 = new StringBuilder().append(A05(683, 43, 125)).append(r5);
        String r13 = A05(1379, 1, 98);
        String r14 = r9.append(r13).append(r4).toString();
        String r15 = A05(522, 23, 33);
        Log.w(r15, r14);
        Point r1 = A02(r10, r11);
        if (r1 == null) goto L23;
        int maxWidth7 = r1.x;
        r5 = Math.max(r5, maxWidth7);
        int maxWidth8 = r1.y;
        r4 = Math.max(r4, maxWidth8);
        int maxWidth9 = A01(r10, r11.A0O, r5, r4);
        r3 = Math.max(r3, maxWidth9);
        Log.w(r15, A05(164, 34, 75) + r5 + r13 + r4);
    L23:
        return new IP(r5, r4, r3);
    L5:
        return new IP(r5, r4, r3);
    }

    private void A06() {
        this.A0R = false;
        if (IF.A02 >= 23) goto L5;
        return;
    L5:
        if (this.A0S == false) goto L11;
        MediaCodec r2 = A1D();
        if (r2 == null) goto L12;
        this.A00 = new IQ(this, r2, null);
        return;
    L12:
        return;
    }

    private void A07() {
        this.A0E = -1;
        this.A0C = -1;
        this.A03 = -1.0f;
        this.A0D = -1;
    }

    private void A08() {
        if (this.A09 <= 0) goto L6;
        long r4 = SystemClock.elapsedRealtime();
        long now = this.A0H;
        long elapsedMs = r4 - now;
        this.A0X.A02(this.A09, elapsedMs);
        this.A09 = 0;
        this.A0H = r4;
        return;
    }

    private void A09() {
        int r4 = this.A08;
        if (r4 != (-1)) goto L7;
        if (this.A06 != (-1)) goto L7;
        return;
    L7:
        if (this.A0E == r4) goto L9;
    L14:
        this.A0X.A01(r4, this.A06, this.A07, this.A01);
        this.A0E = this.A08;
        this.A0C = this.A06;
        this.A0D = this.A07;
        this.A03 = this.A01;
        return;
    L9:
        if (this.A0C != this.A06) goto L14;
        if (this.A0D != this.A07) goto L14;
        if (this.A03 != this.A01) goto L14;
    }

    private void A0A() {
        if (this.A0R == false) goto L6;
        this.A0X.A03(this.A0O);
        return;
    }

    private void A0B() {
        int r4 = this.A0E;
        if (r4 != (-1)) goto L10;
        int r3 = this.A0C;
        String[] r2 = A0e;
        String r1 = r2[0];
        String r5 = r2[2];
        if (r1.charAt(20) != r5.charAt(20)) goto L7;
        A0e[6] = "GSr0Qxmd2Qhu1M0N5tyB3p9H4Vler7W";
        if (r3 != (-1)) goto L10;
        return;
    L7:
        throw new RuntimeException();
    L10:
        this.A0X.A01(r4, this.A0C, this.A0D, this.A03);
    }

    private void A0C() {
        if (this.A0U <= 0) goto L7;
        long r2 = SystemClock.elapsedRealtime() + this.A0U;
    L5:
        this.A0J = r2;
        return;
    L7:
        r2 = -9223372036854775807L;
        goto L5
    }

    private final void A0E(int r4) {
        this.A0U.A02 += r4;
        this.A09 += r4;
        this.A05 += r4;
        this.A0U.A05 = Math.max(this.A05, this.A0U.A05);
        if (this.A09 < this.A0T) goto L6;
        A08();
        return;
    }

    private final void A0F(MediaCodec r4, int r5, long r6) {
        IC.A02(A05(930, 15, 93));
        r4.releaseOutputBuffer(r5, false);
        IC.A00();
        A0E(1);
    }

    private final void A0G(MediaCodec r6, int r7, long r8) {
        A09();
        IC.A02(A05(1161, 19, 109));
        r6.releaseOutputBuffer(r7, true);
        IC.A00();
        this.A0L = SystemClock.elapsedRealtime() * 1000;
        this.A0U.A06++;
        this.A05 = 0;
        A1S();
    }

    private final void A0H(MediaCodec r4, int r5, long r6) {
        IC.A02(A05(1211, 15, 68));
        r4.releaseOutputBuffer(r5, false);
        IC.A00();
        this.A0U.A08++;
    }

    private final void A0I(MediaCodec r5, int r6, long r7, long r9) {
        A09();
        IC.A02(A05(1161, 19, 109));
        r5.releaseOutputBuffer(r6, r9);
        IC.A00();
        this.A0L = SystemClock.elapsedRealtime() * 1000;
        this.A0U.A06++;
        this.A05 = 0;
        A1S();
    }

    public static void A0J(MediaCodec r0, Surface r1) {
        r0.setOutputSurface(r1);
    }

    public static void A0K(MediaFormat r3, int r4) {
        r3.setFeatureEnabled(A05(1241, 17, 33), true);
        r3.setInteger(A05(859, 16, 122), r4);
    }

    private void A0L(Surface r6) throws C31519c {
        if (r6 != null) goto L7;
        if (this.A0N == null) goto L12;
        r6 = this.A0N;
        goto L7
    L12:
        DG r2 = A1E();
        if (r2 == null) goto L7;
        if (A0T(r2) == false) goto L7;
        this.A0N = DummySurface.A01(this.A0V, r2.A05);
        r6 = this.A0N;
    L7:
        if (this.A0O == r6) goto L17;
        this.A0O = r6;
        if (A0e[3].charAt(22) != 'Z') goto L11;
        A0e[5] = "451d0u4cD9rJ2w2guGtx9AsvugCig8Nc";
        int r3 = A81();
        if (r3 == 1) goto L28;
        if (r3 == 2) goto L28;
    L35:
        if (r6 != null) goto L37;
    L42:
        A07();
        if (A0e[5].charAt(18) == 't') goto L45;
        A06();
        return;
    L45:
        A0e[3] = "pSIGciD2qJewSpKsBqH446Zc9mkVUpAR";
        A06();
        return;
    L37:
        if (r6 == this.A0N) goto L42;
        A0B();
        A06();
        if (r3 != 2) goto L51;
        A0C();
        return;
    L51:
        return;
    L28:
        MediaCodec r4 = A1D();
        if (IF.A02 < 23) goto L46;
        if (r4 == null) goto L46;
        if (r6 == null) goto L46;
        if (this.A0Q == true) goto L46;
        A0J(r4, r6);
    L46:
        A1H();
        A1J();
        goto L35
    L11:
        throw new RuntimeException();
    L17:
        if (r6 == null) goto L47;
        Surface r5 = this.A0N;
        String[] r7 = A0e;
        String r1 = r7[1];
        String r0 = r7[7];
        if (r1.length() == r0.length()) goto L22;
        if (r6 == r5) goto L48;
    L21:
        A0B();
        A0A();
        return;
    L48:
        return;
    L22:
        String[] r8 = A0e;
        r8[1] = "4gXhdQ7K18codO";
        r8[7] = "dCZzuzcRJjaMd3";
        if (r6 != r5) goto L21;
        return;
    }

    public static boolean A0M() {
        if (IF.A02 <= 22) goto L5;
    L10:
        return false;
    L5:
        if (A05(948, 6, 53).equals(IF.A03) == false) goto L10;
        if (A05(545, 6, 101).equals(IF.A05) == false) goto L10;
        return true;
    }

    public static boolean A0N(long r3) {
        if (r3 >= (-30000)) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A0O(long r3) {
        if (r3 >= (-500000)) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean A0P(long r2, long r4) {
        return A0O(r2);
    }

    private final boolean A0Q(long r2, long r4) {
        return A0N(r2);
    }

    private final boolean A0R(long r4, long r6) {
        if (A0N(r4) == true) goto L5;
    L8:
        return false;
    L5:
        if (r6 <= 100000) goto L8;
        return true;
    }

    private final boolean A0S(MediaCodec r5, int r6, long r7, long r9) throws C31519c {
        int r3 = A10(r9);
        if (r3 != 0) goto L6;
        return false;
    L6:
        BC r2 = this.A0U;
        int droppedSourceBufferCount = r2.A03;
        r2.A03 = droppedSourceBufferCount + 1;
        int droppedSourceBufferCount2 = this.A04;
        A0E(droppedSourceBufferCount2 + r3);
        A1G();
        return true;
    }

    private boolean A0T(DG r3) {
        if (IF.A02 >= 23) goto L5;
    L14:
        return false;
    L5:
        if (this.A0S == true) goto L14;
        if (A0U(r3.A02) == true) goto L14;
        if (r3.A05 == true) goto L11;
    L12:
        return true;
    L11:
        if (DummySurface.A05(this.A0V) == false) goto L14;
        goto L12
    }

    private final boolean A0U(String r9) {
        byte r6 = 0;
        byte r7 = 27;
        if (IF.A02 < 27) goto L5;
    L6:
        return false;
    L5:
        if (r9.startsWith(A05(563, 10, 62)) == true) goto L6;
        monitor-enter(C3F.class);
    L390:
        th = move-exception;
        throw th;
    L10:
        if (A0c == true) goto L387;
        String r1 = IF.A03;     // Catch: Throwable -> L390
        switch(r1.hashCode()) {
            case -2144781245: goto L366;
            case -2144781185: goto L363;
            case -2144781160: goto L360;
            case -2097309513: goto L357;
            case -2022874474: goto L354;
            case -1978993182: goto L351;
            case -1978990237: goto L348;
            case -1936688988: goto L345;
            case -1936688066: goto L342;
            case -1936688065: goto L339;
            case -1931988508: goto L336;
            case -1696512866: goto L333;
            case -1680025915: goto L330;
            case -1615810839: goto L327;
            case -1554255044: goto L324;
            case -1481772737: goto L321;
            case -1481772730: goto L318;
            case -1481772729: goto L315;
            case -1320080169: goto L312;
            case -1217592143: goto L309;
            case -1180384755: goto L306;
            case -1139198265: goto L303;
            case -1052835013: goto L300;
            case -993250464: goto L297;
            case -965403638: goto L294;
            case -958336948: goto L291;
            case -879245230: goto L288;
            case -842500323: goto L285;
            case -821392978: goto L282;
            case -797483286: goto L279;
            case -794946968: goto L276;
            case -788334647: goto L273;
            case -782144577: goto L270;
            case -575125681: goto L267;
            case -521118391: goto L264;
            case -430914369: goto L261;
            case -290434366: goto L258;
            case -282781963: goto L255;
            case -277133239: goto L252;
            case -173639913: goto L249;
            case -56598463: goto L246;
            case 2126: goto L243;
            case 2564: goto L240;
            case 2715: goto L237;
            case 2719: goto L234;
            case 3483: goto L231;
            case 73405: goto L228;
            case 75739: goto L225;
            case 76779: goto L222;
            case 78669: goto L219;
            case 79305: goto L216;
            case 80618: goto L213;
            case 88274: goto L210;
            case 98846: goto L207;
            case 98848: goto L204;
            case 99329: goto L201;
            case 101481: goto L198;
            case 1513190: goto L195;
            case 1514184: goto L192;
            case 1514185: goto L189;
            case 2436959: goto L186;
            case 2463773: goto L183;
            case 2464648: goto L180;
            case 2689555: goto L177;
            case 3351335: goto L174;
            case 3386211: goto L171;
            case 41325051: goto L168;
            case 55178625: goto L165;
            case 61542055: goto L162;
            case 65355429: goto L159;
            case 66214468: goto L156;
            case 66214470: goto L153;
            case 66214473: goto L150;
            case 66215429: goto L147;
            case 66215431: goto L144;
            case 66215433: goto L141;
            case 66216390: goto L138;
            case 76402249: goto L135;
            case 76404105: goto L132;
            case 76404911: goto L129;
            case 80963634: goto L126;
            case 82882791: goto L123;
            case 102844228: goto L120;
            case 165221241: goto L117;
            case 182191441: goto L114;
            case 245388979: goto L111;
            case 287431619: goto L108;
            case 307593612: goto L105;
            case 308517133: goto L102;
            case 316215098: goto L99;
            case 316215116: goto L96;
            case 316246811: goto L93;
            case 316246818: goto L90;
            case 407160593: goto L87;
            case 507412548: goto L84;
            case 793982701: goto L81;
            case 794038622: goto L78;
            case 794040393: goto L75;
            case 835649806: goto L72;
            case 917340916: goto L69;
            case 958008161: goto L66;
            case 1060579533: goto L63;
            case 1150207623: goto L60;
            case 1176899427: goto L57;
            case 1280332038: goto L54;
            case 1306947716: goto L51;
            case 1349174697: goto L48;
            case 1522194893: goto L45;
            case 1691543273: goto L42;
            case 1709443163: goto L39;
            case 1865889110: goto L36;
            case 1906253259: goto L33;
            case 1977196784: goto L30;
            case 2029784656: goto L27;
            case 2030379515: goto L24;
            case 2047190025: goto L21;
            case 2047252157: goto L18;
            case 2048319463: goto L15;
            default: goto L368;
        };     // Catch: Throwable -> L390
    L368:
        r7 = -1;
    L370:
        switch(r7) {
            case 0: goto L372;
            case 1: goto L372;
            case 2: goto L372;
            case 3: goto L372;
            case 4: goto L372;
            case 5: goto L372;
            case 6: goto L372;
            case 7: goto L372;
            case 8: goto L372;
            case 9: goto L372;
            case 10: goto L372;
            case 11: goto L372;
            case 12: goto L372;
            case 13: goto L372;
            case 14: goto L372;
            case 15: goto L372;
            case 16: goto L372;
            case 17: goto L372;
            case 18: goto L372;
            case 19: goto L372;
            case 20: goto L372;
            case 21: goto L372;
            case 22: goto L372;
            case 23: goto L372;
            case 24: goto L372;
            case 25: goto L372;
            case 26: goto L372;
            case 27: goto L372;
            case 28: goto L372;
            case 29: goto L372;
            case 30: goto L372;
            case 31: goto L372;
            case 32: goto L372;
            case 33: goto L372;
            case 34: goto L372;
            case 35: goto L372;
            case 36: goto L372;
            case 37: goto L372;
            case 38: goto L372;
            case 39: goto L372;
            case 40: goto L372;
            case 41: goto L372;
            case 42: goto L372;
            case 43: goto L372;
            case 44: goto L372;
            case 45: goto L372;
            case 46: goto L372;
            case 47: goto L372;
            case 48: goto L372;
            case 49: goto L372;
            case 50: goto L372;
            case 51: goto L372;
            case 52: goto L372;
            case 53: goto L372;
            case 54: goto L372;
            case 55: goto L372;
            case 56: goto L372;
            case 57: goto L372;
            case 58: goto L372;
            case 59: goto L372;
            case 60: goto L372;
            case 61: goto L372;
            case 62: goto L372;
            case 63: goto L372;
            case 64: goto L372;
            case 65: goto L372;
            case 66: goto L372;
            case 67: goto L372;
            case 68: goto L372;
            case 69: goto L372;
            case 70: goto L372;
            case 71: goto L372;
            case 72: goto L372;
            case 73: goto L372;
            case 74: goto L372;
            case 75: goto L372;
            case 76: goto L372;
            case 77: goto L372;
            case 78: goto L372;
            case 79: goto L372;
            case 80: goto L372;
            case 81: goto L372;
            case 82: goto L372;
            case 83: goto L372;
            case 84: goto L372;
            case 85: goto L372;
            case 86: goto L372;
            case 87: goto L372;
            case 88: goto L372;
            case 89: goto L372;
            case 90: goto L372;
            case 91: goto L372;
            case 92: goto L372;
            case 93: goto L372;
            case 94: goto L372;
            case 95: goto L372;
            case 96: goto L372;
            case 97: goto L372;
            case 98: goto L372;
            case 99: goto L372;
            case 100: goto L372;
            case 101: goto L372;
            case 102: goto L372;
            case 103: goto L372;
            case 104: goto L372;
            case 105: goto L372;
            case 106: goto L372;
            case 107: goto L372;
            case 108: goto L372;
            case 109: goto L372;
            case 110: goto L372;
            case 111: goto L372;
            case 112: goto L372;
            case 113: goto L372;
            case 114: goto L372;
            case 115: goto L372;
            case 116: goto L372;
            case 117: goto L372;
            default: goto L373;
        };     // Catch: Throwable -> L390
    L372:
        A0b = true;     // Catch: Throwable -> L390
    L373:
        String r3 = IF.A06;     // Catch: Throwable -> L390
        switch(r3.hashCode()) {
            case 2006354: goto L380;
            case 2006367: goto L377;
            default: goto L382;
        };     // Catch: Throwable -> L390
    L382:
        r6 = -1;
    L383:
        switch(r6) {
            case 0: goto L385;
            case 1: goto L385;
            default: goto L386;
        };     // Catch: Throwable -> L390
    L385:
        A0b = true;     // Catch: Throwable -> L390
    L386:
        A0c = true;     // Catch: Throwable -> L390
        goto L387
    L377:
        if (r3.equals(A05(68, 4, 74)) == false) goto L382;
        r6 = 1;
        goto L383
    L380:
        if (r3.equals(A05(64, 4, 73)) == false) goto L382;
    L15:
        if (r1.equals(A05(467, 7, 24)) == false) goto L368;
        r7 = 50;
        goto L370
    L18:
        if (r1.equals(A05(232, 10, 55)) == false) goto L368;
        r7 = 25;
        goto L370
    L21:
        if (r1.equals(A05(222, 10, 96)) == false) goto L368;
        r7 = 24;
        goto L370
    L24:
        if (r1.equals(A05(460, 7, 112)) == false) goto L368;
        r7 = 49;
        goto L370
    L27:
        if (r1.equals(A05(453, 7, 61)) == false) goto L368;
        r7 = 48;
        goto L370
    L30:
        if (r1.equals(A05(474, 12, 103)) == false) goto L368;
        r7 = 52;
        goto L370
    L33:
        if (r1.equals(A05(589, 8, 59)) == false) goto L368;
        r7 = 79;
        goto L370
    L36:
        if (r1.equals(A05(1204, 7, 107)) == false) goto L368;
        r7 = 95;
        goto L370
    L39:
        if (r1.equals(A05(998, 14, 72)) == false) goto L368;
        r7 = 51;
        goto L370
    L42:
        if (r1.equals(A05(148, 7, 125)) == false) goto L368;
        r7 = 17;
        goto L370
    L45:
        if (r1.equals(A05(1364, 7, 33)) == false) goto L368;
        r7 = 111;
        goto L370
    L48:
        if (r1.equals(A05(977, 14, 7)) == false) goto L368;
        r7 = 46;
        goto L370
    L51:
        if (r1.equals(A05(253, 10, 95)) == false) goto L368;
    L54:
        if (r1.equals(A05(991, 7, 10)) == false) goto L368;
        r7 = 47;
        goto L370
    L57:
        if (r1.equals(A05(1018, 8, 61)) == false) goto L368;
        r7 = 54;
        goto L370
    L60:
        if (r1.equals(A05(501, 7, 17)) == false) goto L368;
        r7 = 59;
        goto L370
    L63:
        if (r1.equals(A05(1118, 8, 17)) == false) goto L368;
        r7 = 75;
        goto L370
    L66:
        if (r1.equals(A05(1026, 9, 115)) == false) goto L368;
        r7 = 55;
        goto L370
    L69:
        if (r1.equals(A05(39, 9, 41)) == false) goto L368;
        r7 = 7;
        goto L370
    L72:
        if (r1.equals(A05(1040, 7, 3)) == false) goto L368;
        r7 = 61;
        goto L370
    L75:
        if (r1.equals(A05(411, 14, 36)) == false) goto L368;
        r7 = 44;
        goto L370
    L78:
        if (r1.equals(A05(397, 14, 97)) == false) goto L368;
        r7 = 43;
        goto L370
    L81:
        if (r1.equals(A05(383, 14, 74)) == false) goto L368;
        r7 = 42;
        goto L370
    L84:
        if (r1.equals(A05(672, 8, 89)) == false) goto L368;
        r7 = 93;
        goto L370
    L87:
        if (r1.equals(A05(641, 11, 36)) == false) goto L368;
        r7 = 85;
        goto L370
    L90:
        if (r1.equals(A05(768, 8, 73)) == false) goto L368;
        r7 = 103;
        goto L370
    L93:
        if (r1.equals(A05(760, 8, 62)) == false) goto L368;
        r7 = 102;
        goto L370
    L96:
        if (r1.equals(A05(752, 8, 12)) == false) goto L368;
        r7 = 101;
        goto L370
    L99:
        if (r1.equals(A05(744, 8, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)) == false) goto L368;
        r7 = 100;
        goto L370
    L102:
        if (r1.equals(A05(56, 8, 88)) == false) goto L368;
        r7 = 9;
        goto L370
    L105:
        if (r1.equals(A05(48, 8, 88)) == false) goto L368;
        r7 = 8;
        goto L370
    L108:
        if (r1.equals(A05(964, 7, 64)) == false) goto L368;
        r7 = 45;
        goto L370
    L111:
        if (r1.equals(A05(1047, 8, 79)) == false) goto L368;
        r7 = 62;
        goto L370
    L114:
        if (r1.equals(A05(155, 9, 79)) == false) goto L368;
        r7 = 18;
        goto L370
    L117:
        if (r1.equals(A05(24, 8, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)) == false) goto L368;
        r7 = 5;
        goto L370
    L120:
        if (r1.equals(A05(1035, 5, 90)) == false) goto L368;
        r7 = 58;
        goto L370
    L123:
        if (r1.equals(A05(830, 5, 45)) == false) goto L368;
        r7 = 113;
        goto L370
    L126:
        if (r1.equals(A05(823, 5, 79)) == false) goto L368;
        r7 = 106;
        goto L370
    L129:
        if (r1.equals(A05(665, 5, 112)) == false) goto L368;
        r7 = 91;
        goto L370
    L132:
        if (r1.equals(A05(656, 5, 101)) == false) goto L368;
        r7 = 89;
        goto L370
    L135:
        if (r1.equals(A05(618, 5, 117)) == false) goto L368;
        r7 = 87;
        goto L370
    L138:
        if (r1.equals(A05(293, 5, 1)) == false) goto L368;
        r7 = 34;
        goto L370
    L141:
        if (r1.equals(A05(288, 5, 69)) == false) goto L368;
        r7 = 33;
        goto L370
    L144:
        if (r1.equals(A05(283, 5, 95)) == false) goto L368;
        r7 = 32;
        goto L370
    L147:
        if (r1.equals(A05(278, 5, 96)) == false) goto L368;
        r7 = 31;
        goto L370
    L150:
        if (r1.equals(A05(273, 5, 20)) == false) goto L368;
        r7 = 30;
        goto L370
    L153:
        if (r1.equals(A05(268, 5, 52)) == false) goto L368;
        r7 = 29;
        goto L370
    L156:
        if (r1.equals(A05(263, 5, 1)) == false) goto L368;
        r7 = 28;
        goto L370
    L159:
        if (r1.equals(A05(205, 5, 19)) == false) goto L368;
        r7 = 22;
        goto L370
    L162:
        if (r1.equals(A05(19, 5, 116)) == false) goto L368;
        r7 = 4;
        goto L370
    L165:
        if (r1.equals(A05(92, 11, 72)) == false) goto L368;
        r7 = 11;
        goto L370
    L168:
        if (r1.equals(A05(511, 8, 42)) == false) goto L368;
        r7 = Utf8.REPLACEMENT_BYTE;
        goto L370
    L171:
        if (r1.equals(A05(1114, 4, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)) == false) goto L368;
        r7 = 72;
        goto L370
    L174:
        if (r1.equals(A05(1090, 4, 89)) == false) goto L368;
        r7 = 65;
        goto L370
    L177:
        if (r1.equals(A05(835, 4, 13)) == false) goto L368;
        r7 = 114;
        goto L370
    L180:
        if (r1.equals(A05(661, 4, 60)) == false) goto L368;
        r7 = 90;
        goto L370
    L183:
        if (r1.equals(A05(652, 4, 11)) == false) goto L368;
        r7 = 88;
        goto L370
    L186:
        if (r1.equals(A05(582, 4, 32)) == false) goto L368;
        r7 = 73;
        goto L370
    L189:
        if (r1.equals(A05(8, 4, 24)) == false) goto L368;
        r7 = 2;
        goto L370
    L192:
        if (r1.equals(A05(4, 4, 53)) == false) goto L368;
        r7 = 1;
        goto L370
    L195:
        if (r1.equals(A05(0, 4, 98)) == false) goto L368;
        r7 = 0;
        goto L370
    L198:
        if (r1.equals(A05(945, 3, 84)) == false) goto L368;
        r7 = 35;
        goto L370
    L201:
        if (r1.equals(A05(927, 3, 35)) == false) goto L368;
        r7 = 21;
        goto L370
    L204:
        if (r1.equals(A05(924, 3, 0)) == false) goto L368;
        r7 = 20;
        goto L370
    L207:
        if (r1.equals(A05(921, 3, 93)) == false) goto L368;
        r7 = 19;
        goto L370
    L210:
        if (r1.equals(A05(852, 3, 13)) == false) goto L368;
        r7 = 117;
        goto L370
    L213:
        if (r1.equals(A05(680, 3, 17)) == false) goto L368;
        r7 = 94;
        goto L370
    L216:
        if (r1.equals(A05(615, 3, 76)) == false) goto L368;
        r7 = 86;
        goto L370
    L219:
        if (r1.equals(A05(586, 3, LocationRequest.PRIORITY_NO_POWER)) == false) goto L368;
        r7 = 74;
        goto L370
    L222:
        if (r1.equals(A05(519, 3, 88)) == false) goto L368;
        r7 = 66;
        goto L370
    L225:
        if (r1.equals(A05(508, 3, 28)) == false) goto L368;
        r7 = 60;
        goto L370
    L228:
        if (r1.equals(A05(486, 3, 19)) == false) goto L368;
        r7 = 56;
        goto L370
    L231:
        if (r1.equals(A05(1088, 2, 2)) == false) goto L368;
        r7 = 64;
        goto L370
    L234:
        if (r1.equals(A05(828, 2, 56)) == false) goto L368;
        r7 = 107;
        goto L370
    L237:
        if (r1.equals(A05(821, 2, 76)) == false) goto L368;
        r7 = 105;
        goto L370
    L240:
        if (r1.equals(A05(670, 2, 127)) == false) goto L368;
        r7 = 92;
        goto L370
    L243:
        if (r1.equals(A05(136, 2, 41)) == false) goto L368;
        r7 = 14;
        goto L370
    L246:
        if (r1.equals(A05(1371, 8, 93)) == false) goto L368;
        r7 = 112;
        goto L370
    L249:
        if (r1.equals(A05(210, 12, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)) == false) goto L368;
        r7 = 23;
        goto L370
    L252:
        if (r1.equals(A05(845, 7, 85)) == false) goto L368;
        r7 = 116;
        goto L370
    L255:
        if (r1.equals(A05(103, 8, 18)) == false) goto L368;
        r7 = 12;
        goto L370
    L258:
        if (r1.equals(A05(1226, 9, 106)) == false) goto L368;
        r7 = 99;
        goto L370
    L261:
        if (r1.equals(A05(631, 10, 81)) == false) goto L368;
        r7 = 84;
        goto L370
    L264:
        if (r1.equals(A05(327, 14, 54)) == false) goto L368;
        r7 = 38;
        goto L370
    L267:
        if (r1.equals(A05(425, 14, 18)) == false) goto L368;
        r7 = 36;
        goto L370
    L270:
        if (r1.equals(A05(573, 9, 58)) == false) goto L368;
        r7 = 71;
        goto L370
    L273:
        if (r1.equals(A05(1353, 6, 64)) == false) goto L368;
        r7 = 110;
        goto L370
    L276:
        if (r1.equals(A05(1347, 6, 79)) == false) goto L368;
        r7 = 109;
        goto L370
    L279:
        if (r1.equals(A05(726, 9, 17)) == false) goto L368;
        r7 = 97;
        goto L370
    L282:
        if (r1.equals(A05(32, 7, 84)) == false) goto L368;
        r7 = 6;
        goto L370
    L285:
        if (r1.equals(A05(1104, 10, 37)) == false) goto L368;
        r7 = 68;
        goto L370
    L288:
        if (r1.equals(A05(1235, 6, 103)) == false) goto L368;
        r7 = 104;
        goto L370
    L291:
        if (r1.equals(A05(242, 11, 48)) == false) goto L368;
        r7 = 26;
        goto L370
    L294:
        if (r1.equals(A05(1196, 8, 91)) == false) goto L368;
        r7 = 98;
        goto L370
    L297:
        if (r1.equals(A05(12, 7, 30)) == false) goto L368;
        r7 = 3;
        goto L370
    L300:
        if (r1.equals(A05(1098, 6, 87)) == false) goto L368;
        r7 = 67;
        goto L370
    L303:
        if (r1.equals(A05(735, 9, 78)) == false) goto L368;
        r7 = 96;
        goto L370
    L306:
        if (r1.equals(A05(1012, 6, 100)) == false) goto L368;
        r7 = 53;
        goto L370
    L309:
        if (r1.equals(A05(125, 11, 38)) == false) goto L368;
        r7 = 13;
        goto L370
    L312:
        if (r1.equals(A05(439, 14, 85)) == false) goto L368;
        r7 = 37;
        goto L370
    L315:
        if (r1.equals(A05(1144, 9, 89)) == false) goto L368;
        r7 = 78;
        goto L370
    L318:
        if (r1.equals(A05(1135, 9, 115)) == false) goto L368;
        r7 = 77;
        goto L370
    L321:
        if (r1.equals(A05(1126, 9, 27)) == false) goto L368;
        r7 = 76;
        goto L370
    L324:
        if (r1.equals(A05(1258, 9, 50)) == false) goto L368;
        r7 = 108;
        goto L370
    L327:
        if (r1.equals(A05(623, 8, 25)) == false) goto L368;
        r7 = 83;
        goto L370
    L330:
        if (r1.equals(A05(198, 7, 114)) == false) goto L368;
        r7 = 15;
        goto L370
    L333:
        if (r1.equals(A05(839, 6, 26)) == false) goto L368;
        r7 = 115;
        goto L370
    L336:
        if (r1.equals(A05(82, 10, 0)) == false) goto L368;
        r7 = 10;
        goto L370
    L339:
        if (r1.equals(A05(609, 6, 62)) == false) goto L368;
        r7 = 82;
        goto L370
    L342:
        if (r1.equals(A05(603, 6, 35)) == false) goto L368;
        r7 = 81;
        goto L370
    L345:
        if (r1.equals(A05(597, 6, 42)) == false) goto L368;
        r7 = 80;
        goto L370
    L348:
        if (r1.equals(A05(557, 6, 100)) == false) goto L368;
        r7 = 70;
        goto L370
    L351:
        if (r1.equals(A05(551, 6, 9)) == false) goto L368;
        r7 = 69;
        goto L370
    L354:
        if (r1.equals(A05(138, 10, 45)) == false) goto L368;
        r7 = 16;
        goto L370
    L357:
        if (r1.equals(A05(489, 6, 90)) == false) goto L368;
        r7 = 57;
        goto L370
    L360:
        if (r1.equals(A05(369, 14, 8)) == false) goto L368;
        r7 = 41;
        goto L370
    L363:
        if (r1.equals(A05(355, 14, 63)) == false) goto L368;
        r7 = 40;
        goto L370
    L366:
        if (r1.equals(A05(341, 14, 52)) == false) goto L368;
        r7 = 39;
    L387:
        monitor-exit(C3F.class);     // Catch: Throwable -> L390
        return A0b;
    }

    public static boolean A0V(boolean r2, Format r3, Format r4) {
        if (r3.A0O.equals(r4.A0O) == true) goto L5;
    L15:
        return false;
    L5:
        if (r3.A0B != r4.A0B) goto L15;
        if (r2 == true) goto L12;
        if (r3.A0F != r4.A0F) goto L15;
        if (r3.A08 != r4.A08) goto L15;
    L12:
        if (IF.A0g(r3.A0J, r4.A0J) == false) goto L15;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.EM
    public final void A13() {
        super.A13();
        this.A09 = 0;
        this.A0H = SystemClock.elapsedRealtime();
        this.A0L = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.EM
    public final void A14() {
        this.A0J = -9223372036854775807L;
        A08();
        super.A14();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.EM
    public final void A15() {
        this.A08 = -1;
        this.A06 = -1;
        this.A01 = -1.0f;
        this.A02 = -1.0f;
        this.A0M = -9223372036854775807L;
        this.A0K = -9223372036854775807L;
        this.A0A = 0;
        A07();
        A06();
        this.A0W.A08();
        this.A00 = null;
        this.A0S = false;
        super.A15();     // Catch: Throwable -> L6
        this.A0U.A00();
        this.A0X.A05(this.A0U);
        return;
    L6:
        th = move-exception;
        this.A0U.A00();
        this.A0X.A05(this.A0U);
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.EM
    public final void A16(long r6, boolean r8) throws C31519c {
        super.A16(r6, r8);
        A06();
        this.A0I = -9223372036854775807L;
        this.A05 = 0;
        this.A0K = -9223372036854775807L;
        int r0 = this.A0A;
        if (r0 == 0) goto L5;
        this.A0M = this.A0Z[r0 - 1];
        this.A0A = 0;
    L5:
        if (r8 == false) goto L8;
        A0C();
        return;
    L8:
        this.A0J = -9223372036854775807L;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.EM
    public final void A17(boolean r3) throws C31519c {
        super.A17(r3);
        int r0 = A12().A00;
        this.A0G = r0;
        if (r0 == 0) goto L7;
        boolean r1 = true;
    L5:
        this.A0S = r1;
        this.A0X.A06(this.A0U);
        this.A0W.A09();
        return;
    L7:
        r1 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public final void A18(Format[] r6, long r7) throws C31519c {
        if (this.A0M != (-9223372036854775807L)) goto L7;
        this.A0M = r7;
    L5:
        super.A18(r6, r7);
        return;
    L7:
        int r1 = this.A0A;
        if (r1 != this.A0Z.length) goto L11;
        Log.w(A05(522, 23, 33), A05(776, 45, 2) + this.A0Z[this.A0A - 1]);
    L10:
        long[] r2 = this.A0Z;
        int r3 = this.A0A;
        r2[r3 - 1] = r7;
        this.A0a[r3 - 1] = this.A0K;
        goto L5
    L11:
        int r4 = r1 + 1;
        String[] r5 = A0e;
        if (r5[1].length() != r5[7].length()) goto L14;
        A0e[4] = "ShVF99lXvOUYr05H2Tvsc9mrs3vvqIZt";
        this.A0A = r4;
        goto L10
    L14:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final int A1B(MediaCodec r3, DG r4, Format r5, Format r6) {
        if (A0V(r4.A03, r5, r6) == true) goto L5;
        return 0;
    L5:
        if (r6.A0F <= this.A0P.A02) goto L7;
        return 0;
    L7:
        if (r6.A08 <= this.A0P.A00) goto L9;
        return 0;
    L9:
        if (A00(r4, r6) <= this.A0P.A01) goto L11;
        return 0;
    L11:
        if (r5.A0K(r6) == false) goto L14;
        return 1;
    L14:
        return 3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final int A1C(DM r10, InterfaceC3202Bc<FrameworkMediaCrypto> r11, Format r12) throws DP {
        String r8 = r12.A0O;
        int r4 = 0;
        if (AbstractC3354Hs.A0B(r8) == true) goto L5;
        return 0;
    L5:
        boolean r6 = false;
        DrmInitData r2 = r12.A0H;
        if (r2 == null) goto L11;
        int r1 = 0;
    L9:
        if (r1 >= r2.A01) goto L11;
        r6 = r6 | r2.A01(r1).A03;
        r1 = r1 + 1;
    L11:
        DG r3 = r10.A6m(r8, r6);
        boolean r7 = true;
        if (r3 != null) goto L23;
        if (r6 == false) goto L19;
        DG r5 = r10.A6m(r8, false);
        if (A0e[4].charAt(25) == 'e') goto L21;
        A0e[4] = "FpKuVec84vIeJrb9OhgIMf2bfNz9gMiE";
        if (r5 == null) goto L19;
        return 2;
    L21:
        throw new RuntimeException();
    L19:
        return 1;
    L23:
        if (EM.A0y(r11, r2) == true) goto L25;
        return 2;
    L25:
        String mimeType = r12.A0K;
        boolean r9 = r3.A0I(mimeType);
        if (r9 == false) goto L35;
        if (r12.A0F <= 0) goto L35;
        if (r12.A08 <= 0) goto L35;
        if (IF.A02 < 21) goto L46;
        r9 = r3.A0H(r12.A0F, r12.A08, r12.A01);
        goto L35
    L46:
        int r13 = r12.A0F * r12.A08;
        if (A0e[3].charAt(22) == 'Z') goto L53;
        A0e[5] = "UMjIK9RMnUz7WxxIT7tVkIDt0MZGN20Y";
        if (r13 > DR.A00()) goto L56;
    L50:
        r9 = r7;
        if (r9 == true) goto L35;
        StringBuilder r14 = new StringBuilder();
        String mimeType2 = A05(298, 29, 6);
        StringBuilder r15 = r14.append(mimeType2).append(r12.A0F);
        String mimeType3 = A05(1379, 1, 98);
        StringBuilder r16 = r15.append(mimeType3).append(r12.A08);
        String mimeType4 = A05(856, 3, 89);
        StringBuilder r17 = r16.append(mimeType4);
        String mimeType5 = IF.A04;
        StringBuilder r18 = r17.append(mimeType5);
        String mimeType6 = A05(855, 1, 29);
        r18.append(mimeType6).toString();
    L56:
        r7 = false;
        goto L50
    L53:
        A0e[6] = "1pvxbUpXZPSG1GOfk2zj";
        if (r13 > DR.A00()) goto L56;
    L35:
        if (r3.A03 == false) goto L45;
        int r19 = 16;
    L38:
        if (r3.A06 == false) goto L40;
        r4 = 32;
    L40:
        if (r9 == false) goto L44;
        int r0 = 4;
    L43:
        return (r19 | r4) | r0;
    L44:
        r0 = 3;
        goto L43
    L45:
        r19 = 8;
        goto L38
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1G() throws C31519c {
        super.A1G();
        this.A04 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1H() {
        super.A1H();     // Catch: Throwable -> L15
        this.A04 = 0;
        Surface r5 = this.A0N;
        if (r5 == null) goto L25;
        Surface r4 = this.A0O;
        String[] r2 = A0e;
        String r1 = r2[1];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L9;
        A0e[5] = "XHzJ2HWKwUKgXdkRP5t1s0JJnuLP0pfM";
        if (r4 != r5) goto L13;
        this.A0O = null;
    L13:
        r5.release();
        this.A0N = null;
        return;
    L9:
        throw new RuntimeException();
    L25:
        return;
    L15:
        th = move-exception;
        this.A04 = 0;
        if (this.A0N == null) goto L22;
        Surface r3 = this.A0O;
        Surface r6 = this.A0N;
        if (r3 != r6) goto L21;
        this.A0O = null;
    L21:
        r6.release();
        this.A0N = null;
    L22:
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1K(long r8) {
        this.A04--;
    L3:
        int r5 = this.A0A;
        if (r5 == 0) goto L12;
        long r0 = this.A0a[0];
        if (A0e[4].charAt(25) == 'e') goto L11;
        A0e[6] = "welnO5ckQSDvaPJP3GxM6gJ3";
        if (r8 < r0) goto L16;
        long[] r2 = this.A0Z;
        this.A0M = r2[0];
        int r1 = r5 - 1;
        this.A0A = r1;
        System.arraycopy(r2, 1, r2, 0, r1);
        long[] r3 = this.A0a;
        System.arraycopy(r3, 1, r3, 0, this.A0A);
        goto L3
    L16:
        return;
    L11:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1L(MediaCodec r9, MediaFormat r10) {
        String r7 = A05(903, 10, 26);
        boolean r3 = r10.containsKey(r7);
        String r5 = A05(913, 8, 101);
        String r6 = A05(883, 11, 39);
        String r2 = A05(894, 9, 49);
        if (r3 == true) goto L5;
    L33:
        boolean r4 = false;
    L11:
        if (r4 == false) goto L32;
        int r1 = (r10.getInteger(r7) - r10.getInteger(r2)) + 1;
    L13:
        this.A08 = r1;
        if (r4 == false) goto L31;
        int r8 = (r10.getInteger(r6) - r10.getInteger(r5)) + 1;
    L16:
        this.A06 = r8;
        this.A01 = this.A02;
        if (IF.A02 < 21) goto L27;
        int r11 = this.A0B;
        if (r11 != 90) goto L21;
    L24:
        int r12 = this.A08;
        int rotatedHeight = this.A06;
        this.A08 = rotatedHeight;
        this.A06 = r12;
        this.A01 = 1.0f / this.A01;
    L25:
        int rotatedHeight2 = this.A0F;
        r9.setVideoScalingMode(rotatedHeight2);
        return;
    L21:
        if (A0e[6].length() == 11) goto L35;
        A0e[4] = "tMLsScMJVvSfEldK2kkn5FelCETUa7Eh";
        if (r11 != 270) goto L25;
    L35:
        throw new RuntimeException();
    L27:
        int r13 = this.A0B;
        if (A0e[4].charAt(25) == 'e') goto L30;
        A0e[5] = "YnEjoYuo9QDNkry4zztMBrHkotN6qawB";
        this.A07 = r13;
        goto L25
    L30:
        this.A07 = r13;
        goto L25
    L31:
        r8 = r10.getInteger(A05(971, 6, 26));
        goto L16
    L32:
        r1 = r10.getInteger(A05(1359, 5, 19));
        goto L13
    L5:
        if (r10.containsKey(r2) == false) goto L33;
        if (r10.containsKey(r6) == false) goto L33;
        if (r10.containsKey(r5) == false) goto L33;
        r4 = true;
        goto L11
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1M(Format r2) throws C31519c {
        super.A1M(r2);
        this.A0X.A04(r2);
        this.A02 = r2.A02;
        this.A0B = r2.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1N(C3758Xr r5) {
        this.A04++;
        this.A0K = Math.max(r5.A00, this.A0K);
        if (IF.A02 < 23) goto L5;
        return;
    L5:
        if (this.A0S == false) goto L9;
        A1S();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1O(DG r4, MediaCodec r5, Format r6, MediaCrypto r7) throws DP {
        IP r2 = A04(r4, r6, A1A());
        this.A0P = r2;
        MediaFormat r3 = A03(r6, r2, this.A0Y, this.A0G);
        if (this.A0O != null) goto L8;
        AbstractC3336Ha.A04(A0T(r4));
        if (this.A0N != null) goto L7;
        this.A0N = DummySurface.A01(this.A0V, r4.A05);
    L7:
        this.A0O = this.A0N;
    L8:
        r5.configure(r3, this.A0O, r7, 0);
        if (IF.A02 >= 23) goto L11;
        return;
    L11:
        if (this.A0S == false) goto L15;
        this.A00 = new IQ(this, r5, null);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1P(String r7, long r8, long r10) {
        this.A0X.A07(r7, r8, r10);
        this.A0Q = A0U(r7);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final boolean A1Q(long unadjustedFrameReleaseTimeNs, long r34, MediaCodec r36, ByteBuffer r37, int r38, int r39, long r40, boolean r42) throws C31519c {
        if (this.A0I != (-9223372036854775807L)) goto L5;
        this.A0I = unadjustedFrameReleaseTimeNs;
    L5:
        long earlyUs = r40 - this.A0M;
        if (r42 == false) goto L9;
        A0H(r36, r38, earlyUs);
        return true;
    L9:
        long r8 = r40 - unadjustedFrameReleaseTimeNs;
        if (this.A0O == this.A0N) goto L12;
        long r19 = SystemClock.elapsedRealtime() * 1000;
        if (A81() != 2) goto L28;
        boolean isStarted = true;
    L20:
        if (this.A0R == false) goto L24;
        if (isStarted == false) goto L35;
        long presentationTimeUs = this.A0L;
        if (A0R(r8, r19 - presentationTimeUs) == true) goto L24;
    L35:
        if (isStarted == true) goto L37;
    L38:
        return false;
    L37:
        if (unadjustedFrameReleaseTimeNs == this.A0I) goto L38;
        long r15 = System.nanoTime();
        long r0 = r15 + ((r8 - (r19 - r34)) * 1000);
        long r29 = this.A0W.A07(r40, r0);
        long r1 = (r29 - r15) / 1000;
        if (A0P(r1, r34) == false) goto L49;
        boolean r9 = A0S(r36, r38, earlyUs, unadjustedFrameReleaseTimeNs);
        if (A0e[6].length() == 11) goto L46;
        A0e[6] = "4";
        if (r9 == false) goto L49;
    L45:
        return false;
    L46:
        if (r9 == true) goto L45;
    L49:
        if (A0Q(r1, r34) == false) goto L53;
        A0F(r36, r38, earlyUs);
        return true;
    L53:
        if (IF.A02 < 21) goto L59;
        if (r1 >= 50000) goto L68;
        A0I(r36, r38, earlyUs, r29);
        return true;
    L68:
        return false;
    L59:
        if (r1 >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L68;
        if (r1 > 11000) goto L69;
    L66:
        A0G(r36, r38, earlyUs);
        return true;
    L69:
        Thread.sleep((r1 - 10000) / 1000);     // Catch: InterruptedException -> L64
    L64:
        Thread.currentThread().interrupt();
        return false;
    L24:
        int r5 = IF.A02;
        if (A0e[3].charAt(22) != 'Z') goto L27;
        A0e[6] = "Ps";
        if (r5 < 21) goto L34;
        A0I(r36, r38, earlyUs, System.nanoTime());
        return true;
    L34:
        A0G(r36, r38, earlyUs);
        return true;
    L27:
        throw new RuntimeException();
    L28:
        isStarted = false;
        goto L20
    L12:
        if (A0N(r8) == false) goto L15;
        A0H(r36, r38, earlyUs);
        return true;
    L15:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final boolean A1R(DG r2) {
        if (this.A0O == null) goto L5;
    L6:
        return true;
    L5:
        if (A0T(r2) == true) goto L6;
        return false;
    }

    public final void A1S() {
        if (this.A0R == true) goto L6;
        this.A0R = true;
        this.A0X.A03(this.A0O);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.EM, com.facebook.ads.redexgen.X.A7
    public final void A8V(int r6, Object r7) throws C31519c {
        if (r6 != 1) goto L7;
        A0L((Surface) r7);
        return;
    L7:
        if (r6 != 4) goto L13;
        this.A0F = ((Integer) r7).intValue();
        MediaCodec r4 = A1D();
        if (r4 == null) goto L16;
        int r3 = this.A0F;
        if (A0e[6].length() == 11) goto L15;
        A0e[4] = "ynW9njiEKJeSgaNYH6SlaayD7qz19oDR";
        r4.setVideoScalingMode(r3);
        return;
    L15:
        throw new RuntimeException();
    L16:
        return;
    L13:
        super.A8V(r6, r7);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.Y5
    public final boolean A9C() {
        if (super.A9C() == false) goto L21;
        if (this.A0R == true) goto L16;
        Surface r1 = this.A0N;
        if (r1 != null) goto L9;
    L10:
        MediaCodec r5 = A1D();
        if (A0e[6].length() == 11) goto L19;
        A0e[6] = "3hQTJaHLIy4JZfUSwiFMMfqMh";
        if (r5 == null) goto L16;
        if (this.A0S == false) goto L21;
    L19:
        throw new RuntimeException();
    L9:
        if (this.A0O != r1) goto L10;
    L16:
        this.A0J = -9223372036854775807L;
        return true;
    L21:
        if (this.A0J != (-9223372036854775807L)) goto L24;
        return false;
    L24:
        if (SystemClock.elapsedRealtime() >= this.A0J) goto L26;
        return true;
    L26:
        this.A0J = -9223372036854775807L;
        return false;
    }
}
