package com.yy.hago.gamesdk.remotedebug;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class d implements Thread.UncaughtExceptionHandler {
    private final Thread.UncaughtExceptionHandler a;

    public d() {
        Thread.UncaughtExceptionHandler r0 = Thread.getDefaultUncaughtExceptionHandler();
        Intrinsics.d(r0, "Thread.getDefaultUncaughtExceptionHandler()");
        this.a = r0;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NotNull Thread r10, @NotNull Throwable r11) {
        Intrinsics.g(r10, "t");
        Intrinsics.g(r11, "e");
        StackTraceElement[] r0 = r11.getStackTrace();
        String r1 = h.f("\n            " + r11 + "\n\n\n            ");
        StringBuilder r2 = new StringBuilder();
        r2.append(r1);
        r2.append("--------- Stack trace ---------\n\n");
        String r3 = r2.toString();
        Intrinsics.d(r0, "arr");
        int r4 = r0.length;
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r6 >= r4) goto L6;
        r3 = r3 + "    " + r0[r6] + '\n';
        r6 = r6 + 1;
        goto L4
    L6:
        String r7 = (r3 + "-------------------------------\n\n") + "--------- Cause ---------\n\n";
        Throwable r8 = r11.getCause();
        if (r8 == null) goto L11;
        StringBuilder r9 = new StringBuilder();
        r9.append(r7);
        r9.append(h.f("\n                " + r8 + "\n\n\n                "));
        r7 = r9.toString();
        StackTraceElement[] r12 = r8.getStackTrace();
        Intrinsics.d(r12, "arr");
        int r13 = r12.length;
    L9:
        if (r5 >= r13) goto L11;
        r7 = r7 + "    " + r12[r5] + '\n';
        r5 = r5 + 1;
    L11:
        String r14 = r7 + "-------------------------------\n\n";
        Log.e("GameSdkExceptionHandler", r14);
        RemoteGameDebugService.k.g(r14);
        Thread.sleep(500);
        this.a.uncaughtException(r10, r11);
    }
}
