package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.Closeable;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0I, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0I {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;

    static {
        A01 = new String[]{"QXuoBnzEZEqlDLe5TpAidegf9xy2rJp2", "7apJybU8hnrRo", "EvQoHUlErOdPjfZNSaWf5ex2DDXDJXA1", "LIt45BVzQE0lSVvxtilRjadurhGFSSrG", "9jmWu3moBjPGR65ZxocrWcXRtVvlqMhB", "hX1BVtAkwY1", "CWSYCufe5irzp", "Wu9WCcWe3gi"};
        A04();
        A02 = C0I.class.getSimpleName();
    }

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A01;
        if (r2[6].length() != r2[1].length()) goto L6;
        A01[4] = "LolPYNkjpkoFXTyLy0qz6zydFiEDgDZo";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 57);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A04() {
        A00 = new byte[]{118, -127, -125, -55, -71, -26, -26, -29, -26, -108, -41, -32, -29, -25, -35, -30, -37, -108, -26, -39, -25, -29, -23, -26, -41, -39, -49, -58, -73};
    }

    public C0I() {
    }

    public static String A01(String r3) {
        MimeTypeMap r2 = MimeTypeMap.getSingleton();
        String extension = MimeTypeMap.getFileExtensionFromUrl(r3);
        if (TextUtils.isEmpty(extension) == false) goto L7;
        return null;
    L7:
        return r2.getMimeTypeFromExtension(extension);
    }

    public static String A02(String r3) {
        return A03(MessageDigest.getInstance(A00(26, 3, 73)).digest(r3.getBytes()));
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public static String A03(byte[] r9) {
        StringBuffer r8 = new StringBuffer();
        int r7 = r9.length;
        int r5 = 0;
    L3:
        if (r5 >= r7) goto L6;
        byte r1 = r9[r5];
        r8.append(String.format(Locale.US, A00(0, 4, 24), new Object[]{Byte.valueOf(r1)}));
        r5 = r5 + 1;
        goto L3
    L6:
        return r8.toString();
    }

    public static void A05(Closeable r5) {
        if (r5 == null) goto L13;
        r5.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        String r4 = A02;
        String r3 = A00(4, 22, 59);
        if (A01[4].charAt(22) == 'e') goto L10;
        String[] r2 = A01;
        r2[6] = "hmoa1I9H2M6aQ";
        r2[1] = "N2TaSuAno7v4j";
        Log.e(r4, r3, e);
        return;
    L10:
        throw new RuntimeException();
    }
}
