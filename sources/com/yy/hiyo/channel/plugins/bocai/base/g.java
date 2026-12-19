package com.yy.hiyo.channel.plugins.bocai.base;

import net.ihago.money.api.spinach.SpinachNotify;

/* JADX INFO: loaded from: classes7.dex */
public class g extends com.yy.hiyo.mvp.base.b<SpinachNotify> {
    private String h;

    public g() {
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "net.ihago.money.api.spinach";
    }

    @Override // com.yy.hiyo.mvp.base.b
    protected /* bridge */ /* synthetic */ boolean i(SpinachNotify r1) {
        return j(r1);
    }

    protected boolean j(SpinachNotify r1) {
        return true;
    }

    public void k(String r1) {
        this.h = r1;
    }
}
