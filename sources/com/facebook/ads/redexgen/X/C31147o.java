package com.facebook.ads.redexgen.X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.AsyncTask;
import android.os.Looper;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31147o {
    public static byte[] A04;
    public static String[] A05;
    public static final String A06 = null;
    public static final Lock A07 = null;
    public static final Lock A08 = null;
    public static final ReentrantReadWriteLock A09 = null;
    public SQLiteOpenHelper A00;
    public final C3779Ym A01;
    public final C3778Yl A02;
    public final C3777Yk A03;

    public static String A05(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A05[3].charAt(0) != '1') goto L6;
        String[] r2 = A05;
        r2[0] = "6YOEgEHO6bjbd5au9bSAefu6W5tI3Dak";
        r2[6] = "kgOgsYcmlOEy6T8oxoaixHiO6WRSp1D2";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 115);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A07() {
        A04 = new byte[]{-31, -2, -31, -81, -51, -81, -50, -11, 22, 40, 24, -67, -29, -17, -20, -22, -67, -44, -2, 3, -3, 2, -44, -108, -64, -67, -63, -67, -56, -108, -106, -59, -60, -106, -35, 12, 15, 1, 2, 15, -35, -1, 22, -35, -42, 9, -5, 10, -42, -98, -43, -58, -61, -48, -61, -98, -49, -43, -46, -58, 11, 3, -54, -52, 22, 52, 65, 65, 66, 71, -13, 54, 52, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, -13, 58, 56, 71, 23, 52, 71, 52, 53, 52, 70, 56, -13, 57, 69, 66, 64, -13, 71, 59, 56, -13, 40, 28, -13, 71, 59, 69, 56, 52, 55, -12, 33, 19, 26, 19, 17, 34, -18, 66, 61, 57, 51, 60, 65, -4, 39, 34, 22, 19, 38, 23, -14, 43, 40, 59, 40, 41, 40, 58, 44, 71, 88, 71, 80, 86, 85, -9, -14, -18, -24, -15, -10};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0J() {
        monitor-enter(this);
        int r0 = 0;
    L4:
        if (r0 >= A0M().length) goto L6;
        r0 = r0 + 1;     // Catch: Throwable -> L11
        goto L4
    L6:
        SQLiteOpenHelper r1 = this.A00;     // Catch: Throwable -> L11
        if (r1 == null) goto L9;
        r1.close();     // Catch: Throwable -> L11
        this.A00 = null;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    static {
        A05 = new String[]{"qJOvsPrm5BQkhL6wLJahauzjA45r7dQz", "hfx8x2hkXgxq19RSFkkqiaOe1zMy03Qo", "bV5o7GaQth4ZZOPd4LFtWwXjKNVB8lua", "1EyYFmGpmEhL9EWyl0I1ptwRPtnJxpez", "F", "i", "plO80lk7YnGQvaXazMopbLIwOg8MB0TR", "EzLFA06L6a2SQhX4934tm7serJXXg4XA"};
        A07();
        StringBuilder r3 = new StringBuilder().append(A05(107, 14, 91)).append(C3777Yk.A02.A01);
        String r2 = A05(58, 2, 51);
        StringBuilder r4 = r3.append(r2);
        String r6 = A05(142, 6, 16);
        StringBuilder r5 = r4.append(r6);
        String r7 = A05(60, 1, 106);
        StringBuilder r8 = r5.append(r7).append(C3777Yk.A01.A01).append(r2);
        String r9 = A05(136, 6, 111);
        A06 = r8.append(r9).append(r7).append(C3778Yl.A04.A01).append(r2).append(r9).append(r7).append(C3778Yl.A05.A01).append(r2).append(r9).append(r7).append(C3778Yl.A0A.A01).append(r2).append(r9).append(r7).append(C3778Yl.A08.A01).append(r2).append(r9).append(r7).append(C3778Yl.A07.A01).append(r2).append(r9).append(r7).append(C3778Yl.A06.A01).append(r2).append(r9).append(r7).append(C3778Yl.A03.A01).append(r2).append(r9).append(r7).append(C3778Yl.A02.A01).append(A05(11, 6, 42)).append(r9).append(A05(17, 6, 65)).append(r6).append(A05(30, 4, 3)).append(r9).append(r7).append(C3778Yl.A09.A01).append(A05(0, 3, 78)).append(r6).append(r7).append(C3777Yk.A02.A01).append(A05(34, 10, 74)).append(r9).append(r7).append(C3778Yl.A08.A01).append(A05(7, 4, 98)).toString();
        ReentrantReadWriteLock r1 = new ReentrantReadWriteLock();
        A09 = r1;
        A07 = r1.readLock();
        A08 = r1.writeLock();
    }

    public C31147o(C3779Ym r2) {
        this.A01 = r2;
        this.A03 = new C3777Yk(this);
        this.A02 = new C3778Yl(this);
    }

    private synchronized SQLiteDatabase A00() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 != null) goto L6;
        final C3779Ym r1 = this.A01;     // Catch: Throwable -> L9
        this.A00 = new C31157p(r1, this);     // Catch: Throwable -> L9
    L6:
        SQLiteDatabase r0 = this.A00.getWritableDatabase();     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    private synchronized SQLiteDatabase A01() {
        monitor-enter(this);
        SQLiteException e = null;
        int r2 = 0;
    L5:
        if (r2 >= 10) goto L13;
        SQLiteDatabase r0 = A00();     // Catch: SQLiteException -> L7 Throwable -> L15
        monitor-exit(this);
        return r0;
    L7:
        e = e;
        Thread.sleep(100);     // Catch: InterruptedException -> L18 Throwable -> L15
    L15:
        exceptionThrown = move-exception;
        throw exceptionThrown;
    L10:
        r2 = r2 + 1;
        goto L5
    L13:
        this.A01.A07().A9a(A05(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 8, 84), C8A.A0v, new C8B(e));     // Catch: Throwable -> L15
        throw e;     // Catch: Throwable -> L15
    }

    public static /* synthetic */ C3779Ym A02(C31147o r0) {
        return r0.A01;
    }

    public static /* synthetic */ C3778Yl A03(C31147o r0) {
        return r0.A02;
    }

    public static /* synthetic */ C3777Yk A04(C31147o r0) {
        return r0.A03;
    }

    public static /* synthetic */ Lock A06() {
        return A08;
    }

    public final int A08(int r8) {
        Lock r6 = A08;
        r6.lock();
        int r0 = A0E().delete(A05(136, 6, 111), C3778Yl.A02.A01 + A05(3, 4, 28), new String[]{String.valueOf(r8 - 1)});     // Catch: Throwable -> L6
        r6.unlock();
        return r0;
    L6:
        th = move-exception;
        A08.unlock();
        throw th;
    }

    public final Cursor A09() {
        Lock r1 = A07;
        r1.lock();
        Cursor r0 = this.A02.A0B();     // Catch: Throwable -> L6
        r1.unlock();
        return r0;
    L6:
        th = move-exception;
        A07.unlock();
        throw th;
    }

    public final Cursor A0A() {
        Lock r1 = A07;
        r1.lock();
        Cursor r0 = this.A02.A0C();     // Catch: Throwable -> L6
        r1.unlock();
        return r0;
    L6:
        th = move-exception;
        A07.unlock();
        throw th;
    }

    public final Cursor A0B() {
        Lock r1 = A07;
        r1.lock();
        Cursor r0 = this.A03.A0B();     // Catch: Throwable -> L6
        r1.unlock();
        return r0;
    L6:
        th = move-exception;
        A07.unlock();
        throw th;
    }

    public final Cursor A0C(int r7) {
        Lock r5 = A07;
        r5.lock();
        Cursor r0 = A0E().rawQuery(A06 + A05(23, 7, 1) + String.valueOf(r7), null);     // Catch: Throwable -> L6
        r5.unlock();
        return r0;
    L6:
        th = move-exception;
        A07.unlock();
        throw th;
    }

    public final Cursor A0D(String r3) {
        Lock r1 = A07;
        r1.lock();
        Cursor r0 = this.A02.A0D(r3);     // Catch: Throwable -> L6
        r1.unlock();
        return r0;
    L6:
        th = move-exception;
        A07.unlock();
        throw th;
    }

    public final SQLiteDatabase A0E() {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L7;
        return A01();
    L7:
        throw new IllegalStateException(A05(64, 43, 96));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7r != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8t != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<T> */
    public final <T> AsyncTask A0F(final AbstractC31167r<T> r4, final AbstractC31438t<T> r5) {
        Executor r2 = ExecutorC3452Lt.A07;
        final C3779Ym r0 = this.A01;
        return AbstractC3449Lq.A00(r2, new C7n(r0, r4, r5), new Void[0]);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8t != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    public final AsyncTask A0G(String r13, int r14, String r15, double r16, double r18, String r20, Map<String, String> data, AbstractC31438t<String> r22) {
        return A0F(new EP(this, r15, r13, r14, r16, r18, r20, data), r22);
    }

    public final void A0H() {
        Lock r1 = A08;
        r1.lock();
        this.A02.A09();     // Catch: Throwable -> L6
        this.A03.A09();     // Catch: Throwable -> L6
        r1.unlock();
        return;
    L6:
        th = move-exception;
        A08.unlock();
        throw th;
    }

    public final void A0I() {
        Lock r2 = A08;
        r2.lock();
        this.A03.A0D(this.A01);     // Catch: Throwable -> L6
        r2.unlock();
        return;
    L6:
        th = move-exception;
        A08.unlock();
        throw th;
    }

    public final boolean A0K(String r5) {
        Lock r1 = A08;
        r1.lock();
        boolean r3 = this.A02.A0F(r5);     // Catch: Throwable -> L10
        r1.unlock();
        String[] r2 = A05;
        String r4 = r2[7];
        String r6 = r2[1];
        if (r4.charAt(23) != r6.charAt(23)) goto L7;
        String[] r7 = A05;
        r7[4] = "8";
        r7[5] = "N";
        return r3;
    L7:
        throw new RuntimeException();
    L10:
        th = move-exception;
        A08.unlock();
        throw th;
    }

    public final boolean A0L(String r6) {
        A08.lock();
        StringBuilder r4 = new StringBuilder();     // Catch: SQLiteException -> L4
        r4.append(A05(121, 7, 95)).append(A05(136, 6, 111)).append(A05(44, 5, 67)).append(C3778Yl.A02.A01).append(A05(61, 1, 83)).append(C3778Yl.A02.A01).append(A05(56, 2, 49)).append(A05(49, 7, 11)).append(C3778Yl.A04.A01).append(A05(62, 2, 26));     // Catch: SQLiteException -> L4
        A0E().execSQL(r4.toString(), new String[]{r6});     // Catch: SQLiteException -> L4
        boolean r3 = true;
    L5:
        A08.unlock();
        String[] r2 = A05;
        if (r2[0].charAt(2) != r2[6].charAt(2)) goto L8;
        A05[2] = "LEhHmvsdsEQXOsQ0B1AVwqczGhJrofDk";
        return r3;
    L8:
        throw new RuntimeException();
    L4:
        r3 = false;
        goto L5
    }

    public final AbstractC31177s[] A0M() {
        return new AbstractC31177s[]{this.A03, this.A02};
    }
}
