package com.yy.hiyo.wallet.base;

import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.GiftPanelAction;
import com.yy.hiyo.wallet.base.bean.ActRevenueData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b extends com.yy.appbase.service.x<ActRevenueData> {

    public static final class a {
        public static /* synthetic */ void a(b r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = false;
        L6:
            r0.md(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqCoupData");
        }
    }

    void LF();

    void O1(@Nullable String r1, @Nullable com.yy.hiyo.wallet.base.action.c r2, @Nullable com.yy.base.callback.a<GiftPanelAction> r3, boolean r4);

    void PC(@Nullable String r1, @Nullable com.yy.hiyo.wallet.base.action.c r2, @Nullable com.yy.base.callback.a<ActivityActionList> r3);

    void gD(@NotNull ActivityAction r1);

    void md(boolean r1);

    boolean tj();
}
