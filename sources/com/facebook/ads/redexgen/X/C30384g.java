package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30384g extends C8 {
    public static byte[] A05;
    public static String[] A06;
    public static final Pattern A07 = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final boolean A04;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 52);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A05 = new byte[]{7, 81, 70, 67, 81, 37, 29, 82, 80, 67, 80, 70, 81, 37, 29, 82, 80, 67, 81, 37, 29, 82, 80, 81, 70, 67, 67, 5, 37, 87, 80, 81, 37, 29, 82, 80, 49, 108, 65, 73, 68, 71, 79, 93, 77, 18, 8, 67, 106, 119, 104, 100, 113, Utf8.REPLACEMENT_BYTE, 37, 76, 116, 118, 111, 111, 118, 113, 120, Utf8.REPLACEMENT_BYTE, 123, 118, 126, 115, 112, 120, 106, 122, Utf8.REPLACEMENT_BYTE, 115, 118, 113, 122, Utf8.REPLACEMENT_BYTE, 125, 122, 121, 112, 109, 122, Utf8.REPLACEMENT_BYTE, 124, 112, 114, 111, 115, 122, 107, 122, Utf8.REPLACEMENT_BYTE, 121, 112, 109, 114, 126, 107, 37, Utf8.REPLACEMENT_BYTE, 32, 24, 26, 3, 3, 26, 29, 20, 83, 23, 26, 18, 31, 28, 20, 6, 22, 83, 31, 26, 29, 22, 83, 4, 26, 7, 27, 83, 21, 22, 4, 22, 1, 83, 16, 28, 31, 6, 30, 29, 0, 83, 7, 27, 18, 29, 83, 21, 28, 1, 30, 18, 7, 73, 83, 8, 48, 50, 43, 43, 50, 53, 60, 123, 50, 53, 45, 58, 55, 50, Utf8.REPLACEMENT_BYTE, 123, 47, 50, 54, 50, 53, 60, 97, 123, 65, 97, 115, 86, 119, 113, 125, 118, 119, 96, 26, 4, 55, 36, 47, 53, 50, 28, 70, 70, 84, 90, 90, 104, 85, 114, 39, 35, 54, 85, 116, 110, 101, 111, 102, 97, 116, 103, 97, 18, 3, 30, 18};
    }

    static {
        A06 = new String[]{"qvo0GMLMlCI9r2KvubgW", "xANfLU", "vfLxBByg2WxKhxozFOdEyd4oNWbI2yKZ", "M6AXkYe8VdVGq", "jqpt9kLQVEpjtzmdo0kCC28NolZOOofM", "wQfQ1ikODVE5", "8nxGlLt3aQnzE5X", "LzSrLgRmD2ZM4QoK2ANM"};
        A03();
        A07 = Pattern.compile(A02(1, 35, 77));
    }

    public C30384g() {
        this(null);
    }

    public C30384g(List<byte[]> r6) {
        super(A02(182, 10, 38));
        if (r6 != null) goto L5;
    L8:
        this.A04 = false;
        return;
    L5:
        if (r6.isEmpty() == true) goto L8;
        this.A04 = true;
        String r3 = IF.A0Q(r6.get(0));
        String formatLine = A02(47, 8, 49);
        AbstractC3336Ha.A03(r3.startsWith(formatLine));
        A06(r3);
        A04(new C3361Hz(r6.get(1)));
    }

    public static long A00(String r8) {
        Matcher r9 = A07.matcher(r8);
        if (r9.matches() == true) goto L7;
        return -9223372036854775807L;
    L7:
        return (((((Long.parseLong(r9.group(1)) * 60) * 60) * 1000000) + ((Long.parseLong(r9.group(2)) * 60) * 1000000)) + (Long.parseLong(r9.group(3)) * 1000000)) + (Long.parseLong(r9.group(4)) * 10000);
    }

    private final WF A01(byte[] r6, int r7, boolean r8) {
        ArrayList r4 = new ArrayList();
        C3351Hp r3 = new C3351Hp();
        C3361Hz r1 = new C3361Hz(r6, r7);
        if (this.A04 == true) goto L5;
        A04(r1);
    L5:
        A05(r1, r4, r3);
        C3299Fn[] r2 = new C3299Fn[r4.size()];
        r4.toArray(r2);
        return new WF(r2, r3.A05());
    }

    private void A04(C3361Hz r5) {
    L2:
        String r3 = r5.A0P();
        if (r3 == null) goto L7;
        if (r3.startsWith(A02(192, 8, 117)) == false) goto L2;
        return;
    }

    private void A05(C3361Hz r5, List<C3299Fn> r6, C3351Hp r7) {
    L2:
        String r3 = r5.A0P();
        if (r3 == null) goto L12;
        if (this.A04 == true) goto L10;
        if (r3.startsWith(A02(47, 8, 49)) == false) goto L10;
        A06(r3);
    L10:
        if (r3.startsWith(A02(37, 10, 28)) == false) goto L2;
        A07(r3, r6, r7);
        goto L2
    }

    private void A06(String r9) {
        String[] r5 = TextUtils.split(r9.substring(A02(47, 8, 49).length()), A02(36, 1, 41));
        this.A01 = r5.length;
        this.A02 = -1;
        this.A00 = -1;
        this.A03 = -1;
        int r4 = 0;
    L3:
        byte r7 = 0;
        if (r4 >= this.A01) goto L23;
        String r6 = IF.A0M(r5[r4].trim());
        switch(r6.hashCode()) {
            case 100571: goto L20;
            case 3556653: goto L17;
            case 109757538: goto L14;
            default: goto L7;
        };
    L7:
        r7 = -1;
    L8:
        switch(r7) {
            case 0: goto L12;
            case 1: goto L11;
            case 2: goto L10;
            default: goto L9;
        };
    L10:
        this.A03 = r4;
        goto L9
    L11:
        this.A00 = r4;
        goto L9
    L12:
        this.A02 = r4;
    L9:
        r4 = r4 + 1;
        goto L3
    L14:
        if (r6.equals(A02(216, 5, 33)) == false) goto L7;
    L17:
        if (r6.equals(A02(221, 4, 82)) == false) goto L7;
        r7 = 2;
        goto L8
    L20:
        if (r6.equals(A02(213, 3, 63)) == false) goto L7;
        r7 = 1;
        goto L8
    L23:
        if (this.A02 != (-1)) goto L25;
    L28:
        this.A01 = 0;
        return;
    L25:
        if (this.A00 == (-1)) goto L28;
        if (this.A03 == (-1)) goto L28;
    }

    private void A07(String r13, List<C3299Fn> r14, C3351Hp r15) {
        int r3 = this.A01;
        String r5 = A02(182, 10, 38);
        if (r3 != 0) goto L6;
        Log.w(r5, A02(55, 47, 43) + r13);
        return;
    L6:
        String[] r8 = r13.substring(A02(37, 10, 28).length()).split(A02(36, 1, 41), this.A01);
        if (r8.length == this.A01) goto L10;
        Log.w(r5, A02(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 55, 71) + r13);
        return;
    L10:
        long startTimeUs = A00(r8[this.A02]);
        String r7 = A02(157, 25, 111);
        if (startTimeUs != (-9223372036854775807L)) goto L14;
        Log.w(r5, r7 + r13);
        return;
    L14:
        long r0 = -9223372036854775807L;
        String r6 = r8[this.A00];
        if (r6.trim().isEmpty() == true) goto L20;
        r0 = A00(r6);
        if (r0 != (-9223372036854775807L)) goto L20;
        Log.w(r5, r7 + r13);
        return;
    L20:
        String endTimeString = r8[this.A03].replaceAll(A02(206, 7, 61), A02(0, 0, 97));
        String r9 = A02(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 3, 46);
        String r10 = A02(0, 1, 57);
        r14.add(new C3299Fn(endTimeString.replaceAll(r9, r10).replaceAll(A02(203, 3, 50), r10)));
        r15.A04(startTimeUs);
        if (r0 == (-9223372036854775807L)) goto L28;
        r14.add(null);
        String[] r4 = A06;
        if (r4[3].length() == r4[6].length()) goto L27;
        String[] r11 = A06;
        r11[3] = "QluocDWeuHRDa";
        r11[6] = "JZgOBObbaiMn4tK";
        r15.A04(r0);
        return;
    L27:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.C8
    public final /* bridge */ /* synthetic */ InterfaceC3300Fo A0b(byte[] r2, int r3, boolean r4) throws C3301Fp {
        return A01(r2, r3, r4);
    }
}
