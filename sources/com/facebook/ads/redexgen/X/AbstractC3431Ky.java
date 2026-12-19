package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ky, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3431Ky {
    public static byte[] A00;
    public static String[] A01;

    public static String A05(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 114);
        if (A01[3].length() == 19) goto L9;
        String[] r2 = A01;
        r2[7] = "rgUP3FcFDVOOAnn";
        r2[6] = "C5ye4JewP89EotTU6TfsV";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A09() {
        A00 = new byte[]{7, 58, 64, 12, 89, 32, 12, 57, 60, 58, 64, 12, 89, 32, 12, 57, 15, 12, 24, 10, 13, 12, 60, 9, 8, 30, 3, 20, 37, 38, 28, 33, 26, -45, 40, 37, 31, -45, -40, 38, -45, 22, 20, 40, 38, 24, 23, -45, 24, 43, 22, 24, 35, 39, 28, 34, 33, -19, -45, -40, 38, -31, -24, 48, 39, 60, 39, -26, 59, 56, 47, -26, -24, -21, 57, -24, -26, 52, 53, 58, -26, 43, 55, 59, 39, 50, -26, 58, 53, -26, 39, 52, 42, 56, 53, 47, 42, -26, 59, 56, 47, -26, -24, -21, 57, -24, -12, -26, 10, 43, 40, 59, 45, -26, 47, 52, 44, 53, 0, -26, -21, 57, -12, -26, 21, 56, 47, 45, 47, 52, 39, 50, -26, 59, 56, 47, 0, -26, -21, 57, -9, -18, 3, -18, -30, -1, -10, -83, -18, 2, 1, -11, -4, -1, -10, 1, 6, -57, -83, -81, -78, 0, -81, -69, -83, -18, -5, -15, -1, -4, -10, -15, -30, -1, -10, -83, -18, 2, 1, -11, -4, -1, -10, 1, 6, -57, -83, -81, -78, 0, -81, -69, 22, 13, 34, 13, 1, 30, 21, -52, 27, 28, 13, 29, 33, 17, -52, 28, 13, 30, 32, -26, -52, -50, -47, 31, -50, -38, -52, 13, 26, 16, 30, 27, 21, 16, 1, 30, 21, -52, 27, 28, 13, 29, 33, 17, -52, 28, 13, 30, 32, -26, -52, -50, -47, 31, -50, -38, 48, 39, 60, 39, 27, 56, 47, -26, 54, 39, 58, 46, 0, -26, -24, -21, 57, -24, -12, -26, 39, 52, 42, 56, 53, 47, 42, 27, 56, 47, -26, 54, 39, 58, 46, 0, -26, -24, -21, 57, -24, -12, 1, -8, 13, -8, -20, 9, 0, -73, 10, -6, -1, -4, 4, -4, -47, -73, -71, -68, 10, -71, -59, -73, -8, 5, -5, 9, 6, 0, -5, -20, 9, 0, -73, 10, -6, -1, -4, 4, -4, -47, -73, -71, -68, 10, -71, -59};
    }

    static {
        A01 = new String[]{"7ohGC5g", "BESl4Xd", "iUgFvmR9fU9rB14tb7We98OmvwePZ1", "TAphUfcpA", "kzqdOSSqZA4kTMjsfdu0WHMTMSeOJpsG", "kkWiSP6EEdgokKFwFZk1KzEPUpP5pdBL", "Sq5ynKeXE6NTcDzdnBNMA", "lzNSrnHLqWOxwLQ"};
        A09();
    }

    public static Uri A00(String r5) {
        Uri r3 = Uri.parse(r5);
        C3779Ym r0 = AbstractC31077e.A00();
        if (r0 == null) goto L12;
        boolean r4 = C3369Ih.A2O(r0);
        if (A01[4].charAt(6) != 'S') goto L7;
        A01[4] = "EnCbrOSPna2eJt3ahTIDz2YGURRqGvvY";
        if (r4 == true) goto L12;
        return r3;
    L7:
        throw new RuntimeException();
    L12:
        if (A0D(r3) == true) goto L15;
        Uri androidUri = A01(r5);
        return androidUri;
    L15:
        A0A(r5, r3);
        if (A01[0].length() == 17) goto L20;
        A01[0] = "gq60LFwB18XMq";
        return r3;
    L20:
        throw new RuntimeException();
    }

    public static Uri A01(String r3) {
        URI r2 = new URI(r3);     // Catch: URISyntaxException -> L8
        if (r2.isOpaque() == false) goto L7;
        Uri androidUri = A03(r2);
        A0B(r3, r2, androidUri);
        return androidUri;
    L7:
        Uri androidUri2 = A02(r2);
        A0C(r3, r2, androidUri2, false);
        return androidUri2;
    L8:
        e = move-exception;
        throw A04(r3, e);
    }

    public static Uri A02(URI r2) {
        return new Uri.Builder().scheme(r2.getScheme()).encodedAuthority(r2.getRawAuthority()).encodedPath(r2.getRawPath()).encodedQuery(r2.getRawQuery()).encodedFragment(r2.getRawFragment()).build();
    }

    public static Uri A03(URI r2) {
        return new Uri.Builder().scheme(r2.getScheme()).encodedOpaquePart(r2.getRawSchemeSpecificPart()).encodedFragment(r2.getRawFragment()).build();
    }

    public static SecurityException A04(String r5, URISyntaxException r6) {
        return new SecurityException(String.format(Locale.US, A05(26, 36, 65), new Object[]{r5, r6.getMessage()}));
    }

    public static URI A06(Uri r2) {
        URI javaUri = new URI(r2.toString());     // Catch: URISyntaxException -> L7
        if (A0F(javaUri, r2) == false) goto L5;
        return javaUri;
    L5:
        return null;
    L10:
        return null;
    }

    public static URI A07(String r8, Uri r9) {
        return new URI(r9.getScheme(), r9.getUserInfo(), r9.getHost(), r9.getPort(), r9.getPath(), r9.getQuery(), r9.getFragment());
    L4:
        e = move-exception;
        if (A01[3].length() == 19) goto L13;
        String[] r2 = A01;
        r2[7] = "2Q8u2ghBzy6EIpF";
        r2[6] = "vCUILh5Fo1xS1klaxOFGD";
        URI r0 = A06(r9);
        if (r0 == null) goto L11;
        return r0;
    L11:
        throw A04(r8, e);
    L13:
        throw new RuntimeException();
    }

    public static URI A08(String r4, Uri r5) {
        return new URI(r5.getScheme(), r5.getSchemeSpecificPart(), r5.getFragment());
    L4:
        e = move-exception;
        throw A04(r4, e);
    }

    public static void A0A(String r2, Uri r3) throws SecurityException {
        if (r3.isOpaque() == false) goto L6;
        URI javaUri = A08(r2, r3);
        A0B(r2, javaUri, r3);
        return;
    L6:
        URI r1 = A07(r2, r3);
        A0C(r2, r1, r3, A0F(r1, r3));
    }

    public static void A0B(String r10, URI r11, Uri r12) {
        boolean r3 = A0E(r11.getScheme(), r12.getScheme());
        boolean r9 = A0E(r11.getSchemeSpecificPart(), r12.getSchemeSpecificPart());
        if (r3 == false) goto L6;
        if (r9 == false) goto L6;
        return;
    L6:
        String r1 = A05(0, 0, 114);
        if (r3 == true) goto L9;
        r1 = r1 + String.format(Locale.US, A05(290, 46, 37), new Object[]{r11.getScheme(), r12.getScheme()});
    L9:
        if (r9 == true) goto L12;
        r1 = r1 + String.format(Locale.US, A05(192, 56, 58), new Object[]{r11.getSchemeSpecificPart(), r12.getSchemeSpecificPart()});
    L12:
        throw new SecurityException(String.format(Locale.US, A05(63, 77, 84), new Object[]{r11.toString(), r12.toString(), r1, r10}));
    }

    public static void A0C(String r12, URI r13, Uri r14, boolean r15) {
        boolean r11 = A0E(r13.getScheme(), r14.getScheme());
        boolean r10 = A0E(r13.getAuthority(), r14.getAuthority());
        boolean r9 = A0E(r13.getPath(), r14.getPath());
        String r1 = A05(0, 0, 114);
        if (r11 == true) goto L5;
        r1 = r1 + String.format(Locale.US, A05(290, 46, 37), new Object[]{r13.getScheme(), r14.getScheme()});
    L5:
        if (r15 == true) goto L8;
        if (r10 == true) goto L8;
        r1 = r1 + String.format(Locale.US, A05(140, 52, 27), new Object[]{r13.getAuthority(), r14.getAuthority()});
    L8:
        if (r9 == true) goto L10;
        r1 = r1 + String.format(Locale.US, A05(248, 42, 84), new Object[]{r13.getPath(), r14.getPath()});
    L10:
        if (r11 == false) goto L15;
        if (r10 == false) goto L15;
        if (r9 == false) goto L15;
        return;
    L15:
        throw new SecurityException(String.format(Locale.US, A05(63, 77, 84), new Object[]{r13.toString(), r14.toString(), r1, r12}));
    }

    public static boolean A0D(Uri r3) {
        if (r3.getScheme() != null) goto L7;
        return true;
    L7:
        return r3.getScheme().matches(A05(0, 26, 109));
    }

    public static boolean A0E(String r3, String r4) {
        String r1 = A05(0, 0, 114);
        if (r3 != null) goto L5;
    L6:
        if (r4 != null) goto L8;
    L9:
        return true;
    L8:
        if (r4.equals(r1) == true) goto L9;
        return false;
    L5:
        if (r3.equals(r1) == true) goto L6;
        return r3.equals(r4);
    }

    public static boolean A0F(URI r2, Uri r3) {
        String r4 = r3.getHost();
        String androidHost = r2.getHost();
        if (androidHost != null) goto L9;
        if (r4 == null) goto L9;
        String androidHost2 = A05(62, 1, 23);
        if (r4.contains(androidHost2) == false) goto L9;
        return true;
    L9:
        return false;
    }
}
