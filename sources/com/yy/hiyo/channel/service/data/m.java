package com.yy.hiyo.channel.service.data;

import com.yy.hiyo.channel.base.service.b0;
import com.yy.hiyo.channel.base.service.y;

/* JADX INFO: loaded from: classes7.dex */
class m implements y.l {
    private com.yy.base.callback.a<Boolean> a;

    public m(com.yy.base.callback.a<Boolean> r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.y.l
    public void a(String r1, int r2, String r3, Exception r4) {
        com.yy.base.callback.a<Boolean> r5 = this.a;
        if (r5 == null) goto L6;
        r5.onResponse(Boolean.FALSE);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y.l
    public void b(com.yy.hiyo.channel.base.service.j r2) {
        com.yy.base.callback.a<Boolean> r3 = this.a;
        if (r3 == null) goto L6;
        r3.onResponse(Boolean.TRUE);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y.l
    public void c() {
        com.yy.base.callback.a<Boolean> r0 = this.a;
        if (r0 == null) goto L6;
        r0.onResponse(Boolean.FALSE);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y.l
    public void d() {
        b0.a(this);
        com.yy.base.callback.a<Boolean> r0 = this.a;
        if (r0 == null) goto L6;
        r0.onResponse(Boolean.FALSE);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y.l
    public void e() {
        com.yy.base.callback.a<Boolean> r0 = this.a;
        if (r0 == null) goto L6;
        r0.onResponse(Boolean.FALSE);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y.l
    public void f(String r2) {
        b0.b(this, r2);
        com.yy.base.callback.a<Boolean> r3 = this.a;
        if (r3 == null) goto L6;
        r3.onResponse(Boolean.FALSE);
        return;
    }
}
