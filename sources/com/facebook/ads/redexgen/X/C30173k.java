package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30173k {
    public static String[] A01;
    public final Object A00;

    static {
        A01 = new String[]{"el7YtyQobuGYp8qUnEWwGAo9eb5IMR8f", "BjlmtcQqBka41jhChDLZKaESgBphWA9m", "aKAY7r1GVGPP18xn5ioe", "SajdHZC8", "nRs3vifuwuv", "vQYmc1GWKj3CI1v3wMvKFH0VmcpB3A8S", "tuFyi1rHy9z46G0g3HP9J8Pe4WgIo7s9", "jDUjvWDGqsgivCcWfJbzlnhujFfNRoy6"};
    }

    public C30173k(Object r1) {
        this.A00 = r1;
    }

    public static C30173k A00(Object r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new C30173k(r1);
    }

    public static Object A01(C30173k r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.A00;
    }

    public final int A02() {
        if (Build.VERSION.SDK_INT >= 20) goto L5;
        return 0;
    L5:
        return ((WindowInsets) this.A00).getSystemWindowInsetBottom();
    }

    public final int A03() {
        if (Build.VERSION.SDK_INT >= 20) goto L5;
        return 0;
    L5:
        return ((WindowInsets) this.A00).getSystemWindowInsetLeft();
    }

    public final int A04() {
        if (Build.VERSION.SDK_INT >= 20) goto L5;
        return 0;
    L5:
        return ((WindowInsets) this.A00).getSystemWindowInsetRight();
    }

    public final int A05() {
        if (Build.VERSION.SDK_INT >= 20) goto L5;
        return 0;
    L5:
        return ((WindowInsets) this.A00).getSystemWindowInsetTop();
    }

    public final C30173k A06(int r3, int r4, int r5, int r6) {
        if (Build.VERSION.SDK_INT >= 20) goto L5;
        return null;
    L5:
        return new C30173k(((WindowInsets) this.A00).replaceSystemWindowInsets(r3, r4, r5, r6));
    }

    public final boolean A07() {
        if (Build.VERSION.SDK_INT < 21) goto L10;
        Object r3 = this.A00;
        if (A01[7].charAt(25) != 'F') goto L7;
        A01[7] = "MrGsAgnRdViYEdRwgZNSAOYKXFurzaLs";
        return ((WindowInsets) r3).isConsumed();
    L7:
        throw new RuntimeException();
    L10:
        return false;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        C30173k r6 = (C30173k) r5;
        Object r1 = this.A00;
        if (r1 != null) goto L18;
        if (r6.A00 != null) goto L15;
        return true;
    L15:
        return false;
    L18:
        return r1.equals(r6.A00);
    }

    public final int hashCode() {
        Object r0 = this.A00;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }
}
