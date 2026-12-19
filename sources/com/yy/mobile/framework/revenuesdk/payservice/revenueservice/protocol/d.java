package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b {

    @NotNull
    private final com.yy.mobile.framework.revenuesdk.payapi.request.b a;

    public d(@NotNull com.yy.mobile.framework.revenuesdk.payapi.request.b r2) {
        Intrinsics.checkNotNullParameter(r2, "reqParam");
        this.a = r2;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b
    @NotNull
    public String getProtocol() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", 1025);
        r0.put("uid", this.a.q());
        r0.put("appId", this.a.b());
        r0.put("usedChannel", this.a.r());
        r0.put("seq", this.a.l());
        r0.put("srcCurrencyType", this.a.M());
        r0.put("destCurrencyType", this.a.K());
        r0.put("amount", this.a.I());
        r0.put("configId", this.a.J());
        r0.put("expand", this.a.g());
        r0.put("ip", this.a.L());
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "jMsg.toString()");
        return r1;
    }
}
