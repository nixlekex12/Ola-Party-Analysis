package com.yy.hiyo.pk.base.audio;

import kotlin.Unit;
import kotlin.jvm.functions.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface d {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(d r0, String r1, n r2, int r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 2) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 4) == 0) goto L9;
            r3 = 0;
        L9:
            r0.K1(r1, r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqJoin");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(d r0, String r1, n r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.n7(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqPkStatus");
        }
    }

    void K1(@NotNull String r1, @Nullable n<? super Integer, ? super String, ? super Long, Unit> r2, int r3);

    void g1(@NotNull String r1);

    void he(@NotNull e r1);

    void n7(@NotNull String r1, @Nullable n<? super Integer, ? super String, ? super com.yy.hiyo.pk.base.audio.bean.n, Unit> r2);
}
