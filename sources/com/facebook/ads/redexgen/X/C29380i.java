package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29380i {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 33);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{111, 84, 91, 88, 86, 95, 26, 78, 85, 26, 74, 91, 72, 73, 95, 26, 80, 73, 85, 84, 26, 94, 91, 78, 91, 26, 83, 84, 26, 123, 94, 123, 89, 78, 83, 85, 84, 124, 91, 89, 78, 85, 72, 67, 20, 19, 22, 3, 22, 82, 83, 78, 84, 73, 88, 65, 94, 75, 64, 113, 66, 71, 64, 69, 98, 115, 96, 97, 123, 124, 117, 27, 10, 24, 24, 31, 3, 25, 4, 30, 12, 3, 39, 32, 59, 38, 49, 40, 47, 52, 41, 62, 4, 46, 41, 55, 4, 44, 62, 57, 4, 61, 58, 55, 55, 57, 58, 56, 48, 49, 55, 48, 32, 123, 100, 105, 104, 98, 82, 120, 127, 97};
    }

    static {
        A01 = new String[]{"88AoqknPZ4rnlocmRSd1iIvU160OI6Up", "Xa", "c0t0ITAkOrWkNbi2AOUUle7x7Lv9c02n", "B7XNNyfmW5R2wceLmJkXAkDES3fZG3Pt", "MUV", "NALjFYAH0tlSEiNw3RaQSfKZY5jyxbRm", "XF7p93xq3OHri6co5HggQunfVTz3vEaG", "n2FdIZz9zx79PfKUryB9rXi8CBHMM9xX"};
        A03();
        A02 = C29380i.class.getSimpleName();
    }

    public C29380i() {
    }

    public static AbstractC29370h A00(C3780Yn r7, J2 r8, String r9, Uri r10, Map<String, String> r11, C1U r12) {
        return A01(r7, r8, r9, r10, r11, true, false, r12);
    }

    public static AbstractC29370h A01(C3780Yn r14, J2 r15, String action, Uri r17, Map<String, String> r18, boolean r19, boolean r20, C1U r21) {
        if (r17 != null) goto L5;
    L6:
        return null;
    L5:
        if (r17.getAuthority() == null) goto L6;
        String key = r17.getAuthority();
        String r8 = r17.getQueryParameter(A02(113, 9, 44));
        String r5 = r17.getQueryParameter(A02(45, 4, 86));
        if (r5 == null) goto L24;
        boolean r4 = TextUtils.isEmpty(r5);
        if (A01[2].charAt(25) != 'L') goto L12;
        A01[2] = "ISDJ842CIGTTmPHzT0dMVnvZcLrwzpZ1";
        if (r4 == true) goto L24;
        JSONObject r6 = new JSONObject(r5);     // Catch: JSONException -> L22
        Iterator<String> dataIterator = r6.keys();     // Catch: JSONException -> L22
    L17:
        if (dataIterator.hasNext() == false) goto L24;
        String r1 = dataIterator.next();     // Catch: JSONException -> L22
        r18.put(r1, r6.getString(r1));     // Catch: JSONException -> L20
    L20:
        e = e;
    L23:
        AnonymousClass89 r7 = r14.A07();
        int r9 = C8A.A23;
        C8B r10 = new C8B(e);
        r7.A9a(A02(64, 7, 51), r9, r10);
        Log.w(A02, A02(0, 45, 27), e);
    L22:
        e = e;
        goto L23
    L12:
        throw new RuntimeException();
    L24:
        C29430o r16 = C29430o.A00(r15, ActivityUtils.A00());
        switch(key.hashCode()) {
            case -1458789996: goto L38;
            case 109770977: goto L35;
            case 1546100943: goto L32;
            default: goto L26;
        };
    L26:
        byte r0 = -1;
    L28:
        switch(r0) {
            case 0: goto L51;
            case 1: goto L42;
            case 2: goto L41;
            default: goto L30;
        };
    L42:
        String key2 = r17.getQueryParameter(A02(49, 6, 28));
        if (A02(109, 4, 100).equals(key2) == true) goto L45;
        if (r20 == false) goto L50;
        return new C3293Ff(r14, r15, action, r17, r18);
    L50:
        return new C3292Fe(r14, r15, action, r17, r18, r16, r19);
    L45:
        return new C3291Fd(r14, r15, action, r17, r18, r16, r19);
    L51:
        if (r8 == null) goto L53;
        return null;
    L53:
        if (r20 == false) goto L59;
        if (TextUtils.isEmpty(r17.getQueryParameter(A02(87, 22, 122))) == true) goto L59;
        return new C3293Ff(r14, r15, action, r17, r18, true);
    L59:
        return new C3294Fg(r14, r15, action, r17, r18, r16, r19, r21);
    L30:
        return new C3911bX(r14, r15, action, r17);
    L41:
        return new C3912bY(r14, r15, action, r17, r18);
    L32:
        if (key.equals(A02(55, 9, 15)) == false) goto L26;
        r0 = 1;
        goto L28
    L35:
        if (key.equals(A02(82, 5, 117)) == false) goto L26;
        r0 = 0;
        goto L28
    L38:
        if (key.equals(A02(71, 11, 74)) == false) goto L26;
        r0 = 2;
        goto L28
    }

    public static boolean A04(String r3) {
        if (A02(82, 5, 117).equalsIgnoreCase(r3) == false) goto L5;
    L6:
        return true;
    L5:
        if (A02(55, 9, 15).equalsIgnoreCase(r3) == true) goto L6;
        return false;
    }
}
