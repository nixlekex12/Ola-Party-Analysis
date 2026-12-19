package com.yy.hiyo.channel.base;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j {
    public static final boolean a(@NotNull EnterParam r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (r3.entry != 24) goto L9;
        Integer r4 = (Integer) r3.getExtra("pluginType", 0);
        if (r4 == null) goto L9;
        if (r4.intValue() != 14) goto L9;
        return false;
    L9:
        return true;
    }
}
