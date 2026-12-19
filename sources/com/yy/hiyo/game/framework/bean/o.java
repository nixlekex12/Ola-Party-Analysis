package com.yy.hiyo.game.framework.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o implements com.yy.appbase.data.j.l {
    public final /* synthetic */ com.yy.base.taskexecutor.job.e a;

    public /* synthetic */ o(com.yy.base.taskexecutor.job.e r1) {
        this.a = r1;
    }

    @Override // com.yy.appbase.data.j.l
    public final void a(ArrayList r2) {
        this.a.onResult(r2);
    }
}
