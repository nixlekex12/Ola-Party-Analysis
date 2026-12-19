package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.ads.internal.androidx.support.v7.widget.LinearLayoutManager$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3806Zo extends AbstractC30464o implements AnonymousClass50 {
    public static byte[] A0F;
    public static String[] A0G;
    public int A00;
    public int A01;
    public int A02;
    public LinearLayoutManager$SavedState A03;
    public C4Y A04;
    public boolean A05;
    public int A06;
    public C4T A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final C4R A0D;
    public final C4S A0E;

    public static String A0T(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0F, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 118);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0V() {
        A0F = new byte[]{30, 25, 1, 22, 27, 30, 19, 87, 24, 5, 30, 18, 25, 3, 22, 3, 30, 24, 25, 77};
    }

    static {
        A0G = new String[]{"VKH6HNPW", "5SG7ZkmA1SrYT5HpW6e3lHPIEdQjCnoY", "GUFAcNFlkHbDslOxTlAKu2zM5da70L8W", "8EarDdUd0wjX", "ogiAdIZLqFL2ODTGKcli7xbzAuQZVFku", "k0c9canuweazyFazM74f3pFcokchiBr", "yJQv9VjGutzUoxdr6", "vBYUiSK7FkagYmvZS"};
        A0V();
    }

    public C3806Zo(Context r3) {
        this(r3, 1, false);
    }

    public C3806Zo(Context r3, int r4, boolean r5) {
        this.A0A = false;
        this.A05 = false;
        this.A0C = false;
        this.A0B = true;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A03 = null;
        this.A0D = new C4R(this);
        this.A0E = new C4S();
        this.A06 = 2;
        A2A(r4);
        A0h(r5);
        A1R(true);
    }

    private final int A04(int r6, C30534w r7, AnonymousClass53 r8) {
        if (A0W() == 0) goto L5;
        if (r6 == 0) goto L5;
        this.A07.A0B = true;
        A29();
        if (r6 <= 0) goto L12;
        int absDy = 1;
    L9:
        int consumed = Math.abs(r6);
        A0Y(absDy, consumed, true, r8);
        int r1 = this.A07.A07;
        int layoutDirection = A08(r7, this.A07, r8, false);
        int r2 = r1 + layoutDirection;
        if (r2 >= 0) goto L13;
        return 0;
    L13:
        if (consumed <= r2) goto L17;
        int absDy2 = absDy * r2;
    L15:
        int layoutDirection2 = -absDy2;
        this.A04.A0J(layoutDirection2);
        this.A07.A04 = absDy2;
        return absDy2;
    L17:
        absDy2 = r6;
        goto L15
    L12:
        absDy = -1;
    L5:
        return 0;
    }

    private int A05(int r6, C30534w r7, AnonymousClass53 r8, boolean r9) {
        int gap = this.A04.A07() - r6;
        if (gap <= 0) goto L15;
        int r4 = -A04(-gap, r7, r8);
        int r10 = r6 + r4;
        if (r9 == false) goto L14;
        int gap2 = this.A04.A07();
        if (A0G[0].length() == 7) goto L13;
        A0G[0] = "DiKLRwr5Jced9h1IWYQQBSe";
        int gap3 = gap2 - r10;
        if (gap3 <= 0) goto L14;
        this.A04.A0J(gap3);
        return gap3 + r4;
    L13:
        throw new RuntimeException();
    L14:
        return r4;
    L15:
        return 0;
    }

    private int A06(int r4, C30534w r5, AnonymousClass53 r6, boolean r7) {
        int gap = r4 - this.A04.A0A();
        if (gap <= 0) goto L11;
        int r2 = -A04(gap, r5, r6);
        int r8 = r4 + r2;
        if (r7 == false) goto L10;
        int r9 = r8 - this.A04.A0A();
        if (r9 <= 0) goto L10;
        this.A04.A0J(-r9);
        return r2 - r9;
    L10:
        return r2;
    L11:
        return 0;
    }

    private final int A08(C30534w r10, C4T r11, AnonymousClass53 r12, boolean r13) {
        int r6 = r11.A00;
        int start = r11.A07;
        if (start == Integer.MIN_VALUE) goto L8;
        int start2 = r11.A00;
        if (start2 >= 0) goto L7;
        int r1 = r11.A07;
        int start3 = r11.A00;
        r11.A07 = r1 + start3;
    L7:
        A0e(r10, r11);
    L8:
        int r4 = r11.A00;
        int start4 = r11.A02;
        int r5 = r4 + start4;
        C4S layoutChunkResult = this.A0E;
    L10:
        if (r11.A09 == true) goto L13;
        if (r5 > 0) goto L13;
    L16:
        int start5 = r11.A00;
        return r6 - start5;
    L13:
        if (r11.A05(r12) == false) goto L16;
        layoutChunkResult.A00();
        A2D(r10, r12, r11, layoutChunkResult);
        if (layoutChunkResult.A01 == true) goto L16;
        int r2 = r11.A06;
        int remainingSpace = layoutChunkResult.A00;
        int start6 = r11.A05;
        r11.A06 = r2 + (remainingSpace * start6);
        if (layoutChunkResult.A03 == true) goto L21;
    L24:
        int remainingSpace2 = r11.A00;
        int start7 = layoutChunkResult.A00;
        r11.A00 = remainingSpace2 - start7;
        int start8 = layoutChunkResult.A00;
        r5 = r5 - start8;
    L25:
        int start9 = r11.A07;
        if (start9 == Integer.MIN_VALUE) goto L33;
        int remainingSpace3 = r11.A07;
        int start10 = layoutChunkResult.A00;
        r11.A07 = remainingSpace3 + start10;
        int start11 = r11.A00;
        if (start11 >= 0) goto L32;
        int r8 = r11.A07;
        int r7 = r11.A00;
        int remainingSpace4 = A0G[0].length();
        if (remainingSpace4 == 7) goto L40;
        A0G[5] = "4Yaap7YPoeEmBfNVznjneaOXF1T3Chf";
        r11.A07 = r8 + r7;
    L40:
        throw new RuntimeException();
    L32:
        A0e(r10, r11);
    L33:
        if (r13 == false) goto L10;
        boolean r9 = layoutChunkResult.A02;
        int remainingSpace5 = A0G[0].length();
        if (remainingSpace5 == 7) goto L40;
        A0G[1] = "BoRZmQ3r1kYFEVrzuprqJgVQBsgHE2ov";
        if (r9 == false) goto L10;
    L21:
        if (this.A07.A08 != null) goto L24;
        if (r12.A07() == true) goto L25;
        goto L24
    }

    private int A09(AnonymousClass53 r8) {
        if (A0W() == 0) goto L5;
        A29();
        return AnonymousClass57.A00(r8, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B);
    L5:
        if (A0G[5].length() != 31) goto L7;
        A0G[5] = "JS1EmTokFkofHdCiZDqGUekHou375gK";
        return 0;
    L7:
        throw new RuntimeException();
    }

    private int A0A(AnonymousClass53 r9) {
        if (A0W() != 0) goto L6;
        return 0;
    L6:
        A29();
        return AnonymousClass57.A02(r9, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B, this.A05);
    }

    private int A0B(AnonymousClass53 r8) {
        if (A0W() != 0) goto L10;
        String[] r2 = A0G;
        if (r2[2].charAt(4) == r2[4].charAt(4)) goto L9;
        String[] r3 = A0G;
        r3[2] = "SnDsIEYZVkVP365fclIsQ2wSHS1GnuqA";
        r3[4] = "cd1sjhoNq3y2dBxKlbos6To2J3BafTHs";
        return 0;
    L9:
        throw new RuntimeException();
    L10:
        A29();
        return AnonymousClass57.A01(r8, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B);
    }

    private final int A0C(AnonymousClass53 r2) {
        if (r2.A06() == true) goto L5;
        return 0;
    L5:
        return this.A04.A0B();
    }

    private View A0D() {
        return A0H(0, A0W());
    }

    private View A0E() {
        return A0H(A0W() - 1, -1);
    }

    private View A0F() {
        if (this.A05 == false) goto L7;
        int r0 = 0;
    L6:
        return A0t(r0);
    L7:
        r0 = A0W() - 1;
        goto L6
    }

    private View A0G() {
        if (this.A05 == false) goto L7;
        int r0 = A0W() - 1;
    L6:
        return A0t(r0);
    L7:
        r0 = 0;
        goto L6
    }

    private final View A0H(int r5, int r6) {
        A29();
        if (r6 <= r5) goto L10;
        int next = 1;
    L5:
        if (next != 0) goto L15;
        View r3 = A0t(r5);
        String[] r2 = A0G;
        String r1 = r2[6];
        String r0 = r2[7];
        int r4 = r1.length();
        int next2 = r0.length();
        if (r4 != next2) goto L9;
        A0G[5] = "tEP4S10y6AtQbDA9ff3H424KLTnX0k7";
        return r3;
    L9:
        throw new RuntimeException();
    L15:
        int preferredBoundsFlag = this.A04.A0F(A0t(r5));
        int next3 = this.A04.A0A();
        if (preferredBoundsFlag >= next3) goto L23;
        int acceptableBoundsFlag = 16644;
        int preferredBoundsFlag2 = 16388;
    L18:
        int next4 = this.A00;
        if (next4 != 0) goto L24;
        return this.A04.A00(r5, r6, acceptableBoundsFlag, preferredBoundsFlag2);
    L24:
        return this.A05.A00(r5, r6, acceptableBoundsFlag, preferredBoundsFlag2);
    L23:
        acceptableBoundsFlag = 4161;
        preferredBoundsFlag2 = 4097;
        goto L18
    L10:
        if (r6 >= r5) goto L12;
        next = -1;
        goto L5
    L12:
        next = 0;
        goto L5
    }

    private final View A0J(int r7, int r8, boolean r9, boolean r10) {
        A29();
        int r3 = 0;
        if (r9 == false) goto L11;
        int r4 = 24579;
    L5:
        if (r10 == false) goto L7;
        r3 = 320;
    L7:
        int r5 = this.A00;
        int acceptableBoundsFlag = A0G[1].charAt(30);
        if (acceptableBoundsFlag != 111) goto L10;
        String[] r2 = A0G;
        r2[2] = "NnwW0AnvRBQDKBAe7Vp9NN4SqY6y39Zg";
        r2[4] = "snWQRfIRwdJNOSPMdDWVpUmegwlUrdsl";
        if (r5 != 0) goto L17;
        return this.A04.A00(r7, r8, r4, r3);
    L17:
        return this.A05.A00(r7, r8, r4, r3);
    L10:
        throw new RuntimeException();
    L11:
        r4 = 320;
        goto L5
    }

    private View A0K(C30534w r7, AnonymousClass53 r8) {
        return A28(r7, r8, 0, A0W(), r8.A03());
    }

    private View A0L(C30534w r7, AnonymousClass53 r8) {
        return A28(r7, r8, A0W() - 1, -1, r8.A03());
    }

    private View A0M(C30534w r2, AnonymousClass53 r3) {
        if (this.A05 == false) goto L7;
        return A0D();
    L7:
        return A0E();
    }

    private View A0N(C30534w r2, AnonymousClass53 r3) {
        if (this.A05 == false) goto L7;
        return A0E();
    L7:
        return A0D();
    }

    private View A0O(C30534w r2, AnonymousClass53 r3) {
        if (this.A05 == false) goto L7;
        return A0K(r2, r3);
    L7:
        return A0L(r2, r3);
    }

    private View A0P(C30534w r2, AnonymousClass53 r3) {
        if (this.A05 == false) goto L7;
        return A0L(r2, r3);
    L7:
        return A0K(r2, r3);
    }

    private View A0Q(boolean r3, boolean r4) {
        if (this.A05 == false) goto L7;
        return A0J(0, A0W(), r3, r4);
    L7:
        return A0J(A0W() - 1, -1, r3, r4);
    }

    private View A0R(boolean r3, boolean r4) {
        if (this.A05 == false) goto L7;
        return A0J(A0W() - 1, -1, r3, r4);
    L7:
        return A0J(0, A0W(), r3, r4);
    }

    private final C4T A0S() {
        return new C4T();
    }

    private void A0U() {
        if (this.A00 != 1) goto L5;
    L6:
        this.A05 = this.A0A;
        return;
    L5:
        if (A2F() == false) goto L6;
        boolean r3 = !this.A0A;
        String[] r2 = A0G;
        if (r2[2].charAt(4) == r2[4].charAt(4)) goto L12;
        String[] r4 = A0G;
        r4[6] = "rvopS3hSB7itRsuyG";
        r4[7] = "9RTUShXs4ZXrU4n03";
        this.A05 = r3;
        return;
    L12:
        throw new RuntimeException();
    }

    private void A0W(int r4, int r5) {
        C4T r1 = this.A07;
        r1.A00 = this.A04.A07() - r5;
        C4T r2 = this.A07;
        if (this.A05 == false) goto L7;
        int r0 = -1;
    L5:
        r2.A03 = r0;
        this.A07.A01 = r4;
        this.A07.A05 = 1;
        this.A07.A06 = r5;
        this.A07.A07 = Integer.MIN_VALUE;
        return;
    L7:
        r0 = 1;
        goto L5
    }

    private void A0X(int r4, int r5) {
        C4T r1 = this.A07;
        r1.A00 = r5 - this.A04.A0A();
        this.A07.A01 = r4;
        C4T r2 = this.A07;
        if (this.A05 == false) goto L7;
        int r0 = 1;
    L5:
        r2.A03 = r0;
        this.A07.A05 = -1;
        this.A07.A06 = r5;
        this.A07.A07 = Integer.MIN_VALUE;
        return;
    L7:
        r0 = -1;
        goto L5
    }

    private void A0Y(int r6, int r7, boolean r8, AnonymousClass53 r9) {
        this.A07.A09 = A0i();
        this.A07.A02 = A0C(r9);
        this.A07.A05 = r6;
        int r4 = -1;
        if (r6 != 1) goto L15;
        this.A07.A02 += this.A04.A08();
        View r3 = A0F();
        C4T r1 = this.A07;
        if (this.A05 == false) goto L14;
    L6:
        r1.A03 = r4;
        this.A07.A01 = A0p(r3) + this.A07.A03;
        this.A07.A06 = this.A04.A0C(r3);
        int r2 = this.A04.A0C(r3) - this.A04.A07();
    L7:
        this.A07.A00 = r7;
        if (r8 == false) goto L10;
        C4T r5 = this.A07;
        int scrollingOffset = r5.A00;
        r5.A00 = scrollingOffset - r2;
    L10:
        this.A07.A07 = r2;
        if (A0G[0].length() == 7) goto L20;
        A0G[1] = "rmKnvh8FAT7bzRdUkYGsCRYa1fX1DRoz";
        return;
    L20:
        throw new RuntimeException();
    L14:
        r4 = 1;
        goto L6
    L15:
        View r10 = A0G();
        this.A07.A02 += this.A04.A0A();
        C4T r11 = this.A07;
        if (this.A05 == false) goto L18;
        r4 = 1;
    L18:
        r11.A03 = r4;
        this.A07.A01 = A0p(r10) + this.A07.A03;
        this.A07.A06 = this.A04.A0F(r10);
        r2 = (-this.A04.A0F(r10)) + this.A04.A0A();
        goto L7
    }

    private void A0Z(C4R r3) {
        A0W(r3.A01, r3.A00);
    }

    private void A0a(C4R r3) {
        A0X(r3.A01, r3.A00);
    }

    private void A0b(C30534w r6, int r7) {
        int r4 = A0W();
        if (r7 >= 0) goto L5;
        return;
    L5:
        int r3 = this.A04.A06() - r7;
        if (this.A05 == false) goto L16;
        int i = 0;
    L8:
        if (i >= r4) goto L25;
        View r1 = A0t(i);
        int childCount = this.A04.A0F(r1);
        if (childCount < r3) goto L13;
        int childCount2 = this.A04.A0H(r1);
        if (childCount2 < r3) goto L13;
        i = i + 1;
    L13:
        A0d(r6, 0, i);
        return;
    L25:
        return;
    L16:
        int i2 = r4 - 1;
    L17:
        if (i2 < 0) goto L32;
        View r2 = A0t(i2);
        int childCount3 = this.A04.A0F(r2);
        if (childCount3 < r3) goto L22;
        int childCount4 = this.A04.A0H(r2);
        if (childCount4 < r3) goto L22;
        i2 = i2 - 1;
    L22:
        int childCount5 = r4 - 1;
        A0d(r6, childCount5, i2);
        return;
    }

    private void A0c(C30534w r8, int r9) {
        if (r9 >= 0) goto L4;
        return;
    L4:
        String[] r2 = A0G;
        if (r2[2].charAt(4) == r2[4].charAt(4)) goto L37;
        A0G[0] = "66";
        int r3 = A0W();
        if (this.A05 == false) goto L22;
        int r4 = r3 - 1;
    L9:
        if (r4 < 0) goto L35;
        View r6 = A0t(r4);
        int limit = this.A04.A0C(r6);
        if (limit > r9) goto L16;
        C4Y r5 = this.A04;
        String[] r7 = A0G;
        String r1 = r7[6];
        String r0 = r7[7];
        int childCount = r1.length();
        int limit2 = r0.length();
        if (childCount == limit2) goto L18;
        int limit3 = r5.A0G(r6);
        if (limit3 > r9) goto L16;
    L21:
        r4 = r4 - 1;
        goto L9
    L18:
        A0G[3] = "uDZbJl3GZvnd0";
        int limit4 = r5.A0G(r6);
        if (limit4 <= r9) goto L21;
    L16:
        int limit5 = r3 - 1;
        A0d(r8, limit5, r4);
        return;
    L35:
        return;
    L22:
        int r10 = 0;
    L23:
        if (r10 >= r3) goto L48;
        View r11 = A0t(r10);
        int r12 = this.A04.A0C(r11);
        int childCount2 = A0G[3].length();
        if (childCount2 == 28) goto L34;
        A0G[1] = "ET87P0AumYMcjI6vylu4qFXoEmTHeXod";
        if (r12 > r9) goto L30;
        int limit6 = this.A04.A0G(r11);
        if (limit6 > r9) goto L30;
        r10 = r10 + 1;
    L30:
        A0d(r8, 0, r10);
        return;
    L34:
        throw new RuntimeException();
    L48:
        return;
    L37:
        throw new RuntimeException();
    }

    private void A0d(C30534w r2, int r3, int r4) {
        if (r3 != r4) goto L4;
        return;
    L4:
        if (r4 <= r3) goto L8;
        int i = r4 - 1;
    L6:
        if (i < r3) goto L10;
        A14(i, r2);
        i = i - 1;
        goto L6
    L10:
        return;
    L8:
        if (r3 <= r4) goto L13;
        A14(r3, r2);
        r3 = r3 - 1;
        goto L8
    }

    private void A0e(C30534w r5, C4T r6) {
        if (r6.A0B == true) goto L5;
        return;
    L5:
        if (r6.A09 == true) goto L19;
        int r3 = r6.A05;
        String[] r2 = A0G;
        String r1 = r2[6];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L10;
        String[] r4 = A0G;
        r4[2] = "M7iaeQoExhHh03f7x1XNzmreS2Lq1zJK";
        r4[4] = "3weclwG7n9RXAySrMV3Jn51LrKgutG4n";
        if (r3 != (-1)) goto L16;
        int r7 = r6.A07;
        if (A0G[1].charAt(30) != 'o') goto L10;
        A0G[3] = "CiNTyTfZO3PW6tP";
        A0b(r5, r7);
        return;
    L16:
        A0c(r5, r6.A07);
        return;
    L10:
        throw new RuntimeException();
    }

    private void A0f(C30534w r14, AnonymousClass53 r15, int scrapExtraEnd, int scrapExtraEnd2) {
        if (r15.A08() == true) goto L5;
        return;
    L5:
        if (A0W() != 0) goto L7;
        return;
    L7:
        if (r15.A07() == false) goto L9;
        return;
    L9:
        if (A22() == false) goto L39;
        int r5 = 0;
        int scrapExtraStart = 0;
        List<AnonymousClass56> r8 = r14.A0J();
        int i = r8.size();
        int r7 = A0p(A0t(0));
        int scrapSize = 0;
    L12:
        if (scrapSize >= i) goto L26;
        AnonymousClass56 r11 = r8.get(scrapSize);
        if (r11.A0a() == true) goto L15;
        int direction = 1;
        if (r11.A0I() >= r7) goto L24;
        boolean r10 = true;
    L20:
        if (r10 == this.A05) goto L22;
        direction = -1;
    L22:
        if (direction != (-1)) goto L25;
        r5 = r5 + this.A04.A0D(r11.A0H);
        goto L15
    L25:
        scrapExtraStart = scrapExtraStart + this.A04.A0D(r11.A0H);
        goto L15
    L24:
        r10 = false;
    L15:
        scrapSize = scrapSize + 1;
        goto L12
    L26:
        this.A07.A08 = r8;
        if (r5 <= 0) goto L29;
        A0X(A0p(A0G()), scrapExtraEnd);
        this.A07.A02 = r5;
        this.A07.A00 = 0;
        this.A07.A04();
        A08(r14, this.A07, r15, false);
    L29:
        if (scrapExtraStart <= 0) goto L31;
        A0W(A0p(A0F()), scrapExtraEnd2);
        this.A07.A02 = scrapExtraStart;
        this.A07.A00 = 0;
        this.A07.A04();
        A08(r14, this.A07, r15, false);
    L31:
        this.A07.A08 = null;
        return;
    }

    private void A0g(C30534w r5, AnonymousClass53 r6, C4R r7) {
        if (A0k(r6, r7) == false) goto L5;
        return;
    L5:
        boolean r3 = A0j(r5, r6, r7);
        String[] r2 = A0G;
        if (r2[2].charAt(4) == r2[4].charAt(4)) goto L17;
        A0G[3] = "XDJ2jDWhUW9a7iN";
        if (r3 == false) goto L10;
        return;
    L10:
        r7.A02();
        if (this.A0C == false) goto L15;
        int r0 = r6.A03() - 1;
    L13:
        r7.A01 = r0;
        return;
    L15:
        r0 = 0;
        goto L13
    L17:
        throw new RuntimeException();
    }

    private final void A0h(boolean r2) {
        A1y(null);
        if (r2 != this.A0A) goto L5;
        return;
    L5:
        this.A0A = r2;
        A0y();
    }

    private final boolean A0i() {
        if (this.A04.A09() == 0) goto L5;
    L8:
        return false;
    L5:
        if (this.A04.A06() != 0) goto L8;
        return true;
    }

    private boolean A0j(C30534w r6, AnonymousClass53 r7, C4R r8) {
        boolean r4 = false;
        if (A0W() != 0) goto L5;
        return false;
    L5:
        View r1 = A0s();
        if (r1 == null) goto L12;
        if (r8.A06(r1, r7) == false) goto L12;
        r8.A05(r1);
        return true;
    L12:
        if (this.A08 == this.A0C) goto L15;
        return false;
    L15:
        if (r8.A02 == false) goto L34;
        View r2 = A0O(r6, r7);
    L17:
        if (r2 == null) goto L35;
        r8.A04(r2);
        if (r7.A07() == false) goto L21;
    L32:
        return true;
    L21:
        if (A22() == false) goto L32;
        if (this.A04.A0F(r2) < this.A04.A07()) goto L25;
    L26:
        r4 = true;
    L27:
        if (r4 == false) goto L32;
        if (r8.A02 == false) goto L33;
        int r0 = this.A04.A07();
    L31:
        r8.A00 = r0;
        goto L32
    L33:
        r0 = this.A04.A0A();
        goto L31
    L25:
        if (this.A04.A0C(r2) >= this.A04.A0A()) goto L27;
    L35:
        return false;
    L34:
        r2 = A0P(r6, r7);
        goto L17
    }

    private boolean A0k(AnonymousClass53 r8, C4R r9) {
        boolean r6 = false;
        if (r8.A07() == true) goto L6;
        int r3 = this.A01;
        if (r3 == (-1)) goto L6;
        if (r3 >= 0) goto L10;
    L11:
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        return false;
    L10:
        if (r3 >= r8.A03()) goto L11;
        r9.A01 = this.A01;
        LinearLayoutManager$SavedState r0 = this.A03;
        if (r0 == null) goto L23;
        if (r0.A01() == false) goto L23;
        r9.A02 = this.A03.A02;
        if (r9.A02 == false) goto L21;
        r9.A00 = this.A04.A07() - this.A03.A00;
    L20:
        return true;
    L21:
        r9.A00 = this.A04.A0A() + this.A03.A00;
    L23:
        if (this.A02 != Integer.MIN_VALUE) goto L63;
        View r2 = A1m(this.A01);
        if (r2 == null) goto L48;
        if (this.A04.A0D(r2) <= this.A04.A0B()) goto L31;
        r9.A02();
        return true;
    L31:
        if ((this.A04.A0F(r2) - this.A04.A0A()) >= 0) goto L34;
        r9.A00 = this.A04.A0A();
        r9.A02 = false;
        return true;
    L34:
        int endGap = this.A04.A07() - this.A04.A0C(r2);
        if (endGap >= 0) goto L39;
        r9.A00 = this.A04.A07();
        r9.A02 = true;
        return true;
    L39:
        if (r9.A02 == false) goto L44;
        int startGap = this.A04.A0C(r2);
        C4Y r5 = this.A04;
        String[] r4 = A0G;
        String r1 = r4[2];
        String r7 = r4[4];
        int endGap2 = r1.charAt(4);
        if (endGap2 == r7.charAt(4)) goto L46;
        A0G[3] = "ZbIhQvVoqDIGDPkO0OlvW9zioDplzu";
        int startGap2 = startGap + r5.A05();
    L43:
        r9.A00 = startGap2;
    L62:
        return true;
    L46:
        throw new RuntimeException();
    L44:
        startGap2 = this.A04.A0F(r2);
        goto L43
    L48:
        if (A0W() <= 0) goto L61;
        View child = A0t(0);
        int r10 = A0p(child);
        if (this.A01 >= r10) goto L56;
        boolean r11 = true;
    L52:
        boolean r12 = this.A05;
        if (A0G[1].charAt(30) != 'o') goto L55;
        String[] r13 = A0G;
        r13[2] = "1tNDA9T9nSDYektAgKE77gOe81bMFJSk";
        r13[4] = "TZYqXNdWGZVKxzfIQyf7YZEk7yb7IRTm";
        if (r11 != r12) goto L60;
        r6 = true;
    L60:
        r9.A02 = r6;
        goto L61
    L55:
        throw new RuntimeException();
    L56:
        r11 = false;
    L61:
        r9.A02();
        goto L62
    L63:
        r9.A02 = this.A05;
        if (this.A05 == false) goto L67;
        r9.A00 = this.A04.A07() - this.A02;
    L66:
        return true;
    L67:
        r9.A00 = this.A04.A0A() + this.A02;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public int A1d(int r3, C30534w r4, AnonymousClass53 r5) {
        if (this.A00 != 1) goto L7;
        return 0;
    L7:
        return A04(r3, r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public int A1e(int r5, C30534w r6, AnonymousClass53 r7) {
        if (this.A00 != 0) goto L6;
        return 0;
    L6:
        int r3 = A04(r5, r6, r7);
        String[] r2 = A0G;
        String r1 = r2[6];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L9;
        A0G[3] = "CDnF1shpb";
        return r3;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final int A1f(AnonymousClass53 r2) {
        return A09(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final int A1g(AnonymousClass53 r2) {
        return A0A(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final int A1h(AnonymousClass53 r2) {
        return A0B(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final int A1i(AnonymousClass53 r2) {
        return A09(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final int A1j(AnonymousClass53 r2) {
        return A0A(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final int A1k(AnonymousClass53 r2) {
        return A0B(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final Parcelable A1l() {
        if (this.A03 != null) goto L5;
        LinearLayoutManager$SavedState r3 = new LinearLayoutManager$SavedState();
        if (A0W() <= 0) goto L14;
        A29();
        boolean didLayoutFromEnd = this.A08 ^ this.A05;
        r3.A02 = didLayoutFromEnd;
        if (didLayoutFromEnd == false) goto L13;
        View refChild = A0F();
        r3.A00 = this.A04.A07() - this.A04.A0C(refChild);
        r3.A01 = A0p(refChild);
    L12:
        return new WrappedParcelable(r3);
    L13:
        View r1 = A0G();
        r3.A01 = A0p(r1);
        r3.A00 = this.A04.A0F(r1) - this.A04.A0A();
        goto L12
    L14:
        r3.A00();
        goto L12
    L5:
        return new WrappedParcelable(new LinearLayoutManager$SavedState(this.A03));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final View A1m(int r3) {
        int firstChild = A0W();
        if (firstChild != 0) goto L6;
        return null;
    L6:
        int childCount = r3 - A0p(A0t(0));
        if (childCount < 0) goto L13;
        if (childCount >= firstChild) goto L13;
        View r1 = A0t(childCount);
        if (A0p(r1) != r3) goto L13;
        return r1;
    L13:
        return super.A1m(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public View A1n(View r8, int r9, C30534w r10, AnonymousClass53 r11) {
        A0U();
        if (A0W() != 0) goto L5;
        return null;
    L5:
        int r2 = A27(r9);
        if (r2 != Integer.MIN_VALUE) goto L8;
        return null;
    L8:
        A29();
        A29();
        int layoutDir = this.A04.A0B();
        A0Y(r2, (int) (layoutDir * 0.33333334f), false, r11);
        this.A07.A07 = Integer.MIN_VALUE;
        this.A07.A0B = false;
        A08(r10, this.A07, r11, true);
        if (r2 != (-1)) goto L20;
        View r5 = A0N(r10, r11);
    L11:
        if (r2 != (-1)) goto L19;
        View nextCandidate = A0G();
    L13:
        boolean r3 = nextCandidate.hasFocusable();
        if (A0G[0].length() == 7) goto L24;
        String[] r4 = A0G;
        r4[2] = "JGtMOr7ZHjmwUVfbInfaZmEhr0nxGN38";
        r4[4] = "jCrgpf8bwQbyd1C9u6FfAt5OnK6gBhSa";
        if (r3 == false) goto L22;
        if (r5 != null) goto L21;
        return null;
    L21:
        return nextCandidate;
    L22:
        return r5;
    L24:
        throw new RuntimeException();
    L19:
        nextCandidate = A0F();
        goto L13
    L20:
        r5 = A0M(r10, r11);
        goto L11
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public C30474p A1o() {
        return new C30474p(-2, -2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public void A1p(int r2) {
        this.A01 = r2;
        this.A02 = Integer.MIN_VALUE;
        LinearLayoutManager$SavedState r0 = this.A03;
        if (r0 == null) goto L5;
        r0.A00();
    L5:
        A0y();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final void A1q(int r4, int r5, AnonymousClass53 r6, InterfaceC30444m r7) {
        if (this.A00 != 0) goto L8;
    L4:
        int delta = A0W();
        if (delta == 0) goto L7;
        if (r4 == 0) goto L15;
        A29();
        if (r4 <= 0) goto L14;
        int r1 = 1;
    L12:
        int delta2 = Math.abs(r4);
        A0Y(r1, delta2, true, r6);
        A2E(r6, this.A07, r7);
        return;
    L14:
        r1 = -1;
        goto L12
    L15:
        return;
    L7:
        return;
    L8:
        r4 = r5;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final void A1r(int r8, InterfaceC30444m r9) {
        LinearLayoutManager$SavedState r0 = this.A03;
        int i = -1;
        if (r0 != null) goto L5;
    L15:
        A0U();
        boolean r4 = this.A05;
        int r3 = this.A01;
        String[] r2 = A0G;
        if (r2[6].length() != r2[7].length()) goto L18;
        A0G[1] = "j12HxmlCdcFNOCf90EDMVBFIs8rsuaoM";
        if (r3 != (-1)) goto L24;
        if (r4 == false) goto L23;
        int direction = r8 - 1;
    L7:
        if (r4 == false) goto L14;
    L8:
        int r1 = 0;
    L10:
        if (r1 >= this.A06) goto L25;
        if (direction < 0) goto L29;
        if (direction >= r8) goto L30;
        r9.A3S(direction, 0);
        direction = direction + i;
        r1 = r1 + 1;
        goto L10
    L30:
        return;
    L29:
        return;
    L25:
        return;
    L14:
        i = 1;
        goto L8
    L23:
        direction = 0;
        goto L7
    L24:
        direction = this.A01;
        goto L7
    L18:
        throw new RuntimeException();
    L5:
        if (r0.A01() == false) goto L15;
        r4 = this.A03.A02;
        direction = this.A03.A01;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final void A1s(Parcelable r5) {
        if ((r5 instanceof WrappedParcelable) == true) goto L5;
        return;
    L5:
        ClassLoader r3 = getClass().getClassLoader();
        if (A0G[1].charAt(30) != 'o') goto L8;
        A0G[1] = "tHEWx5U9TGfOm0s3U2zrO5nR7UMaVIoI";
        if (r3 != null) goto L13;
        return;
    L13:
        if (A0G[5].length() != 31) goto L8;
        A0G[3] = "tm";
        Parcelable state = ((WrappedParcelable) r5).unwrap(r3);
        if ((state instanceof LinearLayoutManager$SavedState) == false) goto L19;
        this.A03 = (LinearLayoutManager$SavedState) state;
        A0y();
        return;
    L19:
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final void A1t(AccessibilityEvent r5) {
        super.A1t(r5);
        if (A0W() <= 0) goto L10;
        r5.setFromIndex(A24());
        int r3 = A25();
        if (A0G[3].length() == 28) goto L9;
        A0G[3] = "9E5bhv9RVKulu";
        r5.setToIndex(r3);
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public void A1u(C30534w r10, AnonymousClass53 r11) {
        int startOffset = -1;
        if (this.A03 != null) goto L7;
        if (this.A01 != (-1)) goto L7;
    L10:
        LinearLayoutManager$SavedState r0 = this.A03;
        if (r0 != null) goto L13;
    L15:
        A29();
        this.A07.A0B = false;
        A0U();
        View r2 = A0s();
        if (this.A0D.A03 == true) goto L18;
    L21:
        this.A0D.A03();
        this.A0D.A02 = this.A05 ^ this.A0C;
        A0g(r10, r11, this.A0D);
        C4R r3 = this.A0D;
        if (A0G[3].length() == 28) goto L93;
        A0G[0] = "pP9DXN24lJAGcvrzmJLzNvbz";
        r3.A03 = true;
    L24:
        int extraForEnd = A0C(r11);
        if (this.A07.A04 < 0) goto L85;
        int r4 = 0;
    L27:
        int r5 = r4 + this.A04.A0A();
        int extraForEnd2 = extraForEnd + this.A04.A08();
        if (r11.A07() == false) goto L45;
        int extra = this.A01;
        String[] r6 = A0G;
        if (r6[6].length() == r6[7].length()) goto L82;
        A0G[1] = "HnPzY03honFOjhYT25K5WFAFMhFIclok";
        if (extra == (-1)) goto L45;
    L34:
        if (this.A02 == Integer.MIN_VALUE) goto L45;
        View r1 = A1m(extra);
        if (r1 == null) goto L45;
        if (this.A05 == false) goto L81;
        int extra2 = this.A04.A07() - this.A04.A0C(r1);
        String[] r7 = A0G;
        if (r7[2].charAt(4) == r7[4].charAt(4)) goto L80;
        A0G[5] = "r3FnQil1r32czyLALUutLd0XCkxYZ4G";
        int extra3 = extra2 - this.A02;
    L42:
        if (extra3 <= 0) goto L79;
        r5 = r5 + extra3;
        goto L45
    L79:
        extraForEnd2 = extraForEnd2 - extra3;
        goto L45
    L80:
        String[] r8 = A0G;
        r8[2] = "sdmiyO1ExKOYMO2wbr6XNnW0K6t4WoaH";
        r8[4] = "ty9AfnxQn4ghzZPCSImQPyrccPhuEwJu";
        extra3 = extra2 - this.A02;
        goto L42
    L81:
        extra3 = this.A02 - (this.A04.A0F(r1) - this.A04.A0A());
        goto L42
    L82:
        String[] r9 = A0G;
        r9[2] = "wwbDuuRcKwQkcLvBFtW9wuMbOUuGYFzY";
        r9[4] = "YequbpJjhMyIl9uyXvP2gytASLo9xZ7L";
        if (extra != (-1)) goto L34;
    L45:
        if (this.A0D.A02 == false) goto L76;
        if (this.A05 == false) goto L49;
        startOffset = 1;
    L49:
        A2C(r10, r11, this.A0D, startOffset);
        A1H(r10);
        this.A07.A09 = A0i();
        this.A07.A0A = r11.A07();
        if (this.A0D.A02 == false) goto L69;
        A0a(this.A0D);
        this.A07.A02 = r5;
        A08(r10, this.A07, r11, false);
        int fixOffset = this.A07.A06;
        int r12 = this.A07.A01;
        if (this.A07.A00 <= 0) goto L54;
        extraForEnd2 = extraForEnd2 + this.A07.A00;
    L54:
        A0Z(this.A0D);
        this.A07.A02 = extraForEnd2;
        this.A07.A01 += this.A07.A03;
        A08(r10, this.A07, r11, false);
        int extra4 = this.A07.A06;
        if (this.A07.A00 <= 0) goto L58;
        int r13 = this.A07.A00;
        A0X(r12, fixOffset);
        this.A07.A02 = r13;
        A08(r10, this.A07, r11, false);
        fixOffset = this.A07.A06;
    L58:
        if (A0W() > 0) goto L60;
    L62:
        A0f(r10, r11, fixOffset, extra4);
        if (r11.A07() == true) goto L67;
        this.A04.A0I();
    L65:
        this.A08 = this.A0C;
        return;
    L67:
        this.A0D.A03();
        goto L65
    L60:
        if ((this.A05 ^ this.A0C) == false) goto L68;
        int r14 = A05(extra4, r10, r11, true);
        int fixOffset2 = fixOffset + r14;
        int extra5 = extra4 + r14;
        int r15 = A06(fixOffset2, r10, r11, false);
        fixOffset = fixOffset2 + r15;
        extra4 = extra5 + r15;
        goto L62
    L68:
        int r16 = A06(fixOffset, r10, r11, true);
        int fixOffset3 = fixOffset + r16;
        int extra6 = extra4 + r16;
        int r17 = A05(extra6, r10, r11, false);
        fixOffset = fixOffset3 + r17;
        extra4 = extra6 + r17;
        goto L62
    L69:
        A0Z(this.A0D);
        this.A07.A02 = extraForEnd2;
        A08(r10, this.A07, r11, false);
        extra4 = this.A07.A06;
        int fixOffset4 = this.A07.A01;
        if (this.A07.A00 <= 0) goto L72;
        r5 = r5 + this.A07.A00;
    L72:
        A0a(this.A0D);
        this.A07.A02 = r5;
        this.A07.A01 += this.A07.A03;
        A08(r10, this.A07, r11, false);
        fixOffset = this.A07.A06;
        if (this.A07.A00 <= 0) goto L58;
        int r18 = this.A07.A00;
        A0W(fixOffset4, extra4);
        this.A07.A02 = r18;
        A08(r10, this.A07, r11, false);
        extra4 = this.A07.A06;
        goto L58
    L76:
        if (this.A05 == true) goto L49;
        startOffset = 1;
        goto L49
    L85:
        r4 = extraForEnd;
        extraForEnd = 0;
        goto L27
    L93:
        throw new RuntimeException();
    L18:
        if (this.A01 != (-1)) goto L21;
        if (this.A03 != null) goto L21;
        if (r2 == null) goto L24;
        if (this.A04.A0F(r2) < this.A04.A07()) goto L90;
    L91:
        this.A0D.A05(r2);
        goto L24
    L90:
        if (this.A04.A0C(r2) > this.A04.A0A()) goto L24;
    L13:
        if (r0.A01() == false) goto L15;
        this.A01 = this.A03.A01;
    L7:
        if (r11.A03() != 0) goto L10;
        A1I(r10);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public void A1v(AnonymousClass53 r2) {
        super.A1v(r2);
        this.A03 = null;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A0D.A03();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final void A1w(C3263Eb r2, C30534w r3) {
        super.A1w(r2, r3);
        if (this.A09 == false) goto L6;
        A1I(r3);
        r3.A0P();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public void A1x(C3263Eb r3, AnonymousClass53 r4, int r5) {
        C3805Zn linearSmoothScroller = new C3805Zn(r3.getContext());
        linearSmoothScroller.A0A(r5);
        A1L(linearSmoothScroller);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final void A1y(String r2) {
        if (this.A03 != null) goto L6;
        super.A1y(r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final boolean A1z() {
        if (A0Y() != 1073741824) goto L5;
    L12:
        return false;
    L5:
        if (A0i() == 1073741824) goto L12;
        boolean r3 = A1S();
        if (A0G[0].length() == 7) goto L14;
        A0G[0] = "ZYU5Lu8KJdo1W8";
        if (r3 == false) goto L12;
        return true;
    L14:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final boolean A20() {
        if (this.A00 != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public final boolean A21() {
        if (this.A00 != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30464o
    public boolean A22() {
        if (this.A03 == null) goto L5;
    L8:
        return false;
    L5:
        if (this.A08 != this.A0C) goto L8;
        return true;
    }

    public final int A23() {
        View child = A0J(0, A0W(), true, false);
        if (child != null) goto L7;
        return -1;
    L7:
        return A0p(child);
    }

    public final int A24() {
        View child = A0J(0, A0W(), false, true);
        if (child != null) goto L7;
        return -1;
    L7:
        return A0p(child);
    }

    public final int A25() {
        View child = A0J(A0W() - 1, -1, false, true);
        if (child != null) goto L6;
        return -1;
    L6:
        return A0p(child);
    }

    public final int A26() {
        return this.A00;
    }

    public final int A27(int r8) {
        switch(r8) {
            case 1: goto L32;
            case 2: goto L26;
            case 17: goto L22;
            case 33: goto L18;
            case 66: goto L14;
            case 130: goto L5;
            default: goto L4;
        };
    L4:
        return Integer.MIN_VALUE;
    L5:
        int r4 = this.A00;
        if (A0G[1].charAt(30) != 'o') goto L8;
        A0G[3] = "6DQtaB3lJkGKNvmH8s9QQc68TsOBLDE";
        if (r4 != 1) goto L43;
        return 1;
    L43:
        return Integer.MIN_VALUE;
    L8:
        throw new RuntimeException();
    L32:
        int r5 = this.A00;
        String[] r2 = A0G;
        String r1 = r2[6];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L36;
        if (r5 != 1) goto L40;
    L35:
        return -1;
    L40:
        if (A2F() == false) goto L42;
        return 1;
    L42:
        return -1;
    L36:
        A0G[3] = "tdW2fzf";
        if (r5 != 1) goto L40;
    L14:
        if (this.A00 != 0) goto L44;
        return 1;
    L44:
        return Integer.MIN_VALUE;
    L18:
        if (this.A00 != 1) goto L20;
        return -1;
    L20:
        return Integer.MIN_VALUE;
    L22:
        if (this.A00 != 0) goto L24;
        return -1;
    L24:
        return Integer.MIN_VALUE;
    L26:
        if (this.A00 != 1) goto L29;
        return 1;
    L29:
        if (A2F() == false) goto L31;
        return -1;
    L31:
        return 1;
    }

    public View A28(C30534w r8, AnonymousClass53 r9, int r10, int r11, int r12) {
        A29();
        View view = null;
        View r5 = null;
        int r4 = this.A04.A0A();
        int boundsEnd = this.A04.A07();
        if (r11 <= r10) goto L20;
        int boundsStart = 1;
    L5:
        if (r10 == r11) goto L22;
        View outOfBoundsMatch = A0t(r10);
        int r0 = A0p(outOfBoundsMatch);
        if (r0 < 0) goto L13;
        if (r0 >= r12) goto L13;
        if (((C30474p) outOfBoundsMatch.getLayoutParams()).A02() == false) goto L15;
        if (view != null) goto L13;
        view = outOfBoundsMatch;
        goto L13
    L15:
        if (this.A04.A0F(outOfBoundsMatch) < boundsEnd) goto L17;
    L18:
        if (r5 != null) goto L13;
        r5 = outOfBoundsMatch;
        goto L13
    L17:
        if (this.A04.A0C(outOfBoundsMatch) < r4) goto L18;
        return outOfBoundsMatch;
    L13:
        r10 = r10 + boundsStart;
        goto L5
    L22:
        if (r5 == null) goto L34;
        return r5;
    L34:
        return view;
    L20:
        boundsStart = -1;
        goto L5
    }

    public final void A29() {
        if (this.A07 != null) goto L6;
        this.A07 = A0S();
    L6:
        if (this.A04 != null) goto L9;
        this.A04 = C4Y.A02(this, this.A00);
        return;
    }

    public final void A2A(int r5) {
        if (r5 == 0) goto L6;
        if (r5 == 1) goto L6;
        throw new IllegalArgumentException(A0T(0, 20, 1) + r5);
    L6:
        if (A0G[1].charAt(30) != 'o') goto L8;
        A0G[1] = "wMuOUB68W5cmyVCUMue198JFnL9Wkeot";
        A1y(null);
        if (r5 != this.A00) goto L12;
        return;
    L12:
        this.A00 = r5;
        this.A04 = null;
        A0y();
        return;
    L8:
        throw new RuntimeException();
    }

    public final void A2B(int r4, int r5) {
        this.A01 = r4;
        this.A02 = r5;
        LinearLayoutManager$SavedState r0 = this.A03;
        if (r0 == null) goto L5;
        r0.A00();
    L5:
        A0y();
        if (A0G[1].charAt(30) != 'o') goto L8;
        A0G[3] = "tDl3kZGUKMTs";
        return;
    L8:
        throw new RuntimeException();
    }

    public void A2C(C30534w r1, AnonymousClass53 r2, C4R r3, int r4) {
    }

    public void A2D(C30534w r15, AnonymousClass53 r16, C4T r17, C4S r18) {
        View r9 = r17.A03(r15);
        if (r9 != null) goto L6;
        r18.A01 = true;
        return;
    L6:
        C30474p r2 = (C30474p) r9.getLayoutParams();
        if (r17.A08 != null) goto L36;
        boolean r1 = this.A05;
        if (r17.A05 != (-1)) goto L35;
        boolean r0 = true;
    L11:
        if (r1 != r0) goto L34;
        A17(r9);
    L13:
        A1A(r9, 0, 0);
        r18.A00 = this.A04.A0D(r9);
        if (this.A00 == 1) goto L16;
        int r11 = A0g();
        int right = this.A04.A0E(r9) + r11;
        int bottom = r17.A05;
        if (bottom != (-1)) goto L33;
        int r12 = r17.A06;
        int r10 = r17.A06;
        int bottom2 = r18.A00;
        int r13 = r10 - bottom2;
    L21:
        A1B(r9, r13, r11, r12, right);
        if (r2.A02() == false) goto L24;
    L25:
        r18.A03 = true;
    L26:
        r18.A02 = r9.hasFocusable();
        return;
    L24:
        if (r2.A01() == false) goto L26;
    L33:
        r13 = r17.A06;
        int r14 = r17.A06;
        int bottom3 = r18.A00;
        r12 = r14 + bottom3;
        goto L21
    L16:
        if (A2F() == false) goto L29;
        r12 = A0h() - A0f();
        int right2 = this.A04.A0E(r9);
        r13 = r12 - right2;
    L18:
        int right3 = r17.A05;
        if (right3 != (-1)) goto L28;
        right = r17.A06;
        int r19 = r17.A06;
        int right4 = r18.A00;
        r11 = r19 - right4;
        goto L21
    L28:
        r11 = r17.A06;
        int right5 = r17.A06;
        right = right5 + r18.A00;
        goto L21
    L29:
        r13 = A0e();
        r12 = this.A04.A0E(r9) + r13;
        goto L18
    L34:
        A19(r9, 0);
        goto L13
    L35:
        r0 = false;
        goto L11
    L36:
        boolean r3 = this.A05;
        int bottom4 = r17.A05;
        if (bottom4 != (-1)) goto L41;
        boolean r4 = true;
    L39:
        if (r3 != r4) goto L42;
        A16(r9);
        goto L13
    L42:
        A18(r9, 0);
        goto L13
    L41:
        r4 = false;
        goto L39
    }

    public void A2E(AnonymousClass53 r4, C4T r5, InterfaceC30444m r6) {
        int r2 = r5.A01;
        if (r2 < 0) goto L8;
        int pos = r4.A03();
        if (r2 >= pos) goto L9;
        int pos2 = r5.A07;
        r6.A3S(r2, Math.max(0, pos2));
        return;
    L9:
        return;
    }

    public final boolean A2F() {
        if (A0a() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass50
    public final PointF A4O(int r7) {
        if (A0W() != 0) goto L6;
        return null;
    L6:
        boolean r1 = false;
        int r5 = 1;
        if (r7 >= A0p(A0t(0))) goto L10;
        r1 = true;
    L10:
        if (r1 == this.A05) goto L12;
        r5 = -1;
    L12:
        int r4 = this.A00;
        int firstChildPos = A0G[0].length();
        if (firstChildPos == 7) goto L21;
        A0G[5] = "5EjIyJt0kzQOvAP28HqeuGPqaebz9kN";
        if (r4 != 0) goto L19;
        return new PointF(r5, 0.0f);
    L19:
        return new PointF(0.0f, r5);
    L21:
        throw new RuntimeException();
    }
}
