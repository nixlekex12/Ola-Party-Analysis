package com.yy.hiyo.game.framework.core.player;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ com.yy.appbase.common.c a;

    public /* synthetic */ l(com.yy.appbase.common.c r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onFinish();
    }
}
