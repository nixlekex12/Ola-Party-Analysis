package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import com.applovin.mediation.MaxErrorCodes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.ColorInfo;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.CrashConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CE {
    public static byte[] A0h;
    public static String[] A0i;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public long A0S;
    public long A0T;
    public DrmInitData A0U;
    public C3 A0V;
    public C4 A0W;
    public CF A0X;
    public String A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public byte[] A0d;
    public byte[] A0e;
    public byte[] A0f;
    public String A0g;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<String, List<byte[]>> A00(C3361Hz r7) throws C31699v {
        r7.A0Z(16);     // Catch: ArrayIndexOutOfBoundsException -> L27
        long r5 = r7.A0K();     // Catch: ArrayIndexOutOfBoundsException -> L27
        if (r5 != 1482049860) goto L8;
        return new Pair(A01(881, 10, 51), null);
    L8:
        if (r5 != 826496599) goto L25;
        int r3 = r7.A06() + 20;     // Catch: ArrayIndexOutOfBoundsException -> L27
        byte[] r2 = r7.A00;     // Catch: ArrayIndexOutOfBoundsException -> L27
    L11:
        if (r3 >= (r2.length - 4)) goto L24;
        if (r2[r3] != 0) goto L21;
        if (r2[r3 + 1] != 0) goto L21;
        if (r2[r3 + 2] != 1) goto L21;
        if (r2[r3 + 3] != 15) goto L21;
        return new Pair(A01(934, 10, 127), Collections.singletonList(Arrays.copyOfRange(r2, r3, r2.length)));
    L21:
        r3 = r3 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L27
        goto L11
    L24:
        throw new C31699v(A01(238, 45, 91));     // Catch: ArrayIndexOutOfBoundsException -> L27
    L25:
        Log.w(A01(283, 17, 0), A01(419, 51, 45));
        return new Pair(A01(944, 15, 101), null);
    L28:
        throw new C31699v(A01(137, 33, 14));
    }

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0h, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A0i;
        String r1 = r2[2];
        String r0 = r2[1];
        if (r1.length() == r0.length()) goto L11;
        A0i[5] = "YLAPK4AntFjLAXIjsqe57SorlZ7T8mVd";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 8);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A04() {
        A0h = new byte[]{40, 38, 85, 99, 114, 114, 111, 104, 97, 38, 107, 111, 107, 99, 82, 127, 118, 99, 38, 114, 105, 38, 17, 15, 17, 17, 19, 64, 94, 64, 66, 50, 103, 121, 98, 114, 117, 82, 76, 87, 71, 64, 60, 86, 75, 67, 65, 86, 64, 64, 56, 38, 61, 45, 42, 86, 53, 54, 42, 42, 53, 60, 42, 42, 18, 12, 22, 18, 16, 96, 125, 99, 122, 112, 125, 127, 59, 37, 55, 42, Utf8.REPLACEMENT_BYTE, 61, 85, 54, 72, 23, 9, 27, 6, 19, 17, 121, 26, 101, 67, 93, 79, 81, 45, 67, 65, 79, 101, 123, 107, 116, 113, 119, 83, 77, 66, 81, 95, 61, 91, 92, 70, 61, 94, 91, 70, 75, 85, 94, 88, 95, 79, 66, 78, 17, 15, 6, 31, 2, 18, 25, 3, 67, 116, 116, 105, 116, 38, 118, 103, 116, 117, 111, 104, 97, 38, 64, 105, 115, 116, 69, 69, 38, 118, 116, 111, 112, 103, 114, 99, 38, 98, 103, 114, 103, 93, 106, 106, 119, 106, 56, 104, 121, 106, 107, 113, 118, 127, 56, 85, 75, 55, 89, 91, 85, 56, 123, 119, 124, 125, 123, 56, 104, 106, 113, 110, 121, 108, 125, 117, 66, 66, 95, 66, 16, 64, 81, 66, 67, 89, 94, 87, 16, 70, 95, 66, 82, 89, 67, 16, 83, 95, 84, 85, 83, 16, 64, 66, 89, 70, 81, 68, 85, 21, 50, 58, Utf8.REPLACEMENT_BYTE, 54, 55, 115, 39, 60, 115, 53, 58, 61, 55, 115, 21, 60, 38, 33, 16, 16, 115, 5, 16, 98, 115, 58, 61, 58, 39, 58, 50, Utf8.REPLACEMENT_BYTE, 58, 41, 50, 39, 58, 60, 61, 115, 55, 50, 39, 50, 69, 105, 124, 122, 103, 123, 99, 105, 77, 112, 124, 122, 105, 107, 124, 103, 122, 0, 33, 32, 99, 30, 13, 3, 110, 3, 29, 97, 15, 13, 3, 110, 39, 61, 110, 59, 32, 61, 59, 62, 62, 33, 60, 58, 43, 42, 96, 110, 29, 43, 58, 58, 39, 32, 41, 110, 35, 39, 35, 43, 26, 55, 62, 43, 110, 58, 33, 110, 126, 114, 105, 123, 111, 126, 120, 111, 46, 34, 53, 57, 48, 43, 82, 45, 58, 46, 82, 94, 85, 68, 89, 85, 46, 64, 82, 82, 48, 60, 55, 38, 59, 55, 76, 54, 55, 37, 91, 18, 30, 23, 14, 3, 18, 20, 3, 53, 14, 5, 24, 16, 5, 3, 20, 5, 4, 64, 45, 41, 45, 37, 64, 20, 25, 16, 5, 78, 112, 75, 78, 75, 74, 82, 75, 5, 99, 74, 80, 87, 102, 102, 11, 5, 118, 64, 81, 81, 76, 75, 66, 5, 72, 76, 72, 64, 113, 92, 85, 64, 5, 81, 74, 5, 83, 76, 65, 64, 74, 10, 93, 8, 80, 75, 78, 75, 74, 82, 75, 19, 40, 52, 35, 37, 41, 33, 40, 47, 60, 35, 34, 102, 37, 41, 34, 35, 37, 102, 47, 34, 35, 40, 50, 47, 32, 47, 35, 52, 104, 120, 67, 94, 88, 93, 93, 66, 95, 89, 72, 73, 13, 125, 110, 96, 13, 79, 68, 89, 13, 73, 72, 93, 89, 69, 23, 13, 34, 43, 57, 36, 49, 51, 70, 60, 53, 39, 58, 47, 45, 94, 69, 35, 57, 37, 69, 43, 58, 47, 38, 52, 41, 60, 62, 77, 86, 48, 42, 54, 86, 56, 42, 41, 116, 125, 111, 114, 103, 101, 22, 13, 107, 113, 109, 13, 99, 116, 97, 102, 111, 125, 96, 117, 119, 4, 31, 121, 99, 127, 31, 99, 96, 108, 101, 119, 106, 127, 125, 114, 21, 115, 105, 117, 21, 114, 127, 108, 121, 123, 114, 96, 126, 2, 123, 107, 122, 2, 107, 98, 120, 127, 110, 110, 94, 87, 92, 64, 77, 71, 90, 73, 14, 7, 14, 8, 96, 109, 100, 109, 107, 2, 89, 72, 72, 84, 81, 91, 89, 76, 81, 87, 86, 23, 92, 78, 90, 75, 77, 90, 75, 124, 109, 109, 113, 116, 126, 124, 105, 116, 114, 115, 50, 109, 122, 110, 31, 14, 14, 18, 23, 29, 31, 10, 23, 17, 16, 81, 8, 17, 28, 13, 11, 28, 16, 1, 1, 29, 24, 18, 16, 5, 24, 30, 31, 94, 9, 92, 2, 4, 19, 3, 24, 1, 115, 103, 118, 123, 125, 61, 115, 113, 33, 23, 3, 18, 31, 25, 89, 19, 23, 21, 69, 83, 71, 86, 91, 93, 29, 84, 94, 83, 81, 118, 98, 115, 126, 120, 56, 122, 103, 35, 118, 58, 123, 118, 99, 122, 18, 6, 23, 26, 28, 92, 30, 3, 22, 20, 70, 82, 67, 78, 72, 8, 74, 87, 66, 64, 10, 107, 21, 68, 80, 65, 76, 74, 10, 74, 85, 80, 86, 37, 49, 32, 45, 43, 107, 54, 37, 51, 34, 54, 39, 42, 44, 108, 55, 49, 54, 38, 110, 43, 39, 3, 23, 6, 11, 13, 77, 20, 12, 6, 76, 6, 22, 17, 123, 111, 126, 115, 117, 53, 108, 116, 126, 52, 126, 110, 105, 52, 114, 126, 120, 108, 125, 112, 118, 54, 111, 118, 107, 123, 112, 106, 101, 113, 96, 109, 107, 43, 124, 41, 113, 106, 111, 106, 107, 115, 106, 5, 14, 7, 125, 108, 113, 125, 38, 113, 36, 122, 122, 104, 77, 82, 95, 94, 84, 20, 8, 92, 75, 75, 22, 9, 4, 5, 15, 79, 1, 22, 3, 121, 102, 107, 106, 96, 32, 103, 106, 121, 108, 104, 119, 122, 123, 113, 49, 115, 110, 42, 104, 51, 123, 109, 103, 120, 117, 116, 126, 62, 124, 97, 116, 118, 35, 1, 30, 19, 18, 24, 88, 0, 1, 20, 70, 27, 4, 9, 8, 2, 66, 21, 64, 24, 3, 6, 3, 2, 26, 3, 69, 90, 87, 86, 92, 28, 75, 30, 69, 93, 87, 29, 92, 93, 1, 29, 69, 67, 11, 109, 114, 127, 126, 116, 52, 99, 54, 109, 117, 127, 53, 116, 117, 41, 53, 109, 107, 34};
    }

    static {
        A0i = new String[]{"IyltKROI0dONAvxCzSFxMMbap986o", "mujPYAYhkPmTBtOccd1mpeNR", "0Po3ACznS97z3RfgrsPeIGcIu3WtX", "Uu0n9DuNw1LDS1xbXky22YF4xgkhplY6", "LMa7o3DPVrMB0USQzYMxMUIDtj36p7Zv", "YQocGDdhEprGCVrh1x2f0Ac7ybbPw1BN", "b3mlxzrKdW1g7zcxBPM3qbO1DSwndDSh", "Ser"};
        A04();
    }

    public CE() {
        this.A0R = -1;
        this.A0J = -1;
        this.A0I = -1;
        this.A0G = -1;
        this.A0H = 0;
        this.A0e = null;
        this.A0P = -1;
        this.A0b = false;
        this.A0D = -1;
        this.A0E = -1;
        this.A0C = -1;
        this.A0K = 1000;
        this.A0L = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.A06 = -1.0f;
        this.A07 = -1.0f;
        this.A04 = -1.0f;
        this.A05 = -1.0f;
        this.A02 = -1.0f;
        this.A03 = -1.0f;
        this.A08 = -1.0f;
        this.A09 = -1.0f;
        this.A00 = -1.0f;
        this.A01 = -1.0f;
        this.A0B = 1;
        this.A0A = -1;
        this.A0O = JosStatusCodes.RTN_CODE_COMMON_ERROR;
        this.A0S = 0;
        this.A0T = 0;
        this.A0Z = true;
        this.A0g = A01(868, 3, LocationRequest.PRIORITY_LOW_POWER);
    }

    public /* synthetic */ CE(XZ r1) {
        this();
    }

    public static /* synthetic */ String A02(CE r0, String r1) {
        r0.A0g = r1;
        return r1;
    }

    public static List<byte[]> A03(byte[] r10) throws C31699v {
        String r3 = A01(MaxErrorCodes.NO_FILL, 34, 56);
        if (r10[0] != 2) goto L33;
        int r1 = 1;
        int r8 = 0;
    L7:
        if (r10[r1] != (-1)) goto L9;
        r8 = r8 + 255;     // Catch: ArrayIndexOutOfBoundsException -> L34
        r1 = r1 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L34
        goto L7
    L9:
        int r9 = r1 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L34
        int r11 = r8 + r10[r1];
        if (A0i[5].charAt(0) != 'Y') goto L13;
        A0i[6] = "t9W1bu55HCX38CTD9AnwpVMfQcluPXu3";
        int r7 = 0;
    L16:
        if (r10[r9] != (-1)) goto L18;
        r7 = r7 + 255;     // Catch: ArrayIndexOutOfBoundsException -> L34
        r9 = r9 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L34
        goto L16
    L18:
        int offset = r9 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L34
        int r12 = r7 + r10[r9];     // Catch: ArrayIndexOutOfBoundsException -> L34
        if (r10[offset] != 1) goto L31;
        byte[] r2 = new byte[r11];     // Catch: ArrayIndexOutOfBoundsException -> L34
        System.arraycopy(r10, offset, r2, 0, r11);     // Catch: ArrayIndexOutOfBoundsException -> L34
        int offset2 = offset + r11;     // Catch: ArrayIndexOutOfBoundsException -> L34
        if (r10[offset2] != 3) goto L29;
        int offset3 = offset2 + r12;     // Catch: ArrayIndexOutOfBoundsException -> L34
        if (r10[offset3] != 5) goto L27;
        byte[] r4 = new byte[r10.length - offset3];     // Catch: ArrayIndexOutOfBoundsException -> L34
        System.arraycopy(r10, offset3, r4, 0, r10.length - offset3);     // Catch: ArrayIndexOutOfBoundsException -> L34
        ArrayList r0 = new ArrayList(2);     // Catch: ArrayIndexOutOfBoundsException -> L34
        r0.add(r2);     // Catch: ArrayIndexOutOfBoundsException -> L34
        r0.add(r4);     // Catch: ArrayIndexOutOfBoundsException -> L34
        return r0;
    L27:
        throw new C31699v(r3);     // Catch: ArrayIndexOutOfBoundsException -> L34
    L29:
        throw new C31699v(r3);     // Catch: ArrayIndexOutOfBoundsException -> L34
    L31:
        throw new C31699v(r3);     // Catch: ArrayIndexOutOfBoundsException -> L34
    L13:
        throw new RuntimeException();
    L33:
        throw new C31699v(r3);     // Catch: ArrayIndexOutOfBoundsException -> L34
    L35:
        throw new C31699v(r3);
    }

    public static boolean A05(C3361Hz r8) throws C31699v {
        int r2 = r8.A0C();     // Catch: ArrayIndexOutOfBoundsException -> L20
        if (r2 != 1) goto L6;
        return true;
    L6:
        if (r2 != 65534) goto L19;
        r8.A0Y(24);     // Catch: ArrayIndexOutOfBoundsException -> L20
        long r6 = r8.A0L();     // Catch: ArrayIndexOutOfBoundsException -> L20
        long r0 = XX.A04().getMostSignificantBits();     // Catch: ArrayIndexOutOfBoundsException -> L20
        if (A0i[0].length() != 29) goto L11;
        A0i[6] = "mXDtn5ZrlLpOkU84k9DC3Hi3Pcorcpog";
        if (r6 != r0) goto L17;
        if (r8.A0L() != XX.A04().getLeastSignificantBits()) goto L17;
        return true;
    L17:
        return false;
    L11:
        throw new RuntimeException();
    L19:
        return false;
    L21:
        throw new C31699v(A01(170, 34, 16));
    }

    private byte[] A06() {
        if (this.A06 == (-1.0f)) goto L26;
        float r0 = this.A07;
        if (A0i[6].charAt(11) == 'b') goto L33;
        String[] r2 = A0i;
        r2[2] = "PBvrZHKgmU2uAVRQDCT9n0bIRHOqM";
        r2[1] = "guZt3O6voa6ads6nTVRQaZ05";
        if (r0 != (-1.0f)) goto L9;
        return null;
    L9:
        if (this.A04 == (-1.0f)) goto L35;
        float r1 = this.A05;
        if (A0i[7].length() == 6) goto L28;
        String[] r3 = A0i;
        r3[2] = "PayVPjYQSmFvrGG0qfp7CT6HXa6Ad";
        r3[1] = "9Xa9tASZMquPJJBB3AwdoWSz";
        if (r1 != (-1.0f)) goto L15;
        return null;
    L15:
        if (this.A02 != (-1.0f)) goto L17;
        return null;
    L17:
        if (this.A03 != (-1.0f)) goto L19;
        return null;
    L19:
        if (this.A08 != (-1.0f)) goto L21;
        return null;
    L21:
        if (this.A09 != (-1.0f)) goto L23;
        return null;
    L23:
        if (this.A00 != (-1.0f)) goto L25;
        return null;
    L25:
        if (this.A01 == (-1.0f)) goto L42;
        byte[] r4 = new byte[25];
        ByteBuffer hdrStaticInfo = ByteBuffer.wrap(r4);
        hdrStaticInfo.put((byte) 0);
        hdrStaticInfo.putShort((short) ((this.A06 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A07 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A04 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A05 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A02 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A03 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A08 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A09 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) (this.A00 + 0.5f));
        hdrStaticInfo.putShort((short) (this.A01 + 0.5f));
        hdrStaticInfo.putShort((short) this.A0K);
        hdrStaticInfo.putShort((short) this.A0L);
        return r4;
    L42:
        return null;
    L28:
        if (r1 != (-1.0f)) goto L15;
        return null;
    L35:
        return null;
    L33:
        throw new RuntimeException();
    L26:
        return null;
    }

    public final void A07() {
        CF r0 = this.A0X;
        if (r0 == null) goto L6;
        r0.A02(this);
        return;
    }

    public final void A08() {
        CF r0 = this.A0X;
        if (r0 == null) goto L6;
        r0.A00();
        return;
    }

    public final void A09(InterfaceC3220Bu r30, int r31) throws C31699v {
        int r18 = -1;
        int r21 = -1;
        List r1 = null;
        String r8 = this.A0Y;
        int r12 = 0;
        switch(r8.hashCode()) {
            case -2095576542: goto L112;
            case -2095575984: goto L109;
            case -1985379776: goto L106;
            case -1784763192: goto L103;
            case -1730367663: goto L100;
            case -1482641358: goto L97;
            case -1482641357: goto L92;
            case -1373388978: goto L89;
            case -933872740: goto L86;
            case -538363189: goto L83;
            case -538363109: goto L80;
            case -425012669: goto L72;
            case -356037306: goto L69;
            case 62923557: goto L66;
            case 62923603: goto L63;
            case 62927045: goto L60;
            case 82338133: goto L55;
            case 82338134: goto L52;
            case 99146302: goto L49;
            case 444813526: goto L46;
            case 542569478: goto L43;
            case 725957860: goto L40;
            case 738597099: goto L37;
            case 855502857: goto L34;
            case 1422270023: goto L26;
            case 1809237540: goto L20;
            case 1950749482: goto L18;
            case 1950789798: goto L15;
            case 1951062397: goto L10;
            default: goto L4;
        };
    L4:
        byte r11 = -1;
    L5:
        String r9 = A01(0, 22, 14);
        String r7 = A01(500, 27, 37);
        String r4 = A01(283, 17, 0);
        switch(r11) {
            case 0: goto L165;
            case 1: goto L159;
            case 2: goto L158;
            case 3: goto L154;
            case 4: goto L154;
            case 5: goto L154;
            case 6: goto L153;
            case 7: goto L152;
            case 8: goto L151;
            case 9: goto L150;
            case 10: goto L149;
            case 11: goto L148;
            case 12: goto L147;
            case 13: goto L146;
            case 14: goto L145;
            case 15: goto L161;
            case 16: goto L144;
            case 17: goto L143;
            case 18: goto L142;
            case 19: goto L142;
            case 20: goto L141;
            case 21: goto L140;
            case 22: goto L134;
            case 23: goto L129;
            case 24: goto L116;
            case 25: goto L128;
            case 26: goto L125;
            case 27: goto L114;
            case 28: goto L119;
            default: goto L8;
        };
    L114:
        String r15 = A01(660, 15, 21);
    L166:
        int r2 = 0 | (this.A0Z ? 1 : 0);
        if (this.A0a == false) goto L169;
        r12 = 2;
    L169:
        int r3 = r2 | r12;
        boolean r10 = AbstractC3354Hs.A09(r15);
        if (A0i[4].charAt(3) == '7') goto L175;
        if (r10 == false) goto L179;
    L172:
        int r5 = 1;
        Format r6 = Format.A06(Integer.toString(r31), r15, null, -1, r18, this.A0B, this.A0O, r21, r1, this.A0U, r3, this.A0g);
    L173:
        C4 r13 = r30.AGi(this.A0N, r5);
        this.A0W = r13;
        r13.A5n(r6);
        return;
    L179:
        if (AbstractC3354Hs.A0B(r15) == false) goto L199;
        r5 = 2;
        if (this.A0H != 0) goto L189;
        int r14 = this.A0I;
        if (r14 != (-1)) goto L185;
        r14 = this.A0R;
    L185:
        this.A0I = r14;
        int r16 = this.A0G;
        if (r16 != (-1)) goto L188;
        r16 = this.A0J;
    L188:
        this.A0G = r16;
    L189:
        float r17 = -1.0f;
        int r19 = this.A0I;
        if (r19 == (-1)) goto L194;
        int r20 = this.A0G;
        if (r20 == (-1)) goto L194;
        r17 = (this.A0J * r19) / (this.A0R * r20);
    L194:
        ColorInfo r22 = null;
        if (this.A0b == false) goto L197;
        r22 = new ColorInfo(this.A0D, this.A0C, this.A0E, A06());
    L197:
        r6 = Format.A04(Integer.toString(r31), r15, null, -1, r18, this.A0R, this.A0J, -1.0f, r1, -1, r17, this.A0e, this.A0P, r22, this.A0U);
        goto L173
    L199:
        if (A01(693, 20, 121).equals(r15) == false) goto L201;
        r5 = 3;
        r6 = Format.A01(Integer.toString(r31), r15, r3, this.A0g, this.A0U);
        goto L173
    L201:
        String r23 = A01(871, 10, 1);
        if (A0i[4].charAt(3) != '7') goto L204;
        A0i[3] = "f7sm5I7gZdCZUZkEBQd8yi8YhLy9ImnH";
        if (r23.equals(r15) == false) goto L210;
    L205:
        r5 = 3;
        ArrayList r24 = new ArrayList(2);
        r24.add(XX.A0G());
        r24.add(this.A0d);
        r6 = Format.A09(Integer.toString(r31), r15, null, -1, r3, this.A0g, -1, this.A0U, Long.MAX_VALUE, r24);
    L210:
        if (A01(675, 18, 118).equals(r15) == false) goto L212;
    L215:
        r5 = 3;
        r6 = Format.A0A(Integer.toString(r31), r15, null, -1, r3, r1, this.A0g, this.A0U);
        goto L173
    L212:
        if (A01(660, 15, 21).equals(r15) == true) goto L215;
        if (A01(641, 19, 48).equals(r15) == true) goto L215;
        throw new C31699v(A01(398, 21, LocationRequest.PRIORITY_LOW_POWER));
    L204:
        if (r23.equals(r15) == false) goto L210;
    L175:
        A0i[6] = "jgOXx9yokJPZZVWSEVwKVRclJFc802JP";
        if (r10 == false) goto L179;
    L119:
        r15 = A01(641, 19, 48);
        byte[] r25 = new byte[4];
        byte[] r26 = this.A0d;
        byte r27 = r26[0];
        if (A0i[4].charAt(3) != '7') goto L122;
        A0i[0] = "sOfSbesm0PbPbqVT5BsGKjKG3tk0k";
        r25[0] = r27;
        r25[1] = r26[1];
        r25[2] = r26[2];
        r25[3] = r26[3];
        r1 = Collections.singletonList(r25);
        goto L166
    L122:
        throw new RuntimeException();
    L128:
        r15 = A01(871, 10, 1);
        goto L166
    L129:
        String[] r28 = A0i;
        if (r28[2].length() == r28[1].length()) goto L163;
        String[] r29 = A0i;
        r29[2] = "PcKXgKJMrE0EF0ui34S9skmZKXpAY";
        r29[1] = "4niV5JPgSsnw063OyTYwUk1r";
        r15 = A01(790, 9, 76);
        r21 = IF.A02(this.A0A);
        if (r21 != 0) goto L166;
        r21 = -1;
        r15 = A01(853, 15, 12);
        Log.w(r4, r7 + this.A0A + r9 + r15);
    L163:
        throw new RuntimeException();
    L134:
        r15 = A01(790, 9, 76);
        if (A05(new C3361Hz(this.A0d)) == false) goto L139;
        r21 = IF.A02(this.A0A);
        if (r21 != 0) goto L166;
        r21 = -1;
        r15 = A01(853, 15, 12);
        Log.w(r4, r7 + this.A0A + r9 + r15);
        goto L166
    L139:
        r15 = A01(853, 15, 12);
        Log.w(r4, A01(300, 51, 70) + r15);
        goto L166
    L140:
        r15 = A01(732, 10, 58);
        r1 = Collections.singletonList(this.A0d);
        goto L166
    L141:
        r15 = A01(825, 16, 18);
        goto L166
    L142:
        r15 = A01(812, 13, 106);
        goto L166
    L143:
        r15 = A01(799, 13, 75);
        this.A0X = new CF();
        goto L166
    L144:
        r15 = A01(722, 10, 126);
        goto L166
    L145:
        r15 = A01(757, 10, 123);
        r18 = 4096;
        goto L166
    L146:
        r15 = A01(767, 13, 47);
        r18 = 4096;
        goto L166
    L147:
        r15 = A01(742, 15, 31);
        r1 = Collections.singletonList(this.A0d);
        goto L166
    L148:
        r15 = A01(780, 10, 45);
        r18 = 5760;
        r1 = new ArrayList(3);
        r1.add(this.A0d);
        r1.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.A0S).array());
        r1.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.A0T).array());
        goto L166
    L149:
        r15 = A01(841, 12, 17);
        r18 = Segment.SIZE;
        r1 = A03(this.A0d);
        goto L166
    L150:
        r15 = A01(944, 15, 101);
        goto L166
    L151:
        Pair<String, List<byte[]>> r32 = A00(new C3361Hz(this.A0d));
        r15 = (String) r32.first;
        r1 = (List) r32.second;
        goto L166
    L152:
        r15 = A01(900, 10, 7);
        IN r33 = IN.A00(new C3361Hz(this.A0d));
        r1 = r33.A01;
        this.A0M = r33.A00;
        goto L166
    L153:
        r15 = A01(891, 9, LocationRequest.PRIORITY_LOW_POWER);
        IH r34 = IH.A00(new C3361Hz(this.A0d));
        r1 = r34.A04;
        this.A0M = r34.A02;
        goto L166
    L154:
        r15 = A01(910, 13, 22);
        byte[] r35 = this.A0d;
        if (r35 != null) goto L157;
        r1 = null;
        goto L166
    L157:
        r1 = Collections.singletonList(r35);
        goto L166
    L158:
        r15 = A01(923, 11, 25);
        goto L166
    L159:
        r15 = A01(978, 19, 19);
        goto L166
    L165:
        r15 = A01(959, 19, 59);
        goto L166
    L8:
        throw new C31699v(A01(470, 30, 78));
    L116:
        if (A0i[4].charAt(3) != '7') goto L163;
        String[] r36 = A0i;
        r36[2] = "YrV7AYYVUuIGHlrep1MFkKEac4GcK";
        r36[1] = "hVYXMp0QEXRLS2KOMMiKtBhe";
        r15 = A01(693, 20, 121);
        goto L166
    L125:
        if (A0i[0].length() == 29) goto L127;
        r15 = A01(675, 18, 118);
        r1 = Collections.singletonList(this.A0d);
        goto L166
    L127:
        A0i[6] = "fmAyRSVdkjoNrGYEoG3Cti1PUgoWyz8h";
        r15 = A01(675, 18, 118);
        r1 = Collections.singletonList(this.A0d);
        goto L166
    L161:
        if (A0i[5].charAt(0) != 'Y') goto L163;
        A0i[3] = "iZ8QYO25r6JUPRGVOXd5T3qTeuzu4kjq";
        r15 = A01(713, 9, 26);
        goto L166
    L20:
        boolean r37 = r8.equals(A01(527, 7, 124));
        if (A0i[7].length() == 6) goto L163;
        A0i[6] = "RAsWyGWBf1DxyJ7dKVHy7J0fVhRQMjXs";
        if (r37 == false) goto L4;
        r11 = 2;
        goto L5
    L10:
        if (A0i[3].charAt(2) == 'q') goto L163;
        A0i[7] = "kB7v";
        if (r8.equals(A01(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 6, 44)) == false) goto L4;
        r11 = 11;
        goto L5
    L15:
        if (r8.equals(A01(70, 6, 52)) == false) goto L4;
        r11 = 21;
        goto L5
    L18:
        if (r8.equals(A01(64, 6, 91)) == false) goto L4;
        r11 = 16;
        goto L5
    L26:
        if (A0i[6].charAt(11) == 'b') goto L31;
        A0i[7] = "cIcBxRlZY0ZXlCQFScV8XwSctWW1h0n";
        if (r8.equals(A01(379, 11, 107)) == false) goto L4;
    L29:
        r11 = 24;
        goto L5
    L31:
        if (r8.equals(A01(379, 11, 107)) == false) goto L4;
    L34:
        if (r8.equals(A01(592, 16, 50)) == false) goto L4;
        r11 = 7;
        goto L5
    L37:
        if (r8.equals(A01(369, 10, 9)) == false) goto L4;
        r11 = 25;
        goto L5
    L40:
        if (r8.equals(A01(108, 13, 26)) == false) goto L4;
        r11 = 23;
        goto L5
    L43:
        if (r8.equals(A01(37, 13, 27)) == false) goto L4;
        r11 = 19;
        goto L5
    L46:
        if (r8.equals(A01(623, 8, 0)) == false) goto L4;
        r11 = 9;
        goto L5
    L49:
        if (r8.equals(A01(359, 10, 117)) == false) goto L4;
        r11 = 27;
        goto L5
    L52:
        if (r8.equals(A01(636, 5, 51)) == false) goto L4;
        r11 = 1;
        goto L5
    L55:
        if (A0i[3].charAt(2) == 'q') goto L219;
        A0i[3] = "CR6OK91rhuXJFTQTLvIAM6wWnIpoxm4Q";
        if (r8.equals(A01(631, 5, 80)) == false) goto L4;
        r11 = 0;
        goto L5
    L219:
        throw new RuntimeException();
    L60:
        if (r8.equals(A01(32, 5, 46)) == false) goto L4;
        r11 = 18;
        goto L5
    L63:
        if (r8.equals(A01(27, 5, 9)) == false) goto L4;
        r11 = 15;
        goto L5
    L66:
        if (r8.equals(A01(22, 5, 88)) == false) goto L4;
        r11 = 12;
        goto L5
    L69:
        if (r8.equals(A01(50, 14, 113)) == false) goto L4;
        r11 = 20;
        goto L5
    L72:
        if (A0i[0].length() == 29) goto L76;
        A0i[7] = "vEE";
        if (r8.equals(A01(390, 4, 43)) == false) goto L4;
    L75:
        r11 = 26;
        goto L5
    L76:
        A0i[0] = "SYIYHMyih1uemhdUYVzoThHC3QoTm";
        if (r8.equals(A01(390, 8, 73)) == false) goto L4;
    L80:
        if (r8.equals(A01(563, 15, 42)) == false) goto L4;
        r11 = 6;
        goto L5
    L83:
        if (r8.equals(A01(548, 15, 113)) == false) goto L4;
        r11 = 4;
        goto L5
    L86:
        if (r8.equals(A01(351, 8, 37)) == false) goto L4;
        r11 = 28;
        goto L5
    L89:
        if (r8.equals(A01(608, 15, 37)) == false) goto L4;
        r11 = 8;
        goto L5
    L92:
        if (A0i[6].charAt(11) == 'b') goto L221;
        A0i[4] = "lj2708m8DSZ56OFNAm0jUDGm9wwmbf0x";
        if (r8.equals(A01(85, 9, 94)) == false) goto L4;
        r11 = 14;
        goto L5
    L221:
        throw new RuntimeException();
    L97:
        if (r8.equals(A01(76, 9, 114)) == false) goto L4;
        r11 = 13;
        goto L5
    L100:
        if (r8.equals(A01(129, 8, 88)) == false) goto L4;
        r11 = 10;
        goto L5
    L103:
        if (r8.equals(A01(121, 8, 2)) == false) goto L4;
        r11 = 17;
        goto L5
    L106:
        if (r8.equals(A01(94, 8, 10)) == false) goto L4;
        r11 = 22;
        goto L5
    L109:
        if (r8.equals(A01(578, 14, 56)) == false) goto L4;
        r11 = 3;
        goto L5
    L112:
        if (r8.equals(A01(534, 14, 98)) == false) goto L4;
        r11 = 5;
        goto L5
    }
}
