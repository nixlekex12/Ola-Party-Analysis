package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30253s {
    public static byte[] A02;
    public static String[] A03;
    public static final C30213o A04 = null;
    public int A00;
    public final AccessibilityNodeInfo A01;

    public static String A08(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 123);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A09() {
        A02 = new byte[]{107, 103, 90, 65, 58, 53, 46, 108, 97, 123, 96, 106, 125, 71, 96, 94, 111, 124, 107, 96, 122, 52, 46, 43, 48, 114, 127, 101, 126, 116, 99, 89, 126, 67, 115, 98, 117, 117, 126, 42, 48, 52, 47, 108, 103, 106, 108, 100, 110, 109, 99, 106, 53, 47, 56, 35, 96, 107, 102, 96, 104, 102, 103, 57, 35, 59, 32, 99, 108, 97, 115, 115, 78, 97, 109, 101, 58, 32, 50, 41, 106, 101, 96, 106, 98, 104, 107, 101, 108, 51, 41, 88, 67, 0, 12, 13, 23, 6, 13, 23, 39, 6, 16, 0, 17, 10, 19, 23, 10, 12, 13, 89, 67, 49, 42, 111, 100, 107, 104, 102, 111, 110, 48, 42, 64, 91, 29, 20, 24, 14, 8, 26, 25, 23, 30, 65, 91, 52, 47, 105, 96, 108, 122, 124, 106, 107, 53, 47, 60, 39, 107, 104, 105, 96, 68, 107, 110, 100, 108, 102, 101, 107, 98, 61, 39, 36, Utf8.REPLACEMENT_BYTE, 111, 126, 124, 116, 126, 120, 122, 81, 126, 114, 122, 37, Utf8.REPLACEMENT_BYTE, 7, 28, 76, 93, 79, 79, 75, 83, 78, 88, 6, 28, 22, 13, 94, 78, 95, 66, 65, 65, 76, 79, 65, 72, 23, 13, 29, 6, 85, 67, 74, 67, 69, 82, 67, 66, 28, 6, 80, 75, 31, 14, 19, 31, 81, 75, 127, 100, 50, 45, 33, 51, 13, 32, 126, 100, 33, 35, 52, 41, 47, 46, Utf8.REPLACEMENT_BYTE, 33, 35, 35, 37, 51, 51, 41, 34, 41, 44, 41, 52, 57, Utf8.REPLACEMENT_BYTE, 38, 47, 35, 53, 51, 109, 111, 120, 101, 99, 98, 115, 111, 96, 105, 109, 126, 115, 109, 111, 111, 105, 127, 127, 101, 110, 101, 96, 101, 120, 117, 115, 106, 99, 111, 121, 127, 32, 34, 53, 40, 46, 47, 62, 34, 45, 36, 32, 51, 62, 39, 46, 34, 52, 50, 51, 49, 38, 59, 61, 60, 45, 49, 62, 55, 51, 32, 45, 33, 55, 62, 55, 49, 38, 59, 61, 60, 25, 27, 12, 17, 23, 22, 7, 27, 20, 17, 27, 19, 69, 71, 80, 77, 75, 74, 91, 71, 75, 84, 93, 107, 105, 126, 99, 101, 100, 117, 105, 127, 126, 8, 10, 29, 0, 6, 7, 22, 15, 6, 10, 28, 26, Utf8.REPLACEMENT_BYTE, 61, 42, 55, 49, 48, 33, 50, 49, 48, 57, 33, 61, 50, 55, 61, 53, 90, 88, 79, 82, 84, 85, 68, 85, 94, 67, 79, 68, 90, 79, 68, 86, 84, 77, 94, 86, 94, 85, 79, 68, 92, 73, 90, 85, 78, 87, 90, 73, 82, 79, 66, 78, 76, 91, 70, 64, 65, 80, 65, 74, 87, 91, 80, 71, 91, 66, 67, 80, 74, 67, 74, 66, 74, 65, 91, 34, 32, 55, 42, 44, 45, 60, 51, 34, 48, 55, 38, 21, 23, 0, 29, 27, 26, 11, 4, 6, 17, 2, 29, 27, 1, 7, 11, 21, 0, 11, 25, 27, 2, 17, 25, 17, 26, 0, 11, 19, 6, 21, 26, 1, 24, 21, 6, 29, 0, 13, 45, 47, 56, 37, 35, 34, 51, 60, 62, 41, 58, 37, 35, 57, Utf8.REPLACEMENT_BYTE, 51, 36, 56, 33, 32, 51, 41, 32, 41, 33, 41, 34, 56, 14, 12, 27, 6, 0, 1, 16, 28, 12, 29, 0, 3, 3, 16, 13, 14, 12, 4, 24, 14, 29, 11, 4, 6, 17, 12, 10, 11, 26, 22, 6, 23, 10, 9, 9, 26, 3, 10, 23, 18, 4, 23, 1, 34, 32, 55, 42, 44, 45, 60, 48, 38, 47, 38, 32, 55, 52, 54, 33, 60, 58, 59, 42, 38, 48, 33, 42, 38, 48, 57, 48, 54, 33, 60, 58, 59, 24, 26, 13, 16, 22, 23, 6, 12, 23, 18, 23, 22, 14, 23, 87};
    }

    static {
        A03 = new String[]{"IVmNZ4K5ijrEy03SUyZllrwYfGsSidsw", "uaVeZCSsPKZMiFLhWQ93bkOuh7Bkr", "fj8UDgC4HzdO2kuBNBPUB7GtanmKKm25", "SYZpn4btE2JdKC0jqJVDdFV7Ab7Ex928", "9XKyAy0QwW2RAbyuAC0HJ7gQU9o6NjRH", "LWQKQsADjd8kwxodkBq3bJfZv3R2tuNQ", "ttD9SROXIamLqNqjpH0jHeP07ZacbL3Q", "0sQtHWJTsFmoyuVwvJXQHcjInEg1c"};
        A09();
        if (Build.VERSION.SDK_INT < 24) goto L7;
        A04 = new C29320c();
        return;
    L7:
        if (Build.VERSION.SDK_INT < 23) goto L10;
        A04 = new C1D();
        return;
    L10:
        if (Build.VERSION.SDK_INT < 22) goto L13;
        A04 = new C29661l();
        return;
    L13:
        if (Build.VERSION.SDK_INT < 21) goto L16;
        A04 = new C29812a();
        return;
    L16:
        if (Build.VERSION.SDK_INT < 19) goto L19;
        A04 = new C3H();
        return;
    L19:
        if (Build.VERSION.SDK_INT < 18) goto L22;
        A04 = new C30926k();
        return;
    L22:
        if (Build.VERSION.SDK_INT < 17) goto L25;
        A04 = new C3269Eh();
        return;
    L25:
        if (Build.VERSION.SDK_INT < 16) goto L27;
        A04 = new C3813Zv();
        return;
    L27:
        A04 = new C30213o();
    }

    public C30253s(AccessibilityNodeInfo r2) {
        this.A00 = -1;
        this.A01 = r2;
    }

    private final int A00() {
        return this.A01.getActions();
    }

    public static C30253s A01(AccessibilityNodeInfo r1) {
        return new C30253s(r1);
    }

    private final CharSequence A02() {
        return this.A01.getClassName();
    }

    private final CharSequence A03() {
        return this.A01.getContentDescription();
    }

    private final CharSequence A04() {
        return this.A01.getPackageName();
    }

    private final CharSequence A05() {
        return this.A01.getText();
    }

    private final String A06() {
        return A04.A02(this.A01);
    }

    public static String A07(int r4) {
        switch(r4) {
            case 1: goto L44;
            case 2: goto L42;
            case 4: goto L40;
            case 8: goto L38;
            case 16: goto L36;
            case 32: goto L29;
            case 64: goto L28;
            case 128: goto L26;
            case 256: goto L24;
            case 512: goto L22;
            case 1024: goto L20;
            case 2048: goto L18;
            case 4096: goto L16;
            case 8192: goto L14;
            case 16384: goto L12;
            case 32768: goto L10;
            case 65536: goto L8;
            case 131072: goto L6;
            default: goto L4;
        };
    L29:
        String[] r2 = A03;
        String r1 = r2[2];
        String r3 = r2[6];
        if (r1.charAt(30) == r3.charAt(30)) goto L34;
        String[] r5 = A03;
        r5[0] = "Wsn1vJkw9zMZ1dCIcpdhA48NRIlsHibC";
        r5[3] = "yyZsxnBpb3hGEtLyBJQzoNk7OwP5So5E";
        return A08(379, 17, 5);
    L34:
        throw new RuntimeException();
    L4:
        return A08(610, 14, 34);
    L6:
        return A08(590, 20, 14);
    L8:
        return A08(357, 10, 81);
    L10:
        return A08(455, 12, 24);
    L12:
        return A08(346, 11, 127);
    L14:
        return A08(534, 22, 52);
    L16:
        return A08(556, 21, 62);
    L18:
        return A08(506, 28, 23);
    L20:
        return A08(431, 24, 116);
    L22:
        return A08(467, 39, 47);
    L24:
        return A08(396, 35, 96);
    L26:
        return A08(262, 32, 87);
    L28:
        return A08(236, 26, 27);
    L36:
        return A08(334, 12, 35);
    L38:
        return A08(312, 22, 9);
    L40:
        return A08(577, 13, 24);
    L42:
        return A08(294, 18, 26);
    L44:
        return A08(367, 12, 50);
    }

    private final void A0A(Rect r2) {
        this.A01.getBoundsInParent(r2);
    }

    private final void A0B(Rect r2) {
        this.A01.getBoundsInScreen(r2);
    }

    private final boolean A0C() {
        return this.A01.isCheckable();
    }

    private final boolean A0D() {
        return this.A01.isChecked();
    }

    private final boolean A0E() {
        return this.A01.isClickable();
    }

    private final boolean A0F() {
        return this.A01.isEnabled();
    }

    private final boolean A0G() {
        return this.A01.isFocusable();
    }

    private final boolean A0H() {
        return this.A01.isFocused();
    }

    private final boolean A0I() {
        return this.A01.isLongClickable();
    }

    private final boolean A0J() {
        return this.A01.isPassword();
    }

    private final boolean A0K() {
        return this.A01.isScrollable();
    }

    private final boolean A0L() {
        return this.A01.isSelected();
    }

    public final AccessibilityNodeInfo A0M() {
        return this.A01;
    }

    public final void A0N(int r2) {
        this.A01.addAction(r2);
    }

    public final void A0O(CharSequence r2) {
        this.A01.setClassName(r2);
    }

    public final void A0P(Object r4) {
        A04.A03(this.A01, ((C30223p) r4).A00);
    }

    public final void A0Q(Object r4) {
        A04.A04(this.A01, ((C30233q) r4).A00);
    }

    public final void A0R(boolean r2) {
        this.A01.setScrollable(r2);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (getClass() == r5.getClass()) goto L11;
        return false;
    L11:
        C30253s r6 = (C30253s) r5;
        AccessibilityNodeInfo r1 = this.A01;
        if (r1 != null) goto L17;
        if (r6.A01 == null) goto L19;
        return false;
    L19:
        return true;
    L17:
        if (r1.equals(r6.A01) == true) goto L19;
        return false;
    }

    public final int hashCode() {
        AccessibilityNodeInfo r0 = this.A01;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }

    public final String toString() {
        StringBuilder r4 = new StringBuilder();
        r4.append(super.toString());
        Rect r5 = new Rect();
        A0A(r5);
        StringBuilder builder = new StringBuilder().append(A08(5, 18, 117));
        r4.append(builder.append(r5).toString());
        A0B(r5);
        StringBuilder builder2 = new StringBuilder().append(A08(23, 18, 107));
        r4.append(builder2.append(r5).toString());
        r4.append(A08(165, 15, 100)).append(A04());
        r4.append(A08(65, 13, 123)).append(A02());
        r4.append(A08(218, 8, 16)).append(A05());
        r4.append(A08(91, 22, 24)).append(A03());
        r4.append(A08(226, 10, 63)).append(A06());
        r4.append(A08(41, 13, 116)).append(A0C());
        r4.append(A08(54, 11, 120)).append(A0D());
        r4.append(A08(124, 13, 0)).append(A0G());
        r4.append(A08(137, 11, 116)).append(A0H());
        r4.append(A08(206, 12, 93)).append(A0L());
        r4.append(A08(78, 13, 114)).append(A0E());
        r4.append(A08(148, 17, 124)).append(A0I());
        r4.append(A08(113, 11, 113)).append(A0F());
        r4.append(A08(180, 12, 71)).append(A0J());
        StringBuilder builder3 = new StringBuilder().append(A08(192, 14, 86)).append(A0K());
        r4.append(builder3.toString());
        r4.append(A08(2, 3, 26));
        int action = A00();
    L3:
        if (action == 0) goto L7;
        int r1 = 1 << Integer.numberOfTrailingZeros(action);
        action = action & (r1 ^ (-1));
        r4.append(A07(r1));
        if (action == 0) goto L3;
        r4.append(A08(0, 2, 60));
        goto L3
    L7:
        r4.append(A08(624, 1, 113));
        return r4.toString();
    }
}
