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
public final class c extends com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a {

    @NotNull
    private static final a e = null;

    @NotNull
    private final com.yy.mobile.framework.revenuesdk.gift.requestparam.a b;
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

    public c(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.a r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "seq");
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a
    public void a() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", 1080);     // Catch: JSONException -> L17
        r0.put("seq", this.d);     // Catch: JSONException -> L17
        r0.put("uid", this.b.g());     // Catch: JSONException -> L17
        r0.put("appId", this.c);     // Catch: JSONException -> L17
        r0.put("usedChannel", 10002);     // Catch: JSONException -> L17
        r0.put("pluginId", this.b.d());     // Catch: JSONException -> L17
        r0.put("sceneId", this.b.e());     // Catch: JSONException -> L17
        boolean r2 = true;
        if (this.b.c().length() <= 0) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L10;
        r0.put("gameId", this.b.c());     // Catch: JSONException -> L17
    L10:
        if (this.b.b().length() > 0) goto L13;
        r2 = false;
    L13:
        if (r2 == false) goto L15;
        r0.put("expand", this.b.b());     // Catch: JSONException -> L17
    L15:
        String r3 = r0.toString();     // Catch: JSONException -> L17
        Intrinsics.checkNotNullExpressionValue(r3, "jsonObj.toString()");     // Catch: JSONException -> L17
    L19:
        int r4 = this.c;
        String r5 = this.b.f();
        this.a = new com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.b(1080, r4, 0, r5, "", r3);
        return;
    L6:
        r1 = false;
    L17:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetClientChannelMappingRequest", "constructPSCIMessageRequest error.", e);
        r3 = "";
        goto L19
    }
}
