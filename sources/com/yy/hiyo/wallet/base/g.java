package com.yy.hiyo.wallet.base;

import android.view.ViewGroup;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface g extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(g r0, com.yy.base.callback.a r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.QI(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqAdRemoveEntrance");
        }
    }

    void Eo(@NotNull ViewGroup r1, @NotNull ViewGroup r2);

    void P8(int r1);

    void QI(@Nullable com.yy.base.callback.a<Boolean> r1);

    void UD(@NotNull com.yy.base.callback.a<Boolean> r1);
}
