package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LB {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 47);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A00 = new byte[]{-76, -8, -2, -8, -7, -22, -14, -76, -26, -11, -11, -76, -40, -6, -11, -22, -9, -6, -8, -22, -9, -77, -26, -11, -16, -109, -96, -2, -17, 2, -10, -52, -63, -70, -86, -89, 125, -124, 127, -120, -105, -107, -98, -107, -94, -103, -109, 5, 7, -30, -45, -31, -30, -101, -39, -45, -25, -31};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A08(String r8) {
        String[] r7 = System.getenv(A01(27, 4, 127)).split(A01(25, 1, 42));
        int r6 = r7.length;
        int r4 = 0;
    L3:
        if (r4 >= r6) goto L19;
        File r1 = new File(r7[r4]);
        if (r1.exists() == false) goto L8;
        if (r1.isDirectory() == false) goto L8;
        File[] r3 = r1.listFiles();
        if (r3 == null) goto L8;
        int r2 = r3.length;
        int r5 = 0;
    L13:
        if (r5 >= r2) goto L8;
        if (r3[r5].getName().equals(r8) == true) goto L16;
        r5 = r5 + 1;
        goto L13
    L16:
        return true;
    L8:
        r4 = r4 + 1;
        goto L3
    L19:
        return false;
    }

    static {
        A01 = new String[]{"Fo6fOQ0HsfRCx9yL67VckHygYzLCvQ6y", "riZa98GPY3AWbvMANKZcBcQCalEMJFPN", "xF93Q6Q84wP28NgbQeYEf1tSiFipj5la", "S1Y1MsvNK5D8hutCnbiwxRc7t2kGsxbE", "4KEw8B1iO7iJz6LKFlaUEil7rK", "9ZIqru89IY59Cmn5xddtyFRfmlsWf5Vx", "UXJRrEbADYCqrbNeMotiPdb4vjzmnMhB", "uyLj4bmIt"};
        A05();
        A02 = LB.class.getSimpleName();
    }

    public LB() {
    }

    public static LA A00(C31087f r5) {
    L15:
        t = move-exception;
        AnonymousClass89 r6 = r5.A07();
        int r4 = C8A.A1M;
        C8B r3 = new C8B(t);
        r6.A9a(A01(40, 7, 1), r4, r3);
        return LA.A05;
    L3:
        if (A07() == false) goto L5;
    L10:
        boolean isRooted = true;
    L11:
        if (isRooted == false) goto L14;
        return LA.A04;
    L14:
        return LA.A06;
    L5:
        if (A06() == true) goto L10;
        if (A08(A01(47, 2, 99)) == true) goto L10;
        isRooted = false;
        goto L11
    }

    public static String A02(Context r6, String r7) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException, CertificateException {
        StringBuilder r5 = new StringBuilder();
        PackageManager pm = r6.getPackageManager();
        if (pm == null) goto L5;
        Signature[] r8 = pm.getPackageInfo(r7, 64).signatures;
        int r4 = r8.length;
        int r3 = 0;
    L7:
        if (r3 >= r4) goto L14;
        Signature r9 = r8[r3];
        String[] r2 = A01;
        String r1 = r2[3];
        String r10 = r2[1];
        if (r1.charAt(2) == r10.charAt(2)) goto L12;
        A01[0] = "2riYAheGk3Amb0xMR1UIKZqnGyXb5VAT";
        r5.append(LG.A04(MessageDigest.getInstance(A01(31, 4, 74)).digest(A04(r9).getEncoded())));
        r5.append(A01(26, 1, 54));
        r3 = r3 + 1;
        goto L7
    L12:
        throw new RuntimeException();
    L14:
        return r5.toString();
    L5:
        return A01(0, 0, 21);
    }

    public static String A03(C31087f r4, String r5) {
        return A02(r4, r5);
    L4:
        e = move-exception;
        AnonymousClass89 r6 = r4.A07();
        int r7 = C8A.A1M;
        C8B r3 = new C8B(e);
        r6.A9a(A01(40, 7, 1), r7, r3);
        return null;
    }

    public static PublicKey A04(Signature r3) throws CertificateException {
        return CertificateFactory.getInstance(A01(35, 5, 32)).generateCertificate(new ByteArrayInputStream(r3.toByteArray())).getPublicKey();
    }

    public static boolean A06() {
        String r3 = Build.TAGS;
        if (r3 == null) goto L8;
        String buildTags = A01(49, 9, 63);
        if (r3.contains(buildTags) == false) goto L8;
        return true;
    L8:
        return false;
    }

    public static boolean A07() {
        File superUserApk = new File(A01(0, 25, 86));
        return superUserApk.exists();
    }
}
