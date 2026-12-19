package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
class bd implements bc.a {
    private volatile long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PendingIntent f185a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Context f186a;

    public bd(Context r1) {
        this.f186a = r1;
    }

    private void a(AlarmManager r9, long r10, PendingIntent r12) {
        AlarmManager.class.getMethod("setExact", new Class[]{Integer.TYPE, Long.TYPE, PendingIntent.class}).invoke(r9, new Object[]{2, Long.valueOf(r10), r12});     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("[Alarm] invoke setExact method meet error. " + e);
    }

    @Override // com.xiaomi.push.bc.a
    public void a() {
        if (this.f185a == null) goto L11;
        AlarmManager r1 = (AlarmManager) this.f186a.getSystemService("alarm");
        r1.cancel(this.f185a);     // Catch: Throwable -> L7 Exception -> L13
    L7:
        th = move-exception;
        this.f185a = null;
        com.xiaomi.channel.commonutils.logger.b.c("[Alarm] unregister timer");
        this.a = 0;
        throw th;
    L10:
        this.f185a = null;
        com.xiaomi.channel.commonutils.logger.b.c("[Alarm] unregister timer");
        this.a = 0;
    L11:
        this.a = 0;
    }

    public void a(Intent r7, long r8) {
        AlarmManager r0 = (AlarmManager) this.f186a.getSystemService("alarm");
        int r1 = Build.VERSION.SDK_INT;
        Context r4 = this.f186a;
        if (r1 < 31) goto L5;
        PendingIntent r9 = PendingIntent.getBroadcast(r4, 0, r7, 33554432);
    L6:
        this.f185a = r9;
        if (r1 < 31) goto L12;
        if (com.xiaomi.channel.commonutils.android.f.m180a(this.f186a) == true) goto L12;
        r0.set(2, r8, this.f185a);
    L15:
        com.xiaomi.channel.commonutils.logger.b.c("[Alarm] register timer " + r8);
        return;
    L12:
        if (r1 < 23) goto L14;
        z.a(r0, "setExactAndAllowWhileIdle", new Object[]{2, Long.valueOf(r8), this.f185a});
        goto L15
    L14:
        a(r0, r8, this.f185a);
        goto L15
    L5:
        r9 = PendingIntent.getBroadcast(r4, 0, r7, 0);
        goto L6
    }

    @Override // com.xiaomi.push.bc.a
    public void a(boolean r9) {
        long r0 = com.xiaomi.push.service.n.a(this.f186a).m678a();
        if (r9 == false) goto L5;
    L7:
        if (r9 == false) goto L9;
        a();
    L9:
        long r4 = SystemClock.elapsedRealtime();
        if (r9 == false) goto L12;
    L19:
        r0 = r0 - (r4 % r0);
    L20:
        this.a = r4 + r0;
    L21:
        Intent r10 = new Intent(com.xiaomi.push.service.bd.q);
        r10.setPackage(this.f186a.getPackageName());
        a(r10, this.a);
        return;
    L12:
        if (this.a == 0) goto L19;
        if (this.a > r4) goto L21;
        this.a += r0;
        if (this.a >= r4) goto L21;
    L5:
        if (this.a != 0) goto L7;
    }

    @Override // com.xiaomi.push.bc.a
    /* JADX INFO: renamed from: a */
    public boolean mo370a() {
        if (this.a == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
