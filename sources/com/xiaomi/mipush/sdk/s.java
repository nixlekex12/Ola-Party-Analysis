package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class s implements Runnable {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Intent f71a;

    s(Context r1, Intent r2) {
        this.a = r1;
        this.f71a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.startService(this.f71a);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a(e.getMessage());
    }
}
