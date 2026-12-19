package com.yy.hiyo.channel.module.recommend.base;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface m {

    public static final class a {
        public static /* synthetic */ void a(m r1, com.yy.appbase.common.f r2, boolean r3, boolean r4, com.yy.hiyo.channel.module.recommend.base.bean.d r5, int r6, Object r7) {
            if (r7 != null) goto L12;
            if ((r6 & 2) == 0) goto L7;
            r3 = false;
        L7:
            if ((r6 & 4) == 0) goto L9;
            r4 = false;
        L9:
            r1.a(r2, r3, r4, r5);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTabs");
        }
    }

    void a(@Nullable com.yy.appbase.common.f<List<com.yy.appbase.recommend.bean.p>> r1, boolean r2, boolean r3, @NotNull com.yy.hiyo.channel.module.recommend.base.bean.d r4);
}
