package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class h3 extends x5 {
    public StackTraceElement[] g;

    public h3(@NotNull String r2, @NotNull String r3, @NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r2, "component");
        Intrinsics.checkNotNullParameter(r3, "eventType");
        Intrinsics.checkNotNullParameter(r4, "eventId");
        super(r4, r2, r3, r5);
    }

    public /* synthetic */ h3(String r2, String r3, String r4, String r5, int r6) {
        if ((r6 & 4) == 0) goto L5;
        String r7 = zd.a.a();
    L7:
        if ((r6 & 8) == 0) goto L9;
        r5 = null;
    L9:
        this(r2, r3, r7, r5);
        return;
    L5:
        r7 = null;
        goto L7
    }

    public h3(@NotNull Thread r8, @NotNull Throwable r9) {
        Intrinsics.checkNotNullParameter(r8, "thread");
        Intrinsics.checkNotNullParameter(r9, "error");
        super(null, "crashReporting", "CrashEvent", me.a(r8, r9), 1);
        StackTraceElement[] r10 = r9.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(r10, "error.stackTrace");
        this.g = r10;
    }
}
