package com.duowan.hiyo.virtualscene.base;

import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.game.service.callback.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ void a(b r0, int r1, n r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.a(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: leaveVirtualScene");
        }
    }

    void a(int r1, @Nullable n r2);

    void b(@NotNull com.duowan.hiyo.virtualscene.d r1);

    void c(@NotNull String r1, @NotNull String r2, @NotNull String r3);

    @Nullable
    p e();

    @NotNull
    String f();

    @NotNull
    String getSessionId();

    void h(@NotNull com.duowan.hiyo.virtualscene.base.bean.b r1, @Nullable com.duowan.hiyo.virtualscene.base.a r2);

    @NotNull
    com.duowan.hiyo.virtualscene.c i();
}
