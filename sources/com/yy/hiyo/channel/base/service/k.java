package com.yy.hiyo.channel.base.service;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface k {

    public interface a {
        void a(@Nullable com.yy.hiyo.channel.base.bean.barrage.a r1);
    }

    public static final class b {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ androidx.lifecycle.t a(k r0, com.yy.appbase.callback.b r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L12;
            if ((r3 & 1) == 0) goto L7;
            r1 = null;
        L7:
            if ((r3 & 2) == 0) goto L10;
            r2 = false;
        L10:
            return r0.e(r1, r2);
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBarrageConfig");
        }
    }

    void a();

    void b(@Nullable a r1);

    void c(@Nullable a r1);

    void d(@NotNull String r1, @Nullable String r2, @Nullable com.yy.appbase.callback.b<Long> r3);

    @Nullable
    androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.video.a> e(@Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.video.a> r1, boolean r2);

    void onDestroy();
}
