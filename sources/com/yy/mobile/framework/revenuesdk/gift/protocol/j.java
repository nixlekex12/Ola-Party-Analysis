package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class j extends com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a {

    @NotNull
    private static final a e = null;

    @NotNull
    private final com.yy.mobile.framework.revenuesdk.gift.requestparam.c b;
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

    public j(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.c r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "seq");
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a
    public void a() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", 1083);     // Catch: JSONException -> L12
        r0.put("seq", this.d);     // Catch: JSONException -> L12
        r0.put("uid", this.b.c());     // Catch: JSONException -> L12
        r0.put("appId", this.c);     // Catch: JSONException -> L12
        r0.put("usedChannel", this.b.d());     // Catch: JSONException -> L12
        r0.put("propId", this.b.b());     // Catch: JSONException -> L12
        if ((!this.b.a().isEmpty()) == false) goto L10;
        List<Integer> r2 = this.b.a();     // Catch: JSONException -> L12
        JSONArray r3 = new JSONArray();     // Catch: JSONException -> L12
        Iterator<T> r4 = r2.iterator();     // Catch: JSONException -> L12
    L7:
        if (r4.hasNext() == false) goto L9;
        r3.put(((Number) r4.next()).intValue());     // Catch: JSONException -> L12
        goto L7
    L9:
        r0.put("partTypeList", r3);     // Catch: JSONException -> L12
    L10:
        String r1 = r0.toString();     // Catch: JSONException -> L12
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObj.toString()");     // Catch: JSONException -> L12
    L14:
        this.a = new com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.b(1083, this.c, 0, "", "", r1);
        return;
    L12:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetPropsPartsRequest", "constructPSCIMessageRequest error.", e);
        r1 = "";
        goto L14
    }
}
