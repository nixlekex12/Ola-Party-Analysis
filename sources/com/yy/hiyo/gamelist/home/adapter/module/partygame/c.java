package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface c {

    public static final class a {
        public static /* synthetic */ void a(c r0, com.yy.base.callback.a r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            r0.l9(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
        }
    }

    void M();

    void l9(@Nullable com.yy.base.callback.a<Boolean> r1, boolean r2);

    void pause();

    boolean q6();

    void setShowListCallback(@Nullable com.yy.base.callback.a<Boolean> r1);

    void show();

    void stopAnimation();
}
