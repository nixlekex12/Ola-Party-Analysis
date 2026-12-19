package com.yy.hiyo.channel.module.recommend.base;

import androidx.lifecycle.LiveData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface p {

    public static final class a {
        public static /* synthetic */ void a(p r0, com.yy.appbase.common.f r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            r0.b(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestFollowReminderUser");
        }
    }

    @NotNull
    LiveData<com.yy.hiyo.channel.module.recommend.base.bean.h> a();

    void b(@Nullable com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.h> r1, boolean r2);
}
