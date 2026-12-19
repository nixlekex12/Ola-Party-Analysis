package com.hiyo.hgimage.glide;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface j {

    public static final class a {
        public static /* synthetic */ void a(j r0, String r1, String r2, Throwable r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.error(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
        }
    }

    void debug(@NotNull String r1, @NotNull String r2);

    void error(@NotNull String r1, @NotNull String r2, @Nullable Throwable r3);

    void info(@NotNull String r1, @NotNull String r2);
}
