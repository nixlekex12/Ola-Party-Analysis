package com.yy.hiyo.channel.module.recommend.base;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface f extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(f r0, Boolean r1, Boolean r2, int r3, Object r4) {
            if (r4 != null) goto L12;
            if ((r3 & 1) == 0) goto L7;
            r1 = null;
        L7:
            if ((r3 & 2) == 0) goto L9;
            r2 = Boolean.FALSE;
        L9:
            r0.vn(r1, r2);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jumpLeaderboardWeb");
        }
    }

    @NotNull
    OlaTabStatus Lo();

    @NotNull
    l OC();

    void Uw();

    @NotNull
    com.yy.hiyo.channel.module.recommend.base.backflow.a la();

    @NotNull
    t n6();

    @NotNull
    m ri();

    void vn(@Nullable Boolean r1, @Nullable Boolean r2);

    @NotNull
    p wa();
}
