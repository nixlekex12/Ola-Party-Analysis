package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC29410l {
    public static byte[] A00;
    public static String[] A01;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 56);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A00 = new byte[]{101, 64, 4, 77, 87, 4, 77, 74, 82, 69, 72, 77, 64, 69, 80, 65, 64, 4, 83, 77, 80, 76, 75, 81, 80, 4, 80, 75, 79, 65, 74, 10, 10, 27, 2, 39, 38, 55, 38, 32, 55, 42, 44, 45, 28, 48, 55, 49, 42, 45, 36, 48, 35, 36, 60, 43, 38, 35, 46, 43, 62, 35, 37, 36, 21, 40, 47, 34, 43, 60, 35, 37, 56, 98, 115, 96, 97, 123, 124, 117};
    }

    static {
        A01 = new String[]{"4Fi3cRKjKwjo", "pfwDmZC0EgnSHGG3akphHDiSxRpjxWfc", "OwKyFlCBYoW0NHpoiuFf2exuC", "FTixXnraWBf7yQ9sseM6khJqknPB2", "87lno6sBf8EnLpq9v2WrftgOrdI4V", "hcLSbPhFObKmfxN2jEGb0Jf71EM4", "MV7VLhl", "AE1L1nhQpeYYJvXkfFkincgpQRIdvuit"};
        A05();
    }

    public static EnumC29390j A00(JSONObject r3) {
        return EnumC29390j.A00(r3.optString(A02(52, 21, 114)));
    }

    public static C3914ba A01(C3780Yn r1, JSONObject r2, String r3) {
        return new C3914ba(r2, r1, r3);
    }

    public static Collection<String> A03(C3780Yn r7, JSONObject r8) {
        JSONArray r6 = null;
        String detectionStringJSON = r8.optString(A02(35, 17, 123));     // Catch: JSONException -> L6
        if (TextUtils.isEmpty(detectionStringJSON) == true) goto L9;
        JSONArray detectionStringsArray = new JSONArray(detectionStringJSON);     // Catch: JSONException -> L6
        r6 = detectionStringsArray;
    L9:
        return A04(r6);
    L6:
        e = move-exception;
        AnonymousClass89 r5 = r7.A07();
        int r4 = C8A.A2C;
        C8B r3 = new C8B(e);
        r5.A9a(A02(73, 7, 42), r4, r3);
        goto L9
    }

    public static Collection<String> A04(JSONArray r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.length() == 0) goto L13;
        HashSet r2 = new HashSet();
        int i = 0;
    L9:
        if (i >= r3.length()) goto L11;
        r2.add(r3.optString(i));
        i = i + 1;
        goto L9
    L11:
        return r2;
    L13:
        return null;
    }

    public static boolean A06(C3780Yn r7, InterfaceC29400k r8, J2 r9) {
        EnumC29390j r4 = r8.A7E();
        if (r4 == null) goto L6;
        EnumC29390j invalidationBehavior = EnumC29390j.A03;
        if (r4 == invalidationBehavior) goto L6;
        boolean packageInstalled = false;
        Collection<String> r1 = r8.A6n();
        if (r1 != null) goto L10;
    L11:
        return false;
    L10:
        if (r1.isEmpty() == true) goto L11;
        Iterator<String> r2 = r1.iterator();
    L14:
        if (r2.hasNext() == false) goto L18;
        if (LM.A04(r7, r2.next()) == false) goto L14;
        packageInstalled = true;
    L18:
        EnumC29390j invalidationBehavior2 = EnumC29390j.A02;
        if (r4 != invalidationBehavior2) goto L26;
        boolean r0 = true;
    L21:
        if (packageInstalled != r0) goto L33;
        String r5 = r8.A6T();
        boolean r3 = TextUtils.isEmpty(r5);
        String[] r6 = A01;
        String clientToken = r6[7];
        String r10 = r6[1];
        if (clientToken.charAt(25) != r10.charAt(25)) goto L25;
        A01[2] = "Y0XUyINdugWnNFuKX72emGLWk";
        if (r3 == true) goto L31;
        r9.A9h(r5, null);
        return true;
    L31:
        AnonymousClass89 r11 = r7.A07();
        int r12 = C8A.A0Z;
        C8B r13 = new C8B(A02(0, 32, 28));
        r11.A9a(A02(32, 3, 83), r12, r13);
        return true;
    L25:
        throw new RuntimeException();
    L33:
        return false;
    L26:
        r0 = false;
    L6:
        return false;
    }
}
