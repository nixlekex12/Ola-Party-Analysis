package com.xiaomi.push.service.receivers;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
class a implements Runnable {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ NetworkStatusReceiver f778a;

    a(NetworkStatusReceiver r1, Context r2) {
        this.f778a = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        NetworkStatusReceiver.a(this.f778a, this.a);
    }
}
