package com.xiaomi.mipush.sdk;

/* JADX INFO: loaded from: classes4.dex */
class u implements Runnable {
    final /* synthetic */ NotificationClickedActivity a;

    u(NotificationClickedActivity r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.channel.commonutils.logger.b.e("clicked activity finish by timeout.");
        this.a.finish();
    }
}
