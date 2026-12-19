package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9E, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9E implements Closeable {
    public static byte[] A03;
    public static String[] A04;
    public boolean A00;
    public final AnonymousClass94 A01;
    public final Deque<C9D> A02;

    public static String A02(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A04[5].length() != 16) goto L8;
        String[] r2 = A04;
        r2[0] = "u097qyCEcqL0dCUFF3RqUSqj";
        r2[6] = "TBb0mUAcLDsBFXHpNBOq9rzF";
        r7[r8] = (byte) (r3 ^ 113);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A03() {
        byte[] r3 = {5, 41, 51, 42, 34, 102, 40, 41, 50, 102, 39, 34, 34, 102, 52, 35, 37, 41, 52, 34, 102, 50, 41, 102, 40, 35, 49, 42, Utf8.REPLACEMENT_BYTE, 102, 39, 34, 34, 35, 34, 102, 32, 47, 42, 35, 42, 13, 5, 0, 9, 8, 76, 24, 3, 76, 8, 9, 0, 9, 24, 9, 76, 10, 5, 0, 9, 76, 75, 73, 31, 75, 106, 77, 69, 64, 73, 72, 12, 88, 67, 12, 64, 69, 95, 88, 12, 74, 69, 64, 73, 72, 12, 69, 66, 12, 72, 69, 94, 73, 79, 88, 67, 94, 85, 12, 11, 9, 95, 11, 28, 59, 51, 54, Utf8.REPLACEMENT_BYTE, 62, 122, 46, 53, 122, 54, 53, 59, 62, 122, 60, 51, 54, Utf8.REPLACEMENT_BYTE, 122, 125, 127, 41, 125, 118, 122, 41, 49, 51, 42, 42, 51, 52, 61, 122, 59, 54, 54, 122, 42, 40, Utf8.REPLACEMENT_BYTE, 44, 51, 53, 47, 41, 122, 60, 51, 54, Utf8.REPLACEMENT_BYTE, 41, 122, 47, 52, 46, 51, 54, 122, 127, 62, 61, 28, 29, 94, 16, 28, 29, 7, 26, 20, 6, 28, 6, 0, 83, 29, 18, 30, 22, 23, 83, 21, 26, 31, 22, 83, 26, 29, 83, 31, 28, 20, 20, 26, 29, 20, 83, 23, 26, 1, 22, 16, 7, 28, 1, 10, 73, 83, 86, 23, 95, 83, 30, 26, 29, 83, 26, 0, 83, 86, 23, 29, 42, 44, 32, 61, 43, 9, 38, 35, 42, 28, 42, 62, 58, 42, 33, 44, 42, 111, 46, 35, 61, 42, 46, 43, 54, 111, 44, 35, 32, 60, 42, 43, 107, 80, 85, 80, 81, 73, 80, 30, 88, 87, 82, 91, 30, 87, 80, 30, 82, 81, 89, 89, 87, 80, 89, 30, 90, 87, 76, 91, 93, 74, 81, 76, 71, 4, 30, 25, 27, 77, 25};
        String[] r2 = A04;
        String r1 = r2[3];
        String r4 = r2[2];
        if (r1.charAt(18) != r4.charAt(18)) goto L5;
        String[] r5 = A04;
        r5[3] = "rXUNYUFSY3Wwjf0Rt9wI3pKgcM0mrVi5";
        r5[2] = "NbfmFkvRWQfztm8Xt0wszzyUhHEjBSFU";
        A03 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized int A09() throws IOException {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L12;
        int r2 = 0;
        Iterator<C9D> r1 = this.A02.iterator();     // Catch: Throwable -> L13
    L7:
        if (r1.hasNext() == false) goto L9;
        r2 = r2 + r1.next().A01();     // Catch: Throwable -> L13
        goto L7
    L9:
        monitor-exit(this);
        return r2;
    L12:
        throw new IOException(A02(227, 33, 62));     // Catch: Throwable -> L13
    }

    static {
        A04 = new String[]{"Gii7pzXwK3MpiHC8B9NJqbzL", "8Pqq6WSNf8vKrPOx7XSY9C7", "LI4waC8pDZc7B2Ob9Mw4umyD0YVp7Iep", "HQVOS1q9k5iJuCSZxlwiHtDpSPIo2CAf", "0wBrPWYDPAFL7IDgbo0bQ8s", "e5cW7wYXRGqKaYX8", "aNUR51q123XM3tsFczjtkJvp", "F8bzMC9kGkJ5CLi2olbpsia5Bq7Sq0"};
        A03();
    }

    public C9E(AnonymousClass94 r3, C9C r4) throws IOException {
        LinkedList r1 = new LinkedList();
        this.A02 = r1;
        this.A00 = false;
        this.A01 = r3;
        A05(r3, r4);
        if (r1.isEmpty() == false) goto L6;
        A00();
        return;
    }

    private C9D A00() throws IOException {
        int r1 = -1;
        if (this.A02.isEmpty() == true) goto L5;
        r1 = this.A02.getLast().A00();
    L5:
        int r3 = r1 + 1;
        C9A r2 = new C9A(new File(this.A01.A05(), A01(r3)));
        this.A02.add(new C9D(r3, r2));
        return this.A02.getLast();
    }

    public static String A01(int r0) {
        return Integer.toString(r0);
    }

    private void A04(int r4, File r5) throws IOException {
        C9A r2 = new C9A(r5);
        r2.A05();
        this.A02.addFirst(new C9D(r4, r2));
    }

    private void A05(AnonymousClass94 r14, C9C r15) throws IOException {
        File[] r10 = r14.A05().listFiles();
        if (r10 == null) goto L41;
        HashMap r4 = new HashMap();
        HashSet r3 = new HashSet();
        int fileNumber = -1;
        int r8 = r10.length;
        int r7 = 0;
    L5:
        if (r7 >= r8) goto L13;
        File r2 = r10[r7];
        int r1 = Integer.parseInt(r2.getName());     // Catch: NumberFormatException -> L10
        r4.put(Integer.valueOf(r1), r2);     // Catch: NumberFormatException -> L10
        if (r1 <= fileNumber) goto L11;
        fileNumber = r1;
    L11:
        r7 = r7 + 1;
    L10:
        r3.add(r2);
        r15.AFF(String.format(Locale.US, A02(260, 39, 79), new Object[]{r2.getCanonicalPath()}));
        goto L11
    L13:
        if (r4.isEmpty() == true) goto L33;
        int fileNumberToLoad = fileNumber;
    L16:
        if (r4.containsKey(Integer.valueOf(fileNumberToLoad - 1)) == false) goto L18;
        fileNumberToLoad = fileNumberToLoad - 1;
        goto L16
    L18:
        Iterator r11 = new HashSet(r4.keySet()).iterator();
    L20:
        if (r11.hasNext() == false) goto L24;
        int fileNumber2 = ((Integer) r11.next()).intValue();
        if (fileNumber2 >= fileNumberToLoad) goto L20;
        r15.AFF(String.format(Locale.US, A02(166, 61, 2), new Object[]{Integer.valueOf(fileNumber2), Integer.valueOf(fileNumberToLoad)}));
        r3.add((File) r4.remove(Integer.valueOf(fileNumber2)));
    L24:
        if (fileNumber < fileNumberToLoad) goto L33;
        Integer r9 = Integer.valueOf(fileNumber);
        if (A04[7].length() == 23) goto L30;
        A04[5] = "fmCLvQkSN3nY4ZJN";
        File r0 = (File) r4.get(r9);
        A04(fileNumber, r0);     // Catch: IOException -> L31
        r4.remove(Integer.valueOf(fileNumber));     // Catch: IOException -> L31
        fileNumber = fileNumber - 1;     // Catch: IOException -> L31
    L31:
        e = move-exception;
        r15.AFG(String.format(Locale.US, A02(LocationRequest.PRIORITY_LOW_POWER, 62, 43), new Object[]{r0.getCanonicalPath(), Integer.valueOf(fileNumber)}), e);
        r3.addAll(r4.values());
        goto L33
    L30:
        throw new RuntimeException();
    L33:
        Iterator r6 = r3.iterator();
    L35:
        if (r6.hasNext() == false) goto L39;
        File r5 = (File) r6.next();
        if (r5.delete() == true) goto L35;
        r15.AFF(String.format(Locale.US, A02(40, 26, 29), new Object[]{r5.getCanonicalPath()}));
        goto L35
    L39:
        return;
    L41:
        throw new IOException(String.format(Locale.US, A02(66, 38, 93), new Object[]{r14.A05().getCanonicalPath()}));
    }

    public final synchronized int A06() throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L14;
        if (this.A02.isEmpty() == false) goto L10;
        monitor-exit(this);
        return -1;
    L10:
        int r0 = this.A02.getFirst().A00();     // Catch: Throwable -> L15
        monitor-exit(this);
        return r0;
    L14:
        throw new IOException(A02(227, 33, 62));     // Catch: Throwable -> L15
    }

    public final synchronized int A07() throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L14;
        if (this.A02.isEmpty() == false) goto L10;
        monitor-exit(this);
        return 0;
    L10:
        int r0 = this.A02.getFirst().A01();     // Catch: Throwable -> L15
        monitor-exit(this);
        return r0;
    L14:
        throw new IOException(A02(227, 33, 62));     // Catch: Throwable -> L15
    }

    public final synchronized int A08() throws IOException {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L9;
        int r0 = this.A02.size();     // Catch: Throwable -> L10
        monitor-exit(this);
        return r0;
    L9:
        throw new IOException(A02(227, 33, 62));     // Catch: Throwable -> L10
    }

    public final synchronized AnonymousClass92 A0A(int r9, int r10, byte[] r11, int r12, int[] r13, int r14) throws IOException {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L17;
        Iterator<C9D> r1 = this.A02.iterator();     // Catch: Throwable -> L18
    L7:
        if (r1.hasNext() == false) goto L13;
        C9D file = r1.next();     // Catch: Throwable -> L18
        if (file.A00() != r9) goto L7;
        AnonymousClass92 r0 = new AnonymousClass92(r9, file.A02(r10, r11, r12, r13, r14));     // Catch: Throwable -> L18
        monitor-exit(this);
        return r0;
    L13:
        AnonymousClass92 r2 = new AnonymousClass92(-1, new AnonymousClass91(AnonymousClass90.A04, -1, -1, 0));     // Catch: Throwable -> L18
        monitor-exit(this);
        return r2;
    L17:
        throw new IOException(A02(227, 33, 62));     // Catch: Throwable -> L18
    }

    public final synchronized void A0B() throws IOException {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L13;
        Iterator<C9D> r1 = this.A02.iterator();     // Catch: Throwable -> L14
    L7:
        if (r1.hasNext() == false) goto L9;
        r1.next().A04();     // Catch: Throwable -> L14
        goto L7
    L9:
        this.A02.clear();     // Catch: Throwable -> L14
        A00();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L13:
        throw new IOException(A02(227, 33, 62));     // Catch: Throwable -> L14
    }

    public final synchronized void A0C(byte[] r4) throws IOException {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L17;
        if (this.A02.isEmpty() == true) goto L10;
        if (this.A02.getLast().A05(r4) == false) goto L10;
    L14:
        monitor-exit(this);
        return;
    L10:
        if (A00().A05(r4) == true) goto L14;
        throw new IOException(A02(0, 40, 55));     // Catch: Throwable -> L18
    L17:
        throw new IOException(A02(227, 33, 62));     // Catch: Throwable -> L18
    }

    public final synchronized boolean A0D() throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L14;
        if (this.A02.size() <= 1) goto L10;
        C9D r1 = this.A02.getFirst();     // Catch: Throwable -> L15
        this.A02.removeFirst();     // Catch: Throwable -> L15
        r1.A04();     // Catch: Throwable -> L15
        monitor-exit(this);
        return true;
    L10:
        monitor-exit(this);
        return false;
    L14:
        throw new IOException(A02(227, 33, 62));     // Catch: Throwable -> L15
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.A00 = true;     // Catch: Throwable -> L14
        Iterator<C9D> r1 = this.A02.iterator();     // Catch: Throwable -> L14
    L10:
        if (r1.hasNext() == false) goto L12;
        r1.next().A03();     // Catch: Throwable -> L14
        goto L10
    L12:
        monitor-exit(this);
    }
}
