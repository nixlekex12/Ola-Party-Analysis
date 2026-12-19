package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.util.Log;
import android.view.WindowManager;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.UUID;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3900bM implements InterfaceC29440p, InterfaceC29621h {
    public static byte[] A0B;
    public static String[] A0C;
    public long A00;
    public RewardData A01;
    public AnonymousClass10 A02;
    public AnonymousClass11 A03;
    public C29631i A04;
    public C3780Yn A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public final String A0A;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0B, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 8);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        byte[] r3 = {78, 108, 99, 42, 121, 45, 126, 121, 108, 127, 121, 45, 76, 120, 105, 100, 104, 99, 110, 104, 67, 104, 121, 122, 98, 127, 102, 76, 110, 121, 100, 123, 100, 121, 116, 35, 45, 64, 108, 102, 104, 45, 126, 120, 127, 104, 45, 121, 101, 108, 121, 45, 100, 121, 42, 126, 45, 100, 99, 45, 116, 98, 120, 127, 45, 76, 99, 105, 127, 98, 100, 105, 64, 108, 99, 100, 107, 104, 126, 121, 35, 117, 96, 97, 45, 107, 100, 97, 104, 35, 73, 77, 78, 122, 107, 102, 106, 97, 108, 106, 65, 106, 123, 120, 96, 125, 100, 68, 37, 42, 27, 37, 39, 48, 45, 50, 45, 48, 61, 83, 91, 90, 87, 95, 74, 87, 81, 80, 122, 95, 74, 95, 12, 16, 29, 31, 25, 17, 25, 18, 8, 53, 24, 52, 54, 33, 32, 33, 34, 45, 42, 33, 32, 11, 54, 45, 33, 42, 48, 37, 48, 45, 43, 42, 15, 33, 61, 6, 17, 5, 1, 17, 7, 0, 32, 29, 25, 17, 114, 105, 110, 118, 114, 98, 78, 99, 30, 1, 13, 31, 60, 17, 24, 13, 39, 57, 62, 52, Utf8.REPLACEMENT_BYTE, 39};
        if (A0C[1].charAt(29) == 'g') goto L7;
        String[] r2 = A0C;
        r2[4] = "6qgGoSyjmuhDFT94hunOHzgd3UUS7LMQ";
        r2[0] = "q1PjRK7gg6WFD8n4pAFO870HLaNMi7ir";
        A0B = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0C = new String[]{"PgLDGrk3t3a26fQCrT3IpIrRB5PMNBKm", "uls9HIPpriPjzjIXJVTR7HWmS4IMGzWu", "f2YRmtND2fanruA3kJYGXgN9aGwgjawI", "EZdssni07U2TMPMup9RmA63S0tAhTBNo", "xilKUxawUAlWzUTJOedtCKHAHwNBDRxA", "SxIuirRfQS0L7ik0LzQXw", "dF8CYh", "NQmOIXzIEfwTEqDrM9Z7TuMEUTKSiMNX"};
        A05();
    }

    public C3900bM() {
        this.A0A = UUID.randomUUID().toString();
    }

    private int A00() {
        WindowManager windowManager = (WindowManager) this.A05.getSystemService(A03(194, 6, 88));
        int r2 = windowManager.getDefaultDisplay().getRotation();
        EnumC3497Nm r1 = A02();
        if (r1 != EnumC3497Nm.A06) goto L7;
        return -1;
    L7:
        if (r1 != EnumC3497Nm.A04) goto L13;
        switch(r2) {
            case 2: goto L11;
            case 3: goto L11;
            default: goto L9;
        };
    L9:
        return 0;
    L11:
        return 8;
    L13:
        switch(r2) {
            case 2: goto L20;
            default: goto L14;
        };
    L14:
        String[] r3 = A0C;
        String r4 = r3[3];
        String r5 = r3[7];
        int rotation = r4.charAt(11);
        if (rotation != r5.charAt(11)) goto L17;
        String[] r6 = A0C;
        r6[3] = "CZdwi0h9oyeTk4ywD5LtkOxTOpQ29Yc4";
        r6[7] = "yy96Y2PoNFwTE84mLwUlYETryPZgGhEq";
        return 1;
    L17:
        throw new RuntimeException();
    L20:
        return 9;
    }

    private final KB A01() {
        return this.A04.A0E();
    }

    private EnumC3497Nm A02() {
        return this.A04.A0F();
    }

    private void A04() {
        this.A09 = true;
    }

    private void A06(Intent r5) {
        C29631i r3 = this.A04;
        RewardData r2 = this.A01;
        r3.A0I(r5, r2, Q7.A03(r2, this.A0A, this.A06));
    }

    private final void A07(C3780Yn r7, AnonymousClass10 r8, C29761v r9, EnumSet<CacheFlag> r10, String r11) {
        C29631i r3 = new C29631i(r7, r9, this, r11);
        C1F r4 = r3.A0D();
        if (C3369Ih.A0q(r7) == false) goto L17;
        boolean r5 = r4 instanceof AbstractC3883b5;
        String[] r2 = A0C;
        String r1 = r2[3];
        String r6 = r2[7];
        if (r1.charAt(11) != r6.charAt(11)) goto L7;
        A0C[2] = "TkuXboGIr4gI6uBXxoSPLVsF8oObr4N9";
        if (r5 == false) goto L17;
        if (AbstractC29410l.A06(this.A05, AbstractC29410l.A01(r7, r9.A03(), ((AbstractC3883b5) r4).A12()), r7.A09()) == false) goto L17;
        this.A05.A0E().A4K();
        this.A02.ABp(this, AdError.NO_FILL);
        String[] r12 = A0C;
        String r13 = r12[3];
        String r14 = r12[7];
        if (r13.charAt(11) != r14.charAt(11)) goto L7;
        A0C[1] = "78EqxHXjdVB4uq4fqkQnSqdXUgUnX7wU";
        return;
    L7:
        throw new RuntimeException();
    L17:
        this.A04 = r3;
        A08(r3.A0E());
        r3.A0J(r7, r10);
    }

    private void A08(KB r5) {
        if (r5.equals(KB.A04) == false) goto L7;
        this.A05.A0E().AGG(EnumC29340e.A04);
        return;
    L7:
        if (r5.equals(KB.A0A) == false) goto L10;
        this.A05.A0E().AGG(EnumC29340e.A03);
        return;
    L10:
        if (r5.equals(KB.A0B) == false) goto L13;
        this.A05.A0E().AGG(EnumC29340e.A0A);
        return;
    L13:
        if (r5.equals(KB.A0D) == false) goto L16;
        this.A05.A0E().AGG(EnumC29340e.A0C);
        return;
    L16:
        if (r5.equals(KB.A0C) == false) goto L18;
        this.A05.A0E().AGG(EnumC29340e.A0B);
        return;
    L18:
        boolean r3 = r5.equals(KB.A06);
        String[] r2 = A0C;
        String r1 = r2[5];
        String r0 = r2[6];
        if (r1.length() == r0.length()) goto L32;
        A0C[2] = "SZ1DhKHJxqFOmux8c4F7iNiG5ZFRRvjL";
        if (r3 == true) goto L23;
        return;
    L23:
        if (this.A04.A0K() == false) goto L26;
        this.A05.A0E().AGG(EnumC29340e.A07);
        return;
    L26:
        if ((A09() instanceof AbstractC3883b5) == true) goto L28;
    L30:
        this.A05.A0E().AGG(EnumC29340e.A08);
        return;
    L28:
        if (this.A04.A0L((AbstractC3883b5) A09()) == false) goto L30;
        this.A05.A0E().AGG(EnumC29340e.A09);
        return;
    L32:
        throw new RuntimeException();
    }

    public final C1F A09() {
        return this.A04.A0D();
    }

    public final void A0A(C3780Yn r5, AnonymousClass10 r6, C29761v r7, EnumSet<CacheFlag> r8, String r9, String r10, RewardData r11) {
        this.A05 = r5;
        this.A02 = r6;
        String r3 = r7.A02();
        this.A08 = r3;
        if (r3 == null) goto L7;
        String r0 = r3.split(A03(107, 1, 19))[0];
    L5:
        this.A06 = r0;
        this.A00 = r7.A00();
        this.A07 = r10;
        this.A01 = r11;
        A07(r5, r6, r7, r8, r9);
        return;
    L7:
        r0 = A03(0, 0, 5);
        goto L5
    }

    public final boolean A0B() {
        if (this.A09 == true) goto L8;
        AnonymousClass10 r1 = this.A02;
        if (r1 == null) goto L7;
        r1.ABp(this, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
    L7:
        return false;
    L8:
        AdActivityIntent r3 = C3418Kj.A04(this.A05);
        int r4 = A00();
        r3.putExtra(A03(143, 24, 76), r4);
        r3.putExtra(A03(178, 8, 15), this.A0A);
        r3.putExtra(A03(132, 11, 116), this.A08);
        r3.putExtra(A03(167, 11, 124), this.A00);
        KB r5 = A01();
        A08(r5);
        r3.putExtra(A03(186, 8, 96), r5);
        String r6 = this.A07;
        if (r6 == null) goto L11;
        r3.putExtra(A03(119, 13, 54), r6);
    L11:
        A06(r3);
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L35;
        String[] r2 = A0C;
        String r7 = r2[5];
        String r0 = r2[6];
        if (r7.length() == r0.length()) goto L17;
        A0C[2] = "xZPvgBO8krDV4upi6ZXzWcYT2LzaCOyj";
        r3.addFlags(268435456);
        goto L35
    L17:
        throw new RuntimeException();
    L35:
        ActivityUtils.A03(this.A05);     // Catch: C3416Kh -> L29
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L21;
        C3418Kj.A0A(this.A05, r3);     // Catch: C3416Kh -> L29
        return true;
    L21:
        if (C3418Kj.A0J(this.A05, r3) == true) goto L36;
        this.A05.A0E().AF0();     // Catch: C3416Kh -> L29
        AnonymousClass10 r8 = this.A02;     // Catch: C3416Kh -> L29
        if (r8 == null) goto L25;
        r8.ABp(this, AdError.AD_PRESENTATION_ERROR);     // Catch: C3416Kh -> L29
    L25:
        return false;
    L36:
        return true;
    L29:
        e = move-exception;
        Throwable r9 = e.getCause();
        C3416Kh r10 = e;
        if (r9 == null) goto L33;
        r10 = e.getCause();
    L33:
        AnonymousClass89 r11 = this.A05.A07();
        int r12 = C8A.A0D;
        C8B r13 = new C8B(r10);
        r11.A9a(A03(108, 11, 76), r12, r13);
        Log.e(A03(90, 17, 7), A03(0, 90, 5), r10);
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final String A6T() {
        return this.A04.A0G();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final AdPlacementType A7e() {
        return AdPlacementType.INTERSTITIAL;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29621h
    public final void AAe(AdError r2) {
        AnonymousClass10 r0 = this.A02;
        if (r0 == null) goto L6;
        r0.ABp(this, r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29621h
    public final void AAf() {
        A04();
        this.A02.ABo(this);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29621h
    public final void AES() {
        AnonymousClass11 r0 = new AnonymousClass11(this.A05, this.A0A, this, this.A02);
        this.A03 = r0;
        r0.A02();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final boolean AGd() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29621h
    public final void AGm() {
        AnonymousClass11 r0 = this.A03;
        if (r0 == null) goto L6;
        r0.A03();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final void onDestroy() {
        C29631i r0 = this.A04;
        if (r0 == null) goto L6;
        r0.A0H();
        return;
    }
}
