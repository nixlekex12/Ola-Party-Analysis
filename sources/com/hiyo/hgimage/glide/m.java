package com.hiyo.hgimage.glide;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface m {

    public static final class a {
        public static /* synthetic */ void a(m r0, long r1, Runnable r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 1) == 0) goto L6;
            r1 = 0;
        L6:
            r0.b(r1, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doOnMain");
        }

        public static /* synthetic */ void b(m r0, long r1, Runnable r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 1) == 0) goto L6;
            r1 = 0;
        L6:
            r0.a(r1, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doOnWork");
        }
    }

    void a(long r1, @NotNull Runnable r3);

    void b(long r1, @NotNull Runnable r3);
}
