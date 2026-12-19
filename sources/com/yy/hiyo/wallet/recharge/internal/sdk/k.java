package com.yy.hiyo.wallet.recharge.internal.sdk;

import com.yy.hiyo.wallet.revenuesdk.RevenueSdkProxy;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    @NotNull
    private final IAppPayService a;

    @NotNull
    private final com.yy.mobile.framework.revenuesdk.d b;

    public k(@NotNull IAppPayService r2, @NotNull com.yy.mobile.framework.revenuesdk.d r3) {
        Intrinsics.checkNotNullParameter(r2, "service");
        Intrinsics.checkNotNullParameter(r3, "config");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ k(IAppPayService r1, com.yy.mobile.framework.revenuesdk.d r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = RevenueSdkProxy.h().g();
        Intrinsics.checkNotNullExpressionValue(r2, "getInstance().config");
    L5:
        this(r1, r2);
    }

    @NotNull
    public final com.yy.mobile.framework.revenuesdk.d a() {
        return this.b;
    }

    @NotNull
    public final IAppPayService b() {
        return this.a;
    }
}
