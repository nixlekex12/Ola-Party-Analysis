package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ey, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3286Ey extends C3815Zx {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A01[7].length() == 21) goto L11;
        A01[7] = "QKmrPpG47xHIA";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] ^ r6) ^ 58);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A00 = new byte[]{79, 11, 0, 10, 28, 79, 1, 0, 27, 79, 6, 2, 31, 3, 10, 2, 10, 1, 27, 79, 6, 1, 27, 10, 29, 9, 14, 12, 10, 79, 2, 10, 27, 7, 0, 11, 79, 0, 1, 33, 10, 28, 27, 10, 11, 41, 3, 6, 1, 8, 125, 57, 50, 56, 46, 125, 51, 50, 41, 125, 52, 48, 45, 49, 56, 48, 56, 51, 41, 125, 52, 51, 41, 56, 47, 59, 60, 62, 56, 125, 48, 56, 41, 53, 50, 57, 125, 50, 51, 19, 56, 46, 41, 56, 57, 13, 47, 56, 27, 49, 52, 51, 58, 5, 65, 74, 64, 86, 5, 75, 74, 81, 5, 76, 72, 85, 73, 64, 72, 64, 75, 81, 5, 76, 75, 81, 64, 87, 67, 68, 70, 64, 5, 72, 64, 81, 77, 74, 65, 5, 74, 75, 107, 64, 86, 81, 64, 65, 117, 87, 64, 118, 70, 87, 74, 73, 73, 3, 71, 76, 70, 80, 3, 77, 76, 87, 3, 74, 78, 83, 79, 70, 78, 70, 77, 87, 3, 74, 77, 87, 70, 81, 69, 66, 64, 70, 3, 78, 70, 87, 75, 76, 71, 3, 76, 77, 109, 70, 80, 87, 70, 71, 112, 64, 81, 76, 79, 79, 35, 103, 108, 102, 112, 35, 109, 108, 119, 35, 106, 110, 115, 111, 102, 110, 102, 109, 119, 35, 106, 109, 119, 102, 113, 101, 98, 96, 102, 35, 110, 102, 119, 107, 108, 103, 35, 108, 109, 77, 102, 112, 119, 102, 103, 80, 96, 113, 108, 111, 111, 66, 96, 96, 102, 115, 119, 102, 103, 81, 21, 30, 20, 2, 81, 31, 30, 5, 81, 24, 28, 1, 29, 20, 28, 20, 31, 5, 81, 24, 31, 5, 20, 3, 23, 16, 18, 20, 81, 28, 20, 5, 25, 30, 21, 81, 30, 31, 34, 5, 16, 3, 5, Utf8.REPLACEMENT_BYTE, 20, 2, 5, 20, 21, 34, 18, 3, 30, 29, 29, 47, 107, 96, 106, 124, 47, 97, 96, 123, 47, 102, 98, 127, 99, 106, 98, 106, 97, 123, 47, 102, 97, 123, 106, 125, 105, 110, 108, 106, 47, 98, 106, 123, 103, 96, 107, 47, 96, 97, 92, 123, 96, 127, 65, 106, 124, 123, 106, 107, 92, 108, 125, 96, 99, 99, 75, 116, 120, 106, 77, 124, 111, 120, 115, 105, 61, 80, 111, 99, 113, 86, 103, 116, 99, 104, 114, 69, 105, 107, 118, 103, 114};
    }

    static {
        A01 = new String[]{"lLTnlT7kdgZgpONat", "d79paUk3eSzGphhSN42PN5Aq8dj9iVyl", "SPt342n", "OIl1JjPDUNYuj0Z8zSbytdcas", "BSu1Ds7nymHwzPjWE4jzwGDd8JkRRJPQ", "PB1eQ9fbEyjMYRd9wV6iR7DUEeVSeCVP", "JUVWQPWt2QIcAEqAV6T0sxDALqwyj", "zKN2MvPWkZddLmlUYuVLkoywXLI"};
        A02();
    }

    public C3286Ey() {
    }

    @Override // com.facebook.ads.redexgen.X.C30153i
    public final void A03(ViewParent r6, View r7) {
        r6.onStopNestedScroll(r7);     // Catch: AbstractMethodError -> L3
        return;
    L3:
        e = move-exception;
        Log.e(A01(389, 16, 60), A01(378, 11, 39) + r6 + A01(323, 55, 53), e);
    }

    @Override // com.facebook.ads.redexgen.X.C30153i
    public final void A04(ViewParent r12, View r13, int r14, int r15, int r16, int r17) {
        r12.onNestedScroll(r13, r14, r15, r16, r17);     // Catch: AbstractMethodError -> L3
        return;
    L3:
        e = move-exception;
        Log.e(A01(389, 16, 60), A01(378, 11, 39) + r12 + A01(157, 51, 25), e);
    }

    @Override // com.facebook.ads.redexgen.X.C30153i
    public final void A05(ViewParent r6, View r7, int r8, int r9, int[] r10) {
        r6.onNestedPreScroll(r7, r8, r9, r10);     // Catch: AbstractMethodError -> L3
        return;
    L3:
        e = move-exception;
        Log.e(A01(389, 16, 60), A01(378, 11, 39) + r6 + A01(103, 54, 31), e);
    }

    @Override // com.facebook.ads.redexgen.X.C30153i
    public final void A06(ViewParent r6, View r7, View r8, int r9) {
        r6.onNestedScrollAccepted(r7, r8, r9);     // Catch: AbstractMethodError -> L3
        return;
    L3:
        e = move-exception;
        Log.e(A01(389, 16, 60), A01(378, 11, 39) + r6 + A01(208, 59, 57), e);
    }

    @Override // com.facebook.ads.redexgen.X.C30153i
    public final boolean A07(ViewParent r6, View r7, float r8, float r9) {
        return r6.onNestedPreFling(r7, r8, r9);
    L4:
        e = move-exception;
        Log.e(A01(389, 16, 60), A01(378, 11, 39) + r6 + A01(50, 53, 103), e);
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C30153i
    public final boolean A08(ViewParent r6, View r7, float r8, float r9, boolean r10) {
        return r6.onNestedFling(r7, r8, r9, r10);
    L4:
        e = move-exception;
        Log.e(A01(389, 16, 60), A01(378, 11, 39) + r6 + A01(0, 50, 85), e);
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C30153i
    public final boolean A09(ViewParent r6, View r7, View r8, int r9) {
        return r6.onStartNestedScroll(r7, r8, r9);
    L4:
        e = move-exception;
        Log.e(A01(389, 16, 60), A01(378, 11, 39) + r6 + A01(267, 56, 75), e);
        return false;
    }
}
