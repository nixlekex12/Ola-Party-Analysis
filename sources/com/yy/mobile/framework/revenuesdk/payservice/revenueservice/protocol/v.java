package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class v implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b {

    @NotNull
    private com.yy.mobile.framework.revenuesdk.payapi.request.i a;

    public v(@NotNull com.yy.mobile.framework.revenuesdk.payapi.request.i r2) {
        Intrinsics.checkNotNullParameter(r2, "reqParam");
        this.a = r2;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b
    @NotNull
    public String getProtocol() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", 1054);
        r0.put("uid", this.a.q());
        r0.put("usedChannel", this.a.r());
        r0.put("appId", this.a.b());
        r0.put("seq", this.a.l());
        r0.put("status", this.a.M());
        r0.put("pagesize", this.a.K());
        r0.put("page", this.a.J());
        r0.put("startTime", this.a.L());
        r0.put("endTime", this.a.I());
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "jMsg.toString()");
        return r1;
    }
}
