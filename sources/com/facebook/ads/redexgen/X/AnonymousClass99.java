package com.facebook.ads.redexgen.X;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.99, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AnonymousClass99 {
    public static byte[] A04;
    public static String[] A05;
    public int A00;
    public long A01;
    public final RandomAccessFile A02;
    public final long[] A03;

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 44);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A04 = new byte[]{-57, -30, -22, -19, -26, -27, -95, -11, -16, -95, -28, -13, -26, -30, -11, -26, -95, -25, -22, -19, -26, -95, -88, -90, -12, -88, 114, -115, -107, -104, -111, -112, 76, -96, -101, 76, -101, -100, -111, -102, 76, -110, -107, -104, -111, 76, 83, 81, -97, 83, -69, -34, -31, -38, -107, -102, -39, -107, -41, -18, -23, -38, -24, -95, -107, -31, -38, -24, -24, -107, -23, -35, -42, -29, -107, -102, -39, -95, -60, -57, -64, 123, -65, -64, -66, -57, -68, -51, -64, -50, 123, -68, 123, -49, -54, -49, -68, -57, 123, -54, -63, 123, -128, -65, 123, -51, -64, -66, -54, -51, -65, 123, -50, -57, -54, -49, -50, -99, -64, -61, -68, 119, -69, -68, -70, -61, -72, -55, -68, -54, 119, -72, 119, -53, -58, -53, -72, -61, 119, -58, -67, 119, 124, -69, 119, -55, -68, -70, -58, -55, -69, 119, -54, -61, -58, -53, -54, -125, 119, -71, -52, -53, 119, -58, -59, -61, -48, 119, -65, -72, -54, 119, 124, -69, 119, -71, -48, -53, -68, -54, 122, -99, -96, -103, 84, -95, -107, -101, -99, -105, 84, 89, -104, 84, -99, -94, -89, -88, -103, -107, -104, 84, -93, -102, 84, 89, -104, -85, -66, -68, -56, -53, -67, 121, 126, -67, 121, -56, -65, -65, -52, -66, -51, 121, -62, -52, 121, 126, -67, -123, 121, -69, -50, -51, 121, -53, -66, -68, -56, -53, -67, 121, 126, -67, 121, -56, -65, -65, -52, -66, -51, 121, -62, -52, 121, 126, -67, -77, -58, -60, -48, -45, -59, -127, -122, -59, -127, -48, -57, -57, -44, -58, -43, -127, -44, -55, -48, -42, -51, -59, -127, -61, -58, -127, -111, -127, -61, -58, -60, -62, -42, -44, -58, -127, -45, -58, -60, -48, -45, -59, -127, -60, -48, -42, -49, -43, -127, -54, -44, -127, -122, -59, -115, -127, -61, -42, -43, -127, -54, -44, -127, -122, -59, -79, -60, -62, -50, -47, -61, 127, -124, -61, 127, -46, -45, -64, -47, -45, -46, 127, -64, -45, 127, -50, -59, -59, -46, -60, -45, 127, -124, -61, -117, 127, -63, -44, -45, 127, -59, -56, -53, -60, 127, -46, -56, -39, -60, 127, -56, -46, 127, -124, -61, -107, -88, -90, -78, -75, -89, 99, 115, 99, -78, -87, -87, -74, -88, -73, 99, -88, -69, -77, -88, -90, -73, -88, -89, 99, -92, -73, 99, 104, -89, 99, -91, -72, -73, 99, -84, -74, 99, -92, -73, 99, 104, -89, -57, -52, -56};
    }

    static {
        A05 = new String[]{"btdqbIGvpTpBfKYFtTSeCpf2zLMSjWuW", "UCnuYN2i8QqDrL1bJqeLO8X", "17NvhMWZ0tgUY276aod4TAiq1Nnn8xCb", "9WADZ8HRW24X4wF7eQLzJL", "a4Ju2aEQ", "O93LY1dStxgWVIx73EEjx", "nsSUaFY8IV5Gr54AyiEebsH", "cDIMEtFnlSMThLiJ5sNUGjpBQHcP5mDb"};
        A06();
    }

    public AnonymousClass99(RandomAccessFile r12, long[] r13, long r14) throws IOException {
        this.A02 = r12;
        this.A03 = r13;
        this.A01 = r14;
        int r3 = 0;
    L3:
        int i = r13.length;
        if (r3 >= i) goto L8;
        if (r13[r3] == 0) goto L8;
        int i2 = this.A00;
        this.A00 = i2 + 1;
        r3 = r3 + 1;
    L8:
        int i3 = this.A00;
        if (i3 <= 0) goto L12;
        long r5 = A01();
        if (r13[0] == r5) goto L12;
        throw new IOException(String.format(Locale.US, A05(373, 43, 23), new Object[]{Long.valueOf(r5), Long.valueOf(r13[0])}));
    L12:
        int r1 = this.A00;
    L13:
        int i4 = r13.length;
        if (r1 >= i4) goto L20;
        if (r13[r1] != 0) goto L18;
        r1 = r1 + 1;
        goto L13
    L18:
        Locale r4 = Locale.US;
        int i5 = this.A00;
        throw new IOException(String.format(r4, A05(257, 66, 53), new Object[]{Integer.valueOf(r1), Integer.valueOf(i5), Long.valueOf(r13[r1])}));
    L20:
        int r6 = 1;
    L21:
        int i6 = this.A00;
        if (r6 >= i6) goto L28;
        int i7 = r6 - 1;
        if (r13[i7] > r13[r6]) goto L26;
        r6 = r6 + 1;
        goto L21
    L26:
        int i8 = r6 - 1;
        int i9 = r6 - 1;
        throw new IOException(String.format(Locale.US, A05(207, 50, 45), new Object[]{Integer.valueOf(i8), Long.valueOf(r13[i9]), Integer.valueOf(r6), Long.valueOf(r13[r6])}));
    L28:
        if (i6 > 0) goto L30;
        return;
    L30:
        if (r13[i6 - 1] > r14) goto L33;
        return;
    L33:
        throw new IOException(String.format(Locale.US, A05(323, 50, 51), new Object[]{Integer.valueOf(this.A00 - 1), Long.valueOf(r13[this.A00 - 1]), Long.valueOf(r14)}));
    }

    public static long A00() {
        return 16;
    }

    private final long A01() {
        return A00() + ((long) (this.A03.length * 8));
    }

    public static long A02(int r4) {
        return A00() + ((long) (r4 * 8));
    }

    public static AnonymousClass99 A03(File r5) throws IOException {
        RandomAccessFile r4 = new RandomAccessFile(r5, A05(416, 3, 41));
        r4.writeLong(-360011992771067903L);     // Catch: IOException -> L5
        r4.writeLong(C9A.A03);     // Catch: IOException -> L5
        r4.write(new byte[C9A.A03 * 8]);     // Catch: IOException -> L5
        r4.getFD().sync();     // Catch: IOException -> L5
        return new AnonymousClass99(r4, new long[C9A.A03], r4.length());
    L5:
        A07(r4);
        throw new IOException(String.format(Locale.US, A05(0, 26, 85), new Object[]{r5.getCanonicalPath()}));
    }

    public static AnonymousClass99 A04(File r13) throws IOException {
        RandomAccessFile r1 = new RandomAccessFile(r13, A05(416, 3, 41));     // Catch: IOException -> L36
        if (r13.length() < A00()) goto L35;
        long r10 = r1.readLong();     // Catch: IOException -> L36
        if (r10 != (-360011992771067903L)) goto L33;
        long fileMagic = r1.readLong();     // Catch: IOException -> L36
        if (A05[2].charAt(6) != 'W') goto L11;
        A05[4] = "xlElL";
        if (fileMagic < 0) goto L31;
        if (A05[0].length() == 14) goto L19;
        A05[2] = "q6ESdMWTrdGbOlYuWryMU6DvzsK1NaJy";
        if (fileMagic > 100000) goto L31;
    L21:
        if (r1.length() < A02((int) fileMagic)) goto L29;
        long[] r3 = new long[(int) fileMagic];     // Catch: IOException -> L36
        int r2 = 0;
    L24:
        if (r2 >= r3.length) goto L27;
        r3[r2] = r1.readLong();     // Catch: IOException -> L36
        r2 = r2 + 1;     // Catch: IOException -> L36
        goto L24
    L27:
        return new AnonymousClass99(r1, r3, r1.length());
    L29:
        throw new IOException(String.format(Locale.US, A05(117, 63, 43), new Object[]{Long.valueOf(fileMagic), Long.valueOf(r13.length())}));     // Catch: IOException -> L36
    L19:
        if (fileMagic <= 100000) goto L21;
    L31:
        throw new IOException(String.format(Locale.US, A05(77, 40, 47), new Object[]{Long.valueOf(fileMagic)}));     // Catch: IOException -> L36
    L11:
        throw new RuntimeException();
    L33:
        throw new IOException(String.format(Locale.US, A05(180, 27, 8), new Object[]{Long.valueOf(r10), -360011992771067903L}));     // Catch: IOException -> L36
    L35:
        throw new IOException(String.format(Locale.US, A05(50, 27, 73), new Object[]{Long.valueOf(r13.length()), Long.valueOf(A00())}));     // Catch: IOException -> L36
    L36:
        if (0 == 0) goto L39;
        A07(null);
    L39:
        throw new IOException(String.format(Locale.US, A05(26, 24, 0), new Object[]{r13.getCanonicalPath()}));
    }

    public static void A07(Closeable r0) {
        r0.close();     // Catch: Exception -> L4
        return;
    }
}
