package com.yy.hiyo.wallet.prop.handler;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class h {

    @NotNull
    private final String a;

    public h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        this.a = r2;
    }

    public final void a(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r5) {
        Intrinsics.checkNotNullParameter(r5, "result");
        if (r5.A(1) == true) goto L5;
        return;
    L5:
        if (Intrinsics.c(r5.u(), this.a) == false) goto L9;
        z.i().l(y.b(a0.p0, com.yy.hiyo.wallet.prop.gift.utils.a.a.a(r5, null)));
        return;
    }
}
