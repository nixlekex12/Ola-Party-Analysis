package com.yy.hiyo.bbs.bussiness.publish;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ void a(b r0, boolean r1, String r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = "";
        L6:
            r0.R1(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePostBut");
        }
    }

    void R1(boolean r1, @NotNull String r2);
}
