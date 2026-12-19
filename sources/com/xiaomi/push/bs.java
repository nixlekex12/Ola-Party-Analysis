package com.xiaomi.push;

import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
class bs implements bv {
    final /* synthetic */ br a;

    bs(br r1) {
        this.a = r1;
    }

    @Override // com.xiaomi.push.bv
    public void a(bt r3) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + br.m388a(this.a).format(new Date()) + " Connection started (" + br.m387a(this.a).hashCode() + ")");
    }

    @Override // com.xiaomi.push.bv
    public void a(bt r1, int r2, Exception r3) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + br.m388a(this.a).format(new Date()) + " Connection closed (" + br.m387a(this.a).hashCode() + ")");
    }

    @Override // com.xiaomi.push.bv
    public void a(bt r3, Exception r4) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + br.m388a(this.a).format(new Date()) + " Reconnection failed due to an exception (" + br.m387a(this.a).hashCode() + ")");
        r4.printStackTrace();
    }

    @Override // com.xiaomi.push.bv
    public void b(bt r3) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + br.m388a(this.a).format(new Date()) + " Connection reconnected (" + br.m387a(this.a).hashCode() + ")");
    }
}
