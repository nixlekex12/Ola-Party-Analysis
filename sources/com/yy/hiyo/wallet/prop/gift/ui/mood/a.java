package com.yy.hiyo.wallet.prop.gift.ui.mood;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.mood.a$a, reason: collision with other inner class name */
    public static final class C2534a {
        public static /* synthetic */ void a(a r0, k r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            r0.a(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPlayFinish");
        }
    }

    void a(@NotNull k r1, boolean r2);
}
