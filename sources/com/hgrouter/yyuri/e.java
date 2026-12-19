package com.hgrouter.yyuri;

import android.text.TextUtils;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    private final String d(String r1) {
        if (r1 != null) goto L5;
        return "";
    L5:
        return r1;
    }

    @NotNull
    public final String a(@Nullable String r4, @Nullable String r5) {
        StringBuilder r0 = new StringBuilder();
        String r1 = null;
        if (r4 == null) goto L5;
        e r2 = a;
        String r6 = r2.d(r2.c(r4));
    L6:
        r0.append(r6);
        if (r5 == null) goto L9;
        e r7 = a;
        r1 = r7.d(r7.c(r5));
    L9:
        r0.append(r1);
        return r0.toString();
    L5:
        r6 = null;
        goto L6
    }

    @NotNull
    public final String b(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == true) goto L10;
        StringBuilder r1 = new StringBuilder();
        r1.append(c(r3));
        r1.append("://");
        String r6 = null;
        if (r4 == null) goto L14;
        e r2 = a;
        String r7 = r2.d(r2.c(r4));
    L15:
        r1.append(r7);
        if (r5 == null) goto L18;
        e r8 = a;
        r6 = r8.d(r8.c(r5));
    L18:
        r1.append(r6);
        return r1.toString();
    L14:
        r7 = null;
        goto L15
    L10:
        return a(r4, r5);
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    @Nullable
    public final String c(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "s");
        if (TextUtils.isEmpty(r3) == true) goto L7;
        Locale r0 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r0, "getDefault()");
        String r4 = r3.toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toLowerCase(locale)");
        return r4;
    L7:
        return r3;
    }
}
