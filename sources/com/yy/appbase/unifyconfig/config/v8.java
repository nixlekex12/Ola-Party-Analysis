package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class v8 extends a {
    public v8() {
    }

    public final boolean a() {
        return getBoolValue("is_open", false);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PEOPLE_ENTER_ROOM_TIP;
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
        parseBoolValueToKeysAndValues(com.yy.base.utils.json.a.f(r2), "is_open");
        return;
    L4:
        if (kotlin.text.h.C(r2) == true) goto L7;
        r0 = false;
        goto L8
    }
}
