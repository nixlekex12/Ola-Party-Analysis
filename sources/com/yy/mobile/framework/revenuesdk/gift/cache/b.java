package com.yy.mobile.framework.revenuesdk.gift.cache;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {
    @NotNull
    public static final String a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
    L11:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("GiftListCache", "reduceJsonMsg fail: message=" + e.getMessage());
        return "";
    L4:
        if (r3.length() != 0) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L9;
        return "";
    L9:
        JSONObject r2 = new JSONObject(r3);     // Catch: JSONException -> L11
        r2.remove("compressData");     // Catch: JSONException -> L11
        String r4 = r2.toString();     // Catch: JSONException -> L11
        Intrinsics.checkNotNullExpressionValue(r4, "jsonObj.toString()");     // Catch: JSONException -> L11
        return r4;
    L6:
        r1 = false;
        goto L7
    }
}
