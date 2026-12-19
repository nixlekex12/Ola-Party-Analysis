package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class k {

    @NotNull
    private static final a f = null;

    @Nullable
    private final String a;
    private int b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @NotNull
    private final List<GetPropsPartsResult.PropsPart> e;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public k(@Nullable String r2) {
        this.a = r2;
        this.c = "";
        this.d = "";
        this.e = new ArrayList();
        f(r2);
    }

    @NotNull
    public final GetPropsPartsResult a() {
        return new GetPropsPartsResult(this.b, this.c, this.e);
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    public final boolean e() {
        if (this.b == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void f(@Nullable String r24) {
        if (r24 != null) goto L5;
    L8:
        boolean r4 = true;
    L10:
        if (r4 == false) goto L39;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("GetPropsPartsResponse", "parserResponse fail: jsonMsg is null or empty!");
        return;
    L39:
        JSONObject r5 = new JSONObject(r24);     // Catch: JSONException -> L36
        this.b = r5.optInt("result", this.b);     // Catch: JSONException -> L36
        String r0 = r5.optString(CrashHianalyticsData.MESSAGE, this.c);     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r0, "jsonObj.optString(\"message\", message)");     // Catch: JSONException -> L36
        this.c = r0;     // Catch: JSONException -> L36
        String r1 = r5.optString("seq", this.d);     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObj.optString(\"seq\", seq)");     // Catch: JSONException -> L36
        this.d = r1;     // Catch: JSONException -> L36
        this.e.clear();     // Catch: JSONException -> L36
        JSONArray r2 = r5.optJSONArray("propsParts");     // Catch: JSONException -> L36
        if (r2 == null) goto L45;
        int r6 = r2.length();     // Catch: JSONException -> L36
        int r7 = 0;
    L16:
        if (r7 >= r6) goto L46;
        JSONObject r8 = r2.optJSONObject(r7);     // Catch: JSONException -> L36
        if (r8 == null) goto L35;
        List<GetPropsPartsResult.PropsPart> r9 = this.e;     // Catch: JSONException -> L36
        long r11 = r8.optLong("partId");     // Catch: JSONException -> L36
        GetPropsPartsResult.PartType r13 = com.yy.mobile.framework.revenuesdk.gift.callbackresult.c.b(r8.optInt("partType"));     // Catch: JSONException -> L36
        String r10 = r8.optString("partName");     // Catch: JSONException -> L36
        if (r10 != null) goto L23;
    L26:
        boolean r12 = true;
    L27:
        if (r12 == false) goto L29;
        Map r14 = j0.h();     // Catch: JSONException -> L36
    L34:
        int r15 = r8.optInt("currencyType");     // Catch: JSONException -> L36
        String r3 = r8.optString(RemoteMessageConst.Notification.ICON);     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r3, "propsPartJson.optString(\"icon\")");     // Catch: JSONException -> L36
        String r16 = r8.optString("svga");     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r16, "propsPartJson.optString(\"svga\")");     // Catch: JSONException -> L36
        GetPropsPartsResult.PartStatus r18 = com.yy.mobile.framework.revenuesdk.gift.callbackresult.c.a(r8.optInt("status"));     // Catch: JSONException -> L36
        int r19 = r8.optInt("num");     // Catch: JSONException -> L36
        int r20 = r8.optInt("price");     // Catch: JSONException -> L36
        String r17 = r8.optString("img");     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r17, "propsPartJson.optString(\"img\")");     // Catch: JSONException -> L36
        String r21 = r8.optString("expand");     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r21, "propsPartJson.optString(\"expand\")");     // Catch: JSONException -> L36
        r9.add(new GetPropsPartsResult.PropsPart(r11, r13, r14, r15, r3, r16, r18, r19, r20, r17, r21));     // Catch: JSONException -> L36
        goto L35
    L29:
        LinkedHashMap r110 = new LinkedHashMap();     // Catch: JSONException -> L36
        JSONObject r111 = new JSONObject(r10);     // Catch: JSONException -> L36
        Iterator<String> r22 = r111.keys();     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r22, "partNameObj.keys()");     // Catch: JSONException -> L36
    L31:
        if (r22.hasNext() == false) goto L33;
        String r112 = r22.next();     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r112, "key");     // Catch: JSONException -> L36
        String r23 = r111.optString(r112);     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r23, "partNameObj.optString(key)");     // Catch: JSONException -> L36
        r110.put(r112, r23);     // Catch: JSONException -> L36
        goto L31
    L33:
        r14 = r110;
        goto L34
    L23:
        if (r10.length() == 0) goto L26;
        r12 = false;
    L35:
        r7 = r7 + 1;
        goto L16
    L46:
        return;
    L45:
        return;
    L36:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetPropsPartsResponse", "parserResponse fail", e);
        return;
    L5:
        if (r24.length() == 0) goto L8;
        r4 = false;
        goto L10
    }
}
