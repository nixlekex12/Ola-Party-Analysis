package com.yy.hiyo.cactivity.create;

import com.yy.framework.core.ui.g0;

/* JADX INFO: loaded from: classes6.dex */
public interface d0 extends g0 {

    public static final class a {
        public static /* synthetic */ void a(d0 r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = false;
        L6:
            r0.Le(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideEditWindow");
        }
    }

    void Le(boolean r1);

    void Uf();

    void qh();
}
