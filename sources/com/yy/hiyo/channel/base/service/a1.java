package com.yy.hiyo.channel.base.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface a1 extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a1 r0, String r1, com.yy.hiyo.channel.base.bean.c1 r2, com.yy.appbase.callback.b r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.DC(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changePaidLiveSetting");
        }
    }

    void DC(@NotNull String r1, @NotNull com.yy.hiyo.channel.base.bean.c1 r2, @Nullable com.yy.appbase.callback.b<Unit> r3);

    void LK(@NotNull String r1, long r2, @Nullable com.yy.appbase.callback.b<Unit> r4);

    void c7(@NotNull String r1, @NotNull com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.b1> r2);

    @NotNull
    PaidLiveData zI(@NotNull String r1);

    void zs(@NotNull String r1, @NotNull Function1<? super com.yy.hiyo.channel.base.bean.d1, Unit> r2);
}
