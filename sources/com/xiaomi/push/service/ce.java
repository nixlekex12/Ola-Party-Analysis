package com.xiaomi.push.service;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class ce extends com.xiaomi.push.bu {
    final /* synthetic */ XMPushService a;

    ce(XMPushService r1, Map r2, int r3, String r4, com.xiaomi.push.bw r5) {
        this.a = r1;
        super(r2, r3, r4, r5);
    }

    @Override // com.xiaomi.push.bu
    /* JADX INFO: renamed from: a */
    public byte[] mo399a() {
        com.xiaomi.push.au.b r0 = new com.xiaomi.push.au.b();     // Catch: Exception -> L4
        r0.a(bn.a().m666a());     // Catch: Exception -> L4
        return r0.m549a();
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("getOBBString err: " + e.toString());
        return null;
    }
}
