package com.yy.hiyo.teamup.list.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class Match extends FilterContentBean {
    public Match(@NotNull String r2, @NotNull String r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "filed");
        Intrinsics.checkNotNullParameter(r3, "name");
        super(r2, r3, r4, r5);
    }

    public /* synthetic */ Match(String r2, String r3, boolean r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = false;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = false;
    L8:
        this(r2, r3, r4, r5);
    }
}
