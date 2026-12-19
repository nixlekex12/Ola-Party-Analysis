package com.yy.hiyo.channel.plugins.pickme.business.manager;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class g extends a implements d, j1 {
    private final t<Integer> f;

    public g(@NotNull com.yy.hiyo.channel.plugins.pickme.base.d r1, @NotNull com.yy.hiyo.channel.plugins.pickme.model.base.b r2) {
        super(r1, r2);
        this.f = new t();
    }

    private void I() {
        long r0 = com.yy.appbase.account.b.n();
        h1 r2 = this.a.c().getChannel().T2();
        if (r2.X1(r0) == false) goto L7;
        int r1 = 2;
    L5:
        J(r1);
        return;
    L7:
        if (r2.Fa(r0) == false) goto L9;
        r1 = 1;
        goto L5
    L9:
        r1 = 0;
        goto L5
    }

    private void J(int r4) {
        if (this.f.f() != null) goto L5;
    L7:
        m.l("FTPickMe#RoleManager", "onRoleChanged, from %d to %d", new Object[]{this.f.f(), Integer.valueOf(r4)});
        this.f.q(Integer.valueOf(r4));
        return;
    L5:
        if (this.f.f().intValue() != r4) goto L7;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.dataprovider.d
    public LiveData<Integer> L() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.a, com.yy.hiyo.channel.plugins.pickme.base.c
    public void a() {
        super.a();
        this.a.c().getChannel().T2().Q6(this);
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r1) {
        I();
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.business.manager.a, com.yy.hiyo.channel.plugins.pickme.base.c
    public void v() {
        super.v();
        I();
        this.a.c().getChannel().T2().o2(this);
    }
}
