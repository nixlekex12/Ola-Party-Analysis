package com.facebook.ads.redexgen.X;

import android.content.ActivityNotFoundException;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3502Nr {
    public static long A0C;
    public static byte[] A0D;
    public static String[] A0E;
    public AbstractC3883b5 A00;
    public InterfaceC3501Nq A01;
    public OG A02;
    public boolean A03;
    public boolean A04;
    public final C1U A05;
    public final C3780Yn A06;
    public final J2 A07;
    public final C3439Lg A08;
    public final MC A09;
    public final RE A0A;
    public final String A0B;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0D, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ LocationRequest.PRIORITY_LOW_POWER);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A0D = new byte[]{31, 8, 29, 30, 41, 40, 40, 51, 50, 31, 48, 53, Utf8.REPLACEMENT_BYTE, 55, 16, 53, 47, 40, 57, 50, 57, 46, 114, 69, 69, 88, 69, 23, 82, 79, 82, 84, 66, 67, 94, 89, 80, 23, 86, 84, 67, 94, 88, 89, 73, 126, 126, 99, 126, 44, 123, 100, 101, 96, 105, 44, 99, 124, 105, 98, 101, 98, 107, 44};
    }

    static {
        A0E = new String[]{"Dlx9HUQ", "3SJpPR4POSYtfyo20zogCoACzZ0TFz6K", "kjKhSI2oz7rhTngoHOUaCo24OHJZbpIQ", "a4Zk7jMDxn", "WU0c1Yk7xIFA3rTFxMg", "", "SjppttcIPjZ3F", "aZkh9z8pdJw1o0Uivju"};
        A01();
        A0C = 0;
    }

    public C3502Nr(C3780Yn r9, String r10, RE r11, C3439Lg r12, J2 r13, C1U r14) {
        this(r9, r10, r11, r12, r13, r14, new C3653Tm());
    }

    public C3502Nr(C3780Yn r2, String r3, RE r4, C3439Lg r5, J2 r6, C1U r7, MC r8) {
        this.A03 = true;
        this.A06 = r2;
        this.A0B = r3;
        this.A0A = r4;
        this.A08 = r5;
        this.A07 = r6;
        this.A05 = r7;
        this.A09 = r8;
    }

    private void A02(String r12, String r13, Map<String, String> r14) {
        String r1 = A00(0, 22, 52);
        AbstractC3447Lo.A0Z(r14, this.A00);     // Catch: Exception -> L24 ActivityNotFoundException -> L26
        AbstractC29370h r3 = C29380i.A01(this.A06, this.A07, r12, AbstractC3431Ky.A00(r13), new C3493Ni(r14).A03(this.A0A).A02(this.A08).A05(), this.A03, this.A04, this.A05);     // Catch: Exception -> L24 ActivityNotFoundException -> L26
        if ((r3 instanceof C3294Fg) == false) goto L6;
        ((C3294Fg) r3).A0H(this.A02);     // Catch: Exception -> L24 ActivityNotFoundException -> L26
    L6:
        EnumC29360g actionOutcome = EnumC29360g.A08;     // Catch: Exception -> L24 ActivityNotFoundException -> L26
        if (r3 == null) goto L10;
        actionOutcome = r3.A0C();     // Catch: Exception -> L24 ActivityNotFoundException -> L26
    L10:
        if ((r3 instanceof C3292Fe) == true) goto L14;
        if ((r3 instanceof C3294Fg) == true) goto L14;
    L16:
        boolean r0 = false;
    L17:
        if (r0 == false) goto L19;
        return;
    L19:
        if (actionOutcome == EnumC29360g.A05) goto L32;
        InterfaceC3501Nq r2 = this.A01;     // Catch: Exception -> L24 ActivityNotFoundException -> L26
        if (r2 == null) goto L23;
        r2.ABE();     // Catch: Exception -> L24 ActivityNotFoundException -> L26
    L23:
        this.A09.A43(this.A0B);     // Catch: Exception -> L24 ActivityNotFoundException -> L26
    L33:
        return;
    L32:
        return;
    L14:
        if (AbstractC3447Lo.A0e(this.A06, actionOutcome, r14) == false) goto L16;
        r0 = true;
    L26:
        e = move-exception;
        Log.e(r1, A00(44, 20, 100) + r13, e);
        return;
    L24:
        e = move-exception;
        Log.e(r1, A00(22, 22, 95), e);
    }

    public static boolean A03(C3780Yn r9) {
        boolean isIABBottomSheetEnabled = C3369Ih.A2N(r9);
        int r5 = C3369Ih.A06(r9);
        long r8 = System.currentTimeMillis();
        long r6 = A0C;
        long r10 = r8 - r6;
        if (isIABBottomSheetEnabled == false) goto L14;
        String[] r2 = A0E;
        String r1 = r2[0];
        String r0 = r2[6];
        int clickguardTime = r1.length();
        if (clickguardTime == r0.length()) goto L13;
        String[] r3 = A0E;
        r3[7] = "iHhMWVvnkjnFrqYtRUL";
        r3[4] = "26cGs68neeVahMKc5kl";
        if (r6 <= 0) goto L14;
        if (r10 >= r5) goto L14;
        return true;
    L13:
        throw new RuntimeException();
    L14:
        A0C = System.currentTimeMillis();
        return false;
    }

    public final void A04(AbstractC3883b5 r1) {
        this.A00 = r1;
    }

    public final void A05(InterfaceC3501Nq r1) {
        this.A01 = r1;
    }

    public final void A06(OG r1) {
        this.A02 = r1;
    }

    public final void A07(String r3, String r4, Map<String, String> extraData) {
        new JA(r3, this.A07).A04(J9.A0J, extraData);
        if (this.A08.A09(this.A06) == false) goto L6;
        this.A07.A9W(r3, extraData);
        return;
    L6:
        A02(r3, r4, extraData);
    }

    public final void A08(boolean r1) {
        this.A04 = r1;
    }
}
