package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class q8 extends a {

    @NotNull
    private final String a;

    public q8() {
        this.a = "ChannelPackageDeepLinkConfig";
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PACKAGE_CHANNEL_DEEP_LINK;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r7) {
        if (r7 != null) goto L19;
        return;
    L19:
        JSONObject r8 = com.yy.base.utils.json.a.f(r7).optJSONObject("deepLinkMap");     // Catch: Exception -> L16
        if (r8 == null) goto L27;
        Iterator<String> r1 = r8.keys();     // Catch: Exception -> L16
    L8:
        if (r1.hasNext() == false) goto L28;
        String r2 = r1.next();     // Catch: Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r2, "iterator.next()");     // Catch: Exception -> L16
        String r3 = r2;     // Catch: Exception -> L16
        String r4 = r8.optString(r3, "");     // Catch: Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r4, "json.optString(key, \"\")");     // Catch: Exception -> L16
        if (r4.length() <= 0) goto L12;
        boolean r5 = true;
    L13:
        if (r5 == false) goto L8;
        HashMap<String, Object> r6 = this.mKeyAndValues;     // Catch: Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r6, "mKeyAndValues");     // Catch: Exception -> L16
        r6.put(r3, r4);     // Catch: Exception -> L16
        goto L8
    L12:
        r5 = false;
        goto L13
    L28:
        return;
    L27:
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.c(this.a, "parseConfig error", e, new Object[0]);
    }
}
