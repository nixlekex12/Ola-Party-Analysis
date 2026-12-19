package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import com.facebook.ads.internal.action.UserReturnTracker$UserReturnListener;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29430o {
    public static byte[] A06;
    public static String[] A07;
    public long A00;
    public Application A01;
    public EnumC29360g A02;
    public UserReturnTracker$UserReturnListener A03;
    public String A04;
    public final J2 A05;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 108);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A06 = new byte[]{44, 47, 45, 37, 17, 58, 39, 35, 43, 8, 1, 5, 18, 1, 59, 16, 13, 9, 1, 10, 16, 17, 6, 10, 8, 0};
    }

    static {
        A07 = new String[]{"jY95Z4e8SjES", "FWAQk0vwFzOT3H3ejUps9E7fwyQUHgqv", "R9UUrzGy7cjs1hDg6byYlCYbXfp8nW0w", "dKAdSxu4tDkfYe86wdSSQ2n2Du5", "FgFVZj7d091u9rUO", "kSt0PMlvWs2DEAK3GKEU98UDJan6EgWc", "nGXCIrfUxBd8PJB10o2gs7oQf", "n"};
        A03();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.facebook.ads.internal.action.UserReturnTracker$UserReturnListener] */
    public C29430o(J2 r3, final Activity r4, int r5) {
        this.A00 = 0;
        this.A04 = null;
        this.A02 = null;
        this.A05 = r3;
        this.A01 = r4.getApplication();
        this.A03 = new UserReturnTracker$UserReturnListener(r4, this);
    }

    public static C29430o A00(J2 r1, Activity r2) {
        return A01(r1, r2, Build.VERSION.SDK_INT);
    }

    public static C29430o A01(J2 r1, Activity r2, int r3) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if (r3 >= 14) goto L6;
        return null;
    L6:
        return new C29430o(r1, r2, r3);
    }

    private void A04(String r5, long r6, long r8, EnumC29360g r10) {
        HashMap r3 = new HashMap();
        r3.put(A02(9, 10, 8), Long.toString(r6));
        r3.put(A02(0, 9, 34), Long.toString(r8));
        if (r10 == null) goto L5;
        r3.put(A02(19, 7, 9), r10.name());
    L5:
        this.A05.AA9(r5, r3);
    }

    public final void A05() {
        A04(this.A04, this.A00, System.currentTimeMillis(), this.A02);
        Application r1 = this.A01;
        if (r1 == null) goto L8;
        UserReturnTracker$UserReturnListener r0 = this.A03;
        if (r0 == null) goto L9;
        r1.unregisterActivityLifecycleCallbacks(r0);
        this.A03 = null;
        this.A01 = null;
        return;
    L9:
        return;
    }

    public final void A06(EnumC29360g r1) {
        this.A02 = r1;
    }

    public final void A07(String r11) {
        this.A04 = r11;
        if (this.A03 != null) goto L5;
    L8:
        EnumC29360g r9 = EnumC29360g.A04;
        if (A07[2].charAt(6) == '9') goto L12;
        String[] r2 = A07;
        r2[5] = "8mgXQ8lZ1oxTn8xtWXCDJO1aYxf7Xnbe";
        r2[1] = "RSHxB9AoZRnm9g8NXStW2wWwzMRvBUbh";
        A04(r11, -1, -1, r9);
        return;
    L12:
        throw new RuntimeException();
    L5:
        if (this.A01 == null) goto L8;
        this.A00 = System.currentTimeMillis();
        this.A01.registerActivityLifecycleCallbacks(this.A03);
    }
}
