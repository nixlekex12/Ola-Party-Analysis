package com.yy.hiyo.wallet.prop.gift.ui.shootflymic;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a$a, reason: collision with other inner class name */
    public static final class C2536a {
        public static /* synthetic */ void a(a r0, i r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            r0.d(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextWithPropId");
        }
    }

    void c(@NotNull i r1);

    void d(@NotNull i r1, boolean r2);

    void e(long r1, int r3, @NotNull String r4);
}
