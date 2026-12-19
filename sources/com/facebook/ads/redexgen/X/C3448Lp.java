package com.facebook.ads.redexgen.X;

import android.app.KeyguardManager;
import android.content.Context;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3448Lp {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 14);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-67, -13, -19, 1, -17, -3, -23, -6, -20, -100, -104, -93, -94, -96, -93, -109, -91, -108, -110, -103, -107, -84, -101, -88, -84, -95};
    }

    static {
        A01 = new String[]{"daXn", "1AEGGiZtK9izNwxj0gdNwiRX4yxGSLbl", "jWJWqJI6vm3EcSkucHo8Z2hc4QqQU5eN", "kJ80Vw1lOC47iRluFhEDeBzKcKjW1m8D", "UFa447OZZwRnjgAwYt6DClQrKKYck", "JtTOAq931RuxhQ9Tu1gEBrllAq", "KlezWCwDulS1StSn2NonTUsqgHFd0zlY", "hQC1wn7yR06U4qX9nCxzTugCr"};
        A01();
        A02 = C3448Lp.class.getSimpleName();
    }

    public C3448Lp() {
    }

    public static boolean A02(Context r3) {
        KeyguardManager keyguardManager = (KeyguardManager) r3.getSystemService(A00(1, 8, 122));
        if (keyguardManager != null) goto L5;
    L8:
        return false;
    L5:
        if (keyguardManager.inKeyguardRestrictedInputMode() == false) goto L8;
        return true;
    }

    public static boolean A03(Map<String, String> r10) {
        if (r10 != null) goto L5;
    L6:
        return false;
    L5:
        if (r10.isEmpty() == true) goto L6;
        String r6 = r10.get(A00(16, 5, 32));
        String r5 = r10.get(A00(21, 5, 39));
        String keyguardRestrictedInputMode = r10.get(A00(9, 3, 35));
        if (r6 == null) goto L23;
        String[] r2 = A01;
        String flagDismissKeyguard = r2[0];
        String r0 = r2[4];
        if (flagDismissKeyguard.length() == r0.length()) goto L22;
        A01[7] = "KnKdjir99deazR25n";
        String flagDismissKeyguard2 = A00(0, 1, 126);
        if (r6.equals(flagDismissKeyguard2) == false) goto L23;
        if (r5 == null) goto L23;
        if (r5.equals(flagDismissKeyguard2) == false) goto L23;
        if (keyguardRestrictedInputMode == null) goto L23;
        if (keyguardRestrictedInputMode.equals(A00(12, 4, 32)) == false) goto L23;
        return true;
    L22:
        throw new RuntimeException();
    L23:
        return false;
    }

    public static boolean A04(Map<String, String> r6) {
        if (r6 != null) goto L5;
    L6:
        return false;
    L5:
        if (r6.isEmpty() == true) goto L6;
        String r4 = r6.get(A00(16, 5, 32));
        String r3 = r6.get(A00(21, 5, 39));
        String flagDismissKeyguard = A00(0, 1, 126);
        if (r4 != null) goto L10;
    L11:
        if (r3 != null) goto L13;
    L15:
        String keyguardRestrictedInputMode = r6.get(A00(9, 3, 35));
        if (keyguardRestrictedInputMode != null) goto L18;
        return false;
    L18:
        if (keyguardRestrictedInputMode.equals(A00(12, 4, 32)) == false) goto L22;
        return true;
    L22:
        return false;
    L13:
        if (r3.equals(flagDismissKeyguard) == false) goto L15;
    L14:
        return false;
    L10:
        if (r4.equals(flagDismissKeyguard) == true) goto L14;
        goto L11
    }
}
