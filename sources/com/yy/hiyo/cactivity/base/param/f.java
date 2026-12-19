package com.yy.hiyo.cactivity.base.param;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public static final /* synthetic */ int a(String r0) {
        return b(r0);
    }

    private static final int b(String r3) {
        String r4 = r3.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int r0 = r4.hashCode();
        if (r0 == (-1352294148)) goto L15;
        if (r0 != 3029737) goto L7;
        r4.equals("book");
        return 0;
    L7:
        if (r0 == 93223517) goto L10;
        return 0;
    L10:
        if (r4.equals("award") == false) goto L22;
        return 2;
    L22:
        return 0;
    L15:
        if (r4.equals("create") == false) goto L23;
        return 1;
    L23:
        return 0;
    }
}
