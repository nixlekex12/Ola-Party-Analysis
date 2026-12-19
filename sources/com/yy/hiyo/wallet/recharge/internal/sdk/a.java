package com.yy.hiyo.wallet.recharge.internal.sdk;

import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private static final C2543a b = null;

    @NotNull
    private final IAppPayService a;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.recharge.internal.sdk.a$a, reason: collision with other inner class name */
    private static final class C2543a {
        private C2543a() {
        }

        public /* synthetic */ C2543a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C2543a(null);
    }

    public a(@NotNull IAppPayService r2) {
        Intrinsics.checkNotNullParameter(r2, "sdkService");
        this.a = r2;
    }
}
