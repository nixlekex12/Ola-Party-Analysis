package com.yy.im.chatim.ui;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface c {

    public static final class a {
        public static /* synthetic */ void a(c r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = true;
        L6:
            r0.lq(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: leaveRoom");
        }

        public static void b(@NotNull c r0, int r1) {
        }
    }

    boolean Nz();

    void k1(int r1);

    void lq(boolean r1);
}
