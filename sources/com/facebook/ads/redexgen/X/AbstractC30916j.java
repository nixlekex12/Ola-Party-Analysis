package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto;
import com.google.android.gms.location.LocationRequest;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC30916j extends EM {
    public static byte[] A0d;
    public static String[] A0e;
    public static final byte[] A0f = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaCodec A06;
    public Format A07;
    public InterfaceC3201Bb<FrameworkMediaCrypto> A08;
    public InterfaceC3201Bb<FrameworkMediaCrypto> A09;
    public DG A0A;
    public ByteBuffer A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public ByteBuffer[] A0S;
    public ByteBuffer[] A0T;
    public BC A0U;
    public final MediaCodec.BufferInfo A0V;
    public final C31639p A0W;
    public final C3758Xr A0X;
    public final C3758Xr A0Y;
    public final InterfaceC3202Bc<FrameworkMediaCrypto> A0Z;
    public final DM A0a;
    public final List<Long> A0b;
    public final boolean A0c;

    public static String A0Z(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0d, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] ^ r6) ^ 57;
        if (A0e[5].length() == 20) goto L9;
        A0e[0] = "GT4OiQXgMfCUtJ1QRZ1mZZkQ0KPtv7dD";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A0j() {
        A0d = new byte[]{85, 89, 27, 12, 13, 89, 23, 22, 89, 10, 28, 26, 12, 11, 28, 89, 29, 28, 26, 22, 29, 28, 11, 89, 24, 15, 24, 16, 21, 24, 27, 21, 28, 87, 89, 45, 11, 0, 16, 23, 30, 89, 13, 22, 89, 9, 11, 22, 26, 28, 28, 29, 89, 14, 16, 13, 17, 89, 19, 106, 106, 106, 106, 106, 107, 108, 109, 110, 104, 25, 106, 106, 24, 30, 27, 104, 111, 99, 106, 106, 106, 106, 106, 106, 107, 108, 98, 25, 31, 106, 28, 107, 105, 104, 106, 106, 106, 106, 106, 106, 107, 108, 111, 98, 98, 98, 110, 106, 30, 25, 31, 109, 107, 107, 98, 27, 106, 106, 106, 104, 28, 24, 28, 107, 25, 105, 107, 25, 105, 104, 109, 111, 30, 109, 98, 107, 108, 126, 121, 3, 47, 35, 56, 45, 44, 93, 107, 116, 57, 106, 124, 106, 106, 112, 118, 119, 57, 107, 124, 104, 108, 112, 107, 124, 106, 57, 106, 124, 122, 108, 107, 124, 57, 125, 124, 122, 118, 125, 124, 107, 57, 127, 118, 107, 57, 27, 51, 50, Utf8.REPLACEMENT_BYTE, 55, 118, 36, 51, 39, 35, Utf8.REPLACEMENT_BYTE, 36, 51, 37, 118, 55, 118, 18, 36, 59, 5, 51, 37, 37, Utf8.REPLACEMENT_BYTE, 57, 56, 27, 55, 56, 55, 49, 51, 36, 9, 33, 32, 45, 37, 7, 43, 32, 33, 39, 22, 33, 42, 32, 33, 54, 33, 54, 69, 71, 82, 36, 79, 114, 115, 100, 101, 121, 36, 107, 124, 105, 36, 110, 111, 105, 32, 34, 55, 65, 42, 23, 22, 1, 0, 28, 65, 14, 25, 12, 65, 11, 10, 12, 65, 28, 10, 12, 26, 29, 10, 42, 40, 61, 75, 40, 49, 46, 75, 36, 48, 33, 44, 42, 75, 33, 32, 38, 42, 33, 32, 55, 75, 40, 53, 86, 80, 82, 71, 49, 82, 75, 84, 49, 73, 86, 91, 90, 80, 49, 91, 90, 92, 80, 91, 90, 77, 49, 94, 73, 92, 36, 38, 51, 69, 37, 29, 2, 15, 2, 10, 69, 3, 89, 93, 95, 69, 15, 14, 8, 4, 15, 14, Utf8.REPLACEMENT_BYTE, 61, 40, 94, 62, 6, 25, 20, 25, 17, 94, 24, 66, 70, 68, 94, 20, 21, 19, 31, 20, 21, 94, 3, 21, 19, 5, 2, 21, 14, 12, 25, 111, 18, 4, 2, 111, 32, 55, 34, 111, 37, 36, 34, 4, 6, 19, 101, 24, 14, 8, 101, 42, 61, 40, 101, 47, 46, 40, 101, 56, 46, 40, 62, 57, 46, 4, 6, 19, 101, 42, 39, 39, 60, 34, 37, 37, 46, 57, 101, 61, 34, 47, 46, 36, 101, 47, 46, 40, 36, 47, 46, 57, 101, 42, 61, 40, 75, 73, 92, 42, 101, 105, 104, 107, 99, 109, 103, 42, 101, 114, 103, 42, 96, 97, 103, 107, 96, 97, 118, 42, 101, 115, 97, 119, 107, 105, 97, 110, 108, 121, 15, 64, 76, 77, 78, 70, 72, 66, 15, 64, 87, 66, 15, 69, 68, 66, 78, 69, 68, 83, 15, 64, 86, 68, 82, 78, 76, 68, 15, 82, 68, 66, 84, 83, 68, 87, 85, 64, 54, 127, 119, 119, 127, 116, 125, 54, 121, 121, 123, 54, 124, 125, 123, 119, 124, 125, 106, 114, 112, 101, 19, 90, 82, 82, 90, 81, 88, 19, 75, 82, 79, 95, 84, 78, 19, 89, 88, 94, 82, 89, 88, 79, 123, 121, 108, 26, 70, 95, 26, 66, 93, 80, 81, 91, 107, 80, 81, 87, 91, 80, 81, 70, 26, 85, 66, 87, 67, 93, 61, 81, 37, 33, 32, 58, 36, 68, 40, 92, 91, 89, 57, 39, 71, 45, 82, 90, 90, 11, 21, 117, 18, 111, 104, 104, 105, 119, 23, 110, 15, 2, 15, 104, 106, 120, 124, 96, 123, 108, 90, 108, 122, 122, 96, 102, 103, 124, 119, 126, 113, 113, 122, 115, 50, 124, 112, 106, 113, 107, 11, 7, 6, 14, 1, 15, 29, 26, 13, 43, 7, 12, 13, 11, 4, 21, 2, 6, 19, 2, 36, 8, 3, 2, 4, 93, 122, 108, 127, 119, 112, 95, 112, 122, 88, 123, 123, 122, 30, 20, 23, 13, 22, 28, 29, 10, 57, 51, 48, 42, 49, 59, 58, 45, 0, 51, 43, 58, 107, 105, 120, 65, 105, 104, 101, 109, 79, 126, 117, 124, 120, 99, 1, 3, 18, 53, 18, 7, 18, 3, 79, 90, 71, 93, 88, 77, 90, 62, 52, 100, 102, 102, 102, 102, 107, 103, 105, 102, 122, 68, 83, 90, 83, 87, 69, 83, 101, 83, 69, 69, 95, 89, 88, 55, 48, 37, 54, 48, 7, 43, 32, 33, 39, 104, 117, 112, 125, 108, 117, 125, 73, 87, 90, 74, 86};
    }

    public abstract int A1B(MediaCodec r1, DG r2, Format r3, Format r4);

    public abstract int A1C(DM r1, InterfaceC3202Bc<FrameworkMediaCrypto> r2, Format r3) throws DP;

    public abstract void A1L(MediaCodec r1, MediaFormat r2) throws C31519c;

    public abstract void A1N(C3758Xr r1);

    public abstract void A1O(DG r1, MediaCodec r2, Format r3, MediaCrypto r4) throws DP;

    public abstract void A1P(String r1, long r2, long r4);

    public abstract boolean A1Q(long r1, long r3, MediaCodec r5, ByteBuffer r6, int r7, int r8, long r9, boolean r11) throws C31519c;

    static {
        A0e = new String[]{"el1NIdjJdnQk8rQ7yI3DLJMJGUNGpsaL", "cMnDkAErKs2M6cVzDcwdPqTaRDuVL2G6", "3Ljz1yFix4teFI07gFBJ1ZVJZ4Elk", "rfweshkfyu7YGNu9gmTN5aJbUxr0jD44", "UwDJ5OwzyxxJZbvw2og9SG", "E", "kELoxR7DFwuexd5ZjpenISH", "LMGopoJZLCWwOw1IQPtLBjMdbqq8sxxW"};
        A0j();
        A0f = IF.A0h(A0Z(59, 76, 99));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public AbstractC30916j(int r4, DM r5, InterfaceC3202Bc<FrameworkMediaCrypto> r6, boolean r7) {
        super(r4);
        if (IF.A02 < 16) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A0a = (DM) AbstractC3336Ha.A01(r5);
        this.A0Z = r6;
        this.A0c = r7;
        this.A0X = new C3758Xr(0);
        this.A0Y = C3758Xr.A02();
        this.A0W = new C31639p();
        this.A0b = new ArrayList();
        this.A0V = new MediaCodec.BufferInfo();
        this.A01 = 0;
        this.A02 = 0;
        return;
    L7:
        r0 = false;
        goto L5
    }

    private int A0W(String r5) {
        if (IF.A02 > 25) goto L17;
        if (A0Z(255, 25, 86).equals(r5) == false) goto L17;
        if (IF.A06.startsWith(A0Z(617, 7, 3)) == false) goto L9;
        return 2;
    L9:
        if (IF.A06.startsWith(A0Z(589, 7, 41)) == false) goto L11;
        return 2;
    L11:
        if (IF.A06.startsWith(A0Z(596, 7, 80)) == false) goto L13;
        return 2;
    L13:
        if (IF.A06.startsWith(A0Z(610, 7, 97)) == false) goto L17;
        return 2;
    L17:
        if (IF.A02 < 24) goto L19;
        return 0;
    L19:
        if (A0Z(330, 22, 82).equals(r5) == false) goto L21;
    L22:
        String r3 = IF.A03;
        if (A0Z(689, 8, 65).equals(r3) == true) goto L30;
        String r4 = IF.A03;
        if (A0Z(697, 12, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY).equals(r4) == true) goto L37;
        String r6 = IF.A03;
        if (A0Z(731, 7, 17).equals(r6) == true) goto L38;
        String r7 = IF.A03;
        if (A0Z(774, 7, 37).equals(r7) == false) goto L41;
        return 1;
    L41:
        return 0;
    L38:
        return 1;
    L37:
        return 1;
    L30:
        return 1;
    L21:
        if (A0Z(352, 29, 73).equals(r5) == true) goto L22;
        return 0;
    }

    private final long A0X() {
        return 0;
    }

    public static MediaCodec.CryptoInfo A0Y(C3758Xr r6, int r7) {
        MediaCodec.CryptoInfo r8 = r6.A02.A02();
        if (r7 != 0) goto L6;
        return r8;
    L6:
        if (r8.numBytesOfClearData != null) goto L8;
        r8.numBytesOfClearData = new int[1];
    L8:
        int[] r5 = r8.numBytesOfClearData;
        int r3 = r5[0];
        if (A0e[2].length() == 1) goto L13;
        String[] r2 = A0e;
        r2[7] = "NOzrMPRB76F8DdbUb3OPVPb4rTNpEGvY";
        r2[3] = "IDmZDsJhwqXuUzopfYWLVElAjmr2DtdU";
        r5[0] = r3 + r7;
        return r8;
    L13:
        throw new RuntimeException();
    }

    private ByteBuffer A0a(int r5) {
        if (IF.A02 >= 21) goto L5;
        ByteBuffer r3 = this.A0S[r5];
        String[] r2 = A0e;
        String r1 = r2[4];
        String r0 = r2[6];
        if (r1.length() == r0.length()) goto L11;
        String[] r4 = A0e;
        r4[7] = "akmimywpCQzy2zgGqC6e1Zi0HtFx9MqZ";
        r4[3] = "4g16x1WFaX1F1Ai56lyJAgpz1Kjl0dDQ";
        return r3;
    L11:
        throw new RuntimeException();
    L5:
        return this.A06.getInputBuffer(r5);
    }

    private ByteBuffer A0b(int r3) {
        if (IF.A02 < 21) goto L7;
        return this.A06.getOutputBuffer(r3);
    L7:
        return this.A0T[r3];
    }

    private void A0c() {
        if (IF.A02 >= 21) goto L10;
        this.A0S = this.A06.getInputBuffers();
        MediaCodec r3 = this.A06;
        if (A0e[5].length() == 20) goto L9;
        A0e[2] = "BQUwUvW99pDNY9ExELsrhPAvhUrne6";
        this.A0T = r3.getOutputBuffers();
        return;
    L9:
        throw new RuntimeException();
    }

    private void A0d() throws C31519c {
        if (this.A02 != 2) goto L6;
        A1H();
        A1J();
        return;
    L6:
        this.A0N = true;
        A1I();
    }

    private void A0e() {
        if (IF.A02 >= 21) goto L6;
        this.A0T = this.A06.getOutputBuffers();
        return;
    }

    private void A0f() throws C31519c {
        MediaFormat r4 = this.A06.getOutputFormat();
        if (this.A00 == 0) goto L11;
        if (r4.getInteger(A0Z(781, 5, 7)) != 32) goto L11;
        if (r4.getInteger(A0Z(744, 6, 55)) != 32) goto L11;
        this.A0O = true;
        return;
    L11:
        if (this.A0I == false) goto L13;
        r4.setInteger(A0Z(638, 13, 38), 1);
    L13:
        A1L(this.A06, r4);
    }

    private void A0g() {
        if (IF.A02 >= 21) goto L6;
        this.A0S = null;
        this.A0T = null;
        return;
    }

    private void A0h() {
        this.A03 = -1;
        this.A0X.A01 = null;
    }

    private void A0i() {
        this.A04 = -1;
        this.A0B = null;
    }

    private void A0k(DI r2) throws C31519c {
        throw C31519c.A01(r2, A0z());
    }

    private boolean A0l() throws C31519c {
        MediaCodec r6 = this.A06;
        if (r6 != null) goto L5;
    L8:
        return false;
    L5:
        if (this.A02 == 2) goto L8;
        if (this.A0M == true) goto L8;
        if (this.A03 >= 0) goto L15;
        int r1 = r6.dequeueInputBuffer(0);
        this.A03 = r1;
        if (r1 >= 0) goto L14;
        return false;
    L14:
        this.A0X.A01 = A0a(r1);
        this.A0X.A07();
    L15:
        int r7 = this.A02;
        if (A0e[2].length() == 1) goto L113;
        A0e[0] = "BGv06lkWwG6z0hSmECPMwAj0xiUhKKMm";
        if (r7 != 1) goto L25;
        if (this.A0G == false) goto L23;
    L21:
        this.A02 = 2;
        return false;
    L23:
        this.A0K = true;
        this.A06.queueInputBuffer(this.A03, 0, 0, 0, 4);
        A0h();
        goto L21
    L25:
        if (this.A0C == false) goto L28;
        this.A0C = false;
        ByteBuffer r3 = this.A0X.A01;
        byte[] r2 = A0f;
        r3.put(r2);
        this.A06.queueInputBuffer(this.A03, 0, r2.length, 0, 0);
        A0h();
        this.A0J = true;
        return true;
    L28:
        int r8 = 0;
        if (this.A0R == false) goto L37;
        int r9 = -4;
        if (A0e[2].length() == 1) goto L111;
        A0e[0] = "cWcFMDoxN8Aku4bywP95fMqNRICNv17K";
    L34:
        if (r9 != (-3)) goto L48;
        return false;
    L48:
        if (r9 != (-5)) goto L55;
        if (this.A01 != 2) goto L52;
        this.A0X.A07();
        this.A01 = 1;
    L52:
        A1M(this.A0W.A00);
        return true;
    L55:
        if (this.A0X.A04() == false) goto L76;
        if (this.A01 != 2) goto L59;
        this.A0X.A07();
        this.A01 = 1;
    L59:
        this.A0M = true;
        boolean r10 = this.A0J;
        if (A0e[1].charAt(18) == 'w') goto L64;
        if (r10 == true) goto L114;
    L62:
        A0d();
        return false;
    L114:
    L72:
        e = move-exception;
        throw C31519c.A01(e, A0z());
    L68:
        if (this.A0G == true) goto L71;
        this.A0K = true;     // Catch: MediaCodec.CryptoException -> L72
        this.A06.queueInputBuffer(this.A03, 0, 0, 0, 4);     // Catch: MediaCodec.CryptoException -> L72
        A0h();     // Catch: MediaCodec.CryptoException -> L72
    L71:
        return false;
    L64:
        A0e[5] = "IK13ew4";
        if (r10 == true) goto L114;
    L76:
        if (this.A0Q == false) goto L88;
        C3758Xr r11 = this.A0X;
        if (A0e[0].charAt(8) == 's') goto L85;
        A0e[0] = "ywBWkcBFyHyOTxmikBGNQ7ElC4JSn47y";
        if (r11.A05() == true) goto L88;
    L81:
        this.A0X.A07();
        if (this.A01 != 2) goto L84;
        this.A01 = 1;
    L84:
        return true;
    L85:
        String[] r12 = A0e;
        r12[7] = "uqwAh7OiLzrqYCdIK7FE27Aq9dnmjoOb";
        r12[3] = "CGhJEeUUTBGplB6hh3d6N38sXeZGKtI8";
        if (r11.A05() == false) goto L81;
    L88:
        this.A0Q = false;
        boolean r5 = this.A0X.A0A();
        boolean r4 = A0v(r5);
        this.A0R = r4;
        if (r4 == false) goto L92;
        return false;
    L92:
        if (this.A0D == false) goto L116;
        if (r5 == true) goto L116;
        AbstractC3357Hv.A0A(this.A0X.A01);
        if (this.A0X.A01.position() != 0) goto L97;
        return true;
    L97:
        this.A0D = false;
    L116:
        long r13 = this.A0X.A00;     // Catch: MediaCodec.CryptoException -> L107
        if (this.A0X.A03() == false) goto L101;
        this.A0b.add(Long.valueOf(r13));     // Catch: MediaCodec.CryptoException -> L107
    L101:
        this.A0X.A08();     // Catch: MediaCodec.CryptoException -> L107
        A1N(this.A0X);     // Catch: MediaCodec.CryptoException -> L107
        if (r5 == false) goto L104;
        this.A06.queueSecureInputBuffer(this.A03, 0, A0Y(this.A0X, r8), r13, 0);     // Catch: MediaCodec.CryptoException -> L107
    L105:
        A0h();     // Catch: MediaCodec.CryptoException -> L107
        this.A0J = true;     // Catch: MediaCodec.CryptoException -> L107
        this.A01 = 0;     // Catch: MediaCodec.CryptoException -> L107
        this.A0U.A04++;     // Catch: MediaCodec.CryptoException -> L107
        return true;
    L104:
        this.A06.queueInputBuffer(this.A03, 0, this.A0X.A01.limit(), r13, 0);     // Catch: MediaCodec.CryptoException -> L107
    L107:
        e = move-exception;
        throw C31519c.A01(e, A0z());
    L111:
        throw new RuntimeException();
    L37:
        if (this.A01 != 1) goto L43;
        int result = 0;
    L40:
        if (result >= this.A07.A0P.size()) goto L42;
        this.A0X.A01.put(this.A07.A0P.get(result));
        result = result + 1;
        goto L40
    L42:
        this.A01 = 2;
    L43:
        r8 = this.A0X.A01.position();
        C31639p r14 = this.A0W;
        if (A0e[5].length() == 20) goto L46;
        String[] r15 = A0e;
        r15[7] = "GMhmsEJxFGP4UGYwyrNMJ7ABPSyH92Wb";
        r15[3] = "9vGc1NAfm636mRfTzlbxXXygjN4bGT7w";
        r9 = A11(r14, this.A0X, false);
        goto L34
    L46:
        String[] r16 = A0e;
        r16[4] = "jZbWd1eO6yZY8R9xWwlVER";
        r16[6] = "QWk96bCMj56V6fYDRZTqXno";
        r9 = A11(r14, this.A0X, false);
        goto L34
    L113:
        throw new RuntimeException();
    }

    private boolean A0m() {
        if (this.A04 < 0) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean A0n(long r6) {
        int r4 = this.A0b.size();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L13;
        if (this.A0b.get(r3).longValue() == r6) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        this.A0b.remove(r3);
        int i = A0e[1].charAt(18);
        if (i != 119) goto L9;
        A0e[5] = "GAQPkPxILqrNxqRn";
        return true;
    L9:
        throw new RuntimeException();
    L13:
        return false;
    }

    private boolean A0o(long r21, long r23) throws C31519c {
        if (A0m() == true) goto L61;
        if (this.A0F == true) goto L7;
    L13:
        int r6 = this.A06.dequeueOutputBuffer(this.A0V, A0X());
    L14:
        if (r6 < 0) goto L26;
        if (this.A0O == false) goto L19;
        this.A0O = false;
        this.A06.releaseOutputBuffer(r6, false);
        return true;
    L19:
        int outputIndex = this.A0V.size;
        if (outputIndex != 0) goto L54;
        int outputIndex2 = this.A0V.flags;
        if ((outputIndex2 & 4) == 0) goto L54;
        A0d();
        return false;
    L54:
        this.A04 = r6;
        ByteBuffer r1 = A0b(r6);
        this.A0B = r1;
        if (r1 == null) goto L59;
        int outputIndex3 = this.A0V.offset;
        r1.position(outputIndex3);
        ByteBuffer r7 = this.A0B;
        int r5 = this.A0V.offset;
        int outputIndex4 = this.A0V.size;
        int r8 = r5 + outputIndex4;
        if (A0e[2].length() == 1) goto L81;
        String[] r2 = A0e;
        r2[4] = "FaJE2XiArfhYqeNyfkTyaQ";
        r2[6] = "HvmGKe0EFE5f200jghUPQNW";
        r7.limit(r8);
    L81:
        throw new RuntimeException();
    L59:
        this.A0P = A0n(this.A0V.presentationTimeUs);
        goto L61
    L26:
        if (A0e[5].length() == 20) goto L81;
        A0e[1] = "HT1pBWWLOYy8PEf8scwcSavywhmMK5P3";
        if (r6 != (-2)) goto L35;
        A0f();
        String[] r3 = A0e;
        String r4 = r3[4];
        String r0 = r3[6];
        int r9 = r4.length();
        int outputIndex5 = r0.length();
        if (r9 == outputIndex5) goto L33;
        A0e[5] = "todLl0dSZi0vPTtgICo1ottwNzErViL";
        return true;
    L33:
        return true;
    L35:
        if (A0e[0].charAt(8) == 's') goto L53;
        A0e[5] = "4PVEqwR";
        if (r6 != (-3)) goto L40;
        A0e();
        return true;
    L40:
        boolean r10 = this.A0G;
        if (A0e[0].charAt(8) == 's') goto L51;
        A0e[1] = "oPTnjsm2EBoNSW7B2QwBvulptlCCgQiW";
        if (r10 == true) goto L45;
    L49:
        return false;
    L45:
        if (this.A0M == false) goto L47;
    L48:
        A0d();
        goto L49
    L47:
        if (this.A02 != 2) goto L49;
    L51:
        throw new RuntimeException();
    L53:
        throw new RuntimeException();
    L7:
        if (this.A0K == false) goto L13;
        r6 = this.A06.dequeueOutputBuffer(this.A0V, A0X());     // Catch: IllegalStateException -> L9
    L9:
        A0d();
        if (this.A0N == false) goto L12;
        A1H();
    L12:
        return false;
    L61:
        if (this.A0F == true) goto L63;
    L69:
        boolean processedOutputBuffer = A1Q(r21, r23, this.A06, this.A0B, this.A04, this.A0V.flags, this.A0V.presentationTimeUs, this.A0P);
    L70:
        if (processedOutputBuffer == false) goto L79;
        A1K(this.A0V.presentationTimeUs);
        if ((this.A0V.flags & 4) == 0) goto L77;
        boolean processedOutputBuffer2 = true;
    L74:
        A0i();
        if (processedOutputBuffer2 == true) goto L78;
        return true;
    L78:
        A0d();
        goto L79
    L77:
        processedOutputBuffer2 = false;
    L79:
        return false;
    L63:
        if (this.A0K == false) goto L69;
        processedOutputBuffer = A1Q(r21, r23, this.A06, this.A0B, this.A04, this.A0V.flags, this.A0V.presentationTimeUs, this.A0P);     // Catch: IllegalStateException -> L65
    L65:
        A0d();
        if (this.A0N == false) goto L68;
        A1H();
    L68:
        return false;
    }

    public static boolean A0p(DG r4) {
        String r3 = r4.A02;
        if (IF.A02 > 17) goto L8;
        String name = A0Z(565, 24, 13);
        if (name.equals(r3) == true) goto L16;
        String name2 = A0Z(418, 31, 114);
        if (name2.equals(r3) == false) goto L8;
    L16:
        return true;
    L8:
        String r5 = IF.A05;
        String name3 = A0Z(139, 6, 123);
        if (name3.equals(r5) == false) goto L18;
        String r6 = A0Z(135, 4, 19);
        String name4 = A0e[5];
        if (name4.length() == 20) goto L20;
        String[] r2 = A0e;
        r2[4] = "ta8dfTbq5GbSxrQo9R7BCH";
        r2[6] = "TLzt7USKw6C8aMs6TrECz9n";
        String name5 = IF.A06;
        if (r6.equals(name5) == false) goto L18;
        if (r4.A05 == false) goto L18;
    L20:
        throw new RuntimeException();
    L18:
        return false;
    }

    public static boolean A0q(String r4) {
        if (IF.A02 > 23) goto L7;
        if (A0Z(540, 25, 4).equals(r4) == false) goto L7;
    L14:
        return true;
    L7:
        if (IF.A02 > 19) goto L16;
        String r3 = IF.A03;
        if (A0Z(738, 6, 111).equals(r3) == false) goto L16;
        if (A0Z(449, 31, 61).equals(r4) == true) goto L14;
        if (A0Z(480, 38, 24).equals(r4) == true) goto L14;
    L16:
        return false;
    }

    public static boolean A0r(String r3) {
        if (IF.A02 == 21) goto L5;
    L8:
        return false;
    L5:
        if (A0Z(518, 22, 33).equals(r3) == false) goto L8;
        return true;
    }

    public static boolean A0s(String r4) {
        if (IF.A02 >= 18) goto L5;
    L18:
        return true;
    L5:
        if (IF.A02 != 18) goto L11;
        if (A0Z(381, 15, 120).equals(r4) == true) goto L18;
        if (A0Z(396, 22, 114).equals(r4) == true) goto L18;
    L11:
        if (IF.A02 == 19) goto L13;
    L20:
        return false;
    L13:
        if (IF.A06.startsWith(A0Z(603, 7, 83)) == false) goto L20;
        if (A0Z(237, 18, 51).equals(r4) == true) goto L18;
        if (A0Z(255, 25, 86).equals(r4) == false) goto L20;
        goto L18
    }

    public static boolean A0t(String r3, Format r4) {
        if (IF.A02 < 21) goto L5;
    L10:
        return false;
    L5:
        if (r4.A0P.isEmpty() == false) goto L10;
        if (A0Z(305, 25, 38).equals(r3) == false) goto L10;
        return true;
    }

    public static boolean A0u(String r4, Format r5) {
        if (IF.A02 <= 18) goto L5;
    L9:
        return false;
    L5:
        if (r5.A05 != 1) goto L9;
        if (A0Z(280, 25, 92).equals(r4) == false) goto L9;
        return true;
    }

    private boolean A0v(boolean r4) throws C31519c {
        if (0 == 0) goto L7;
        if (r4 == true) goto L9;
        if (this.A0c == true) goto L7;
    L9:
        throw new NullPointerException(A0Z(723, 8, 95));
    L7:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public void A13() {
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public void A14() {
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public void A15() {
        this.A07 = null;
        A1H();     // Catch: Throwable -> L4
        if (0 == 0) goto L49;
    L36:
        th = move-exception;
        if (0 != 0) goto L40;
    L46:
        this.A08 = null;
        this.A09 = null;
        throw th;
    L40:
        if (0 == 0) goto L46;
    L43:
        th = move-exception;
        this.A08 = null;
        this.A09 = null;
        throw th;
    L42:
        throw new NullPointerException(A0Z(750, 14, 15));     // Catch: Throwable -> L43
    L35:
        throw new NullPointerException(A0Z(750, 14, 15));     // Catch: Throwable -> L36
    L49:
        if (0 != 0) goto L51;
    L57:
        this.A08 = null;
        this.A09 = null;
        return;
    L51:
        if (0 == 0) goto L57;
    L54:
        th = move-exception;
        this.A08 = null;
        this.A09 = null;
        throw th;
    L53:
        throw new NullPointerException(A0Z(750, 14, 15));     // Catch: Throwable -> L54
    L4:
        th = move-exception;
        if (0 == 0) goto L22;
    L9:
        th = move-exception;
        if (0 != 0) goto L13;
    L19:
        this.A08 = null;
        this.A09 = null;
        throw th;
    L13:
        if (0 == 0) goto L19;
    L16:
        th = move-exception;
        this.A08 = null;
        this.A09 = null;
        throw th;
    L15:
        throw new NullPointerException(A0Z(750, 14, 15));     // Catch: Throwable -> L16
    L8:
        throw new NullPointerException(A0Z(750, 14, 15));     // Catch: Throwable -> L9
    L22:
        if (0 != 0) goto L24;
    L30:
        this.A08 = null;
        this.A09 = null;
        throw th;
    L24:
        if (0 == 0) goto L30;
    L27:
        th = move-exception;
        this.A08 = null;
        this.A09 = null;
        throw th;
    L26:
        throw new NullPointerException(A0Z(750, 14, 15));     // Catch: Throwable -> L27
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public void A16(long r2, boolean r4) throws C31519c {
        this.A0M = false;
        this.A0N = false;
        if (this.A06 == null) goto L6;
        A1G();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.EM
    public void A17(boolean r2) throws C31519c {
        this.A0U = new BC();
    }

    public final MediaCodec A1D() {
        return this.A06;
    }

    public final DG A1E() {
        return this.A0A;
    }

    public DG A1F(DM r2, Format r3, boolean r4) throws DP {
        return r2.A6m(r3.A0O, r4);
    }

    public void A1G() throws C31519c {
        this.A05 = -9223372036854775807L;
        A0h();
        A0i();
        this.A0Q = true;
        this.A0R = false;
        this.A0P = false;
        this.A0b.clear();
        this.A0C = false;
        this.A0O = false;
        if (this.A0H == false) goto L5;
    L8:
        A1H();
        A1J();
    L10:
        if (this.A0L == true) goto L12;
        return;
    L12:
        if (this.A07 == null) goto L20;
        this.A01 = 1;
        return;
    L20:
        return;
    L5:
        if (this.A0E == false) goto L16;
        if (this.A0K == true) goto L8;
    L16:
        if (this.A02 == 0) goto L18;
        A1H();
        A1J();
        goto L10
    L18:
        this.A06.flush();
        this.A0J = false;
        goto L10
    }

    public void A1H() {
        this.A05 = -9223372036854775807L;
        A0h();
        A0i();
        this.A0R = false;
        this.A0P = false;
        this.A0b.clear();
        A0g();
        this.A0A = null;
        this.A0L = false;
        this.A0J = false;
        this.A0D = false;
        this.A0H = false;
        this.A00 = 0;
        this.A0G = false;
        this.A0E = false;
        this.A0I = false;
        this.A0C = false;
        this.A0O = false;
        this.A0K = false;
        this.A01 = 0;
        this.A02 = 0;
        if (this.A06 == null) goto L59;
        this.A0U.A01++;
        this.A06.stop();     // Catch: Throwable -> L31
        this.A06.release();     // Catch: Throwable -> L16
        this.A06 = null;
        if (0 != 0) goto L10;
        return;
    L10:
        if (0 == 0) goto L75;
    L13:
        th = move-exception;
        this.A08 = null;
        throw th;
    L12:
        throw new NullPointerException(A0Z(750, 14, 15));     // Catch: Throwable -> L13
    L75:
        return;
    L16:
        th = move-exception;
        this.A06 = null;
        if (0 != 0) goto L20;
    L30:
        throw th;
    L20:
        if (A0e[1].charAt(18) != 'w') goto L22;
        A0e[1] = "xSjaYNEZ4qh1ZPx8xTwjTufaVWwElX5P";
        if (0 == 0) goto L30;
    L27:
        th = move-exception;
        this.A08 = null;
        throw th;
    L26:
        throw new NullPointerException(A0Z(750, 14, 15));     // Catch: Throwable -> L27
    L22:
        throw new RuntimeException();
    L31:
        th = move-exception;
        this.A06.release();     // Catch: Throwable -> L48
        this.A06 = null;
        if (0 == 0) goto L47;
        String[] r2 = A0e;
        if (r2[4].length() == r2[6].length()) goto L40;
        A0e[1] = "DpnT2etBhelIXAl4LKwzAMEbQbMU5HtS";
        if (0 == 0) goto L47;
    L64:
    L44:
        th = move-exception;
        this.A08 = null;
        throw th;
    L43:
        throw new NullPointerException(A0Z(750, 14, 15));     // Catch: Throwable -> L44
    L40:
        A0e[2] = "TXp75XLN6vD6SaWS";
        if (0 != 0) goto L64;
    L47:
        throw th;
    L48:
        th = move-exception;
        this.A06 = null;
        if (0 != 0) goto L52;
    L58:
        throw th;
    L52:
        if (0 == 0) goto L58;
    L55:
        th = move-exception;
        this.A08 = null;
        throw th;
    L54:
        throw new NullPointerException(A0Z(750, 14, 15));     // Catch: Throwable -> L55
    }

    public void A1I() throws C31519c {
    }

    public final void A1J() throws C31519c {
        if (this.A06 != null) goto L6;
        Format r1 = this.A07;
        if (r1 == null) goto L48;
        this.A08 = null;
        String r6 = r1.A0O;
        String[] r2 = A0e;
        if (r2[7].charAt(15) == r2[3].charAt(15)) goto L43;
        String[] r3 = A0e;
        r3[7] = "pTVSxclXptnWdkcsOldSnbHbt080oNsP";
        r3[3] = "3A2dqVKC7anzB9bdQIqtLGHUlM9PHMrl";
        if (0 == 0) goto L14;
        throw new NullPointerException(A0Z(709, 14, 53));
    L14:
        if (this.A0A != null) goto L29;
        DG r4 = A1F(this.A0a, this.A07, false);     // Catch: DP -> L25
        this.A0A = r4;     // Catch: DP -> L25
        if (r4 != null) goto L22;
        if (0 == 0) goto L22;
        DG r5 = A1F(this.A0a, this.A07, false);     // Catch: DP -> L25
        this.A0A = r5;     // Catch: DP -> L25
        if (r5 == null) goto L22;
        Log.w(A0Z(219, 18, 125), A0Z(145, 40, 32) + r6 + A0Z(0, 58, 64) + this.A0A.A02 + A0Z(58, 1, 4));     // Catch: DP -> L25
    L22:
        if (this.A0A != null) goto L29;
        A0k(new DI(this.A07, null, false, -49999));
        throw null;
    L25:
        e = move-exception;
        A0k(new DI(this.A07, e, false, -49998));
        throw null;
    L29:
        if (A1R(this.A0A) == true) goto L31;
        return;
    L31:
        String r9 = this.A0A.A02;
        this.A00 = A0W(r9);
        this.A0D = A0t(r9, this.A07);
        this.A0H = A0s(r9);
        this.A0G = A0p(this.A0A);
        this.A0E = A0q(r9);
        this.A0F = A0r(r9);
        this.A0I = A0u(r9, this.A07);
        long r7 = SystemClock.elapsedRealtime();     // Catch: Exception -> L39
        IC.A02(A0Z(665, 12, 94) + r9);     // Catch: Exception -> L39
        this.A06 = MediaCodec.createByCodecName(r9);     // Catch: Exception -> L39
        IC.A00();     // Catch: Exception -> L39
        IC.A02(A0Z(651, 14, 81));     // Catch: Exception -> L39
        A1O(this.A0A, this.A06, this.A07, null);     // Catch: Exception -> L39
        IC.A00();     // Catch: Exception -> L39
        IC.A02(A0Z(764, 10, 125));     // Catch: Exception -> L39
        this.A06.start();     // Catch: Exception -> L39
        IC.A00();     // Catch: Exception -> L39
        long r10 = SystemClock.elapsedRealtime();     // Catch: Exception -> L39
        A1P(r9, r10, r10 - r7);     // Catch: Exception -> L39
        A0c();     // Catch: Exception -> L39
        if (A81() != 2) goto L38;
        long r8 = SystemClock.elapsedRealtime() + 1000;
    L36:
        this.A05 = r8;
        A0h();
        A0i();
        this.A0Q = true;
        this.A0U.A00++;
        return;
    L38:
        r8 = -9223372036854775807L;
    L39:
        e = move-exception;
        A0k(new DI(this.A07, e, false, r9));
        throw null;
    L43:
        throw new RuntimeException();
    L48:
        return;
    }

    public void A1K(long r1) {
    }

    public void A1M(Format r7) throws C31519c {
        Format r4 = this.A07;
        this.A07 = r7;
        DrmInitData r2 = r7.A0H;
        if (r4 != null) goto L13;
        DrmInitData r0 = null;
    L6:
        if ((!IF.A0g(r2, r0)) == false) goto L17;
        Format oldFormat = this.A07;
        if (oldFormat.A0H != null) goto L10;
        this.A09 = null;
        goto L17
    L10:
        if (0 == 0) goto L15;
        Looper.myLooper();
        throw new NullPointerException(A0Z(624, 14, 48));
    L15:
        throw C31519c.A01(new IllegalStateException(A0Z(185, 34, 111)), A0z());
    L17:
        boolean r5 = false;
        if (0 != 0) goto L40;
        MediaCodec r3 = this.A06;
        if (r3 == null) goto L40;
        DG r1 = this.A0A;
        Format oldFormat2 = this.A07;
        switch(A1B(r3, r1, r4, oldFormat2)) {
            case 0: goto L40;
            case 1: goto L39;
            case 2: goto L24;
            case 3: goto L25;
            default: goto L24;
        };
    L25:
        r5 = true;
        this.A0L = true;
        if (A0e[1].charAt(18) != 'w') goto L28;
        A0e[5] = "470Pj9QxuaVscsy8pk25MlpSOfE9YJj";
        this.A01 = 1;
        int r6 = this.A00;
        if (r6 == 2) goto L36;
        if (r6 != 1) goto L38;
        Format oldFormat3 = this.A07;
        if (oldFormat3.A0F != r4.A0F) goto L38;
        Format oldFormat4 = this.A07;
        if (oldFormat4.A08 == r4.A08) goto L36;
    L38:
        boolean r8 = false;
    L37:
        this.A0C = r8;
    L36:
        r8 = true;
        goto L37
    L28:
        throw new RuntimeException();
    L39:
        r5 = true;
        goto L40
    L24:
        throw new IllegalStateException();
    L40:
        if (r5 == false) goto L42;
        return;
    L42:
        if (this.A0J == false) goto L45;
        this.A02 = 1;
        return;
    L45:
        A1H();
        A1J();
        return;
    L13:
        r0 = r4.A0H;
        goto L6
    }

    public boolean A1R(DG r2) {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public boolean A91() {
        return this.A0N;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public boolean A9C() {
        if (this.A07 != null) goto L5;
    L16:
        return false;
    L5:
        if (this.A0R == true) goto L16;
        if (A19() == false) goto L9;
    L14:
        return true;
    L9:
        if (A0m() == true) goto L14;
        if (this.A05 == (-9223372036854775807L)) goto L16;
        if (SystemClock.elapsedRealtime() >= this.A05) goto L16;
        goto L14
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void AFB(long r7, long r9) throws C31519c {
        if (this.A0N == false) goto L11;
        A1I();
        String[] r2 = A0e;
        if (r2[4].length() == r2[6].length()) goto L9;
        A0e[0] = "lwFTUI1opuqPhbxVYngJAvB4EigDaO53";
        return;
    L9:
        throw new RuntimeException();
    L11:
        if (this.A07 != null) goto L15;
        this.A0Y.A07();
        int result = A11(this.A0W, this.A0Y, true);
        if (result != (-5)) goto L37;
        A1M(this.A0W.A00);
        goto L15
    L37:
        if (result != (-4)) goto L40;
        AbstractC3336Ha.A04(this.A0Y.A04());
        this.A0M = true;
        A0d();
        return;
    L40:
        return;
    L15:
        A1J();
        String[] r3 = A0e;
        if (r3[4].length() == r3[6].length()) goto L23;
        A0e[0] = "eroLcdOpjUP85EYGmYhVy7jJ6XqjjMHN";
        if (this.A06 == null) goto L30;
    L19:
        IC.A02(A0Z(677, 12, 39));
    L21:
        if (A0o(r7, r9) == true) goto L21;
    L27:
        if (A0l() == true) goto L27;
        IC.A00();
    L33:
        this.A0U.A00();
        return;
    L30:
        this.A0U.A07 += A10(r7);
        this.A0Y.A07();
        int result2 = A11(this.A0W, this.A0Y, false);
        if (result2 != (-5)) goto L35;
        A1M(this.A0W.A00);
        goto L33
    L35:
        if (result2 != (-4)) goto L33;
        AbstractC3336Ha.A04(this.A0Y.A04());
        this.A0M = true;
        A0d();
        goto L33
    L23:
        A0e[1] = "qeXDyPBokWYcVwHFGawdRvPvaKboAA5h";
        if (this.A06 == null) goto L30;
        goto L30
    }

    @Override // com.facebook.ads.redexgen.X.AA
    public final int AGe(Format r3) throws C31519c {
        return A1C(this.A0a, null, r3);
    L4:
        e = move-exception;
        throw C31519c.A01(e, A0z());
    }

    @Override // com.facebook.ads.redexgen.X.EM, com.facebook.ads.redexgen.X.AA
    public final int AGg() {
        return 8;
    }
}
