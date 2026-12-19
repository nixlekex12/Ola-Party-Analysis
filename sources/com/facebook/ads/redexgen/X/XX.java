package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.pushsvc.BuildConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XX implements InterfaceC3218Bs {
    public static byte[] A0p;
    public static String[] A0q;
    public static final InterfaceC3221Bv A0r = null;
    public static final UUID A0s = null;
    public static final byte[] A0t = null;
    public static final byte[] A0u = null;
    public static final byte[] A0v = null;
    public static final byte[] A0w = null;
    public static final byte[] A0x = null;
    public byte A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public InterfaceC3220Bu A0N;
    public CE A0O;
    public C3351Hp A0P;
    public C3351Hp A0Q;
    public ByteBuffer A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public int[] A0b;
    public final SparseArray<CE> A0c;
    public final CA A0d;
    public final CH A0e;
    public final C3361Hz A0f;
    public final C3361Hz A0g;
    public final C3361Hz A0h;
    public final C3361Hz A0i;
    public final C3361Hz A0j;
    public final C3361Hz A0k;
    public final C3361Hz A0l;
    public final C3361Hz A0m;
    public final C3361Hz A0n;
    public final boolean A0o;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0p, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 12);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A0p = new byte[]{65, -113, -112, -107, 65, -108, -106, -111, -111, -112, -109, -107, -122, -123, -98, -87, -86, -35, -77, -98, -87, -85, -35, -77, -98, -87, -85, -35, -77, -98, -87, -85, -35, 56, 67, 69, 119, 77, 56, 67, 69, 119, 77, 56, 67, 69, 119, Utf8.REPLACEMENT_BYTE, 56, 67, 70, 119, -107, -103, -89, -89, -71, -56, -56, -67, -62, -69, -57, -105, -67, -60, -68, -71, -58, -95, -61, -72, -71, 116, -53, -23, -53, -53, -51, -55, -25, -55, -53, -69, -81, -51, -78, -62, -63, -117, -87, -114, -98, -99, 121, -113, -94, -102, -100, -113, -99, -99, -93, -63, -90, -74, -75, -111, -82, -79, -75, -75, -82, -89, -75, -75, -120, -90, -116, -120, -118, 122, 94, 124, 99, 105, 94, 96, -77, -47, -65, -62, -73, -71, -95, -66, -92, 85, 115, 97, 100, 89, 91, 67, 96, 71, 116, -110, -128, -122, 98, 116, 118, -128, -77, -47, -63, -62, -57, -59, -100, -70, -85, -98, -88, -118, -92, -87, -81, -118, -89, -92, -81, -117, -87, -98, -100, -97, -113, -110, -114, -92, -62, -71, -78, -75, -91, -84, -74, -109, -79, -66, 119, -60, 112, -61, -77, -79, -68, -75, 112, -60, -71, -67, -75, -77, -65, -76, -75, 112, -64, -62, -71, -65, -62, 112, -60, -65, 112, -60, -71, -67, -75, -77, -65, -76, -75, -93, -77, -79, -68, -75, 112, -78, -75, -71, -66, -73, 112, -61, -75, -60, 126, 89, -123, -125, 120, 127, -124, 127, -124, 125, 54, 123, -124, 121, -120, -113, -122, -118, 127, -123, -124, 54, 119, -124, 122, 54, 121, -123, -125, -122, -120, 123, -119, -119, 127, -123, -124, 54, 127, -119, 54, -124, -123, -118, 54, -119, -117, -122, -122, -123, -120, -118, 123, 122, -69, -25, -26, -20, -35, -26, -20, -69, -25, -27, -24, -71, -28, -33, -25, -104, -111, -67, -68, -62, -77, -68, -62, -109, -68, -79, -113, -70, -75, -67, 110, -89, -45, -46, -40, -55, -46, -40, -87, -46, -57, -45, -56, -51, -46, -53, -77, -42, -56, -55, -42, -124, 120, -92, -93, -87, -102, -93, -87, 122, -93, -104, -92, -103, -98, -93, -100, -120, -104, -92, -91, -102, 85, -59, -16, -28, -43, -6, -15, -26, -95, 94, -119, 125, 110, -109, -118, 127, 108, 127, 123, 126, 112, 127, -116, -115, -125, -119, -120, 58, -68, -71, -60, -61, -105, -29, -40, -38, -32, -27, -34, -105, -22, -40, -28, -25, -29, -36, -105, -22, -32, -15, -36, -105, -26, -20, -21, -105, -26, -35, -105, -23, -40, -27, -34, -36, -91, -79, -82, -71, -72, -66, -47, -51, -48, -62, -47, -34, -33, -43, -37, -38, -116, -60, -19, -30, -15, -8, -17, -13, -28, -29, -97, -45, -15, -32, -30, -22, -97, -27, -18, -12, -19, -29, -97, -31, -12, -13, -97, -62, -18, -19, -13, -28, -19, -13, -60, -19, -30, -54, -28, -8, -56, -61, -97, -10, -32, -14, -97, -19, -18, -13, -97, -27, -18, -12, -19, -29, 103, -102, -106, -121, -112, -107, -117, -111, -112, 66, -124, -117, -106, 66, -117, -107, 66, -107, -121, -106, 66, -117, -112, 66, -107, -117, -119, -112, -125, -114, 66, -124, -101, -106, -121, -91, -50, -47, -52, -64, -45, -103, 127, -78, -45, -64, -47, -45, -117, 127, -92, -51, -61, -117, 127, -79, -60, -64, -61, -82, -47, -61, -60, -47, -117, 127, -85, -64, -40, -60, -47, -117, 127, -78, -45, -40, -53, -60, -117, 127, -83, -64, -52, -60, -117, 127, -84, -64, -47, -58, -56, -51, -85, -117, 127, -84, -64, -47, -58, -56, -51, -79, -117, 127, -84, -64, -47, -58, -56, -51, -75, -117, 127, -92, -59, -59, -60, -62, -45, -117, 127, -77, -60, -41, -45, -99, -78, -76, -70, -65, -72, 113, -64, -65, -67, -54, 113, -60, -58, -63, -63, -64, -61, -59, -74, -75, 113, -70, -65, 113, -92, -70, -66, -63, -67, -74, -109, -67, -64, -76, -68, -60, 127, 115, -121, -108, -118, -121, -102, -107, -104, -97, 70, -117, -110, -117, -109, -117, -108, -102, 70, 121, -117, -117, -111, 111, 106, 70, -107, -104, 70, 121, -117, -117, -111, 118, -107, -103, -113, -102, -113, -107, -108, 70, -108, -107, -102, 70, -116, -107, -101, -108, -118, -54, -14, -23, -15, -26, -19, -23, -30, -99, -48, -30, -28, -22, -30, -21, -15, -99, -30, -23, -30, -22, -30, -21, -15, -16, -99, -21, -20, -15, -99, -16, -14, -19, -19, -20, -17, -15, -30, -31, -102, -69, 108, -62, -83, -72, -75, -80, 108, -64, -66, -83, -81, -73, -65, 108, -61, -79, -66, -79, 108, -78, -69, -63, -70, -80, 119, -104, 73, -97, -118, -107, -110, -115, 73, -97, -118, -101, -110, -105, -99, 73, -107, -114, -105, -112, -99, -111, 73, -106, -118, -100, -108, 73, -113, -104, -98, -105, -115, 112, 124, 97, 115, 95, 112, 114, 95, -44, -32, -55, -59, -50, -41, -80, -47, -56, -44, -104, -92, -103, -118, -99, -103, 116, -122, -104, -104, -72, -60, -71, -86, -67, -71, -108, -70, -71, -85, -99, -42, -30, -39, -46, -59, -42, -40, -59, 104, -127, 120, -117, -125, 120, 118, -121, 120, 119, 51, 124, 119, 77, 51, 127, -104, -113, -94, -102, -113, -115, -98, -113, -114, 74, -106, -117, -115, -109, -104, -111, 74, -96, -117, -106, -97, -113, 100, 74, -86, -77, -95, -92, -103, -101, -122, -38, -29, -47, -44, -55, -53, -72, -77, -51, -41, -45, -77, -59, -44, -72, -63, -81, -78, -89, -87, -106, -111, -85, -75, -79, -111, -93, -75, -78, 122, -125, 113, 116, 105, 107, 88, 83, 109, 119, 115, 83, 101, 122, 103, -53, -44, -62, -59, -70, -68, -87, -92, -66, -56, -60, -92, -56, -59, 116, 125, 107, 110, 99, 101, 102, 77, 103, 113, 109, 77, 102, 99, 116, 97, -47, -38, -56, -50, -86, -47, -63, -46, -86, -63, -54, -48, -51, -66, -66, -67, -58, 
        -69, -81, -84, -74, -71, -88, -100, -91, -100, -106, 126, 118, 127, 118, 112, 89, -13, -25, -6, -8, -11, -7, -15, -25, -63, -76, -81, -80, -70, 122, -62, -80, -83, -72, -12, -30, -33, -22};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A08(InterfaceC3219Bt r11, CE r12, int r13) throws IOException, InterruptedException {
        if (A03(843, 11, 89).equals(r12.A0Y) == false) goto L7;
        A09(r11, A0w, r13);
        return;
    L7:
        if (A03(833, 10, 57).equals(r12.A0Y) == false) goto L10;
        A09(r11, A0u, r13);
        return;
    L10:
        C4 r3 = r12.A0W;
        if (this.A0S == false) goto L13;
    L64:
        int r14 = r13 + this.A0j.A07();
        if (A03(938, 15, 24).equals(r12.A0Y) == true) goto L70;
        String[] r2 = A0q;
        if (r2[3].length() == r2[4].length()) goto L81;
        String[] r4 = A0q;
        r4[0] = "n5KvGwKmSVXSgkcPIzRNIJsu4vgaIOKI";
        r4[2] = "bzKZ8kTny4n19sCxh6YTLkMgvo4kJK45";
        if (A03(967, 16, 18).equals(r12.A0Y) == true) goto L70;
    L85:
        if (r12.A0X == null) goto L90;
        if (this.A0j.A07() != 0) goto L93;
        boolean r0 = true;
    L89:
        AbstractC3336Ha.A04(r0);
        r12.A0X.A01(r11, this.A01, r14);
        goto L90
    L93:
        r0 = false;
    L90:
        int r1 = this.A07;
        if (r1 >= r14) goto L95;
        A00(r11, r3, r14 - r1);
    L95:
        if (A03(181, 8, 87).equals(r12.A0Y) == false) goto L110;
        this.A0n.A0Y(0);
        r3.AFR(this.A0n, 4);
        this.A08 += 4;
        return;
    L110:
        return;
    L81:
        A0q[7] = "RszYuFLetKptIKAzZi5TrivHGyzVJlzF";
        if (A03(967, 16, 18).equals(r12.A0Y) == false) goto L85;
    L70:
        byte[] r7 = this.A0h.A00;
        r7[0] = 0;
        r7[1] = 0;
        r7[2] = 0;
        int r8 = r12.A0M;
        int r6 = 4 - r12.A0M;
    L72:
        if (this.A07 >= r14) goto L95;
        int r5 = this.A09;
        if (r5 == 0) goto L75;
        int r9 = r5 - A00(r11, r3, r5);
        String[] r10 = A0q;
        if (r10[1].charAt(15) != r10[5].charAt(15)) goto L79;
        String[] r15 = A0q;
        r15[1] = "agkFlLz8FmVBufdg5xCACjDlG3vMW3hz";
        r15[5] = "TJ6FvEhwXk7W3hxgnwrmoI06U5KOwDqT";
        this.A09 = r9;
    L79:
        throw new RuntimeException();
    L75:
        A0A(r11, r7, r6, r8);
        this.A0h.A0Y(0);
        this.A09 = this.A0h.A0H();
        this.A0i.A0Y(0);
        r3.AFR(this.A0i, 4);
        this.A08 += 4;
        goto L72
    L13:
        if (r12.A0c == false) goto L61;
        this.A01 &= -1073741825;
        boolean r16 = this.A0X;
        int r17 = org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3;
        if (r16 == true) goto L19;
        r11.readFully(this.A0k.A00, 0, 1);
        this.A07++;
        if ((this.A0k.A00[0] & 128) == 128) goto L59;
        this.A00 = this.A0k.A00[0];
        this.A0X = true;
        goto L19
    L59:
        throw new C31699v(A03(504, 35, 22));
    L19:
        byte r18 = this.A00;
        if ((r18 & 1) != 1) goto L52;
        boolean r19 = true;
    L22:
        if (r19 == true) goto L24;
    L63:
        this.A0S = true;
        goto L64
    L24:
        if ((r18 & 2) != 2) goto L51;
        boolean r20 = true;
    L26:
        this.A01 |= 1073741824;
        if (this.A0T == true) goto L31;
        r11.readFully(this.A0f.A00, 0, 8);
        this.A07 += 8;
        this.A0T = true;
        byte[] r21 = this.A0k.A00;
        if (r20 == false) goto L50;
    L30:
        r21[0] = (byte) (r17 | 8);
        this.A0k.A0Y(0);
        r3.AFR(this.A0k, 1);
        this.A08++;
        this.A0f.A0Y(0);
        r3.AFR(this.A0f, 8);
        this.A08 += 8;
        goto L31
    L50:
        r17 = 0;
    L31:
        if (r20 == false) goto L63;
        if (this.A0U == true) goto L35;
        r11.readFully(this.A0k.A00, 0, 1);
        this.A07++;
        this.A0k.A0Y(0);
        this.A0A = this.A0k.A0E();
        this.A0U = true;
    L35:
        int r22 = this.A0A * 4;
        this.A0k.A0W(r22);
        r11.readFully(this.A0k.A00, 0, r22);
        this.A07 += r22;
        short r23 = (short) ((this.A0A / 2) + 1);
        int r24 = (r23 * 6) + 2;
        ByteBuffer r25 = this.A0R;
        if (r25 != null) goto L38;
    L39:
        this.A0R = ByteBuffer.allocate(r24);
    L40:
        this.A0R.position(0);
        if (A0q[7].charAt(2) == 'J') goto L79;
        String[] r26 = A0q;
        r26[3] = "THDQpgmvr4cFRBgiNMs8PF";
        r26[4] = "1poAoCQZUv3pf1E";
        this.A0R.putShort(r23);
        int r27 = 0;
        int r28 = 0;
    L43:
        int r29 = this.A0A;
        if (r28 >= r29) goto L53;
        int r30 = r27;
        r27 = this.A0k.A0H();
        if ((r28 % 2) != 0) goto L49;
        this.A0R.putShort((short) (r27 - r30));
    L48:
        r28 = r28 + 1;
        goto L43
    L49:
        this.A0R.putInt(r27 - r30);
        goto L48
    L53:
        int r31 = (r13 - this.A07) - r27;
        if ((r29 % 2) != 1) goto L57;
        this.A0R.putInt(r31);
    L56:
        this.A0g.A0b(this.A0R.array(), r24);
        r3.AFR(this.A0g, r24);
        this.A08 += r24;
        goto L63
    L57:
        this.A0R.putShort((short) r31);
        this.A0R.putInt(0);
        goto L56
    L38:
        if (r25.capacity() >= r24) goto L40;
    L51:
        r20 = false;
        goto L26
    L52:
        r19 = false;
        goto L22
    L61:
        if (r12.A0f == null) goto L63;
        this.A0j.A0b(r12.A0f, r12.A0f.length);
        goto L63
    }

    static {
        A0q = new String[]{"WhKu7pkuAeXCsVE8uRhv3EZwgBp9riSc", "wrDeNyGLCWUv14ZggE2zPWUzu5gjoOIg", "xUs1VEgTJlmvEesGlKYim2mGX89Mn6Ap", "W8YnXYO8xf4ClNYvDZVYWX", "B88t6KSt5rHqx0X", "mP1RKkMa67OSAD0gBpbGTYhDs7d4UNMk", "rmkWP1gG3PZnRTV6Vu72xnpKfVt", "q3NSDD9bEbAX3BTi5XmjKvgCV917aeoR"};
        A06();
        A0r = new XZ();
        A0w = new byte[]{49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
        A0x = new byte[]{32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        A0t = IF.A0i(A03(539, 90, 83));
        A0u = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        A0v = new byte[]{32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        A0s = new UUID(72057594037932032L, -9223371306706625679L);
    }

    public XX() {
        this(0);
    }

    public XX(int r2) {
        this(new C3741Xa(), r2);
    }

    public XX(CA r5, int r6) {
        this.A0K = -1;
        this.A0M = -9223372036854775807L;
        this.A0G = -9223372036854775807L;
        this.A0H = -9223372036854775807L;
        this.A0F = -1;
        this.A0J = -1;
        this.A0E = -9223372036854775807L;
        this.A0d = r5;
        r5.A8p(new XY(this, null));
        if ((r6 & 1) != 0) goto L7;
        boolean r0 = true;
    L5:
        this.A0o = r0;
        this.A0e = new CH();
        this.A0c = new SparseArray();
        this.A0k = new C3361Hz(4);
        this.A0n = new C3361Hz(ByteBuffer.allocate(4).putInt(-1).array());
        this.A0l = new C3361Hz(4);
        this.A0i = new C3361Hz(AbstractC3357Hv.A03);
        this.A0h = new C3361Hz(4);
        this.A0j = new C3361Hz();
        this.A0m = new C3361Hz();
        this.A0f = new C3361Hz(8);
        this.A0g = new C3361Hz();
        return;
    L7:
        r0 = false;
        goto L5
    }

    private int A00(InterfaceC3219Bt r3, C4 r4, int r5) throws IOException, InterruptedException {
        int strippedBytesLeft = this.A0j.A04();
        if (strippedBytesLeft <= 0) goto L7;
        int bytesRead = Math.min(r5, strippedBytesLeft);
        r4.AFR(this.A0j, bytesRead);
    L5:
        this.A07 += bytesRead;
        this.A08 += bytesRead;
        return bytesRead;
    L7:
        bytesRead = r4.AFQ(r3, r5, false);
        goto L5
    }

    private long A01(long r8) throws C31699v {
        long r3 = this.A0M;
        if (r3 == (-9223372036854775807L)) goto L7;
        return IF.A0F(r8, r3, 1000);
    L7:
        throw new C31699v(A03(189, 54, 68));
    }

    private C1 A02() {
        if (this.A0K != (-1)) goto L5;
    L14:
        this.A0Q = null;
        this.A0P = null;
        return new C3750Xj(this.A0H);
    L5:
        if (this.A0H == (-9223372036854775807L)) goto L14;
        C3351Hp r0 = this.A0Q;
        if (r0 == null) goto L14;
        if (r0.A02() == 0) goto L14;
        C3351Hp r1 = this.A0P;
        if (r1 == null) goto L14;
        if (r1.A02() != this.A0Q.A02()) goto L14;
        int r7 = this.A0Q.A02();
        int[] r9 = new int[r7];
        long[] r6 = new long[r7];
        long[] timesUs = new long[r7];
        long[] r4 = new long[r7];
        int r10 = 0;
    L17:
        if (r10 >= r7) goto L19;
        r4[r10] = this.A0Q.A03(r10);
        r6[r10] = this.A0K + this.A0P.A03(r10);
        r10 = r10 + 1;
        goto L17
    L19:
        int r11 = 0;
    L20:
        int cuePointsSize = r7 - 1;
        if (r11 >= cuePointsSize) goto L23;
        int cuePointsSize2 = r11 + 1;
        r9[r11] = (int) (r6[cuePointsSize2] - r6[r11]);
        int cuePointsSize3 = r11 + 1;
        timesUs[r11] = r4[cuePointsSize3] - r4[r11];
        r11 = r11 + 1;
        goto L20
    L23:
        int cuePointsSize4 = r7 - 1;
        r9[r7 - 1] = (int) ((this.A0K + this.A0L) - r6[cuePointsSize4]);
        timesUs[r7 - 1] = this.A0H - r4[r7 - 1];
        this.A0Q = null;
        this.A0P = null;
        return new C3755Xo(r9, r6, timesUs, r4);
    }

    public static /* synthetic */ UUID A04() {
        return A0s;
    }

    private void A05() {
        this.A07 = 0;
        this.A08 = 0;
        this.A09 = 0;
        this.A0S = false;
        this.A0X = false;
        this.A0U = false;
        this.A0A = 0;
        this.A00 = 0;
        this.A0T = false;
        this.A0j.A0V();
    }

    private void A07(InterfaceC3219Bt r6, int r7) throws IOException, InterruptedException {
        if (this.A0k.A07() < r7) goto L6;
        return;
    L6:
        if (this.A0k.A05() >= r7) goto L8;
        C3361Hz r2 = this.A0k;
        r2.A0b(Arrays.copyOf(r2.A00, Math.max(this.A0k.A00.length * 2, r7)), this.A0k.A07());
    L8:
        byte[] r4 = this.A0k.A00;
        int r3 = this.A0k.A07();
        if (A0q[6].length() != 27) goto L11;
        String[] r5 = A0q;
        r5[0] = "ZmQc4cegfKT6TM2j1HdEhTMrEsYvVAK8";
        r5[2] = "PLs1alOmXmQPSsdSdZUe4T02xUG6CaQT";
        r6.readFully(r4, r3, r7 - this.A0k.A07());
        this.A0k.A0X(r7);
        return;
    L11:
        throw new RuntimeException();
    }

    private void A09(InterfaceC3219Bt r5, byte[] r6, int r7) throws IOException, InterruptedException {
        int r3 = r6.length + r7;
        int sizeWithPrefix = this.A0m.A05();
        if (sizeWithPrefix >= r3) goto L7;
        C3361Hz r1 = this.A0m;
        int sizeWithPrefix2 = r3 + r7;
        r1.A00 = Arrays.copyOf(r6, sizeWithPrefix2);
    L5:
        byte[] r2 = this.A0m.A00;
        int sizeWithPrefix3 = r6.length;
        r5.readFully(r2, sizeWithPrefix3, r7);
        this.A0m.A0W(r3);
        return;
    L7:
        System.arraycopy(r6, 0, this.A0m.A00, 0, r6.length);
        goto L5
    }

    private void A0A(InterfaceC3219Bt r4, byte[] r5, int r6, int r7) throws IOException, InterruptedException {
        int r2 = Math.min(r7, this.A0j.A04());
        int pendingStrippedBytes = r7 - r2;
        r4.readFully(r5, r6 + r2, pendingStrippedBytes);
        if (r2 <= 0) goto L5;
        this.A0j.A0c(r5, r6, r2);
    L5:
        int pendingStrippedBytes2 = this.A07;
        this.A07 = pendingStrippedBytes2 + r7;
    }

    private void A0B(CE r15, long r16) {
        if (r15.A0X == null) goto L9;
        CF r4 = r15.A0X;
        if (A0q[6].length() != 27) goto L7;
        A0q[6] = "nKrIVrdQs7NkqXN01cL0onp1lFd";
        r4.A03(r15, r16);
    L16:
        this.A0V = true;
        A05();
        return;
    L7:
        throw new RuntimeException();
    L9:
        if (A03(843, 11, 89).equals(r15.A0Y) == false) goto L13;
        A0C(r15, A03(33, 19, 7), 19, 1000, A0x);
    L11:
        r15.A0W.AFS(r16, this.A01, this.A08, 0, r15.A0V);
        goto L16
    L13:
        if (A03(833, 10, 57).equals(r15.A0Y) == false) goto L11;
        A0C(r15, A03(14, 19, 109), 21, 10000, A0v);
        goto L11
    }

    private void A0C(CE r9, String r10, int r11, long r12, byte[] r14) {
        A0D(this.A0m.A00, this.A0C, r10, r11, r12, r14);
        C4 r2 = r9.A0W;
        C3361Hz r1 = this.A0m;
        r2.AFR(r1, r1.A07());
        this.A08 += this.A0m.A07();
    }

    public static void A0D(byte[] r10, long r11, String r13, int r14, long r15, byte[] r17) {
        if (r11 != (-9223372036854775807L)) goto L7;
        byte[] timeCodeData = r17;
    L5:
        System.arraycopy(timeCodeData, 0, r10, r14, r17.length);
        return;
    L7:
        int r4 = (int) (r11 / 3600000000L);
        long r12 = r11 - (((long) (r4 * BuildConfig.VERSION_CODE)) * 1000000);
        int r3 = (int) (r12 / 60000000);
        int minutes = r3 * 60;
        long r16 = r12 - (((long) minutes) * 1000000);
        int lastValue = (int) (r16 / 1000000);
        int seconds = (int) ((r16 - (((long) lastValue) * 1000000)) / r15);
        timeCodeData = IF.A0i(String.format(Locale.US, r13, new Object[]{Integer.valueOf(r4), Integer.valueOf(r3), Integer.valueOf(lastValue), Integer.valueOf(seconds)}));
        goto L5
    }

    private boolean A0E(C3223Bz r8, long r9) {
        if (this.A0Y == false) goto L6;
        this.A0J = r9;
        r8.A00 = this.A0F;
        this.A0Y = false;
        return true;
    L6:
        boolean r3 = this.A0a;
        String[] r2 = A0q;
        String r1 = r2[0];
        String r4 = r2[2];
        if (r1.charAt(31) == r4.charAt(31)) goto L16;
        String[] r5 = A0q;
        r5[1] = "bgcuSmmv9nMD5qNgR1ZnJGCWOsXR4zDF";
        r5[5] = "rXrXJdml0w7r8hjghYXvJH5LLiJomjK3";
        if (r3 == false) goto L14;
        long r6 = this.A0J;
        if (r6 == (-1)) goto L14;
        r8.A00 = r6;
        this.A0J = -1;
        return true;
    L14:
        return false;
    L16:
        throw new RuntimeException();
    }

    public static boolean A0F(String r4) {
        if (A03(1006, 5, 58).equals(r4) == false) goto L5;
    L70:
        return true;
    L5:
        if (A03(1011, 5, 20).equals(r4) == true) goto L70;
        if (A03(902, 7, 72).equals(r4) == true) goto L70;
        String r3 = A03(953, 14, LocationRequest.PRIORITY_NO_POWER);
        String[] r2 = A0q;
        String r1 = r2[1];
        String r5 = r2[5];
        if (r1.charAt(15) != r5.charAt(15)) goto L11;
        A0q[7] = "rYhgwmDh4TKBcj4Uwcvshsmah3Wf4ae0";
        if (r3.equals(r4) == true) goto L70;
        if (A03(923, 15, 86).equals(r4) == true) goto L70;
        if (A03(909, 14, 120).equals(r4) == true) goto L70;
        if (A03(938, 15, 24).equals(r4) == true) goto L70;
        if (A03(967, 16, 18).equals(r4) == true) goto L70;
        if (A03(983, 15, 111).equals(r4) == true) goto L70;
        String[] r6 = A0q;
        String r7 = r6[1];
        String r8 = r6[5];
        if (r7.charAt(15) != r8.charAt(15)) goto L27;
        A0q[6] = "rlxG2GXYid9bCHwXApke8Gz33sW";
        if (A03(998, 8, 91).equals(r4) == true) goto L70;
        if (A03(154, 6, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY).equals(r4) == true) goto L70;
        if (A03(181, 8, 87).equals(r4) == true) goto L70;
        if (A03(74, 5, 126).equals(r4) == true) goto L70;
        if (A03(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 9, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY).equals(r4) == true) goto L70;
        if (A03(137, 9, 8).equals(r4) == true) goto L70;
        if (A03(79, 5, 124).equals(r4) == true) goto L70;
        if (A03(116, 6, 59).equals(r4) == true) goto L70;
        if (A03(173, 8, 62).equals(r4) == true) goto L70;
        if (A03(84, 5, 98).equals(r4) == true) goto L70;
        if (A03(89, 13, 62).equals(r4) == true) goto L70;
        if (A03(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 14, 86).equals(r4) == true) goto L70;
        if (A03(122, 6, 17).equals(r4) == true) goto L70;
        if (A03(146, 8, 39).equals(r4) == true) goto L70;
        if (A03(160, 13, 79).equals(r4) == true) goto L70;
        boolean r9 = A03(843, 11, 89).equals(r4);
        String[] r10 = A0q;
        String r11 = r10[0];
        String r12 = r10[2];
        if (r11.charAt(31) == r12.charAt(31)) goto L11;
        String[] r13 = A0q;
        r13[1] = "DfP1dlVZEdoO22ggDOih4DhJX4h9DttB";
        r13[5] = "iPMsbxRLvFu5COzgJWPWeI2fmUuAHT3S";
        if (r9 == true) goto L70;
        if (A03(833, 10, 57).equals(r4) == true) goto L70;
        if (A03(854, 8, 119).equals(r4) == true) goto L70;
        if (A03(823, 10, 117).equals(r4) == true) goto L70;
        if (A03(815, 8, 17).equals(r4) == true) goto L70;
        return false;
    L27:
        throw new RuntimeException();
    L11:
        throw new RuntimeException();
    }

    public static /* synthetic */ byte[] A0G() {
        return A0t;
    }

    public static int[] A0H(int[] r1, int r2) {
        if (r1 != null) goto L6;
        return new int[r2];
    L6:
        if (r1.length < r2) goto L9;
        return r1;
    L9:
        return new int[Math.max(r1.length * 2, r2)];
    }

    public final void A0I(int r9) throws C31699v {
        switch(r9) {
            case 160: goto L39;
            case 174: goto L35;
            case 19899: goto L27;
            case 25152: goto L23;
            case 28032: goto L18;
            case 357149030: goto L12;
            case 374648427: goto L9;
            case 475249515: goto L6;
            default: goto L4;
        };
    L4:
        return;
    L27:
        int r5 = this.A0B;
        if (r5 == (-1)) goto L52;
        long r3 = this.A0I;
        if (r3 == (-1)) goto L52;
        if (r5 != 475249515) goto L61;
        this.A0F = r3;
        return;
    L61:
        return;
    L52:
        throw new C31699v(A03(667, 50, 26));
    L6:
        if (this.A0a == true) goto L53;
        this.A0N.AFi(A02());
        this.A0a = true;
        return;
    L53:
        return;
    L9:
        if (this.A0c.size() == 0) goto L46;
        this.A0N.A5Y();
        return;
    L46:
        throw new C31699v(A03(756, 26, 64));
    L12:
        if (this.A0M != (-9223372036854775807L)) goto L14;
        this.A0M = 1000000;
    L14:
        long r1 = this.A0G;
        if (r1 == (-9223372036854775807L)) goto L56;
        this.A0H = A01(r1);
        return;
    L56:
        return;
    L18:
        if (this.A0O.A0c == true) goto L20;
        return;
    L20:
        if (this.A0O.A0f != null) goto L48;
        return;
    L48:
        throw new C31699v(A03(243, 53, 10));
    L23:
        if (this.A0O.A0c == true) goto L25;
        return;
    L25:
        if (this.A0O.A0V == null) goto L50;
        this.A0O.A0U = new DrmInitData(new DrmInitData.SchemeData[]{new DrmInitData.SchemeData(C9W.A04, A03(Segment.SHARE_MINIMUM, 10, 63), this.A0O.A0V.A03)});
        return;
    L50:
        throw new C31699v(A03(449, 55, 115));
    L35:
        if (A0F(this.A0O.A0Y) == false) goto L37;
        CE r2 = this.A0O;
        r2.A09(this.A0N, r2.A0N);
        this.A0c.put(this.A0O.A0N, this.A0O);
    L37:
        this.A0O = null;
        return;
    L39:
        if (this.A04 == 2) goto L42;
        return;
    L42:
        if (this.A0W == true) goto L44;
        this.A01 = 1 | this.A01;
    L44:
        A0B(this.A0c.get(this.A05), this.A0D);
        this.A04 = 0;
    }

    public final void A0J(int r3, double r4) {
        switch(r3) {
            case 181: goto L15;
            case 17545: goto L14;
            case 21969: goto L13;
            case 21970: goto L12;
            case 21971: goto L11;
            case 21972: goto L10;
            case 21973: goto L9;
            case 21974: goto L8;
            case 21975: goto L7;
            case 21976: goto L6;
            case 21977: goto L5;
            case 21978: goto L4;
            default: goto L3;
        };
    L3:
        return;
    L4:
        float r0 = (float) r4;
        this.A0O.A01 = r0;
        return;
    L5:
        float r1 = (float) r4;
        this.A0O.A00 = r1;
        return;
    L6:
        float r2 = (float) r4;
        this.A0O.A09 = r2;
        return;
    L7:
        float r5 = (float) r4;
        this.A0O.A08 = r5;
        return;
    L8:
        float r6 = (float) r4;
        this.A0O.A03 = r6;
        return;
    L9:
        float r7 = (float) r4;
        this.A0O.A02 = r7;
        return;
    L10:
        float r8 = (float) r4;
        this.A0O.A05 = r8;
        return;
    L11:
        float r9 = (float) r4;
        this.A0O.A04 = r9;
        return;
    L12:
        float r10 = (float) r4;
        this.A0O.A07 = r10;
        return;
    L13:
        float r11 = (float) r4;
        this.A0O.A06 = r11;
        return;
    L14:
        this.A0G = (long) r4;
        return;
    L15:
        int r12 = (int) r4;
        this.A0O.A0O = r12;
    }

    public final void A0K(int r20, int headerSize, InterfaceC3219Bt r22) throws IOException, InterruptedException {
        int r2 = 0;
        int r10 = 1;
        switch(r20) {
            case 161: goto L15;
            case 163: goto L15;
            case 16981: goto L10;
            case 18402: goto L9;
            case 21419: goto L8;
            case 25506: goto L7;
            case 30322: goto L6;
            default: goto L5;
        };
    L6:
        this.A0O.A0e = new byte[headerSize];
        r22.readFully(this.A0O.A0e, 0, headerSize);
        return;
    L7:
        this.A0O.A0d = new byte[headerSize];
        r22.readFully(this.A0O.A0d, 0, headerSize);
        return;
    L8:
        Arrays.fill(this.A0l.A00, (byte) 0);
        r22.readFully(this.A0l.A00, 4 - headerSize, headerSize);
        this.A0l.A0Y(0);
        this.A0B = (int) this.A0l.A0M();
        return;
    L9:
        byte[] r3 = new byte[headerSize];
        r22.readFully(r3, 0, headerSize);
        this.A0O.A0V = new C3(1, r3, 0, 0);
        return;
    L10:
        this.A0O.A0f = new byte[headerSize];
        byte[] r4 = this.A0O.A0f;
        String[] r5 = A0q;
        if (r5[1].charAt(15) != r5[5].charAt(15)) goto L62;
        A0q[6] = "apQqLvL9mVkkZpyD1gGQRufbtxV";
        r22.readFully(r4, 0, headerSize);
        return;
    L62:
        throw new RuntimeException();
    L5:
        throw new C31699v(A03(862, 15, 7) + r20);
    L15:
        if (this.A04 != 0) goto L17;
        this.A05 = (int) this.A0e.A05(r22, false, true, 8);
        this.A06 = this.A0e.A04();
        this.A0C = -9223372036854775807L;
        this.A04 = 1;
        this.A0k.A0V();
    L17:
        CE r6 = this.A0c.get(this.A05);
        if (r6 != null) goto L22;
        r22.AGP(headerSize - this.A06);
        this.A04 = 0;
        return;
    L22:
        if (this.A04 != 1) goto L42;
        A07(r22, 3);
        int r11 = (this.A0k.A00[2] & 6) >> 1;
        if (r11 != 0) goto L54;
        this.A02 = 1;
        int[] r1 = A0H(this.A0b, 1);
        this.A0b = r1;
        r1[0] = (headerSize - this.A06) - 3;
    L26:
        this.A0D = this.A0E + A01((this.A0k.A00[0] << 8) | (this.A0k.A00[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        if ((this.A0k.A00[2] & 8) != 8) goto L52;
        boolean r7 = true;
    L30:
        if (r6.A0Q != 2) goto L32;
    L35:
        boolean r0 = true;
    L36:
        if (r0 == false) goto L50;
        int r8 = 1;
    L38:
        if (r7 == false) goto L49;
        int r9 = Integer.MIN_VALUE;
    L40:
        this.A01 = r8 | r9;
        this.A04 = 2;
        this.A03 = 0;
        goto L42
    L49:
        r9 = 0;
        goto L40
    L50:
        r8 = 0;
        goto L38
    L32:
        if (r20 == 163) goto L34;
    L51:
        r0 = false;
        goto L36
    L34:
        if ((this.A0k.A00[2] & 128) != 128) goto L51;
    L52:
        r7 = false;
        goto L30
    L54:
        if (r20 != 163) goto L122;
        A07(r22, 4);
        int r12 = (this.A0k.A00[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 1;
        this.A02 = r12;
        int[] r13 = this.A0b;
        String[] r15 = A0q;
        if (r15[0].charAt(31) == r15[2].charAt(31)) goto L63;
        String[] r16 = A0q;
        r16[3] = "RwuJZhEYbPwrYhgspkpAZU";
        r16[4] = "DTAVHXJ2rXJnopR";
        int[] r14 = A0H(r13, r12);
        this.A0b = r14;
        if (r11 != 2) goto L67;
    L59:
        int r17 = (headerSize - this.A06) - 4;
        int r18 = this.A02;
        String[] r19 = A0q;
        if (r19[1].charAt(15) != r19[5].charAt(15)) goto L62;
        String[] r110 = A0q;
        r110[1] = "RQftDwpqwbIXAF1g5dDgy2XjM3R9Fufd";
        r110[5] = "50lzYqnE8by0N6RgVVPD3M33x9kk99sn";
        Arrays.fill(r14, 0, r18, r17 / r18);
    L67:
        if (r11 != 1) goto L76;
        int headerSize2 = 0;
        int r111 = 4;
        int r112 = 0;
    L69:
        int r21 = this.A02;
        if (r112 >= (r21 - 1)) goto L75;
        this.A0b[r112] = 0;
    L72:
        r111 = r111 + 1;
        A07(r22, r111);
        int r23 = this.A0k.A00[r111 - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int[] r24 = this.A0b;
        int r25 = r24[r112] + r23;
        r24[r112] = r25;
        if (r23 == 255) goto L72;
        headerSize2 = headerSize2 + r25;
        r112 = r112 + 1;
        goto L69
    L75:
        this.A0b[r21 - 1] = ((headerSize - this.A06) - r111) - headerSize2;
        goto L26
    L76:
        if (r11 != 3) goto L120;
        int r113 = 0;
        int r114 = 4;
        int i = 0;
    L78:
        int r26 = this.A02;
        if (i >= (r26 - 1)) goto L111;
        this.A0b[i] = r2;
        String[] r27 = A0q;
        if (r27[1].charAt(15) != r27[5].charAt(15)) goto L83;
        A0q[6] = "AJCSp0dPwFu9XZoKvCoy3nlmL9O";
        r114 = r114 + 1;
        A07(r22, r114);
        if (this.A0k.A00[r114 - 1] == 0) goto L118;
        long r28 = 0;
        int sampleIndex = 0;
    L87:
        if (sampleIndex >= 8) goto L100;
        int r115 = r10 << (7 - sampleIndex);
        if ((this.A0k.A00[r114 - 1] & r115) != 0) goto L90;
        sampleIndex = sampleIndex + 1;
        String[] r116 = A0q;
        if (r116[0].charAt(31) != r116[2].charAt(31)) goto L95;
        r10 = 1;
        goto L87
    L95:
        A0q[7] = "JvemuAcSz5vc2l4QyutSma8u3cOiXxC4";
        r10 = 1;
        goto L87
    L90:
        int r29 = r114 - 1;
        r114 = r114 + sampleIndex;
        A07(r22, r114);
        int r30 = r29 + 1;
        r28 = (this.A0k.A00[r29] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) & (r115 ^ (-1));
    L91:
        if (r30 >= r114) goto L97;
        r28 = (r28 << 8) | ((long) (this.A0k.A00[r30] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r30 = r30 + 1;
        goto L91
    L97:
        if (i <= 0) goto L100;
        r28 = r28 - ((1 << ((sampleIndex * 7) + 6)) - 1);
    L100:
        if (r28 < (-2147483648L)) goto L116;
        if (A0q[7].charAt(2) == 'J') goto L109;
        String[] r117 = A0q;
        r117[3] = "iXrhrupjbccuPW1gfooQkR";
        r117[4] = "StwCIbMJGGxOC39";
        if (r28 > 2147483647L) goto L116;
    L105:
        int r118 = (int) r28;
        int[] r31 = this.A0b;
        if (i == 0) goto L107;
        r118 = r118 + r31[i - 1];
    L107:
        r31[i] = r118;
        r113 = r113 + r118;
        i = i + 1;
        r2 = 0;
        r10 = 1;
        goto L78
    L109:
        if (r28 <= 2147483647L) goto L105;
    L116:
        throw new C31699v(A03(396, 37, 107));
    L118:
        throw new C31699v(A03(782, 33, 29));
    L83:
        throw new RuntimeException();
    L111:
        this.A0b[r26 - 1] = ((headerSize - this.A06) - r114) - r113;
        goto L26
    L120:
        throw new C31699v(A03(877, 25, 30) + r11);
    L63:
        r14 = A0H(r13, r12);
        this.A0b = r14;
        if (r11 != 2) goto L67;
    L122:
        throw new C31699v(A03(629, 38, 69));
    L42:
        if (r20 != 163) goto L112;
    L43:
        int r32 = this.A03;
        if (r32 >= this.A02) goto L113;
        A08(r22, r6, this.A0b[r32]);
        A0B(r6, this.A0D + ((long) ((this.A03 * r6.A0F) / 1000)));
        int r33 = this.A03;
        String[] r34 = A0q;
        if (r34[3].length() != r34[4].length()) goto L47;
        String[] r35 = A0q;
        r35[0] = "QTaMrDGiQsJaoOEX9JrEklVzvDfFq8um";
        r35[2] = "wfV4ykUdaNXbzihAU76Od3hvCzrHPeln";
        this.A03 = r33 + 1;
        goto L43
    L47:
        String[] r36 = A0q;
        r36[3] = "D8CgfCqU2RyOXDgpSzfJOF";
        r36[4] = "qE8wnFvtme9ZmNp";
        this.A03 = r33 + 1;
        goto L43
    L113:
        this.A04 = 0;
        return;
    L112:
        A08(r22, r6, this.A0b[0]);
    }

    public final void A0L(int r11, long r12) throws C31699v {
        boolean r3 = false;
        String r4 = A03(0, 14, 21);
        switch(r11) {
            case 131: goto L100;
            case 136: goto L91;
            case 155: goto L90;
            case 159: goto L89;
            case 176: goto L88;
            case 179: goto L87;
            case 186: goto L86;
            case 215: goto L85;
            case 231: goto L84;
            case 241: goto L80;
            case 251: goto L78;
            case 16980: goto L76;
            case 17029: goto L71;
            case 17143: goto L68;
            case 18401: goto L65;
            case 18408: goto L62;
            case 20529: goto L59;
            case 20530: goto L56;
            case 21420: goto L54;
            case 21432: goto L47;
            case 21680: goto L46;
            case 21682: goto L45;
            case 21690: goto L44;
            case 21930: goto L33;
            case 21945: goto L29;
            case 21946: goto L21;
            case 21947: goto L15;
            case 21948: goto L14;
            case 21949: goto L10;
            case 22186: goto L9;
            case 22203: goto L8;
            case 25188: goto L7;
            case 2352003: goto L6;
            case 2807729: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        this.A0M = r12;
        return;
    L6:
        this.A0O.A0F = (int) r12;
        return;
    L7:
        this.A0O.A0A = (int) r12;
        return;
    L8:
        this.A0O.A0T = r12;
        return;
    L9:
        this.A0O.A0S = r12;
        return;
    L10:
        CE r5 = this.A0O;
        int r6 = (int) r12;
        if (A0q[6].length() != 27) goto L42;
        A0q[7] = "cRzVQdX7r3sNL6uNWZqYIbMTncmWUqDN";
        r5.A0L = r6;
        return;
    L42:
        throw new RuntimeException();
    L14:
        this.A0O.A0K = (int) r12;
        return;
    L15:
        this.A0O.A0b = true;
        switch(((int) r12)) {
            case 1: goto L19;
            case 2: goto L124;
            case 3: goto L124;
            case 4: goto L39;
            case 5: goto L39;
            case 6: goto L39;
            case 7: goto L39;
            case 8: goto L124;
            case 9: goto L18;
            default: goto L124;
        };
    L18:
        this.A0O.A0D = 6;
        return;
    L19:
        this.A0O.A0D = 1;
        return;
    L39:
        CE r7 = this.A0O;
        if (A0q[6].length() != 27) goto L42;
        String[] r2 = A0q;
        r2[0] = "a0uWSiKj3FE77SqtP8skZXqIoOHsVkha";
        r2[2] = "zxuZMYlEoYkqiqBcXObqrQLJbRKLzsvV";
        r7.A0D = 2;
        return;
    L124:
        return;
    L33:
        CE r8 = this.A0O;
        if (A0q[7].charAt(2) == 'J') goto L42;
        A0q[7] = "jzNtO6nbghsOK2zNzcbiuAHR0hMudXvD";
        if (r12 != 1) goto L38;
        r3 = true;
    L38:
        r8.A0a = r3;
        return;
    L44:
        this.A0O.A0G = (int) r12;
        return;
    L45:
        this.A0O.A0H = (int) r12;
        return;
    L46:
        this.A0O.A0I = (int) r12;
        return;
    L47:
        int layout = (int) r12;
        switch(layout) {
            case 0: goto L53;
            case 1: goto L52;
            case 3: goto L51;
            case 15: goto L50;
            default: goto L156;
        };
    L50:
        this.A0O.A0P = 3;
        return;
    L51:
        this.A0O.A0P = 1;
        return;
    L52:
        this.A0O.A0P = 2;
        return;
    L53:
        this.A0O.A0P = 0;
        return;
    L156:
        return;
    L54:
        this.A0I = this.A0K + r12;
        return;
    L78:
        this.A0W = true;
        return;
    L84:
        this.A0E = A01(r12);
        return;
    L85:
        this.A0O.A0N = (int) r12;
        return;
    L86:
        this.A0O.A0J = (int) r12;
        return;
    L87:
        this.A0Q.A04(A01(r12));
        return;
    L88:
        this.A0O.A0R = (int) r12;
        return;
    L89:
        this.A0O.A0B = (int) r12;
        return;
    L90:
        this.A0C = A01(r12);
        return;
    L91:
        CE r9 = this.A0O;
        String[] r10 = A0q;
        if (r10[1].charAt(15) == r10[5].charAt(15)) goto L97;
        String[] r13 = A0q;
        r13[1] = "dnlPxGSMw9IfVDogfualtgwGzOIqKL0v";
        r13[5] = "sfCl2vw1fgJd0VDghIrSAi3kGetUjpNf";
        if (r12 != 1) goto L96;
    L95:
        r3 = true;
    L96:
        r9.A0Z = r3;
        return;
    L97:
        String[] r14 = A0q;
        r14[1] = "e8S13q37f3oqi2Xgxg7oDCnYjszKvzMZ";
        r14[5] = "sUUQ807hVNhLoz0ge5jS5NLDJS8BF8yk";
        if (r12 != 1) goto L96;
    L100:
        this.A0O.A0Q = (int) r12;
        return;
    L21:
        switch(((int) r12)) {
            case 1: goto L25;
            case 6: goto L25;
            case 7: goto L25;
            case 16: goto L24;
            case 18: goto L23;
            default: goto L154;
        };
    L23:
        this.A0O.A0E = 7;
        return;
    L24:
        this.A0O.A0E = 6;
        return;
    L25:
        CE r15 = this.A0O;
        String[] r16 = A0q;
        if (r16[3].length() == r16[4].length()) goto L42;
        A0q[7] = "mV5wi4RdAtLICzfql5r9CviPSqv5gEzL";
        r15.A0E = 3;
        return;
    L154:
        return;
    L29:
        switch(((int) r12)) {
            case 1: goto L32;
            case 2: goto L31;
            default: goto L155;
        };
    L31:
        this.A0O.A0C = 1;
        return;
    L32:
        this.A0O.A0C = 2;
        return;
    L155:
        return;
    L56:
        if (r12 != 1) goto L102;
        return;
    L102:
        throw new C31699v(A03(348, 21, 41) + r12 + r4);
    L59:
        if (r12 != 0) goto L104;
        return;
    L104:
        throw new C31699v(A03(327, 21, 88) + r12 + r4);
    L62:
        if (r12 != 1) goto L106;
        return;
    L106:
        throw new C31699v(A03(52, 22, 72) + r12 + r4);
    L65:
        if (r12 != 5) goto L108;
        return;
    L108:
        throw new C31699v(A03(312, 15, 66) + r12 + r4);
    L68:
        if (r12 != 1) goto L110;
        return;
    L110:
        throw new C31699v(A03(433, 16, 96) + r12 + r4);
    L71:
        if (r12 < 1) goto L112;
        if (r12 > 2) goto L112;
        return;
    L112:
        throw new C31699v(A03(377, 19, 14) + r12 + r4);
    L76:
        if (r12 != 3) goto L114;
        return;
    L114:
        throw new C31699v(A03(296, 16, 108) + r12 + r4);
    L80:
        if (this.A0Z == true) goto L143;
        C3351Hp r17 = this.A0P;
        String[] r18 = A0q;
        if (r18[0].charAt(31) == r18[2].charAt(31)) goto L116;
        String[] r19 = A0q;
        r19[3] = "PHYzuIxoVCpcvyGp46FNV8";
        r19[4] = "jONBlxc6dKLj6ao";
        r17.A04(r12);
        this.A0Z = true;
        return;
    L116:
        throw new RuntimeException();
    }

    public final void A0M(int r8, long r9, long r11) throws C31699v {
        switch(r8) {
            case 160: goto L24;
            case 174: goto L23;
            case 187: goto L22;
            case 19899: goto L21;
            case 20533: goto L20;
            case 21968: goto L19;
            case 25152: goto L4;
            case 408125543: goto L14;
            case 475249515: goto L13;
            case 524531317: goto L6;
            default: goto L4;
        };
    L4:
        return;
    L13:
        this.A0Q = new C3351Hp();
        this.A0P = new C3351Hp();
        return;
    L14:
        long r3 = this.A0K;
        if (r3 != (-1)) goto L17;
    L18:
        this.A0K = r9;
        this.A0L = r11;
        return;
    L17:
        if (r3 == r9) goto L18;
        throw new C31699v(A03(717, 39, 113));
    L19:
        this.A0O.A0b = true;
        return;
    L20:
        this.A0O.A0c = true;
        return;
    L21:
        this.A0B = -1;
        this.A0I = -1;
        return;
    L22:
        this.A0Z = false;
        return;
    L23:
        this.A0O = new CE(null);
        return;
    L24:
        this.A0W = false;
        return;
    L6:
        if (this.A0a == false) goto L8;
        return;
    L8:
        if (this.A0o == true) goto L10;
    L12:
        this.A0N.AFi(new C3750Xj(this.A0H));
        this.A0a = true;
        return;
    L10:
        if (this.A0F == (-1)) goto L12;
        this.A0Y = true;
    }

    public final void A0N(int r5, String r6) throws C31699v {
        switch(r5) {
            case 134: goto L10;
            case 17026: goto L6;
            case 2274716: goto L4;
            default: goto L3;
        };
    L3:
        return;
    L4:
        CE.A02(this.A0O, r6);
        return;
    L10:
        this.A0O.A0Y = r6;
        return;
    L6:
        if (A03(1034, 4, 113).equals(r6) == false) goto L8;
        return;
    L8:
        if (A03(1016, 8, 122).equals(r6) == false) goto L12;
        return;
    L12:
        throw new C31699v(A03(369, 8, 117) + r6 + A03(0, 14, 21));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r1) {
        this.A0N = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r6, C3223Bz r7) throws IOException, InterruptedException {
        this.A0V = false;
        boolean r2 = true;
    L3:
        if (r2 == false) goto L12;
        if (this.A0V == true) goto L12;
        r2 = this.A0d.AEJ(r6);
        if (r2 == false) goto L3;
        if (A0E(r7, r6.A7i()) == false) goto L3;
        return 1;
    L12:
        if (r2 == true) goto L23;
        int r3 = 0;
    L14:
        SparseArray<CE> r4 = this.A0c;
        String[] r5 = A0q;
        String r1 = r5[0];
        String r8 = r5[2];
        int r9 = r1.charAt(31);
        int i = r8.charAt(31);
        if (r9 == i) goto L22;
        String[] r10 = A0q;
        r10[3] = "Tajypdz7aNAm7FibYO8x24";
        r10[4] = "TBunjD0UUDKaUo7";
        int i2 = r4.size();
        if (r3 >= i2) goto L19;
        this.A0c.valueAt(r3).A07();
        r3 = r3 + 1;
        goto L14
    L19:
        return -1;
    L22:
        throw new RuntimeException();
    L23:
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r3, long r5) {
        this.A0E = -9223372036854775807L;
        this.A04 = 0;
        this.A0d.reset();
        this.A0e.A06();
        A05();
        int r1 = 0;
    L3:
        int i = this.A0c.size();
        if (r1 >= i) goto L6;
        this.A0c.valueAt(r1).A08();
        r1 = r1 + 1;
        goto L3
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r2) throws IOException, InterruptedException {
        return new CG().A01(r2);
    }
}
