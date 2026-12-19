package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class m1 extends a {
    public m1() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_NEARBY_PEOPLE_MSG;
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
        JSONObject r3 = com.yy.base.utils.json.a.f(r2);
        parseBoolValueToKeysAndValues(r3, "isopen");
        parseIntValueToKeysAndValues(r3, "distance");
        return;
    L4:
        if (r2.length() == 0) goto L7;
        r0 = false;
        goto L8
    }
}
