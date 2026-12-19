package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i5 extends a {
    public i5() {
    }

    @NotNull
    public final String a() {
        String r0 = getStringValue("guestDeepLink", "");
        Intrinsics.checkNotNullExpressionValue(r0, "getStringValue(KEY_GUEST_DEEPLINK, \"\")");
        return r0;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GUEST_LOGIN_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (r2 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        parseStringValueToKeysAndValues(com.yy.base.utils.json.a.f(r2), "guestDeepLink");
        return;
    L4:
        if (kotlin.text.h.C(r2) == true) goto L7;
        r0 = false;
        goto L8
    }
}
