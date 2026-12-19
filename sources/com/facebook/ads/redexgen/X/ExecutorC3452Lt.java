package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Looper;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ExecutorC3452Lt implements Executor {
    public static int A03;
    public static byte[] A04;
    public static String[] A05;
    public static final Executor A06 = null;
    public static final Executor A07 = null;
    public static final Executor A08 = null;
    public static final Executor A09 = null;
    public static final ExecutorService A0A = null;
    public static final ExecutorService A0B = null;
    public static final ExecutorService A0C = null;
    public static final AtomicBoolean A0D = null;
    public static final AtomicBoolean A0E = null;
    public Executor A00;
    public ThreadPoolExecutor A01;
    public final int A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 58);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A04 = new byte[]{32, 50, 56, 47, 34, 125, 123, 124, 119, 102, 101, 125, 96, 121, 112, 74, 89, 70, 3, 30, 3, 64, 117, 103, 127, 103, 52, 101, 97, 113, 97, 113, 52, 96, 123, 123, 52, 120, 123, 122, 115, 58, 70, 68, 79, 68, 83, 72, 66};
    }

    static {
        A05 = new String[]{"dqRa11pwCIxD9G", "Prl4kldBaiKkX", "x63WXgOLaV3", "ISgeAY0wdrDCT1ale0N91K8aXfWfv0tW", "LCKhovWaUpSA3noBlHvNtEEMnkYTagBf", "4iBL7X4rSmnE5Q6mVAm5IE9McxSQzo1J", "Gaojjwe04e5jqq3nowZJFAyYK", "ekobvqODjhkADWqsAO3q6OJDBrcRvo3h"};
        A04();
        A08 = new ExecutorC3452Lt(A00(7, 7, 8), 0);
        A06 = new ExecutorC3452Lt(A00(0, 5, 91), 0);
        A07 = new ExecutorC3452Lt(A00(5, 2, 3), 0);
        A03 = 32;
        A0C = Executors.newSingleThreadExecutor();
        A0B = Executors.newFixedThreadPool(5);
        A0D = new AtomicBoolean();
        A0E = new AtomicBoolean();
        A0A = Executors.newCachedThreadPool(new ThreadFactoryC3450Lr());
        A09 = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    }

    public ExecutorC3452Lt(String r13, int r14) {
        this.A02 = r14;
        int CPU_COUNT = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor r4 = new ThreadPoolExecutor(Math.max(2, Math.min(CPU_COUNT - 1, 4)), (CPU_COUNT * 2) + 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC3451Ls(this, r13));
        this.A01 = r4;
        r4.allowCoreThreadTimeOut(true);
    }

    public static Executor A01() {
        AtomicBoolean r3 = A0E;
        if (A05[6].length() == 10) goto L11;
        A05[7] = "uTbwdcOZXJtEr7HfAL7lQlSS6oe88jWw";
        if (r3.get() == false) goto L9;
        return A0A;
    L9:
        return A09;
    L11:
        throw new RuntimeException();
    }

    public static ExecutorService A02() {
        if (A0D.get() == true) goto L5;
        ExecutorService r3 = A0B;
        if (A05[7].charAt(6) != 'O') goto L9;
        A05[1] = "2M7uNo";
        return r3;
    L9:
        throw new RuntimeException();
    L5:
        return A0A;
    }

    public static ExecutorService A03() {
        if (A0D.get() == false) goto L7;
        return A0A;
    L7:
        return A0C;
    }

    public static void A05(Context r2) {
        A0D.set(C3369Ih.A2K(r2));
        A0E.set(C3369Ih.A2J(r2));
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r11) {
        if (this.A00 == null) goto L5;
    L7:
        Executor r1 = this.A00;
        if ((r1 instanceof ThreadPoolExecutor) == true) goto L10;
    L13:
        int reservedExecutorQueueSize = this.A01.getQueue().size();
        monitor-enter(ExecutorC3452Lt.class);
        int r8 = A03;     // Catch: Throwable -> L22
        if (reservedExecutorQueueSize != r8) goto L20;
        int reservedExecutorQueueSize2 = r8 * 2;     // Catch: Throwable -> L22
        A03 = reservedExecutorQueueSize2;     // Catch: Throwable -> L22
        C3779Ym r0 = AbstractC31077e.A00();     // Catch: Throwable -> L22
        if (r0 == null) goto L20;
        r0.A07().A9a(A00(42, 7, 27), C8A.A1d, new C8B(A00(21, 21, 46), A00(14, 7, 25) + r8));     // Catch: Throwable -> L22
    L20:
        monitor-exit(ExecutorC3452Lt.class);     // Catch: Throwable -> L22
        this.A01.execute(r11);
        return;
    L22:
        th = move-exception;
        throw th;
    L10:
        if (((ThreadPoolExecutor) r1).getQueue().size() >= this.A02) goto L13;
        this.A00.execute(r11);
        return;
    L5:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L7;
        this.A00 = AsyncTask.THREAD_POOL_EXECUTOR;
        goto L7
    }
}
