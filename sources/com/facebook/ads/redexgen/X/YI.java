package com.facebook.ads.redexgen.X;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.util.Base64OutputStream;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.location.LocationRequest;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.zip.DeflaterOutputStream;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YI implements InterfaceC31348k {
    public static PackageInfo A02;
    public static boolean A03;
    public static byte[] A04;
    public static String[] A05;
    public static final C0V[] A06 = null;
    public final C6S A00;
    public final C31087f A01;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A05[6].length() == 9) goto L11;
        String[] r2 = A05;
        r2[1] = "AJGqtkftO03LFXDJsHlFXR4ujVWNfKsn";
        r2[7] = "0weTThgY8dzMPuXGgH30KJvXs1017h9U";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 73);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A04 = new byte[]{40, 13, 21, 23, 23, 17, 7, 7, 29, 22, 29, 24, 29, 0, 13, 11, 17, 26, 21, 22, 24, 17, 16, 41, 38, 41, 36, 39, 47, 45, 60, 60, 51, 33, 37, 34, 51, Utf8.REPLACEMENT_BYTE, 40, 39, 51, 58, 41, 62, Utf8.REPLACEMENT_BYTE, 37, 35, 34, 98, 112, 107, 98, 112, 85, 71, 93, 80, 78, 91, 91, 93, 70, 77, 90, 91, 70, 64, 65, 80, 70, 75, 47, 36, 41, 41, 40, Utf8.REPLACEMENT_BYTE, 50, 57, 34, 38, 40, 35, 50, 40, 53, 57, Utf8.REPLACEMENT_BYTE, 44, 62, 85, 66, 89, 83, 91, 82, 107, 105, 120, 120, 109, 108, 119, 97, 108, 123, Utf8.REPLACEMENT_BYTE, 61, 46, 46, 53, 57, 46, 72, 77, 88, 77, 83, 92, 94, 67, 79, 73, 95, 95, 69, 66, 75, 83, 67, 92, 88, 69, 67, 66, 95, 18, 23, 2, 23, 9, 6, 4, 25, 21, 19, 5, 5, 31, 24, 17, 9, 25, 6, 2, 31, 25, 24, 5, 9, 21, 25, 3, 24, 2, 4, 15, 67, 70, 83, 70, 88, 87, 85, 72, 68, 66, 84, 84, 78, 73, 64, 88, 72, 87, 83, 78, 72, 73, 84, 88, 84, 83, 70, 83, 66, 92, 93, 86, 75, 81, 76, 65, 109, 126, 101, 101, 110, 103, 116, 104, 100, 121, 110, 116, 110, 125, 110, 101, 127, 120, 30, 13, 22, 22, 29, 20, 7, 20, 23, 31, 31, 29, 28, 13, 42, 34, 39, 46, 47, 107, Utf8.REPLACEMENT_BYTE, 36, 107, 41, 62, 34, 39, 47, 107, 62, 56, 46, 57, 107, Utf8.REPLACEMENT_BYTE, 36, 32, 46, 37, 62, 55, 37, 41, 51, 46, 57, 38, 58, 55, 47, 51, 36, 17, 28, 30, 25, 94, 83, 72, 84, 86, 84, 95, 82, 72, 67, 68, 72, 90, 68, 52, 57, 34, 46, 50, 40, 47, 62, 56, 48, 55, 42, 45, 56, 53, 53, 60, 43, 32, 35, 47, 45, 32, 41, 43, 39, 45, 35, 74, 66, 67, 78, 70, 83, 78, 72, 73, 88, 84, 66, 85, 81, 78, 68, 66, 110, 101, 116, 119, 111, 114, 107, 127, 116, 121, 112, 101, 7, 11, 29, 4, 29, 27, 23, 29, 27, 13, 26, 23, 1, 12, 84, 73, 73, 82, 67, 66, 93, 93, 80, 76, 67, 70, 74, 65, 91, 80, 92, 75, 68, 80, 89, 74, 93, 92, 70, 64, 65, 15, 15, 2, 24, 5, 9, 15, 28, 14, 96, 96, 109, 123, 97, 109, 116, 96, 125, 127, 109, 97, 119, 96, 100, 123, 113, 119, 96, 96, 109, 97, 119, 96, 100, 123, 113, 119, 109, 97, 118, 121, 109, 100, 119, 96, 97, 123, 125, 124, 62, 56, 42, 51, 42, 46, 51, 45, 60, 60, 51, 37, 34, Utf8.REPLACEMENT_BYTE, 56, 45, 32, 32, 41, 40, 126, 120, 106, 115, 106, 110, 115, 109, 124, 124, 115, 122, 105, 126, 127, 101, 99, 98, 53, 37, 52, 35, 35, 40, 57, 46, 35, 47, 33, 46, 50, 28, 12, 29, 10, 10, 1, 16, 24, 6, 11, 27, 7, 64, 87, 88, 76, 80, 82, 67, 82, 81, 90, 95, 90, 71, 74, 36, 50, 36, 36, 62, 56, 57, 40, 35, 62, 58, 50, 65, 90, 93, 64, 77, 77, 75, 93, 74, 71, 89, 95, 93, 86, 76, 13, 26, 23, 11, 26, 9, 26, 22, 8, 127, 100, 125, 125};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final String A04(InterfaceC31328i r9) {
        C31308g.A08(this.A01, true, null);
        ByteArrayOutputStream r4 = null;
        Base64OutputStream r3 = null;
        DeflaterOutputStream r2 = null;
        r4 = new ByteArrayOutputStream();     // Catch: IOException -> L18 Throwable -> L21
        r3 = new Base64OutputStream(r4, 0);     // Catch: IOException -> L18 Throwable -> L21
        r2 = new DeflaterOutputStream(r3);     // Catch: IOException -> L18 Throwable -> L21
        Map r5 = A05();     // Catch: IOException -> L18 Throwable -> L21
        if (TextUtils.isEmpty(C6E.A00().A03()) == false) goto L6;
        C6E.A07(this.A01);     // Catch: IOException -> L18 Throwable -> L21
    L6:
        r5.put(A01(273, 4, 17), C6E.A00().A03());     // Catch: IOException -> L18 Throwable -> L21
        r5.put(A01(532, 10, 81), AbstractC31388o.A06(new C8K(this.A01), this.A01, false));     // Catch: IOException -> L18 Throwable -> L21
        if (C3369Ih.A1Y(this.A01) == false) goto L9;
        r5.put(A01(96, 10, 97), C29510w.A01(this.A01).A0K());     // Catch: IOException -> L18 Throwable -> L21
    L9:
        Iterator r1 = r5.entrySet().iterator();     // Catch: IOException -> L18 Throwable -> L21
    L11:
        if (r1.hasNext() == false) goto L15;
        if (r9.A2a((String) ((Map.Entry) r1.next()).getKey()) == true) goto L11;
        r1.remove();     // Catch: IOException -> L18 Throwable -> L21
        goto L11
    L15:
        r2.write(new JSONObject(r5).toString().getBytes());     // Catch: IOException -> L18 Throwable -> L21
        r2.close();     // Catch: IOException -> L18 Throwable -> L21
        String r0 = r4.toString().replaceAll(A01(0, 1, 107), A01(0, 0, 37));     // Catch: IOException -> L18 Throwable -> L21
        r2.close();     // Catch: IOException -> L29
        r3.close();     // Catch: IOException -> L29
        r4.close();     // Catch: IOException -> L29
    L17:
        return r0;
    L18:
        e = move-exception;
        throw new RuntimeException(A01(234, 26, 2), e);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        if (r2 != null) goto L33;
    L24:
        if (r3 == null) goto L26;
        r3.close();     // Catch: IOException -> L30
    L26:
        if (r4 == null) goto L28;
        r4.close();     // Catch: IOException -> L30
    L28:
        throw th;
    L33:
        r2.close();     // Catch: IOException -> L30
        goto L24
    }

    public final /* synthetic */ Map A05() {
        return AbstractC31318h.A00(this);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC31348k
    public final Map<String, String> A6w(C8Z r11) {
        if (r11 == null) goto L67;
        String r8 = r11.A6E();
    L5:
        if (r8 == null) goto L66;
        String r6 = r8;
    L8:
        if (ProcessUtils.isRemoteRenderingProcess() == false) goto L65;
        boolean r1 = true;
    L10:
        C31308g.A08(this.A01, r1, r8);
        C8J.A0B(this.A01);
        C8J.A08(this.A01);
        HashMap r3 = new HashMap();
        C31278d.A03(this.A01, r3, r8);
        r3.put(A01(309, 6, 37), Locale.getDefault().toString());
        float r9 = LD.A02;
        int r5 = this.A01.getResources().getDisplayMetrics().widthPixels;
        int r7 = this.A01.getResources().getDisplayMetrics().heightPixels;
        r3.put(A01(196, 7, 81), String.valueOf(r9));
        r3.put(A01(489, 12, 6), String.valueOf((int) (r5 / r9)));
        r3.put(A01(476, 13, 47), String.valueOf((int) (r7 / r9)));
        r3.put(A01(57, 14, 70), C6E.A03());
        r3.put(A01(291, 9, 52), C6E.A00().A02().name());
        r3.put(A01(277, 14, 94), String.valueOf(C6E.A00().A01()));
        C8K r10 = new C8K(this.A01, r8);
        r3.put(A01(90, 6, 94), AbstractC31388o.A03(this.A01, r10));
        r3.put(A01(106, 7, 53), r10.A08());
        r3.put(A01(315, 4, 47), r10.A09());
        r3.put(A01(362, 6, 79), String.valueOf(C31308g.A00(this.A01).A00));
        r3.put(A01(300, 9, 48), r10.A0B());
        r3.put(A01(501, 14, 90), L2.A01());
        r3.put(A01(336, 12, LocationRequest.PRIORITY_NO_POWER), String.valueOf(AbstractC3436Ld.A00(this.A01).A00));
        r3.put(A01(515, 12, 62), C3438Lf.A02(this.A01.A08().A01()));
        C31308g.A06(this.A01, r6, r3);
        String r12 = LB.A03(this.A01, r6);
        if (r12 == null) goto L13;
        r3.put(A01(48, 5, 106), r12);
    L13:
        String r13 = A01(527, 5, 93);
        if (r11 != null) goto L16;
    L61:
        boolean r14 = LE.A05(this.A01);
        String[] r2 = A05;
        if (r2[4].charAt(13) == r2[3].charAt(13)) goto L64;
        String[] r4 = A05;
        r4[0] = "QjWbpZqZ2FnOkDqqT2mF";
        r4[5] = "jLLt7Z5bJGK6A0Aog3pW";
        r3.put(r13, String.valueOf(r14));
    L18:
        if (r11 != null) goto L20;
    L60:
        String r15 = this.A01.A04().A7P();
    L22:
        if (r15 == null) goto L24;
        r3.put(A01(319, 17, 78), r15);
    L24:
        r3.put(A01(2, 21, 29), String.valueOf(r10.A0C()));
        if (r10.A03() == (-1)) goto L27;
        r3.put(A01(29, 19, 37), String.valueOf(r10.A03()));
    L27:
        r3.put(A01(542, 9, 18), C31248a.A05(this.A01, r6));
        r3.put(A01(23, 6, 33), LJ.A01(C8J.A02()));
        if (AbstractC3368Ig.A05(this.A01) == false) goto L32;
        String r16 = this.A01.A04().A74();
        if (r16 == null) goto L32;
        r3.put(A01(53, 4, 93), r16);
    L32:
        C7k r17 = this.A01.A04();
        if (A05[2].charAt(4) == '1') goto L95;
        A05[2] = "Wn31NZtM2oeCISpfWM8NBUgIFylswktz";
        String r18 = r17.A7V();
        if (TextUtils.isEmpty(r18) == true) goto L37;
        r3.put(A01(348, 14, 1), r18);
    L37:
        C31187t r19 = null;
        if (r11 == null) goto L42;
        C31087f r20 = this.A01;
        if (A05[2].charAt(4) == '1') goto L93;
        A05[2] = "UkbZyMMn6UWteLCB6DOs48k1ItwI1bgo";
        r19 = r11.A6k(r20);
        goto L42
    L93:
        throw new RuntimeException();
    L42:
        if (r19 != null) goto L44;
        r19 = this.A01.A06().A6i();
    L44:
        String r21 = A01(167, 29, 78);
        String r22 = A01(136, 31, 31);
        String r23 = A01(113, 23, 69);
        if (r19 == null) goto L59;
        r3.put(r23, r19.A08());
        r3.put(r22, String.valueOf(r19.A05()));
        r3.put(r21, String.valueOf(r19.A06()));
    L47:
        r3.put(A01(96, 10, 97), C29510w.A01(this.A01).A0K());
        String r24 = this.A00.A03(this.A01);
        if (r24 != null) goto L50;
    L52:
        r3.put(A01(260, 13, 63), String.valueOf(this.A01.A03().A8Y()));
        r3.put(A01(221, 13, 17), String.valueOf(AnonymousClass84.A0H(this.A01)));
        StringBuilder r25 = new StringBuilder();
        C0V[] r26 = A06;
        int r27 = 0;
    L53:
        boolean r28 = true;
        if (r27 >= r26.length) goto L68;
        r25.append(r26[r27].A02() + 4000);
        if (r27 == (r26.length - 1)) goto L58;
        r25.append(A01(1, 1, LocationRequest.PRIORITY_LOW_POWER));
    L58:
        r27 = r27 + 1;
        goto L53
    L68:
        r3.put(A01(203, 18, 98), r25.toString());
        PackageInfo r29 = A00(this.A01);
        if (r29 == null) goto L91;
    L70:
        r3.put(A01(438, 20, 37), String.valueOf(r28));
        if (r29 == null) goto L75;
        String r30 = String.valueOf(r29.versionCode);
        String[] r31 = A05;
        if (r31[4].charAt(13) == r31[3].charAt(13)) goto L90;
        A05[6] = "xKGYwiP6FmOHB7jmGj6acD63E";
        r3.put(A01(458, 18, 101), r30);
        goto L75
    L90:
        r3.put(A01(458, 18, 101), r30);
    L75:
        if (r11 == null) goto L82;
        if (r11.A9E() == false) goto L82;
        r3.put(A01(398, 18, 123), Boolean.TRUE.toString());
        if (r11.A6S() == null) goto L82;
        r3.put(A01(368, 21, 70), r11.A6S());
    L82:
        if (AbstractC3371Ik.A07(this.A01) == false) goto L89;
        String r32 = AbstractC31258b.A02(this.A01.A01());
        if (r32 == null) goto L86;
        r3.put(A01(416, 22, 123), r32);
    L86:
        String r33 = AbstractC31258b.A01(this.A01.A01());
        if (r32 == null) goto L89;
        r3.put(A01(389, 9, 20), r33);
    L89:
        return r3;
    L91:
        r28 = false;
        goto L70
    L50:
        if (TextUtils.isEmpty(r24) == true) goto L52;
        r3.put(A01(71, 19, 36), r24);
        goto L52
    L59:
        String r0 = A01(551, 4, 88);
        r3.put(r23, r0);
        r3.put(r22, r0);
        r3.put(r21, r0);
        goto L47
    L95:
        throw new RuntimeException();
    L20:
        if (r11.A7Q() == null) goto L60;
        r15 = r11.A7Q();
        goto L22
    L64:
        A05[2] = "qediMiT4WavMJtrcq3vkVjRUgBtN4c7f";
        r3.put(r13, String.valueOf(r14));
        goto L18
    L16:
        if (r11.A9J() == null) goto L61;
        r3.put(r13, String.valueOf(r11.A9J()));
        goto L18
    L65:
        r1 = C3369Ih.A0i(this.A01);
        goto L10
    L66:
        r6 = this.A01.getPackageName();
        goto L8
    L67:
        r8 = null;
        goto L5
    }

    static {
        A05 = new String[]{"rjWu3o3XUIKJimpXtRLH", "N3hUjd9gC1zTrolrzHWDwio6K0KaeF7v", "V8BOZxTrBek9nlJry76rEN1tEiA1lgnf", "2kaCuDD1e44XjFqxj97oS3bW7Y4jUXps", "VcJxC1jbHxk7XwGyeCWvHwY9E4qRcx1x", "dO6RHNbAuKw0kDbwpnJR", "8jPNINbp0cYAxxIn", "ugIdyp1aSJPFHYCiUHctz2XPYC5YD6Ud"};
        A02();
        A03 = false;
        A06 = new C0V[]{C0V.A16, C0V.A0k, C0V.A17, C0V.A1F, C0V.A11, C0V.A13, C0V.A2B, C0V.A2C, C0V.A2D};
    }

    public YI(C31087f r2, boolean r3, C6S r4) {
        this.A01 = r2;
        this.A00 = r4;
        C31308g.A08(r2, r3, null);
    }

    public static synchronized PackageInfo A00(C31087f r2) {
        monitor-enter(YI.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A03 == true) goto L7;
        A02 = LM.A00(r2);     // Catch: Throwable -> L10
        A03 = true;     // Catch: Throwable -> L10
    L7:
        PackageInfo r0 = A02;     // Catch: Throwable -> L10
        monitor-exit(YI.class);
        return r0;
    }

    public final String A03() {
        return A04(C31338j.A00());
    }
}
