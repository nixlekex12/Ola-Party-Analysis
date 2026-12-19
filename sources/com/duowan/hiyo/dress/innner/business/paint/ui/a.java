package com.duowan.hiyo.dress.innner.business.paint.ui;

import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.duowan.hiyo.dress.innner.business.paint.ui.a$a, reason: collision with other inner class name */
    public static final class C0277a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r0, CartItem r1, com.yy.appbase.callback.b r2, String r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.p(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBuyLong");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(a r0, CartItem r1, com.yy.appbase.callback.b r2, String r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.q(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBuyShort");
        }
    }

    void d();

    void m();

    void n();

    void o();

    void p(@NotNull CartItem r1, @Nullable com.yy.appbase.callback.b<Integer> r2, @NotNull String r3);

    void q(@NotNull CartItem r1, @Nullable com.yy.appbase.callback.b<Integer> r2, @NotNull String r3);
}
