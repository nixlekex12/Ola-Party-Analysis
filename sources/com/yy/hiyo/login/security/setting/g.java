package com.yy.hiyo.login.security.setting;

import android.view.View;
import com.yy.appbase.service.n0;
import com.yy.framework.core.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface g extends n0 {

    public static final class a {
        @NotNull
        public static m a(@NotNull g r0) {
            return n0.a.a(r0);
        }

        public static /* synthetic */ void b(g r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = true;
        L6:
            r0.hD(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openSecurityCenter");
        }
    }

    void hD(boolean r1);

    void rC();

    @NotNull
    View wy();
}
