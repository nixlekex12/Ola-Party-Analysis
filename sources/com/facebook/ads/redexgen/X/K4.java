package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class K4 {
    public static byte[] A07;
    public static final ThreadFactoryC3450Lr A08 = null;
    public static final Executor A09 = null;
    public static final AtomicReference<K8> A0A = null;
    public long A00;
    public K3 A01;
    public Map<String, String> A02;
    public final C2S A03;
    public final C3780Yn A04;
    public final K5 A05;
    public final String A06;

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 80);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0A() {
        A07 = new byte[]{57, 62, 105, 111, 51, 62, 51, 122, 105, 107, 119, 117, 78, 65, 68, 72, 67, 89, 82, 95, 72, 92, 88, 72, 94, 89, 82, 68, 73, 98, 88, 11, 121, 101, 17, 11, 100, 101, 10, 108, 99, 102, 102, 10, 88, 79, 73, 79, 67, 92, 79, 78, 20, 53, 122, 28, 51, 54, 54, 122, Utf8.REPLACEMENT_BYTE, 40, 40, 53, 40, 122, 57, 53, 62, Utf8.REPLACEMENT_BYTE, 122, 1, 127, 41, 7, 122, 127, 41, 15, 13, 6, 13, 26, 1, 11, 81, 90, 75, 72, 80, 77, 84, 40, 41, 0, 47, 42, 42, 14, 41, 41, 45, 41, 43, 54, 47, 48, 61, 60};
    }

    static {
        A0A();
        ThreadFactoryC3450Lr r0 = new ThreadFactoryC3450Lr();
        A08 = r0;
        A09 = Executors.newCachedThreadPool(r0);
        A0A = new AtomicReference();
    }

    public K4(C3780Yn r2) {
        this(r2, C2T.A00(r2.A01()));
    }

    public K4(C3780Yn r3, C2S r4) {
        this.A00 = -1;
        this.A04 = r3;
        this.A05 = K5.A00();
        this.A06 = K9.A01(r3);
        this.A03 = r4;
    }

    public static /* synthetic */ long A00(K4 r1) {
        return r1.A00;
    }

    public static /* synthetic */ C3780Yn A01(K4 r0) {
        return r0.A04;
    }

    private C3684Us A02(long r2, K1 r4) {
        return new C3684Us(this, r4, r2);
    }

    public static /* synthetic */ K5 A03(K4 r0) {
        return r0.A05;
    }

    public static /* synthetic */ RL A04(K4 r0, long r1, K1 r3) {
        return r0.A02(r1, r3);
    }

    public static /* synthetic */ String A06(K4 r0) {
        return r0.A06;
    }

    public static /* synthetic */ Map A07(K4 r0) {
        return r0.A02;
    }

    public static /* synthetic */ Map A08(K4 r0, Map r1) {
        r0.A02 = r1;
        return r1;
    }

    private void A09() {
        C3780Yn r0 = this.A04;
        if (r0 != null) goto L5;
        return;
    L5:
        if (C3591Rc.A0A(r0) == false) goto L9;
        C8B r5 = new C8B(A05(7, 5, 107));
        r5.A05(1);
        AnonymousClass89 r4 = this.A04.A07();
        int r3 = C8A.A1x;
        r4.A9a(A05(85, 7, 111), r3, r5);
        return;
    }

    private void A0B(int r7, String r8) {
        String r4 = A05(36, 16, 122);
        String r3 = A05(0, 7, 90);
        String r5 = A05(92, 10, 22);
        AbstractC3399Jp.A05(r5, r4, r3);
        AbstractC3399Jp.A04(r5, String.format(Locale.US, A05(52, 26, 10), new Object[]{Integer.valueOf(r7), r8}));
    }

    private void A0C(C3386Jb r2) {
        K3 r0 = this.A01;
        if (r0 == null) goto L6;
        r0.ABR(r2);
        return;
    }

    private void A0D(C3386Jb r2) {
        ExecutorC3441Li.A00(new Uq(this, r2));
    }

    public static /* synthetic */ void A0E(K4 r0) {
        r0.A09();
    }

    public static /* synthetic */ void A0F(K4 r0, C3386Jb r1) {
        r0.A0C(r1);
    }

    public static /* synthetic */ void A0G(K4 r0, C3386Jb r1) {
        r0.A0D(r1);
    }

    public static /* synthetic */ void A0H(K4 r0, C3682Up r1) {
        r0.A0K(r1);
    }

    public static /* synthetic */ void A0I(K4 r0, String r1, long r2, K1 r4) {
        r0.A0M(r1, r2, r4);
    }

    public static /* synthetic */ void A0J(K4 r0, String r1, long r2, K1 r4) {
        r0.A0N(r1, r2, r4);
    }

    private void A0K(C3682Up r2) {
        K3 r0 = this.A01;
        if (r0 == null) goto L6;
        r0.ADG(r2);
        return;
    }

    private void A0L(C3682Up r2) {
        ExecutorC3441Li.A00(new C3683Ur(this, r2));
        if (C3369Ih.A26(this.A04) == false) goto L8;
        InterfaceC31127l syncModule = this.A04.A05();
        if (syncModule == null) goto L9;
        syncModule.A5m();
        return;
    L9:
        return;
    }

    private void A0M(String r11, long r12, K1 r14) {
        K7 r6 = this.A05.A06(this.A04, r11, r12);     // Catch: Exception -> L30
        C8S r5 = r6.A00();     // Catch: Exception -> L30
        if (r5 == null) goto L8;
        C3369Ih.A0R(this.A04).A2X(r5.A08());     // Catch: Exception -> L30
        this.A04.A07().AAL();     // Catch: Exception -> L30
        this.A03.A0N(r5.A06());     // Catch: Exception -> L30
        K0.A05(r5.A05().A0B(), r14);     // Catch: Exception -> L30
        M2.A01(this.A04, A09, r5);     // Catch: Exception -> L30
        C8B r2 = new C8B(A05(29, 7, 123) + LE.A02());     // Catch: Exception -> L30
        r2.A06(1);     // Catch: Exception -> L30
        r2.A0A(false);     // Catch: Exception -> L30
        this.A04.A07().AAA(A05(78, 7, 56), C8A.A1W, r2);     // Catch: Exception -> L30
    L8:
        switch(K2.A00[r6.A01().ordinal()]) {
            case 1: goto L15;
            case 2: goto L10;
            default: goto L9;
        };     // Catch: Exception -> L30
    L9:
        AdErrorType r3 = AdErrorType.UNKNOWN_RESPONSE;     // Catch: Exception -> L30
        this.A04.A0E().A2v(C3438Lf.A01(this.A00), r3.getErrorCode(), r11, r3.isPublicError());     // Catch: Exception -> L30
        A0D(C3386Jb.A01(r3, r11));     // Catch: Exception -> L30
        return;
    L10:
        C3681Uo r7 = (C3681Uo) r6;     // Catch: Exception -> L30
        String r8 = r7.A04();     // Catch: Exception -> L30
        AdErrorType r4 = AdErrorType.adErrorTypeFromCode(r7.A03(), AdErrorType.ERROR_MESSAGE);     // Catch: Exception -> L30
        A0B(r7.A03(), r8);     // Catch: Exception -> L30
        if (r8 != null) goto L14;
        r8 = r11;
    L14:
        this.A04.A0E().A2v(C3438Lf.A01(this.A00), r4.getErrorCode(), r8, r4.isPublicError());     // Catch: Exception -> L30
        A0D(C3386Jb.A01(r4, r8));     // Catch: Exception -> L30
        return;
    L15:
        C3682Up r9 = (C3682Up) r6;     // Catch: Exception -> L30
        if (r5 != null) goto L18;
    L28:
        this.A04.A0E().A2w(C3438Lf.A01(this.A00));     // Catch: Exception -> L30
        A0L(r9);     // Catch: Exception -> L30
        return;
    L18:
        if (r5.A05().A0E() == false) goto L20;
        K0.A07(r11, r14);     // Catch: Exception -> L30
    L20:
        Map<String, String> r10 = this.A02;     // Catch: Exception -> L30
        if (r10 == null) goto L29;
        String r13 = r10.get(A05(12, 17, 93));     // Catch: Exception -> L30
    L24:
        if (TextUtils.isEmpty(r6.A02()) == true) goto L28;
        if (TextUtils.isEmpty(r13) == true) goto L28;
        this.A04.A02().AFL(this.A04, r13, r6.A02());     // Catch: Exception -> L30
        goto L28
    L29:
        r13 = null;
    L30:
        e = e;
    L33:
        String r15 = e.getMessage();
        AdErrorType r16 = AdErrorType.PARSER_FAILURE;
        this.A04.A0E().A2v(C3438Lf.A01(this.A00), r16.getErrorCode(), r15, r16.isPublicError());
        A0D(C3386Jb.A01(r16, r15));
        return;
    L32:
        e = e;
        goto L33
    }

    private void A0N(String r8, long r9, K1 r11) {
        A09.execute(new C3685Ut(this, r8, r9, r11));
    }

    public final void A0O(K1 r10) {
        this.A00 = System.currentTimeMillis();
        C8J.A0B(this.A04);
        A0A.get();
        if (0 == 0) goto L7;
        throw new NullPointerException(A05(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 7, 9));
    L7:
        if (K0.A08(r10) == false) goto L14;
        ExecutorC3452Lt.A06.execute(new C3687Uv(this));
        String r2 = K0.A02(r10);
        if (r2 == null) goto L12;
        this.A04.A0E().AGt();
        A0N(r2, 0, r10);
        return;
    L12:
        AdErrorType error = AdErrorType.LOAD_TOO_FREQUENTLY;
        this.A04.A0E().A2v(C3438Lf.A01(this.A00), error.getErrorCode(), error.getDefaultErrorMessage(), error.isPublicError());
        A0D(C3386Jb.A01(error, null));
        return;
    L14:
        A09.execute(new C3686Uu(this, r10));
    }

    public final void A0P(K3 r1) {
        this.A01 = r1;
    }
}
