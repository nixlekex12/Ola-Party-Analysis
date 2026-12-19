package com.yy.appbase.unifyconfig.config;

import androidx.annotation.NonNull;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Triple;

/* JADX INFO: loaded from: classes5.dex */
public class qa extends a {
    private volatile RpcConfigData a;
    private final Map<String, String> b;

    public qa() {
        this.b = new ConcurrentHashMap();
    }

    private void a() {
        List<String> r1 = null;
        if (this.a != null) goto L5;
        List<String> r0 = null;
    L7:
        if (this.a == null) goto L10;
        r1 = this.a.http;
    L10:
        if (r0 == null) goto L15;
        Iterator<String> r2 = r0.iterator();
    L13:
        if (r2.hasNext() == false) goto L15;
        this.b.put(r2.next(), "ws");
    L15:
        if (r1 == null) goto L20;
        Iterator<String> r3 = r1.iterator();
    L18:
        if (r3.hasNext() == false) goto L23;
        this.b.put(r3.next(), "http");
        goto L18
    L23:
        return;
    L20:
        return;
    L5:
        r0 = this.a.ws;
        goto L7
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public com.yy.base.iboss.a answer(@NonNull com.yy.base.iboss.b r6) {
        if (this.a == null) goto L14;
        String r1 = null;
        if (r6.c() == null) goto L7;
        Object r0 = r6.c().get("method");
    L8:
        int r2 = this.a.wsThreshold;
        float r3 = this.a.ws2HttpRatio;
        if ((r0 instanceof String) == false) goto L12;
        r1 = this.b.get(r0);
    L12:
        return new com.yy.base.iboss.a(r6, new Triple(Integer.valueOf(r2), Float.valueOf(r3), r1));
    L7:
        r0 = null;
        goto L8
    L14:
        return super.answer(r6);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.RPC_RELATED_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r5) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("RpcRelatedConfig", " lang = " + SystemUtils.f(), new Object[0]);
        com.yy.base.logger.m.l("RpcRelatedConfig", " ws http config = " + r5, new Object[0]);
    L5:
        this.a = (RpcConfigData) com.yy.base.utils.json.a.j(r5, RpcConfigData.class);
        com.yy.base.utils.d1.u("heart_use_old_online", this.a.useOldOnline);
        com.yy.base.utils.d1.x("rpc_callback_timeout", this.a.callbackTimeout);
        a();
    }
}
