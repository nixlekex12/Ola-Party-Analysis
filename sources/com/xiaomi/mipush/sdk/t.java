package com.xiaomi.mipush.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class t implements Runnable {
    final /* synthetic */ Context a;

    t(Context r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        MessageHandleService.a(this.a);
    }
}
