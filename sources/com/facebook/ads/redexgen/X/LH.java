package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class LH {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 3);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{58, 43, 43, 55, 50, 56, 58, 47, 50, 52, 53, 116, 43, Utf8.REPLACEMENT_BYTE, 61, 119, 123, 112, 113, 45, 44, 58, 42, 59, 32, 57, 61, 32, 38, 39, 9, 14, 16};
    }

    public static String A01(int r4, String r5, String r6) {
        JSONObject r3 = new JSONObject();
        r3.put(A00(15, 4, 23), r4);     // Catch: JSONException -> L6
        r3.put(A00(19, 11, 74), r5);     // Catch: JSONException -> L6
        JSONObject errorMsgObj = r3.put(A00(30, 3, 127), r6);     // Catch: JSONException -> L6
        errorMsgObj.toString();     // Catch: JSONException -> L6
    L5:
        return r3.toString();
    }

    public static String A02(String r4) {
        boolean r3 = TextUtils.isEmpty(r4);
        String r2 = A00(0, 0, 103);
        if (r3 == false) goto L5;
        return r2;
    L5:
        String r1 = MimeTypeMap.getFileExtensionFromUrl(r4);
        if (TextUtils.isEmpty(r1) == false) goto L8;
        return r2;
    L8:
        String extension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(r1);
        return extension;
    }

    public static boolean A04(String r3) {
        return A00(0, 15, 88).equalsIgnoreCase(A02(r3));
    }
}
