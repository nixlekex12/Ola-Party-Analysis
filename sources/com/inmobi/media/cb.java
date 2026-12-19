package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class cb {
    @JvmStatic
    public static final boolean a(@Nullable Context r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "permission");
        if (r1 != null) goto L10;
        return false;
    L10:
        if (r1.checkCallingOrSelfPermission(r2) != 0) goto L12;
        return true;
    L12:
        return false;
    L8:
        Intrinsics.o("Exception occurred while checking for permission ", r2);
        return false;
    }
}
