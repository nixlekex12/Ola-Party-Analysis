package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class bb extends com.yy.appbase.unifyconfig.config.a {
    private Map<String, List<String>> a;

    class a extends com.google.gson.reflect.a<HashMap<String, ArrayList<String>>> {
        final /* synthetic */ bb a;

        a(bb r1) {
            this.a = r1;
        }
    }

    public bb() {
    }

    public Map<String, List<String>> a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.SHARE_CHANNEL_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r5) {
        if (com.yy.base.g.f == false) goto L7;
        if (r5 == null) goto L7;
        com.yy.base.logger.m.l("ShareChannelConfig", "country code: " + SystemUtils.e(), new Object[0]);
        com.yy.base.logger.m.l("ShareChannelConfig", "configs = " + r5, new Object[0]);
    L7:
        if (com.yy.base.utils.p1.E(r5) == false) goto L14;
        return;
    L14:
        this.a = (Map) com.yy.base.utils.json.a.k(r5, new a(this).getType());     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.c("ShareChannelConfig", "parseConfig error", e, new Object[0]);
    }
}
