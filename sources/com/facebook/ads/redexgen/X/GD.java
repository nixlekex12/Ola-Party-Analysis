package com.facebook.ads.redexgen.X;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class GD {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 97);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        if (A01[4].length() == 29) goto L7;
        String[] r2 = A01;
        r2[5] = "VQDAG0Hjx9dAkblLnkOv7N5A";
        r2[6] = "N4JdvVtxtXseuXAHK8DjAghucx";
        A00 = new byte[]{-26, -56, -59, -78, -68, -58, -90, -68, -58, -5, -64, -87, -4, 24, -48, -30, -84, -83, -3, -53};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"xVcH0cVTcM5dU0QEBrIHPQrgB87ckwr3", "Yf7aft0T7tBGFrMB58RtpYM4TkcmUw5V", "ISkGeuFN5Zur6LMrf", "n8NQXDKEWUvjAMPXZcFJTvL046WVMJJd", "llz3D7", "D2JaB4yw3jvtMDgGovIRxLPj", "1AmkBf3sygWt0Ydi8ksa8eUE1O", "BOb6KOWWr15AuA974NLt7KdVjpKhFTgP"};
        A03();
    }

    public static GH A00(GH r6, String[] r7, Map<String, GH> r8) {
        if (r6 != null) goto L10;
        if (r7 != null) goto L10;
        if (A01[2].length() != 17) goto L7;
        A01[3] = "hdj5xkr89sMqDNtQe3zjMhPrx8WAgiZJ";
        return null;
    L7:
        throw new RuntimeException();
    L10:
        int r3 = 0;
        if (r6 == null) goto L13;
    L16:
        if (r6 == null) goto L18;
    L23:
        if (r6 == null) goto L33;
        if (r7 == null) goto L33;
        int r4 = r7.length;
        if (A01[3].charAt(24) == '6') goto L31;
        A01[4] = "zDaVAZ4";
        if (r4 != 1) goto L33;
    L30:
        return r6.A0E(r8.get(r7[0]));
    L31:
        if (r4 == 1) goto L30;
    L33:
        if (r6 == null) goto L41;
        if (r7 == null) goto L41;
        if (r7.length <= 1) goto L41;
        int r1 = r7.length;
    L38:
        if (r3 >= r1) goto L40;
        r6.A0E(r8.get(r7[r3]));
        r3 = r3 + 1;
        goto L38
    L40:
        return r6;
    L41:
        return r6;
    L18:
        if (r7.length <= 1) goto L23;
        GH r2 = new GH();
        int r5 = r7.length;
    L20:
        if (r3 >= r5) goto L22;
        r2.A0E(r8.get(r7[r3]));
        r3 = r3 + 1;
        goto L20
    L22:
        return r2;
    L13:
        if (r7.length != 1) goto L16;
        return r8.get(r7[0]);
    }

    public static String A02(String r6) {
        String r3 = A01(1, 2, 90);
        String r5 = A01(0, 1, 123);
        String r4 = r6.replaceAll(r3, r5);
        String out = A01(4, 5, 59);
        String r7 = r4.replaceAll(out, r5);
        String r8 = A01(3, 1, 49);
        String r9 = r7.replaceAll(r5, r8);
        String out2 = A01(9, 11, 63);
        return r9.replaceAll(out2, r8);
    }

    public static void A04(SpannableStringBuilder r3) {
        int r2 = r3.length() - 1;
    L3:
        if (r2 < 0) goto L7;
        if (r3.charAt(r2) != ' ') goto L7;
        r2 = r2 - 1;
    L7:
        if (r2 >= 0) goto L9;
        return;
    L9:
        if (r3.charAt(r2) == '\n') goto L15;
        r3.append('\n');
        return;
    }

    public static void A05(SpannableStringBuilder r4, int r5, int r6, GH r7) {
        if (r7.A07() == (-1)) goto L6;
        r4.setSpan(new StyleSpan(r7.A07()), r5, r6, 33);
    L6:
        if (r7.A0P() == false) goto L9;
        r4.setSpan(new StrikethroughSpan(), r5, r6, 33);
    L9:
        if (r7.A0Q() == false) goto L12;
        r4.setSpan(new UnderlineSpan(), r5, r6, 33);
    L12:
        if (r7.A0O() == false) goto L15;
        r4.setSpan(new ForegroundColorSpan(r7.A05()), r5, r6, 33);
    L15:
        if (r7.A0N() == false) goto L18;
        r4.setSpan(new BackgroundColorSpan(r7.A04()), r5, r6, 33);
    L18:
        if (r7.A0L() == null) goto L21;
        r4.setSpan(new TypefaceSpan(r7.A0L()), r5, r6, 33);
    L21:
        if (r7.A08() == null) goto L24;
        r4.setSpan(new AlignmentSpan.Standard(r7.A08()), r5, r6, 33);
    L24:
        switch(r7.A06()) {
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L26;
            default: goto L25;
        };
    L25:
        return;
    L26:
        r4.setSpan(new RelativeSizeSpan(r7.A03() / 100.0f), r5, r6, 33);
        return;
    L27:
        r4.setSpan(new RelativeSizeSpan(r7.A03()), r5, r6, 33);
        return;
    L28:
        r4.setSpan(new AbsoluteSizeSpan((int) r7.A03(), true), r5, r6, 33);
    }
}
