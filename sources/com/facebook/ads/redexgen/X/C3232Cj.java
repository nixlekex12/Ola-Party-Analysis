package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3232Cj {
    public static String[] A05;
    public int A00;
    public int A01;
    public boolean A02;
    public final C3233Ck A03;
    public final C3361Hz A04;

    static {
        A05 = new String[]{"lKy0YI5EGjXv2", "kqfQDU0iwDhqaMHC0BsTfGE6FjC2jeup", "jv6iVn6YCI", "Kbod1kIlqRm2x7YGttwPvO3kKDdBerP9", "AKxPCvcOfBY8Sui08oZDK8EPANpoB5ev", "JY0GDhLNZiQYBqJ9WzpbNW6VWiMf19In", "nhad57ygvI1TjLq62wNjXmGRomNY9pWS", "x2lvOIXYuZTotm1szSwJqESRclSL2a8b"};
    }

    public C3232Cj() {
        this.A03 = new C3233Ck();
        this.A04 = new C3361Hz(new byte[65025], 0);
        this.A00 = -1;
    }

    private int A00(int r7) {
        this.A01 = 0;
        int r5 = 0;
    L3:
        int r4 = this.A01 + r7;
        C3233Ck r3 = this.A03;
        if (A05[0].length() != 13) goto L6;
        A05[5] = "SgZ2PRj4NlkJ3BHKSnaMRED72QUEdulA";
        int size = r3.A02;
        if (r4 >= size) goto L11;
        int[] r2 = this.A03.A09;
        int r1 = this.A01;
        int size2 = r1 + 1;
        this.A01 = size2;
        int segmentLength = r2[r1 + r7];
        r5 = r5 + segmentLength;
        if (segmentLength == 255) goto L3;
    L11:
        return r5;
    L6:
        throw new RuntimeException();
    }

    public final C3233Ck A01() {
        return this.A03;
    }

    public final C3361Hz A02() {
        return this.A04;
    }

    public final void A03() {
        this.A03.A02();
        this.A04.A0V();
        this.A00 = -1;
        this.A02 = false;
    }

    public final void A04() {
        if (this.A04.A00.length != 65025) goto L5;
        return;
    L5:
        C3361Hz r5 = this.A04;
        byte[] r4 = r5.A00;
        C3361Hz r3 = this.A04;
        if (A05[2].length() == 26) goto L10;
        A05[0] = "HnsfJzdopseCo";
        r5.A00 = Arrays.copyOf(r4, Math.max(65025, r3.A07()));
        return;
    L10:
        throw new RuntimeException();
    }

    public final boolean A05(InterfaceC3219Bt r11) throws IOException, InterruptedException {
        if (r11 == null) goto L49;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        if (this.A02 == false) goto L9;
        this.A02 = false;
        this.A04.A0V();
    L9:
        if (this.A02 == true) goto L52;
        if (this.A00 < 0) goto L13;
    L27:
        int r6 = A00(this.A00);
        int r3 = this.A00;
        int r7 = this.A01;
        if (A05[3].charAt(7) == 'W') goto L45;
        A05[0] = "rNz5xQDnDJbSd";
        int segmentIndex = r3 + r7;
        if (r6 <= 0) goto L41;
    L32:
        if (this.A04.A05() >= (this.A04.A07() + r6)) goto L36;
        C3361Hz r8 = this.A04;
        byte[] r9 = r8.A00;
        int r10 = this.A04.A07() + r6;
        if (A05[5].charAt(15) == '3') goto L51;
        A05[2] = "JzmWwV1YqYi";
        r8.A00 = Arrays.copyOf(r9, r10);
        goto L36
    L51:
        throw new RuntimeException();
    L36:
        r11.readFully(this.A04.A00, this.A04.A07(), r6);
        C3361Hz r1 = this.A04;
        r1.A0X(r1.A07() + r6);
        if (this.A03.A09[segmentIndex - 1] == 255) goto L44;
        boolean r2 = true;
    L39:
        this.A02 = r2;
        goto L41
    L44:
        r2 = false;
    L41:
        if (segmentIndex != this.A03.A02) goto L43;
        segmentIndex = -1;
    L43:
        this.A00 = segmentIndex;
        goto L9
    L45:
        A05[4] = "eWsMjGJOzbCV7BMGMZrvqQ3qOIA8iUo3";
        segmentIndex = r3 + r7;
        if (r6 <= 0) goto L41;
    L13:
        if (this.A03.A03(r11, true) == false) goto L14;
        int r12 = 0;
        int bytesToSkip = this.A03.A01;
        int r13 = this.A03.A04 & 1;
        if (A05[0].length() != 13) goto L18;
        A05[3] = "DGX3mlcDy37xJAmSOrUIcVUM6emcoPwG";
        if (r13 == 1) goto L22;
    L26:
        r11.AGP(bytesToSkip);
        this.A00 = r12;
        goto L27
    L22:
        if (this.A04.A07() != 0) goto L26;
        bytesToSkip = bytesToSkip + A00(0);
        int r14 = this.A01;
        if (A05[5].charAt(15) == '3') goto L48;
        A05[3] = "AFkKoUuE7mshfLpTVlvrzPrYfrcgxZ46";
        r12 = 0 + r14;
        goto L26
    L48:
        r12 = 0 + r14;
        goto L26
    L18:
        throw new RuntimeException();
    L14:
        return false;
    L52:
        return true;
    L49:
        r0 = false;
        goto L5
    }
}
