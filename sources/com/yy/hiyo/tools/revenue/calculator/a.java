package com.yy.hiyo.tools.revenue.calculator;

import com.yy.base.utils.p1;
import com.yy.hiyo.mvp.base.b;
import net.ihago.room.api.calculator.CalculatorNotify;

/* JADX INFO: loaded from: classes9.dex */
public class a extends b<CalculatorNotify> {
    private String h;

    public a() {
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "net.ihago.room.api.calculator";
    }

    @Override // com.yy.hiyo.mvp.base.b
    protected /* bridge */ /* synthetic */ boolean i(CalculatorNotify r1) {
        return j(r1);
    }

    protected boolean j(CalculatorNotify r2) {
        return p1.k(this.h, r2.header.roomid);
    }

    public void k(String r1) {
        this.h = r1;
    }
}
