package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.KeyguardManager;
import android.util.Log;
import android.view.Window;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class M6 {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 115);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{75, 44, 126, 67, 88, 94, 75, 79, 82, 84, 85, 27, 82, 85, 27, 76, 82, 85, 95, 84, 76, 27, 82, 85, 93, 84, 27, 88, 83, 94, 88, 80, 28, 18, 14, 16, 2, 22, 5, 19, 119, 123, 110, 115, 104, 114, 106, 120, 10, 27, 25, 22, 26, 22, 7, 18, 22, 13, 90, 89};
    }

    static {
        A01 = new String[]{"75", "", "84T1cPcVhFaG3gZ5iFCuz5VGfvW435Ys", "hmgtvPST3LKdfFpjmmFZYvFoyIGtsiKE", "1o0hQSlG2MREJWQYXtVsar2Zo68mKpVL", "LjPyS32kIH6YipP2gsYrsbvo7R8K", "pRhgJcRZc8j2ATnbWVmWTgInp0JNCNsL", "EpPf5pm3Rz1UtI6LaI9QQC8GFK2ymH0S"};
        A02();
        A02 = M6.class.getSimpleName();
    }

    public M6() {
    }

    public static Map<String, String> A01(C3780Yn r8) {
        HashMap r6 = new HashMap();
        if (r8 != null) goto L27;
        return r6;
    L27:
        r6.put(A00(40, 3, 111), String.valueOf(A04(r8)));     // Catch: Exception -> L24
        Activity r0 = r8.A0D();     // Catch: Exception -> L24
        if (r0 == null) goto L26;
        Window r1 = r0.getWindow();     // Catch: Exception -> L24
        if (r1 == null) goto L26;
        int r5 = r1.getAttributes().flags;     // Catch: Exception -> L24
        int flags = r1.getAttributes().type;     // Catch: Exception -> L24
        r6.put(A00(58, 2, 94), Integer.toString(flags));     // Catch: Exception -> L24
        int type = 4194304 & r5;
        String r3 = A00(1, 1, 110);
        String r7 = A00(0, 1, 8);
        if (type <= 0) goto L13;
        String r4 = r3;
    L14:
        r6.put(A00(48, 5, 14), r4);     // Catch: Exception -> L24
        if (A01[1].length() == 23) goto L23;
        A01[7] = "fwmMHJhcrVWyeAGw8Re8ymmckApbJBDL";
        int type2 = 524288 & r5;
        if (type2 > 0) goto L21;
        r3 = r7;
    L21:
        r6.put(A00(53, 5, 18), r3);     // Catch: Exception -> L24
        goto L26
    L23:
        throw new RuntimeException();
    L13:
        r4 = r7;
    L26:
        return r6;
    L24:
        e = move-exception;
        Log.e(A02, A00(2, 30, 72), e);
        AnonymousClass89 r9 = r8.A07();
        int type3 = C8A.A2T;
        C8B r10 = new C8B(e);
        r9.A9a(A00(43, 5, 114), type3, r10);
        goto L26
    }

    public static boolean A03(C3780Yn r0) {
        return !C3448Lp.A04(A01(r0));
    }

    public static boolean A04(C3780Yn r3) {
        KeyguardManager keyguardManager = (KeyguardManager) r3.getSystemService(A00(32, 8, 4));
        if (keyguardManager != null) goto L5;
    L8:
        return false;
    L5:
        if (keyguardManager.inKeyguardRestrictedInputMode() == false) goto L8;
        return true;
    }
}
