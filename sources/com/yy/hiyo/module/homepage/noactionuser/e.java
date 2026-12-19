package com.yy.hiyo.module.homepage.noactionuser;

import android.content.Context;
import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface e {

    public static final class a {
        public static /* synthetic */ void a(e r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = true;
        L6:
            r0.a(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closePanel");
        }
    }

    void a(boolean r1);

    boolean b(@NotNull View r1);

    @NotNull
    Context getContext();
}
