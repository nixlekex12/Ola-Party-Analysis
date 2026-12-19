package com.duowan.sword.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.text.Regex;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;
    private static long b;
    private static long c;
    private static int d;

    static {
        a = new a();
    }

    private a() {
    }

    private final int b() {
        return Process.myPid();
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0212: MOVE (r10 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]), block:B:67:0x0211 */
    private final float c() {
        long r8 = System.currentTimeMillis();
        RandomAccessFile r15 = new RandomAccessFile("/proc/stat", "r");     // Catch: Throwable -> L17 Exception -> L19
        String r0 = r15.readLine();     // Catch: Exception -> L15 Throwable -> L66
        Intrinsics.checkNotNullExpressionValue(r0, "procStatString");     // Catch: Exception -> L15 Throwable -> L66
        Object[] r1 = kotlin.text.h.J0(r0, new String[]{" "}, false, 0, 6, null).toArray(new String[0]);     // Catch: Exception -> L15 Throwable -> L66
        if (r1 == null) goto L14;
        String[] r2 = (String[]) r1;     // Catch: Exception -> L15 Throwable -> L66
        long r16 = (((((Long.parseLong(r2[2]) + Long.parseLong(r2[3])) + Long.parseLong(r2[4])) + Long.parseLong(r2[5])) + Long.parseLong(r2[6])) + Long.parseLong(r2[7])) + Long.parseLong(r2[8]);
        r15.close();     // Catch: Exception -> L10
    L12:
        long r10 = r16;
    L89:
        RandomAccessFile r5 = new RandomAccessFile("/proc/" + a.b() + "/stat", "r");     // Catch: Throwable -> L41 Exception -> L43
        String r3 = r5.readLine();     // Catch: Exception -> L39 Throwable -> L58
        Intrinsics.checkNotNullExpressionValue(r3, "appStatString");     // Catch: Exception -> L39 Throwable -> L58
        Object[] r4 = kotlin.text.h.J0(r3, new String[]{" "}, false, 0, 6, null).toArray(new String[0]);     // Catch: Exception -> L39 Throwable -> L58
        if (r4 == null) goto L38;
        String[] r6 = (String[]) r4;     // Catch: Exception -> L39 Throwable -> L58
        long r7 = Long.parseLong(r6[13]) + Long.parseLong(r6[14]);
        r5.close();     // Catch: Exception -> L35
    L53:
        if (0 == r10) goto L55;
        float r9 = (r7 / r10) * 100.0f;
    L56:
        d0 r11 = d0.a;
        String r12 = String.format("getAppCpuRate cost:" + (System.currentTimeMillis() - r8) + ",rate:" + r9, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(r12, "format(format, *args)");
        Log.i("DeviceUtil", r12);
        return r9;
    L55:
        r9 = 0.0f;
    L35:
        e = move-exception;
        d0 r13 = d0.a;
        String r14 = String.format("close app reader %s", Arrays.copyOf(new Object[]{e.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(r14, "format(format, *args)");
        Log.i("DeviceUtil", r14);
        goto L53
    L38:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: Exception -> L39 Throwable -> L58
    L58:
        th = move-exception;
        Throwable r17 = th;
        RandomAccessFile r18 = r5;
    L60:
        if (r18 == null) goto L92;
        r18.close();     // Catch: Exception -> L63
        throw r17;
    L63:
        e = move-exception;
        d0 r19 = d0.a;
        String r20 = String.format("close app reader %s", Arrays.copyOf(new Object[]{e.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(r20, "format(format, *args)");
        Log.i("DeviceUtil", r20);
        throw r17;
    L92:
        throw r17;
    L39:
        e = e;
    L45:
        d0 r21 = d0.a;     // Catch: Throwable -> L58
        String r22 = String.format("RandomAccessFile(App Stat) reader fail, error: %s", Arrays.copyOf(new Object[]{e.toString()}, 1));     // Catch: Throwable -> L58
        Intrinsics.checkNotNullExpressionValue(r22, "format(format, *args)");     // Catch: Throwable -> L58
        Log.i("DeviceUtil", r22);     // Catch: Throwable -> L58
        if (r5 != null) goto L74;
    L51:
        r7 = 0;
        goto L53
    L74:
        r5.close();     // Catch: Exception -> L49
    L49:
        e = move-exception;
        d0 r23 = d0.a;
        String r24 = String.format("close app reader %s", Arrays.copyOf(new Object[]{e.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(r24, "format(format, *args)");
        Log.i("DeviceUtil", r24);
        goto L51
    L43:
        e = e;
        r5 = null;
    L41:
        th = move-exception;
        r17 = th;
        r18 = null;
    L10:
        e = move-exception;
        d0 r25 = d0.a;
        String r26 = String.format("close process reader %s", Arrays.copyOf(new Object[]{e.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(r26, "format(format, *args)");
        Log.i("DeviceUtil", r26);
        goto L12
    L14:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: Exception -> L15 Throwable -> L66
    L15:
        e = e;
    L21:
        d0 r110 = d0.a;     // Catch: Throwable -> L66
        String r27 = String.format("RandomAccessFile(Process Stat) reader fail, error: %s", Arrays.copyOf(new Object[]{e.toString()}, 1));     // Catch: Throwable -> L66
        Intrinsics.checkNotNullExpressionValue(r27, "format(format, *args)");     // Catch: Throwable -> L66
        Log.i("DeviceUtil", r27);     // Catch: Throwable -> L66
        if (r15 != null) goto L76;
    L27:
        r10 = 0;
        goto L89
    L76:
        r15.close();     // Catch: Exception -> L25
    L25:
        e = move-exception;
        d0 r28 = d0.a;
        String r29 = String.format("close process reader %s", Arrays.copyOf(new Object[]{e.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(r29, "format(format, *args)");
        Log.i("DeviceUtil", r29);
        goto L27
    L66:
        th = move-exception;
        Throwable r30 = th;
        RandomAccessFile r111 = r15;
    L68:
        if (r111 == null) goto L94;
        r111.close();     // Catch: Exception -> L71
        throw r30;
    L71:
        e = move-exception;
        d0 r31 = d0.a;
        String r32 = String.format("close process reader %s", Arrays.copyOf(new Object[]{e.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(r32, "format(format, *args)");
        Log.i("DeviceUtil", r32);
        throw r30;
    L94:
        throw r30;
    L19:
        e = e;
        r15 = null;
    L17:
        th = move-exception;
        r30 = th;
        r111 = null;
        goto L68
    }

    private final int d(String r8) {
        if (kotlin.text.h.U(r8, "CPU", false, 2, null) == false) goto L14;
        Object[] r9 = new Regex("\\s+").split(r8, 0).toArray(new String[0]);
        if (r9 == null) goto L13;
        String[] r10 = (String[]) r9;
        int r4 = r10.length;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L18;
        if (kotlin.text.h.U(r10[r5], "CPU", false, 2, null) == true) goto L10;
        r5 = r5 + 1;
        goto L7
    L10:
        return r5;
    L18:
        return -1;
    L13:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    L14:
        return -1;
    }

    private final float e() {
        long r3 = System.currentTimeMillis();
        int r6 = 1;
        float r8 = 0.0f;
        Process r9 = Runtime.getRuntime().exec("top -n 1");     // Catch: Throwable -> L60 Exception -> L62
        BufferedReader r0 = new BufferedReader(new InputStreamReader(r9.getInputStream()));     // Catch: Throwable -> L54 Exception -> L57
        int r11 = -1;
    L5:
        String r12 = r0.readLine();     // Catch: Throwable -> L54 Exception -> L57
        if (r12 == null) goto L53;
        Intrinsics.e(r12);     // Catch: Throwable -> L54 Exception -> L57
        int r13 = r12.length() - r6;     // Catch: Throwable -> L54 Exception -> L57
        int r14 = 0;
        boolean r15 = false;
    L8:
        if (r14 > r13) goto L24;
        if (r15 == true) goto L11;
        int r7 = r14;
    L13:
        if (Intrinsics.h(r12.charAt(r7), 32) > 0) goto L15;
        boolean r5 = true;
    L16:
        if (r15 == true) goto L20;
        if (r5 == false) goto L18;
        r14 = r14 + 1;     // Catch: Throwable -> L54 Exception -> L57
        goto L8
    L18:
        r15 = true;
        goto L8
    L20:
        if (r5 == false) goto L24;
        r13 = r13 - 1;     // Catch: Throwable -> L54 Exception -> L57
        goto L8
    L15:
        r5 = false;
        goto L16
    L11:
        r7 = r13;
    L24:
        String r10 = r12.subSequence(r14, r13 + 1).toString();     // Catch: Throwable -> L54 Exception -> L57
        if (TextUtils.isEmpty(r10) == true) goto L48;
        Intrinsics.e(r10);     // Catch: Throwable -> L54 Exception -> L57
        int r16 = d(r10);     // Catch: Throwable -> L49 Exception -> L51
        if (r16 == (-1)) goto L34;
        r11 = r16;
        goto L48
    L34:
        if (kotlin.text.h.P(r10, String.valueOf(Process.myPid()), false, 2, null) == false) goto L48;
        if (r11 == (-1)) goto L48;
        Object[] r17 = new Regex("\\s+").split(r10, 0).toArray(new String[0]);     // Catch: Throwable -> L49 Exception -> L51
        if (r17 == null) goto L47;
        String[] r18 = (String[]) r17;     // Catch: Throwable -> L49 Exception -> L51
        if (r18.length <= r11) goto L48;
        String r19 = r18[r11];     // Catch: Throwable -> L49 Exception -> L51
        if (kotlin.text.h.y(r19, "%", false, 2, null) == false) goto L45;
        r19 = r19.substring(0, kotlin.text.h.n0(r19, "%", 0, false, 6, null));     // Catch: Throwable -> L49 Exception -> L51
        Intrinsics.checkNotNullExpressionValue(r19, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: Throwable -> L49 Exception -> L51
    L45:
        r8 = Float.parseFloat(r19) / Runtime.getRuntime().availableProcessors();     // Catch: Throwable -> L49 Exception -> L51
        goto L48
    L47:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: Throwable -> L49 Exception -> L51
    L51:
        e = e;
    L59:
        Process r20 = r9;
    L73:
        d0 r21 = d0.a;     // Catch: Throwable -> L69
        String r1 = String.format("getCpuDataForO fail, error: %s", Arrays.copyOf(new Object[]{e.toString()}, 1));     // Catch: Throwable -> L69
        Intrinsics.checkNotNullExpressionValue(r1, "format(format, *args)");     // Catch: Throwable -> L69
        Log.e("DeviceUtil", r1);     // Catch: Throwable -> L69
        if (r20 == null) goto L67;
        r20.destroy();
    L67:
        d0 r2 = d0.a;
        String r4 = String.format("getCpuDataForO cost:" + (System.currentTimeMillis() - r3) + ",rate:" + r8, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(r4, "format(format, *args)");
        Log.i("DeviceUtil", r4);
        return r8;
    L69:
        th = th;
    L70:
        if (r20 == null) goto L72;
        r20.destroy();
    L72:
        throw th;
    L49:
        th = th;
    L56:
        r20 = r9;
    L48:
        r6 = 1;
        goto L5
    L53:
        r9.destroy();
        goto L67
    L57:
        e = e;
    L54:
        th = th;
        goto L56
    L62:
        e = e;
        r20 = null;
    L60:
        th = th;
        r20 = null;
        goto L70
    }

    public final float a() {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return e();
    L7:
        return c();
    }

    public final long f(@Nullable Context r5) {
        if (r5 == null) goto L9;
        ActivityManager.MemoryInfo r0 = new ActivityManager.MemoryInfo();
        Object r6 = r5.getSystemService("activity");
        if (r6 == null) goto L8;
        ((ActivityManager) r6).getMemoryInfo(r0);
        return r0.availMem / ((long) Segment.SHARE_MINIMUM);
    L8:
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
    L9:
        return -1;
    }

    public final long g(@Nullable Context r9) {
        long r0 = b;
        if (0 == r0) goto L5;
        return r0;
    L5:
        if (r9 == null) goto L16;
        long r1 = System.currentTimeMillis();
        ActivityManager.MemoryInfo r2 = new ActivityManager.MemoryInfo();
        Object r10 = r9.getSystemService("activity");
        if (r10 == null) goto L15;
        ActivityManager r11 = (ActivityManager) r10;
        r11.getMemoryInfo(r2);
        b = r2.totalMem;
        c = r2.threshold;
        long r3 = Runtime.getRuntime().maxMemory();
        if (r3 != Long.MAX_VALUE) goto L11;
        int r12 = r11.getMemoryClass();
    L12:
        d = r12;
        Log.i("DeviceUtil", "getTotalMemory cost:" + (System.currentTimeMillis() - r1) + ", total_mem:" + b + ", LowMemoryThresold:" + c + ", Memory Class:" + d);
        return b;
    L11:
        r12 = (int) (r3 / ((long) 1048576));
        goto L12
    L15:
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
    L16:
        return 0;
    }

    public final boolean h() {
        String r0 = Build.CPU_ABI;
        if (kotlin.text.h.z("arm64-v8a", r0, true) == false) goto L5;
        return true;
    L5:
        if (kotlin.text.h.z("x86_64", r0, true) == false) goto L7;
        return true;
    L7:
        if (kotlin.text.h.z("mips64", r0, true) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public final boolean i() {
        return Debug.isDebuggerConnected();
    }
}
