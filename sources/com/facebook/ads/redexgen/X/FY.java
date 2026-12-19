package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FY extends AbstractC3887b9 {
    public static C30856c A0D;
    public static byte[] A0E;
    public static String[] A0F;
    public long A00;
    public AnonymousClass18 A01;
    public AnonymousClass19 A02;
    public C1F A03;
    public C3780Yn A04;
    public KB A05;
    public PB A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public final String A0B;
    public final AtomicBoolean A0C;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 126);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        A0E = new byte[]{56, 52, 54, 54, 48, 57, 48, 39, 58, 56, 48, 33, 48, 39, 10, 39, 58, 33, 52, 33, 60, 58, 59, 108, 99, 82, 108, 110, 121, 100, 123, 100, 121, 116, 9, 2, 11, 3, 4, 15, 14, 43, 14, 46, 11, 30, 11, 40, 31, 4, 14, 6, 15, 68, 76, 77, 64, 72, 93, 64, 70, 71, 109, 72, 93, 72, 12, 16, 29, 31, 25, 17, 25, 18, 8, 53, 24, 87, 85, 66, 67, 66, 65, 78, 73, 66, 67, 104, 85, 78, 66, 73, 83, 70, 83, 78, 72, 73, 108, 66, 94, 4, 19, 7, 3, 19, 5, 2, 34, 31, 27, 19, 104, 127, 109, 123, 104, 126, 73, 127, 104, 108, 127, 104, 79, 72, 86, 25, 14, 28, 10, 25, 15, 14, 15, 61, 2, 15, 14, 4, 42, 15, 47, 10, 31, 10, 41, 30, 5, 15, 7, 14, 87, 64, 82, 68, 87, 65, 64, 65, 122, 83, 76, 65, 64, 74, 124, 103, 96, 120, 124, 108, 64, 109, 83, 76, 64, 82, 113, 92, 85, 64};
    }

    static {
        A0F = new String[]{"YJVWhBFSVFKs7NrWmWULGh", "0GvTyPfIpVaCupDTXIuhVv", "vKmpQ0k2zgunQxdAFsx7Wlk6dmYtSCUc", "dqRYVPDeGy45RCRFCWIUPRHRtp9NBigI", "NSweCua6lZ8ChPFZ3cKnaOBscLcsrWLc", "HenZyTRrHhMHTWT00jKprDJGPW9d4C4V", "lvvcgtkpn6JHhS0LrJ19j3FN0lJsZZOv", "GmBDkEWrzwPugE8SLtTHysECIxUFQGpg"};
        A08();
    }

    public FY() {
        this.A0B = UUID.randomUUID().toString();
        this.A0C = new AtomicBoolean();
    }

    public static /* synthetic */ AnonymousClass18 A00(FY r0) {
        return r0.A01;
    }

    public static /* synthetic */ C1F A01(FY r0) {
        return r0.A03;
    }

    public static /* synthetic */ C3780Yn A02(FY r0) {
        return r0.A04;
    }

    public static /* synthetic */ PB A03(FY r0, PB r1) {
        r0.A06 = r1;
        return r1;
    }

    public static /* synthetic */ AtomicBoolean A05(FY r0) {
        return r0.A0C;
    }

    private void A06() {
        C29952o r2 = C29952o.A00(this.A04);
        AnonymousClass19 r1 = this.A02;
        r2.A06(r1, r1.A00());
    }

    private void A07() {
        if (this.A02 == null) goto L9;
        C29952o.A00(this.A04).A05(this.A02);     // Catch: Exception -> L6
        return;
    L10:
        return;
    }

    private void A09(Intent r9) {
        int r5 = this.A00;
        String r3 = A04(77, 24, 89);
        if (r5 == (-1)) goto L15;
        ContentResolver r6 = this.A04.getContentResolver();
        if (A0F[3].charAt(29) != 'i') goto L7;
        String[] r2 = A0F;
        r2[7] = "ryaiaZaF8EzuUPZd67FeoIG9jUALGHZG";
        r2[6] = "XITZtpYy2wf6QHmOozCOnY6Xlkm3ca51";
        if (Settings.System.getInt(r6, A04(1, 22, 43), 0) == 1) goto L15;
        int r4 = this.A00;
        if (A0F[2].charAt(2) != 'm') goto L13;
        String[] r7 = A0F;
        r7[1] = "mo2n49jFbf8CHvb7nubztA";
        r7[0] = "3h0LYrxRFByrgEG7Z48zJG";
        r9.putExtra(r3, r4);
        return;
    L13:
        throw new RuntimeException();
    L7:
        throw new RuntimeException();
    L15:
        if (C3369Ih.A0d(this.A04) == true) goto L19;
        r9.putExtra(r3, 6);
        return;
    }

    public static /* synthetic */ void A0A(FY r0, C3780Yn r1, C3881b3 r2, int r3) {
        r0.A0B(r1, r2, r3);
    }

    private void A0B(C3780Yn r13, C3881b3 r14, int r15) {
        if (r15 < r14.A0s()) goto L5;
        return;
    L5:
        FS r9 = (FS) r14.A0v(r15);
        C30856c r3 = new C30856c(r13);
        A0D = r3;
        r3.A0d(new JA(r9.A12(), r13.A09()));
        AbstractC29741t.A02(r13, A0D, r9);
        if (r15 != 0) goto L10;
        boolean r7 = true;
    L8:
        A0D.A0W(new FZ(this, r7, r13, r9, r14, r15), new C6V(r9.A0S(), A04(152, 14, 91), r15));
        return;
    L10:
        r7 = false;
        goto L8
    }

    private void A0C(boolean r5) {
        if (this.A05 != KB.A0F) goto L6;
        A0E(r5);
        return;
    L6:
        KB r3 = this.A05;
        String[] r2 = A0F;
        String r1 = r2[1];
        String r0 = r2[0];
        if (r1.length() != r0.length()) goto L9;
        String[] r4 = A0F;
        r4[4] = "1yOiFacRiwJanRzqDJ6A5hJ77lYfziAe";
        r4[5] = "McEelBumOV7dKb1zb6BdvUT5HG6VvrgI";
        if (r3 != KB.A0H) goto L14;
        A0F(r5);
        return;
    L14:
        if (this.A05 != KB.A0G) goto L16;
        A0D(r5);
        return;
    L16:
        A0F(r5);
        return;
    L9:
        throw new RuntimeException();
    }

    private void A0D(boolean r11) {
        C30856c r4 = new C30856c(this.A04);
        if (C3369Ih.A1n(this.A04) == true) goto L5;
    L11:
        boolean r8 = false;
    L7:
        if (r8 == false) goto L10;
        AnonymousClass62 unifiedAssetsLoader = new AnonymousClass62(r4, this.A03.A0V(), this.A03.A0P(), this.A03.A0S(), r8, new C3893bF(this));
        r4.A0d(new JA(((AbstractC3883b5) this.A03).A12(), this.A04.A09()));
        unifiedAssetsLoader.A0B();
        return;
    L10:
        AbstractC29731s.A02(this.A04, (AbstractC3883b5) this.A03, r11, new C3892bE(this));
        return;
    L5:
        if (AnonymousClass62.A0A(this.A03.A0V()) == false) goto L11;
        r8 = true;
        goto L7
    }

    private void A0E(boolean r7) {
        C30856c r5 = new C30856c(this.A04);
        r5.A0d(new JA(((AbstractC3883b5) this.A03).A12(), this.A04.A09()));
        AbstractC29741t.A03(this.A04, r5, (FS) this.A03);
        r5.A0W(new C3897bJ(this), new C6V(this.A03.A0S(), A04(152, 14, 91)));
    }

    private void A0F(boolean r14) {
        boolean r8 = false;
        if (this.A03.A0j() == false) goto L13;
        C3881b3 r3 = (C3881b3) this.A03;
        int r1 = 0;
    L6:
        if (r1 >= r3.A0s()) goto L12;
        if (TextUtils.isEmpty(r3.A0v(r1).A0x().A0D().A08()) == true) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        this.A01.AD1(this, AdError.INTERNAL_ERROR);
        return;
    L12:
        A0B(this.A04, r3, 0);
        return;
    L13:
        C30856c r4 = new C30856c(this.A04);
        r4.A0d(new JA(((AbstractC3883b5) this.A03).A12(), this.A04.A09()));
        if (C3369Ih.A1n(this.A04) == true) goto L16;
    L18:
        boolean r10 = this.A03.A0m();
        if (r8 == false) goto L22;
        AnonymousClass62 unifiedAssetsLoader = new AnonymousClass62(r4, this.A03.A0V(), this.A03.A0P(), this.A03.A0S(), r8, new C3895bH(this, r10));
        unifiedAssetsLoader.A0B();
        return;
    L22:
        FS r11 = (FS) this.A03;
        if (TextUtils.isEmpty(r11.A0x().A0D().A08()) == false) goto L26;
        this.A01.AD1(this, AdError.INTERNAL_ERROR);
        return;
    L26:
        AbstractC29741t.A02(this.A04, r4, r11);
        r4.A0W(new C3288Fa(this, r14, r10, r11, this), new C6V(r11.A0S(), A04(152, 14, 91)));
        return;
    L16:
        if (AnonymousClass62.A0A(this.A03.A0V()) == false) goto L18;
        r8 = true;
        goto L18
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3887b9
    public final int A0G() {
        C1F r0 = this.A03;
        if (r0 != null) goto L11;
        String[] r2 = A0F;
        String r1 = r2[4];
        String r3 = r2[5];
        if (r1.charAt(5) == r3.charAt(5)) goto L9;
        A0F[3] = "zy8kAWNFspHhc9OUOOhBHMIK4AaCMilm";
        return -1;
    L9:
        throw new RuntimeException();
    L11:
        return r0.A0G();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3887b9
    public final C1F A0H() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3887b9
    public final boolean A0I() {
        if (this.A0C.get() == true) goto L5;
        return false;
    L5:
        this.A03.A0X(this.A01);
        String r3 = Q7.A03(this.A02, this.A0B, this.A07);
        this.A03.A0Y(this.A02);
        this.A03.A0c(r3);
        AdActivityIntent r4 = C3418Kj.A04(this.A04);
        r4.putExtra(A04(174, 8, 91), this.A05);
        r4.putExtra(A04(127, 25, 21), this.A03);
        r4.putExtra(A04(34, 19, 20), this.A03);
        r4.putExtra(A04(166, 8, 119), this.A0B);
        if (r3 == null) goto L8;
        r4.putExtra(A04(112, 15, 100), r3);
    L8:
        r4.putExtra(A04(66, 11, 2), this.A0A);
        r4.putExtra(A04(101, 11, 8), this.A00);
        String r5 = this.A09;
        if (r5 == null) goto L11;
        r4.putExtra(A04(53, 13, 87), r5);
    L11:
        A09(r4);
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L14;
        r4.setFlags(r4.getFlags() | 268435456);
    L14:
        ActivityUtils.A03(this.A04);
    L24:
        e = move-exception;
        Throwable r0 = e.getCause();
        C3416Kh r1 = e;
        if (r0 == null) goto L28;
        r1 = e.getCause();
    L28:
        AnonymousClass89 r6 = this.A04.A07();
        int r7 = C8A.A01;
        C8B r8 = new C8B(r1);
        r6.A9a(A04(23, 11, 115), r7, r8);
        return true;
    L16:
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L18;
        C3418Kj.A0A(this.A04, r4);     // Catch: C3416Kh -> L24
        return true;
    L18:
        if (C3418Kj.A0J(this.A04, r4) == true) goto L32;
        this.A04.A0E().AF0();     // Catch: C3416Kh -> L24
        AnonymousClass18 r2 = this.A01;     // Catch: C3416Kh -> L24
        if (r2 == null) goto L22;
        r2.AD1(this, AdError.AD_PRESENTATION_ERROR);     // Catch: C3416Kh -> L24
    L22:
        return false;
    L32:
        return true;
    }

    public final void A0J(C3780Yn r6, AnonymousClass18 r7, C29761v r8, boolean r9, String r10, String r11) {
        this.A0C.set(false);
        this.A04 = r6;
        this.A01 = r7;
        this.A0A = r8.A02();
        this.A00 = r8.A00();
        this.A09 = r11;
        String r3 = this.A0A;
        if (r3 == null) goto L41;
        String r0 = r3.split(A04(0, 1, 25))[0];
    L5:
        this.A07 = r0;
        C1F r1 = C1F.A00(r8.A03(), this.A04);
        this.A03 = r1;
        r1.A0a(r10);
        this.A03.A0W(r8.A01().A06());
        if (this.A03.A0j() == false) goto L37;
        this.A08 = ((C3881b3) this.A03).A0y();
    L8:
        boolean r4 = this.A03.A0m();
        String[] r2 = A0F;
        if (r2[7].charAt(31) == r2[6].charAt(31)) goto L53;
        String[] r5 = A0F;
        r5[7] = "T6UzDEu82kzY1KsvV3iHB7OkWnIxnMBs";
        r5[6] = "PWXGgNcAlDXPEXP1mMx0dPQCA8p68UI5";
        if (r4 == false) goto L28;
        this.A05 = KB.A08;
        if (this.A03.A0g() == false) goto L26;
        this.A04.A0E().AGG(EnumC29340e.A07);
    L16:
        if (C3369Ih.A0q(r6) == true) goto L18;
    L50:
        this.A02 = new AnonymousClass19(this.A0B, this, r7);
        A06();
        A0C(r9);
        return;
    L18:
        if (this.A03.A0j() == false) goto L47;
        C3881b3 r12 = (C3881b3) this.A03;
        int r13 = r12.A0s() - 1;
    L20:
        if (r13 < 0) goto L43;
        AbstractC3883b5 r14 = r12.A0v(r13);
        if (AbstractC29410l.A06(this.A04, AbstractC29410l.A01(r6, r14.A0V(), r14.A12()), r6.A09()) == true) goto L23;
        r13 = r13 - 1;
        goto L20
    L23:
        this.A04.A0E().A4K();
        r12.A10(r13);
        return;
    L43:
        if (r12.A0s() != 0) goto L50;
        this.A01.AD1(this, AdError.NO_FILL);
        return;
    L47:
        if (AbstractC29410l.A06(this.A04, AbstractC29410l.A01(r6, r8.A03(), ((AbstractC3883b5) this.A03).A12()), r6.A09()) == false) goto L50;
        this.A04.A0E().A4K();
        this.A01.AD1(this, AdError.NO_FILL);
        return;
    L26:
        this.A04.A0E().AGG(EnumC29340e.A09);
        goto L16
    L28:
        switch(this.A03.A0F()) {
            case 0: goto L33;
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L30;
            default: goto L16;
        };
    L30:
        this.A05 = KB.A0F;
        this.A04.A0E().AGG(EnumC29340e.A03);
        goto L16
    L31:
        this.A05 = KB.A05;
        this.A04.A0E().AGG(EnumC29340e.A04);
        goto L16
    L32:
        this.A05 = KB.A0G;
        this.A04.A0E().AGG(EnumC29340e.A0B);
        goto L16
    L33:
        this.A05 = KB.A0H;
        C0S r15 = this.A04.A0E();
        int experienceType = A0F[3].charAt(29);
        if (experienceType == 105) goto L36;
        A0F[3] = "i1vVIMuEE2CogviWDEosGc55NgD83ibP";
        r15.AGG(EnumC29340e.A0C);
        goto L16
    L36:
        A0F[2] = "e7mQJdX4ST7JevLzoIctPRomcGPYY6Su";
        r15.AGG(EnumC29340e.A0C);
        goto L16
    L53:
        throw new RuntimeException();
    L37:
        AbstractC3883b5 r16 = (AbstractC3883b5) this.A03;
        String[] r17 = A0F;
        String r18 = r17[7];
        String r19 = r17[6];
        int experienceType2 = r18.charAt(31);
        if (experienceType2 == r19.charAt(31)) goto L40;
        String[] r20 = A0F;
        r20[7] = "FFkeuuVk1meHqgTyMiNT7tgr8739x7mc";
        r20[6] = "JwuXN3bqyC9CcnquHiHDyzq7R0rb3kLZ";
        this.A08 = r16.A12();
        goto L8
    L40:
        String[] r21 = A0F;
        r21[7] = "QuYSy7nqZhyT9avsyztjWhd8F7hW1wjU";
        r21[6] = "5b6UXiMlNaCol2aZqv4zpvCfEMtgCuxD";
        this.A08 = r16.A12();
        goto L8
    L41:
        r0 = A04(0, 0, 20);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final String A6T() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final boolean AGd() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29440p
    public final void onDestroy() {
        A07();
    }
}
