package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class qd {
    public static final short a(@NotNull g4 r1) {
        Intrinsics.checkNotNullParameter(r1, "errorCode");
        int r2 = r1.ordinal();
        if (r2 == 0) goto L11;
        switch(r2) {
            case 12: goto L10;
            case 13: goto L9;
            case 14: goto L8;
            case 15: goto L7;
            case 16: goto L6;
            default: goto L11;
        };
    L6:
        return 2127;
    L7:
        return 2126;
    L8:
        return 2125;
    L9:
        return 2124;
    L10:
        return 2123;
    L11:
        return 2122;
    }
}
