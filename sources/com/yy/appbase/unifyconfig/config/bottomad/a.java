package com.yy.appbase.unifyconfig.config.bottomad;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.logger.m;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.appbase.unifyconfig.config.a {
    public BottomAdData a;

    public a() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.BOTTOM_TAB_CLICK_AD;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        BottomAdData r5 = (BottomAdData) com.yy.base.utils.json.a.j(r4, BottomAdData.class);     // Catch: Exception -> L8
        this.a = r5;     // Catch: Exception -> L8
        if (r5 == null) goto L13;
        List<BottomAdData.BottomItem> r6 = r5.items;     // Catch: Exception -> L8
        if (r6 == null) goto L14;
        r6.isEmpty();     // Catch: Exception -> L8
        return;
    L14:
        return;
    L13:
        return;
    L8:
        e = move-exception;
        m.c("BottomAdConfig", "parse bottom config error: %s", e, new Object[0]);
    }
}
