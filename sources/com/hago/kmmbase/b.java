package com.hago.kmmbase;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b {

    @Metadata
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Base64Mode.values().length];
            r0[Base64Mode.DEFAULT.ordinal()] = 1;
            r0[Base64Mode.NO_WRAP.ordinal()] = 2;
            a = r0;
        }
    }

    public static final int a(@NotNull Base64Mode r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r3 = a.a[r2.ordinal()];
        if (r3 == 1) goto L8;
        if (r3 != 2) goto L7;
        return 2;
    L7:
        throw new NoWhenBranchMatchedException();
    L8:
        return 0;
    }
}
