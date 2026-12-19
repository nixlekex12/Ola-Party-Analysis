package com.yy.mobile.framework.revenuesdk.gift.protocol;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class m extends com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a {

    @NotNull
    public static final a b = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public m(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.m r2) {
        Intrinsics.checkNotNullParameter(r2, "params");
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a
    public void a() {
        new JSONObject().put("cmd", 1047);     // Catch: Exception -> L5
        throw null;     // Catch: Exception -> L5
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetUserCouponStoreRequest", "constructPSCIMessageRequest error.", e);
        throw null;
    }
}
