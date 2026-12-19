package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto;
import java.nio.ByteBuffer;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3G, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3G extends AbstractC30916j implements InterfaceC3352Hq {
    public static byte[] A0E;
    public static String[] A0F;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaFormat A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final Context A0B;
    public final C3182Ai A0C;
    public final InterfaceC3188Ao A0D;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 67);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A0E = new byte[]{37, 39, 50, 68, 57, 47, 41, 68, 11, 11, 9, 68, 14, 15, 9, 6, 4, 17, 103, 46, 38, 38, 46, 37, 44, 103, 59, 40, 62, 103, 45, 44, 42, 38, 45, 44, 59, 111, 96, 106, 124, 97, 103, 106, 32, 125, 97, 104, 122, 121, 111, 124, 107, 32, 98, 107, 111, 96, 108, 111, 109, 101, 108, 120, 105, 100, 98, 34, 127, 108, 122, 61, 54, Utf8.REPLACEMENT_BYTE, 48, 48, 59, 50, 115, 61, 49, 43, 48, 42, 59, 54, 33, 60, Utf8.REPLACEMENT_BYTE, 39, 54, 13, 0, 23, 10, 20, 9, 17, 0, 82, 94, 71, 18, 86, 81, 79, 74, 75, 18, 76, 86, 69, 90, 3, 7, 3, 11, 47, 45, 54, 48, 45, 54, 43, 38, 125, 111, 99, 126, 98, 107, 35, 124, 111, 122, 107, 29, 15, 3, 29, 27, 0, 9, 72, 87, 64, 93, 84, 94, 70, 87};
    }

    static {
        A0F = new String[]{"2QlMa6qwn7PgdSN4l85jvs7nWajl1MES", "7IDLWOxlh1sFSIB31zRzFYQ7PMnWp72Y", "sIqK", "BoflpFUQeBwwM6pd17Qd", "rQg4TubfQMsXj8fsx3Kc9qFAo71Wl6cI", "0mBM", "Xb0wUTlMwSXhcbJOEuklFsawZUYnk", "6gVYRFlBQUgMJoz7eJC1LBuasB8Ybt5d"};
        A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C3G(Context r9, DM r10, InterfaceC3202Bc<FrameworkMediaCrypto> r11, boolean r12, Handler r13, InterfaceC3183Aj r14, AU r15, InterfaceC3175Ab... r16) {
        this(r9, r10, r11, r12, r13, r14, new C3765Xy(r15, r16));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C3G(Context r3, DM r4, InterfaceC3202Bc<FrameworkMediaCrypto> r5, boolean r6, Handler r7, InterfaceC3183Aj r8, InterfaceC3188Ao r9) {
        super(1, r4, r5, r6);
        this.A0B = r3.getApplicationContext();
        this.A0D = r9;
        this.A0C = new C3182Ai(r7, r8);
        r9.AG4(new C3763Xw(this, null));
    }

    private int A00(DG r6, Format r7) {
        if (IF.A02 >= 24) goto L17;
        if (A04(15, 22, 10).equals(r6.A02) == false) goto L17;
        boolean r4 = true;
        if (IF.A02 != 23) goto L13;
        PackageManager r3 = this.A0B.getPackageManager();
        if (r3 == null) goto L13;
        boolean needsRawDecoderWorkaround = r3.hasSystemFeature(A04(37, 25, 77));
        if (needsRawDecoderWorkaround == false) goto L13;
        r4 = false;
    L13:
        if (r4 == false) goto L17;
        return -1;
    L17:
        return r7.A09;
    }

    private final int A01(DG r2, Format r3, Format[] r4) {
        int maxInputSize = A00(r2, r3);
        return maxInputSize;
    }

    private final MediaFormat A02(Format r5, String r6, int r7) {
        MediaFormat r3 = new MediaFormat();
        r3.setString(A04(113, 4, 45), r6);
        r3.setInteger(A04(71, 13, 29), r5.A05);
        r3.setInteger(A04(125, 11, 77), r5.A0C);
        DS.A06(r3, r5.A0P);
        DS.A04(r3, A04(99, 14, 124), r7);
        if (IF.A02 < 23) goto L5;
        r3.setInteger(A04(117, 8, 28), 0);
    L5:
        return r3;
    }

    public static /* synthetic */ C3182Ai A03(C3G r0) {
        return r0.A0C;
    }

    private void A05() {
        long r2 = this.A0D.A6e(A91());
        if (r2 != Long.MIN_VALUE) goto L5;
        return;
    L5:
        if (this.A08 == false) goto L8;
    L6:
        this.A05 = r2;
        this.A08 = false;
        return;
    L8:
        long newCurrentPositionUs = this.A05;
        r2 = Math.max(newCurrentPositionUs, r2);
        goto L6
    }

    public static /* synthetic */ boolean A07(C3G r0, boolean r1) {
        r0.A08 = r1;
        return r1;
    }

    public static boolean A08(String r3) {
        if (IF.A02 < 24) goto L5;
    L18:
        return false;
    L5:
        if (A04(0, 15, 41).equals(r3) == false) goto L18;
        String r4 = IF.A05;
        if (A04(136, 7, 45).equals(r4) == false) goto L18;
        if (IF.A03.startsWith(A04(143, 8, 113)) == false) goto L11;
    L16:
        return true;
    L11:
        if (IF.A03.startsWith(A04(84, 7, 16)) == true) goto L16;
        boolean r5 = IF.A03.startsWith(A04(91, 8, 38));
        if (A0F[0].charAt(11) == 'E') goto L20;
        A0F[7] = "opGrTNmI0QvRBzLgsKXfoISibxDPDheH";
        if (r5 == false) goto L18;
    L20:
        throw new RuntimeException();
    }

    private final boolean A09(String r3) {
        int r1 = AbstractC3354Hs.A00(r3);
        if (r1 != 0) goto L5;
    L8:
        return false;
    L5:
        if (this.A0D.A90(r1) == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.EM
    public final void A13() {
        super.A13();
        this.A0D.AE2();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.EM
    public final void A14() {
        A05();
        this.A0D.pause();
        super.A14();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.EM
    public final void A15() {
        this.A0D.AEV();     // Catch: Throwable -> L13
        super.A15();     // Catch: Throwable -> L10
        this.A0U.A00();
        this.A0C.A04(this.A0U);
        String[] r2 = A0F;
        String r1 = r2[5];
        String r0 = r2[2];
        if (r1.length() != r0.length()) goto L7;
        A0F[0] = "oD9vMZ2y7vvHJ8P8Vn8jWHJMMQFHYWzQ";
        return;
    L7:
        throw new RuntimeException();
    L10:
        th = move-exception;
        this.A0U.A00();
        this.A0C.A04(this.A0U);
        throw th;
    L13:
        th = move-exception;
        super.A15();     // Catch: Throwable -> L17
        this.A0U.A00();
        this.A0C.A04(this.A0U);
        throw th;
    L17:
        th = move-exception;
        this.A0U.A00();
        this.A0C.A04(this.A0U);
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.EM
    public final void A16(long r2, boolean r4) throws C31519c {
        super.A16(r2, r4);
        this.A0D.reset();
        this.A05 = r2;
        this.A07 = true;
        this.A08 = true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.EM
    public final void A17(boolean r3) throws C31519c {
        super.A17(r3);
        this.A0C.A05(this.A0U);
        int r1 = A12().A00;
        if (r1 == 0) goto L6;
        this.A0D.A5W(r1);
        return;
    L6:
        this.A0D.A59();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final int A1B(MediaCodec r2, DG r3, Format r4, Format r5) {
        return 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final int A1C(DM r15, InterfaceC3202Bc<FrameworkMediaCrypto> r16, Format r17) throws DP {
        String r8 = r17.A0O;
        boolean r3 = false;
        if (AbstractC3354Hs.A09(r8) == true) goto L6;
        return 0;
    L6:
        if (IF.A02 < 21) goto L18;
        int r13 = 32;
    L8:
        boolean r12 = EM.A0y(r16, r17.A0H);
        int r11 = 4;
        if (r12 == false) goto L21;
        boolean r5 = A09(r8);
        int tunnelingSupport = A0F[0].charAt(11);
        if (tunnelingSupport == 69) goto L20;
        A0F[7] = "6sleKLNQpbvHoKVWyK7EUP7qImvC8hiJ";
        if (r5 == false) goto L21;
        if (r15.A7c() == null) goto L21;
        return (r13 | 8) | 4;
    L20:
        throw new RuntimeException();
    L21:
        String mimeType = A04(62, 9, 78);
        if (mimeType.equals(r8) == false) goto L26;
        if (this.A0D.A90(r17.A0A) == true) goto L26;
    L27:
        return 1;
    L26:
        if (this.A0D.A90(2) == false) goto L27;
        boolean requiresSecureDecryption = false;
        DrmInitData r2 = r17.A0H;
        if (r2 == null) goto L34;
        int tunnelingSupport2 = 0;
    L32:
        if (tunnelingSupport2 >= r2.A01) goto L34;
        requiresSecureDecryption = requiresSecureDecryption | r2.A01(tunnelingSupport2).A03;
        tunnelingSupport2 = tunnelingSupport2 + 1;
    L34:
        DG r6 = r15.A6m(r8, requiresSecureDecryption);
        if (r6 != null) goto L41;
        if (requiresSecureDecryption == true) goto L38;
        return 1;
    L38:
        if (r15.A6m(r8, false) == null) goto L65;
        return 2;
    L65:
        return 1;
    L41:
        if (r12 == true) goto L44;
        return 2;
    L44:
        if (IF.A02 < 21) goto L55;
        int r7 = r17.A0C;
        int tunnelingSupport3 = A0F[7].charAt(27);
        if (tunnelingSupport3 == 51) goto L60;
        String[] r4 = A0F;
        r4[6] = "YbsTws3ypMFNM7ai4KKw1OCVUgQ1r";
        r4[3] = "Svs1q3oiD8cOh72XtRNv";
        int r0 = -1;
        if (r7 == (-1)) goto L51;
    L49:
        int tunnelingSupport4 = r17.A0C;
        if (r6.A0G(tunnelingSupport4) == true) goto L51;
    L56:
        if (r3 == true) goto L58;
        r11 = 3;
    L58:
        return (r13 | 8) | r11;
    L51:
        int tunnelingSupport5 = r17.A05;
        if (tunnelingSupport5 == r0) goto L55;
        if (r6.A0F(r17.A05) == false) goto L56;
    L60:
        r0 = -1;
        if (r7 == (-1)) goto L51;
    L55:
        r3 = true;
        goto L56
    L18:
        r13 = 0;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final DG A1F(DM r2, Format r3, boolean r4) throws DP {
        if (A09(r3.A0O) == false) goto L8;
        DG passthroughDecoderInfo = r2.A7c();
        if (passthroughDecoderInfo == null) goto L8;
        return passthroughDecoderInfo;
    L8:
        return super.A1F(r2, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1I() throws C31519c {
        this.A0D.AE3();     // Catch: C3187An -> L4
        return;
    L4:
        e = move-exception;
        throw C31519c.A01(e, A0z());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1L(MediaCodec r11, MediaFormat r12) throws C31519c {
        MediaFormat r3 = this.A06;
        if (r3 == null) goto L8;
        String r4 = r3.getString(A04(113, 4, 45));
        String[] r2 = A0F;
        String r1 = r2[5];
        String r0 = r2[2];
        if (r1.length() != r0.length()) goto L7;
        String[] r5 = A0F;
        r5[5] = "rkxX";
        r5[2] = "9ODr";
        int i = AbstractC3354Hs.A00(r4);
        r12 = this.A06;
    L10:
        int r6 = r12.getInteger(A04(71, 13, 29));
        int r7 = r12.getInteger(A04(125, 11, 77));
        if (this.A09 == true) goto L13;
    L20:
        int[] r8 = null;
    L26:
        this.A0D.A4P(i, r6, r7, 0, r8, this.A02, this.A03);     // Catch: C3184Ak -> L23
        return;
    L23:
        e = move-exception;
        throw C31519c.A01(e, A0z());
    L13:
        if (r6 != 6) goto L20;
        int encoding = this.A00;
        if (encoding >= 6) goto L20;
        r8 = new int[encoding];
        int r9 = 0;
    L17:
        int encoding2 = this.A00;
        if (r9 >= encoding2) goto L26;
        r8[r9] = r9;
        r9 = r9 + 1;
        goto L17
    L7:
        throw new RuntimeException();
    L8:
        i = this.A04;
        goto L10
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1M(Format r4) throws C31519c {
        super.A1M(r4);
        this.A0C.A03(r4);
        if (A04(62, 9, 78).equals(r4.A0O) == false) goto L7;
        int r0 = r4.A0A;
    L5:
        this.A04 = r0;
        this.A00 = r4.A05;
        this.A02 = r4.A06;
        this.A03 = r4.A07;
        return;
    L7:
        r0 = 2;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1N(C3758Xr r6) {
        if (this.A07 == true) goto L5;
        return;
    L5:
        if (r6.A03() == false) goto L7;
        return;
    L7:
        if (Math.abs(r6.A00 - this.A05) <= 500000) goto L9;
        this.A05 = r6.A00;
    L9:
        this.A07 = false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1O(DG r5, MediaCodec r6, Format r7, MediaCrypto r8) {
        this.A01 = A01(r5, r7, A1A());
        this.A09 = A08(r5.A02);
        this.A0A = r5.A04;
        if (r5.A01 != null) goto L10;
        String r1 = A04(62, 9, 78);
    L5:
        MediaFormat r3 = A02(r7, r1, this.A01);
        r6.configure(r3, null, r8, 0);
        if (this.A0A == false) goto L9;
        this.A06 = r3;
        String r2 = A04(113, 4, 45);
        String codecMimeType = r7.A0O;
        r3.setString(r2, codecMimeType);
        return;
    L9:
        this.A06 = null;
        return;
    L10:
        r1 = r5.A01;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final void A1P(String r7, long r8, long r10) {
        this.A0C.A06(r7, r8, r10);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j
    public final boolean A1Q(long r4, long r6, MediaCodec r8, ByteBuffer r9, int r10, int r11, long r12, boolean r14) throws C31519c {
        if (this.A0A == true) goto L5;
    L8:
        if (r14 == false) goto L21;
        r8.releaseOutputBuffer(r10, false);
        this.A0U.A08++;
        this.A0D.A8U();
        return true;
    L21:
    L18:
        e = move-exception;
        throw C31519c.A01(e, A0z());
    L12:
        if (this.A0D.A8R(r9, r12) == false) goto L15;
        r8.releaseOutputBuffer(r10, false);     // Catch: C3187An -> L16 Throwable -> L18
        this.A0U.A06++;     // Catch: C3187An -> L16 Throwable -> L18
        return true;
    L15:
        return false;
    L5:
        if ((r11 & 2) == 0) goto L8;
        r8.releaseOutputBuffer(r10, false);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.EM, com.facebook.ads.redexgen.X.Y5
    public final InterfaceC3352Hq A7N() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3352Hq
    public final C31719x A7h() {
        return this.A0D.A7h();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3352Hq
    public final long A7k() {
        if (A81() != 2) goto L6;
        A05();
    L6:
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.EM, com.facebook.ads.redexgen.X.A7
    public final void A8V(int r3, Object r4) throws C31519c {
        switch(r3) {
            case 2: goto L6;
            case 3: goto L5;
            default: goto L3;
        };
    L3:
        super.A8V(r3, r4);
        return;
    L5:
        InterfaceC3188Ao r0 = this.A0D;
        r0.AFs((AT) r4);
        return;
    L6:
        this.A0D.setVolume(((Float) r4).floatValue());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.Y5
    public final boolean A91() {
        if (super.A91() == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A0D.A91() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30916j, com.facebook.ads.redexgen.X.Y5
    public final boolean A9C() {
        if (this.A0D.A8Z() == false) goto L5;
    L6:
        return true;
    L5:
        if (super.A9C() == true) goto L6;
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3352Hq
    public final C31719x AGA(C31719x r2) {
        return this.A0D.AGA(r2);
    }
}
