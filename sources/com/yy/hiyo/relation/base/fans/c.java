package com.yy.hiyo.relation.base.fans;

import com.yy.appbase.data.n;
import com.yy.appbase.ui.dialog.h0;
import com.yy.framework.core.ui.dialog.frame.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface c {

    public static final class a {
        public static /* synthetic */ void a(c r0, com.yy.appbase.callback.b r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            r0.a(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRefresh");
        }
    }

    void a(@Nullable com.yy.appbase.callback.b<n<b>> r1, boolean r2);

    void b(@Nullable com.yy.appbase.callback.b<n<b>> r1);

    void c(@NotNull h r1, @Nullable b r2, @Nullable h0 r3);
}
