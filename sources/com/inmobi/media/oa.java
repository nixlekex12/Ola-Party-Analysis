package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class oa extends p9 {

    @Nullable
    public final String h;

    @NotNull
    public final String i;

    public oa(@NotNull String r2, @Nullable String r3, @NotNull String r4, int r5, @NotNull String r6, @Nullable Map<String, String> r7) {
        Intrinsics.checkNotNullParameter(r2, "vendorKey");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r6, "eventType");
        super(r4, r5, r6, r7);
        this.i = r2;
        this.h = r3;
    }

    @Override // com.inmobi.media.p9
    @NotNull
    public String toString() {
        JSONObject r0 = new JSONObject();
        r0.put("type", this.a);     // Catch: JSONException -> L15
        r0.put(RemoteMessageConst.Notification.URL, this.e);     // Catch: JSONException -> L15
        r0.put("eventType", this.c);     // Catch: JSONException -> L15
        r0.put("eventId", this.b);     // Catch: JSONException -> L15
        if (r2.a(this.i) == false) goto L7;
        r0.put("vendorKey", this.i);     // Catch: JSONException -> L15
    L7:
        if (r2.a(this.h) == false) goto L9;
        r0.put("verificationParams", this.h);     // Catch: JSONException -> L15
    L9:
        Map<String, String> r1 = this.d;     // Catch: JSONException -> L15
        ha r3 = ha.a;     // Catch: JSONException -> L15
        if (r1 != null) goto L12;
        r1 = new HashMap();     // Catch: JSONException -> L15
    L12:
        r0.put("extras", r3.a(r1, ","));     // Catch: JSONException -> L15
        String r2 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "trackerJson.toString()");
        return r2;
    L15:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("oa", "TAG");
        w5.a.a(new g2(e));
        return "";
    }
}
