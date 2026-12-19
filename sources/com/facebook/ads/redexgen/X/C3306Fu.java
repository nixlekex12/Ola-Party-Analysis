package com.facebook.ads.redexgen.X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3306Fu {
    public static String[] A08;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public final StringBuilder A05;
    public final List<C3305Ft> A06;
    public final List<SpannableString> A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final C3299Fn A05() {
        SpannableStringBuilder r8 = new SpannableStringBuilder();
        int r1 = 0;
    L4:
        if (r1 >= this.A07.size()) goto L6;
        r8.append(this.A07.get(r1));
        r8.append('\n');
        r1 = r1 + 1;
        goto L4
    L6:
        r8.append(A00());
        if (A08[2].length() == 4) goto L42;
        A08[4] = "XUGi3jQBIuRQftqARNMB36bn2TyuzRos";
        if (r8.length() == 0) goto L11;
        int r7 = this.A02;
        int r3 = this.A04;
        if (A08[7].charAt(3) == 'N') goto L42;
        A08[4] = "yDKFp8g0FkQkvFDtr9inWFZi093Wo6Xo";
        int r9 = r7 + r3;
        int r4 = (32 - r9) - r8.length();
        int r2 = r9 - r4;
        if (this.A00 != 2) goto L33;
        if (Math.abs(r2) < 3) goto L23;
        if (r4 >= 0) goto L33;
    L23:
        float r13 = 0.5f;
        int r14 = 1;
    L25:
        if (this.A00 != 1) goto L27;
    L28:
        int r12 = 2;
        int r0 = (this.A03 - 15) - 2;
    L30:
        return new C3299Fn(r8, Layout.Alignment.ALIGN_NORMAL, r0, 1, r12, r13, r14, Float.MIN_VALUE);
    L27:
        if (this.A03 > 7) goto L28;
        r12 = 0;
        r0 = this.A03;
    L33:
        if (this.A00 != 2) goto L38;
        if (r2 <= 0) goto L38;
        int r5 = 32 - r4;
        if (A08[4].charAt(13) == 'W') goto L40;
        A08[2] = "dWj1xsuyJgYxC";
        r13 = (0.8f * (r5 / 32.0f)) + 0.1f;
        r14 = 2;
        goto L25
    L40:
        throw new RuntimeException();
    L38:
        r13 = (0.8f * (r9 / 32.0f)) + 0.1f;
        r14 = 0;
        goto L25
    L11:
        if (A08[1].length() == 22) goto L14;
        A08[1] = "sMaadG1MTySiyP3TGzo1T4";
        return null;
    L14:
        A08[1] = "nS4SC9sWxiUu8g9Arai4ZN";
        return null;
    L42:
        throw new RuntimeException();
    }

    static {
        A08 = new String[]{"XC7eQ7mnDigGIQL7dx0KfLpc2FT", "IUrjEkKy3b2jJtDJZ33sGt", "", "4VXLd4NK2UMSrr9tKiehY90A", "S2gwvpBwwRoio7AP3LwECfAaRkk6O4ZY", "9TUF7Ks7YtQxur", "s5iWH5PZ", "Ea283cgdBM89En3yGupwQHUZzzjf5u4Q"};
    }

    public C3306Fu(int r2, int r3) {
        this.A06 = new ArrayList();
        this.A07 = new ArrayList();
        this.A05 = new StringBuilder();
        A09(r2);
        A0A(r3);
    }

    private final SpannableString A00() {
        SpannableStringBuilder r11 = new SpannableStringBuilder(this.A05);
        int r10 = r11.length();
        int i = -1;
        int nextColor = -1;
        int r7 = 0;
        int color = -1;
        boolean r14 = false;
        int colorStartPosition = -1;
        int italicStartPosition = 0;
    L4:
        if (italicStartPosition >= this.A06.size()) goto L42;
        C3305Ft r2 = this.A06.get(italicStartPosition);
        boolean r3 = r2.A02;
        int r1 = r2.A01;
        if (r1 != 8) goto L8;
    L11:
        int length = r2.A00;
        if (A08[1].length() != 22) goto L14;
        String[] r13 = A08;
        r13[6] = "A7DJ6NHY";
        r13[5] = "4roHVg72rzpV8d";
        if ((italicStartPosition + 1) >= this.A06.size()) goto L38;
        int r0 = this.A06.get(italicStartPosition + 1).A00;
    L18:
        if (length == r0) goto L19;
        if (i == (-1)) goto L35;
        if (r3 == true) goto L35;
        A02(r11, i, length);
        i = -1;
    L25:
        if (nextColor == (-1)) goto L31;
        if (r14 == true) goto L31;
        A01(r11, nextColor, length);
        nextColor = -1;
    L28:
        if (colorStartPosition == color) goto L19;
        A03(r11, r7, length, color);
        color = colorStartPosition;
        r7 = length;
    L31:
        if (nextColor != (-1)) goto L28;
        if (r14 == false) goto L28;
        nextColor = length;
    L35:
        if (i != (-1)) goto L25;
        if (r3 == false) goto L25;
        i = length;
    L19:
        italicStartPosition = italicStartPosition + 1;
        goto L4
    L38:
        r0 = r10;
        goto L18
    L14:
        throw new RuntimeException();
    L8:
        if (r1 != 7) goto L40;
        r14 = true;
    L10:
        if (r1 == 7) goto L11;
        colorStartPosition = C5A.A0J()[r1];
        goto L11
    L40:
        r14 = false;
        goto L10
    L42:
        if (i == (-1)) goto L45;
        if (i == r10) goto L45;
        A02(r11, i, r10);
    L45:
        if (nextColor == (-1)) goto L48;
        if (nextColor == r10) goto L48;
        A01(r11, nextColor, r10);
    L48:
        if (r7 == r10) goto L51;
        A03(r11, r7, r10, color);
    L51:
        return new SpannableString(r11);
    }

    public static void A01(SpannableStringBuilder r2, int r3, int r4) {
        r2.setSpan(new StyleSpan(2), r3, r4, 33);
    }

    public static void A02(SpannableStringBuilder r2, int r3, int r4) {
        r2.setSpan(new UnderlineSpan(), r3, r4, 33);
    }

    public static void A03(SpannableStringBuilder r2, int r3, int r4, int r5) {
        if (r5 != (-1)) goto L5;
        return;
    L5:
        r2.setSpan(new ForegroundColorSpan(r5), r3, r4, 33);
    }

    public final int A04() {
        return this.A03;
    }

    public final void A06() {
        int r3 = this.A05.length();
        if (r3 <= 0) goto L9;
        int length = r3 - 1;
        this.A05.delete(length, r3);
        int length2 = this.A06.size();
        int r2 = length2 - 1;
    L5:
        if (r2 < 0) goto L12;
        C3305Ft r1 = this.A06.get(r2);
        int length3 = r1.A00;
        if (length3 != r3) goto L13;
        int length4 = r1.A00;
        r1.A00 = length4 - 1;
        r2 = r2 - 1;
        goto L5
    L13:
        return;
    L12:
        return;
    }

    public final void A07() {
        this.A07.add(A00());
        this.A05.setLength(0);
        this.A06.clear();
        int r3 = Math.min(this.A01, this.A03);
    L3:
        int r5 = this.A07.size();
        String[] r2 = A08;
        String r1 = r2[6];
        String r0 = r2[5];
        int r4 = r1.length();
        int numRows = r0.length();
        if (r4 == numRows) goto L10;
        String[] r6 = A08;
        r6[6] = "4Kk3waKD";
        r6[5] = "8nOP5N7C4Kf2hN";
        if (r5 < r3) goto L8;
        this.A07.remove(0);
        goto L3
    L8:
        return;
    L10:
        throw new RuntimeException();
    }

    public final void A08(char r2) {
        this.A05.append(r2);
    }

    public final void A09(int r3) {
        this.A00 = r3;
        this.A06.clear();
        this.A07.clear();
        this.A05.setLength(0);
        this.A03 = 15;
        this.A02 = 0;
        this.A04 = 0;
    }

    public final void A0A(int r1) {
        this.A01 = r1;
    }

    public final void A0B(int r1) {
        this.A02 = r1;
    }

    public final void A0C(int r1) {
        this.A03 = r1;
    }

    public final void A0D(int r1) {
        this.A04 = r1;
    }

    public final void A0E(int r4, boolean r5) {
        this.A06.add(new C3305Ft(r4, r5, this.A05.length()));
    }

    public final boolean A0F() {
        if (this.A06.isEmpty() == true) goto L5;
    L10:
        return false;
    L5:
        if (this.A07.isEmpty() == false) goto L10;
        if (this.A05.length() != 0) goto L10;
        return true;
    }

    public final String toString() {
        return this.A05.toString();
    }
}
