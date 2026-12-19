package com.yy.hiyo.im;

import com.yy.appbase.data.ImMessageDBBean;
import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface l {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(l r0, com.yy.hiyo.im.base.m r1, ImMessageDBBean r2, com.yy.hiyo.im.base.d r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.c(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendOldIMToDbMsg");
        }
    }

    @Deprecated
    void a(@NotNull com.yy.hiyo.im.base.m r1, @Nullable com.yy.hiyo.im.base.d<com.yy.hiyo.im.base.s> r2);

    @Deprecated
    void c(@Nullable com.yy.hiyo.im.base.m r1, @Nullable ImMessageDBBean r2, @Nullable com.yy.hiyo.im.base.d<com.yy.hiyo.im.base.s> r3);

    void d(@NotNull kotlin.jvm.functions.n<? super com.yy.hiyo.im.base.m, ? super ImMessageDBBean, ? super com.yy.hiyo.im.base.d<com.yy.hiyo.im.base.s>, Boolean> r1);

    void e(@NotNull kotlin.jvm.functions.n<? super com.yy.hiyo.im.base.m, ? super ImMessageDBBean, ? super com.yy.hiyo.im.base.d<com.yy.hiyo.im.base.s>, Boolean> r1);

    void f(@Nullable ImMessageDBBean r1);

    void g(@NotNull com.yy.hiyo.im.base.e r1);

    void h(@NotNull com.yy.hiyo.im.base.e r1);

    void i(@Nullable com.yy.hiyo.im.base.m r1, @Nullable com.yy.hiyo.im.base.d<?> r2);
}
