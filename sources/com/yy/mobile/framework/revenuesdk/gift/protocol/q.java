package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class q extends com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a {

    @NotNull
    private static final a e = null;

    @NotNull
    private final com.yy.mobile.framework.revenuesdk.gift.requestparam.l b;
    private final int c;

    @NotNull
    private final String d;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public q(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.l r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "seq");
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a
    public void a() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", 1086);     // Catch: JSONException -> L5
        r0.put("seq", this.d);     // Catch: JSONException -> L5
        r0.put("uid", this.b.b());     // Catch: JSONException -> L5
        r0.put("appId", this.c);     // Catch: JSONException -> L5
        r0.put("compress", 1);     // Catch: JSONException -> L5
        r0.put("currencyType", this.b.a());     // Catch: JSONException -> L5
        r0.put("usedChannel", this.b.c());     // Catch: JSONException -> L5
        String r1 = r0.toString();     // Catch: JSONException -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObj.toString()");     // Catch: JSONException -> L5
    L7:
        int r3 = this.c;
        this.a = new com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.b(1086, r3, 0, "", "", r1);
        return;
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("PropsDynamicResourceRequest", "constructPSCIMessageRequest error.", e);
        r1 = "";
        goto L7
    }
}
