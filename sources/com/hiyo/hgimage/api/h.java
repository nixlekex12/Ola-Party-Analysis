package com.hiyo.hgimage.api;

import com.bumptech.glide.Priority;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ImageLoadPriority.values().length];
            r0[ImageLoadPriority.IMMEDIATE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[ImageLoadPriority.HIGH.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[ImageLoadPriority.NORMAL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[ImageLoadPriority.LOW.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    @NotNull
    public static final Priority a(@NotNull ImageLoadPriority r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        int r2 = a.a[r1.ordinal()];
        if (r2 == 1) goto L16;
        if (r2 == 2) goto L19;
        if (r2 == 3) goto L18;
        if (r2 != 4) goto L12;
        return Priority.LOW;
    L12:
        throw new NoWhenBranchMatchedException();
    L18:
        return Priority.NORMAL;
    L19:
        return Priority.HIGH;
    L16:
        return Priority.IMMEDIATE;
    }
}
