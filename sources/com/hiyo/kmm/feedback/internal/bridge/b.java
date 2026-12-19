package com.hiyo.kmm.feedback.internal.bridge;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final long a(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "format");
        Intrinsics.checkNotNullParameter(r6, "dateTime");
        Result.a r2 = Result.Companion;     // Catch: Throwable -> L9
        Date r7 = new SimpleDateFormat(r5, Locale.ENGLISH).parse(r6);     // Catch: Throwable -> L9
        if (r7 == null) goto L6;
        long r8 = r7.getTime();     // Catch: Throwable -> L9
    L7:
        Object r9 = Result.m826constructorimpl(Long.valueOf(r8));     // Catch: Throwable -> L9
    L12:
        if (Result.m832isFailureimpl(r9) == false) goto L14;
        r9 = null;
    L14:
        Long r10 = (Long) r9;
        if (r10 != null) goto L17;
        return 0;
    L17:
        return r10.longValue();
    L6:
        r8 = 0;
    L9:
        th = move-exception;
        Result.a r11 = Result.Companion;
        r9 = Result.m826constructorimpl(n.a(th));
        goto L12
    }
}
