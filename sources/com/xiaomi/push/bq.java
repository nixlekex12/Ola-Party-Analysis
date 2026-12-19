package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
class bq extends Thread {
    final /* synthetic */ bp a;

    bq(bp r1, String r2) {
        this.a = r1;
        super(com.yy.base.taskexecutor.hook.f.f(r2, "\u200bcom.xiaomi.push.bq"));
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        bp.a(this.a).m380a();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        this.a.c(9, e);
    }
}
