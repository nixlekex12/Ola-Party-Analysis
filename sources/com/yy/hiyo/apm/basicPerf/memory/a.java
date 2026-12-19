package com.yy.hiyo.apm.basicPerf.memory;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static ActivityManager b;

    static {
        a = new a();
    }

    private a() {
    }

    private final long c(ActivityManager r5) {
        ActivityManager.MemoryInfo r0 = new ActivityManager.MemoryInfo();
        r5.getMemoryInfo(r0);
        return r0.totalMem / ((long) Segment.SHARE_MINIMUM);
    }

    @NotNull
    public final PssInfo a(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Process.myPid();
        if (b != null) goto L5;
        Object r6 = r5.getSystemService("activity");
        Intrinsics.f(r6, "null cannot be cast to non-null type android.app.ActivityManager");
        b = (ActivityManager) r6;
    L5:
        Debug.MemoryInfo r7 = null;
        if (Build.VERSION.SDK_INT <= 28) goto L8;
        r7 = new Debug.MemoryInfo();
        Debug.getMemoryInfo(r7);
    L13:
        PssInfo r0 = new PssInfo();
        Intrinsics.e(r7);
        r0.setTotalPssKb(r7.getTotalPss());
        r0.setDalvikPssKb(r7.dalvikPss);
        r0.setNativePssKb(r7.nativePss);
        r0.setOtherPssKb(r7.otherPss);
        return r0;
    L8:
        ActivityManager r1 = b;
        Intrinsics.e(r1);
        Debug.MemoryInfo[] r2 = r1.getProcessMemoryInfo(new int[]{Process.myPid()});
        if (r2 == null) goto L13;
        if (r2.length <= 0) goto L13;
        r7 = r2[0];
        goto L13
    }

    @Nullable
    public final RamInfo b(@NotNull Context r7) {
        Intrinsics.checkNotNullParameter(r7, "context");
        if (b != null) goto L5;
        Object r8 = r7.getSystemService("activity");
        Intrinsics.f(r8, "null cannot be cast to non-null type android.app.ActivityManager");
        b = (ActivityManager) r8;
    L5:
        ActivityManager r9 = b;
        if (r9 == null) goto L9;
        ActivityManager.MemoryInfo r0 = new ActivityManager.MemoryInfo();
        r9.getMemoryInfo(r0);
        RamInfo r1 = new RamInfo();
        long r2 = r0.availMem;
        long r4 = Segment.SHARE_MINIMUM;
        r1.setAvailMemKb(r2 / r4);
        r1.setLowMemory(r0.lowMemory);
        r1.setLowMemThresholdKb(r0.threshold / r4);
        r1.setTotalMemKb(a.c(r9));
        return r1;
    L9:
        return null;
    }
}
