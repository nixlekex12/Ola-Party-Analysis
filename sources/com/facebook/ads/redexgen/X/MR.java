package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.View;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class MR {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A01;
        String r1 = r2[1];
        String r9 = r2[4];
        if (r1.charAt(18) != r9.charAt(18)) goto L6;
        A01[3] = "NODd4hgwoPsa2k2MnOsaUDtymSUydbAu";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 118);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A00 = new byte[]{61, 57, 58, 14, 31, 18, 30, 21, 24, 30, 53, 30, 15, 12, 20, 9, 16, 9, 46, 38, 35, 111, 59, 32, 111, 61, 42, 33, 43, 42, 61, 111, 1, 46, 59, 38, 57, 42, 111, 59, 42, 34, Utf8.REPLACEMENT_BYTE, 35, 46, 59, 42, 97, 111, 10, 34, Utf8.REPLACEMENT_BYTE, 59, 54, 111, 14, 33, 43, 61, 32, 38, 43, 111, 25, 38, 42, 56, 111, 56, 38, 35, 35, 111, 45, 42, 111, 61, 42, 59, 58, 61, 33, 42, 43, 97, 52, 59, 46, 51, 44, Utf8.REPLACEMENT_BYTE, 5, 46, Utf8.REPLACEMENT_BYTE, 55, 42, 54, 59, 46, Utf8.REPLACEMENT_BYTE};
    }

    static {
        A01 = new String[]{"Ja1bzDC4XO6MJovALms6", "IsGiV6tW8eEZvxsgDHoXbhWPQfEYRFJe", "F2wXUvOdg1ErZ5Wo6Cgjufn4T4zC8kyY", "0BOYk9mrV7ZAWg7WZWP8YYSS1bLPwSw8", "ohe2pYr3qvUc9pGZYOoHj0caDSEXBlEt", "i3VOTigCB6pNI1", "51BdPbZeK1jUSv1wKhHS", "aZfUmaE3Xil8RoSsFIMTsgdGf"};
        A02();
    }

    public static View A00(C3780Yn r1, Throwable r2) {
        A03(r1, r2);
        return new View(r1);
    }

    public static void A03(C3780Yn r5, Throwable r6) {
        AnonymousClass89 r7 = r5.A07();
        int r4 = C8A.A1w;
        C8B r3 = new C8B(r6);
        r7.A9a(A01(85, 15, 44), r4, r3);
        Log.e(A01(0, 17, 13), A01(17, 68, 57), r6);
    }
}
