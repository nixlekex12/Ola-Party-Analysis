package com.xiaomi.push;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class cy extends r.b {
    final /* synthetic */ Context a;

    cy(Context r1) {
        this.a = r1;
    }

    @Override // com.xiaomi.push.r.b
    public void b() {
        Object r0 = cx.a();
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(cx.m442a());     // Catch: Throwable -> L8
        cx.m442a().clear();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        cx.a(this.a, r1);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
