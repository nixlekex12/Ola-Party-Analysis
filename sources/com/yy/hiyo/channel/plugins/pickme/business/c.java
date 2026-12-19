package com.yy.hiyo.channel.plugins.pickme.business;

import com.yy.hiyo.channel.plugins.pickme.business.base.d;
import com.yy.hiyo.channel.plugins.pickme.business.manager.e;
import com.yy.hiyo.channel.plugins.pickme.business.manager.f;
import com.yy.hiyo.channel.plugins.pickme.business.manager.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class c implements d {
    private com.yy.hiyo.channel.plugins.pickme.business.manager.b a;
    private com.yy.hiyo.channel.plugins.pickme.business.manager.d b;
    private com.yy.hiyo.channel.plugins.pickme.business.manager.c c;
    private com.yy.hiyo.channel.plugins.pickme.model.base.b d;

    public c(@NotNull com.yy.hiyo.channel.plugins.pickme.base.d r4) {
        String r0 = r4.b().getRoomId();
        com.yy.hiyo.channel.plugins.pickme.model.base.b r1 = com.yy.hiyo.channel.plugins.pickme.model.b.a(r0);
        this.d = r1;
        this.a = new e(r4, r1);
        this.b = new g(r4, this.d);
        this.c = new f(r4, this.d, r0);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.d
    public com.yy.hiyo.channel.plugins.pickme.model.base.b C() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.d
    public com.yy.hiyo.channel.plugins.pickme.business.manager.c D() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.d
    public com.yy.hiyo.channel.plugins.pickme.business.manager.b F() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.d, com.yy.hiyo.channel.plugins.pickme.base.c
    public void a() {
        com.yy.hiyo.channel.plugins.pickme.business.manager.b r0 = this.a;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        com.yy.hiyo.channel.plugins.pickme.business.manager.c r1 = this.c;
        if (r1 == null) goto L8;
        r1.a();
    L8:
        com.yy.hiyo.channel.plugins.pickme.business.manager.d r2 = this.b;
        if (r2 == null) goto L11;
        r2.a();
    L11:
        com.yy.hiyo.channel.plugins.pickme.model.base.b r3 = this.d;
        if (r3 == null) goto L15;
        r3.e();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.base.c
    public void v() {
        com.yy.hiyo.channel.plugins.pickme.business.manager.b r0 = this.a;
        if (r0 == null) goto L5;
        r0.v();
    L5:
        com.yy.hiyo.channel.plugins.pickme.business.manager.c r1 = this.c;
        if (r1 == null) goto L8;
        r1.v();
    L8:
        com.yy.hiyo.channel.plugins.pickme.business.manager.d r2 = this.b;
        if (r2 == null) goto L11;
        r2.v();
    L11:
        com.yy.hiyo.channel.plugins.pickme.model.base.b r3 = this.d;
        if (r3 == null) goto L15;
        r3.g();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.base.d
    public com.yy.hiyo.channel.plugins.pickme.business.manager.d z() {
        return this.b;
    }
}
