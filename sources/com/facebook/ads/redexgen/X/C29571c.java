package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.Serializable;
import java.util.Arrays;
import java.util.UUID;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29571c implements Serializable {
    public static byte[] A0D = null;
    public static String[] A0E = null;
    public static final EnumC29581d A0F = null;
    public static final EnumC3497Nm A0G = null;
    public static final long serialVersionUID = -5352540123250859603L;
    public String A00;
    public final int A01;
    public final int A02;
    public final EnumC29581d A03;
    public final EnumC3497Nm A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public static String A03(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0D, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A0E[6].charAt(18) == 'U') goto L9;
        A0E[2] = "FjEz07QReKngvCKAACpwo";
        r7[r8] = (byte) (r3 ^ 118);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A06() {
        A0D = new byte[]{124, 64, 77, 85, 12, 127, 88, 67, 94, 73, 12, 91, 69, 64, 64, 12, 77, 89, 88, 67, 65, 77, 88, 69, 79, 77, 64, 64, 85, 12, 67, 92, 73, 66, 12, 69, 66, 12, 119, 95, 73, 79, 95, 113, 95, 65, 118, 100, 114, 97, 119, 118, 119, 51, 67, 127, 114, 106, 80, 95, 90, 86, 93, 71, 108, 71, 92, 88, 86, 93, 82, 69, 111, 110, 103, 106, 114, 84, 104, 103, 98, 104, 96, 84, 127, 110, 115, 127, 54, 61, 50, 49, Utf8.REPLACEMENT_BYTE, 54, 12, 54, 61, 55, 12, 48, 50, 33, 55, 68, 79, 64, 67, 77, 68, 126, 72, 79, 85, 83, 78, 126, 66, 64, 83, 69, 20, 22, 29, 22, 1, 26, 16, 44, 7, 22, 11, 7, 112, 119, 106, 109, 120, 119, 122, 124, 70, 112, 125, 34, 37, Utf8.REPLACEMENT_BYTE, 57, 36, 20, 40, 42, 57, 47, 20, 34, 40, 36, 37, 20, 62, 57, 39, 112, 106, 70, 105, 117, 120, 96, 120, 123, 117, 124, 70, 107, 124, 116, 118, 109, 124, 70, 127, 118, 107, 116, 120, 109, 83, 78, 85, 89, 82, 72, 93, 72, 85, 83, 82, 56, 36, 41, 49, 41, 42, 36, 45, 23, 44, 41, 60, 41, 52, 54, 33, 39, 37, 39, 44, 45, 42, 35, 27, 41, 33, 48, 44, 43, 32, 2, 21, 7, 17, 2, 20, 21, 20, 47, 0, 28, 17, 9, 47, 4, 21, 8, 4, 87, 79, 77, 84, 84, 69, 70, 72, 65, 123, 87, 65, 71, 75, 74, 64, 87, 101, 126, 99, 123, 121, 96, 96, 113, 114, 124, 117, 79, 99, 117, 115, 127, 126, 116, 99, 75, 76, 87, 1, 19, 20, 41, 0, 31, 19, 1, 41, 2, 31, 27, 19, 25, 3, 2, 41, 31, 24, 41, 27, 31, 26, 26, 31, 5, 19, 21, 25, 24, 18, 5};
    }

    static {
        A0E = new String[]{"U8UpqfD5GcCjHjfawFZje9GDKAZv", "HUavThSyJs21QkbQiVkA2MVijDNZ2nZM", "IARTRQxD0JaHLqaDLyMBN", "Hsg2CAAgFk1Vd6W6cseJD0UtB0g0pB8N", "UbckorOyb4FxR7xZ8GphAvSWlQBuZ4z3", "t3UgO82iTBj4Je3asj0XN1i1cbfA", "fleIFkN77EtPYIR4IZjCzdODP1NyIKiN", "OPDxW3mvsrdjNTdOIjiPk89aFloqol7I"};
        A06();
        A0G = EnumC3497Nm.A05;
        A0F = EnumC29581d.A03;
    }

    public C29571c(String r7, String r8, int r9, String r10, String r11, EnumC3497Nm r12, int r13, boolean r14, boolean r15, EnumC29581d r16, boolean r17, String r18) {
        if (r17 == false) goto L7;
        String r4 = UUID.randomUUID().toString();
        this.A08 = r4;
        Uri uri = AbstractC3431Ky.A00(r7).buildUpon().appendQueryParameter(A03(132, 11, 111), r4).appendQueryParameter(A03(58, 12, 69), r18).build();
        this.A07 = uri.toString();
    L5:
        this.A06 = r8;
        this.A01 = r9;
        this.A09 = r10;
        this.A05 = r11;
        this.A04 = r12;
        this.A02 = r13;
        this.A0B = r14;
        this.A0A = r15;
        this.A03 = r16;
        this.A0C = r17;
        return;
    L7:
        this.A07 = r7;
        this.A08 = null;
        goto L5
    }

    public static int A00(JSONObject r3) {
        String r1 = A03(246, 17, 82);
        if (r3.has(r1) == false) goto L7;
        return r3.optInt(r1);
    L7:
        return r3.optInt(A03(263, 19, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), 0);
    }

    public static C29571c A01(JSONObject r17) {
        JSONObject r3 = r17.optJSONObject(A03(198, 13, 62));
        if (r3 != null) goto L6;
        return null;
    L6:
        String r5 = A0F.name();
        EnumC29581d r15 = EnumC29581d.A00(r3.optString(A03(211, 17, 50), r5));
        return new C29571c(r3.optString(A03(282, 3, 72)), r3.optString(A03(143, 19, 61)), A00(r17), A05(r3), A04(r3), A02(r3), r3.optInt(A03(285, 32, 0), AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL), r3.optBoolean(A03(103, 17, 87), true), r3.optBoolean(A03(88, 15, 37)), r15, r3.optBoolean(A03(162, 25, 111)), r17.optString(A03(70, 2, 71)));
    }

    public static EnumC3497Nm A02(JSONObject r4) {
        int r3 = A0G.A03();
        int orientation = r4.optInt(A03(187, 11, 74), r3);
        return EnumC3497Nm.A00(orientation);
    }

    public static String A04(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A03(120, 12, 5));
        String r3 = A03(0, 45, 90);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A03(72, 16, 125), r3);
    }

    public static String A05(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A03(120, 12, 5));
        String r3 = A03(45, 13, 101);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A03(228, 18, 6), r3);
    }

    public final int A07() {
        return this.A01;
    }

    public final int A08() {
        return this.A02;
    }

    public final EnumC29581d A09() {
        return this.A03;
    }

    public final EnumC3497Nm A0A() {
        return this.A04;
    }

    public final String A0B() {
        return this.A00;
    }

    public final String A0C() {
        return this.A05;
    }

    public final String A0D() {
        return this.A06;
    }

    public final String A0E() {
        return this.A07;
    }

    public final String A0F() {
        return this.A08;
    }

    public final String A0G() {
        return this.A09;
    }

    public final void A0H(String r1) {
        this.A00 = r1;
    }

    public final boolean A0I() {
        return this.A0B;
    }

    public final boolean A0J() {
        return this.A0C;
    }
}
