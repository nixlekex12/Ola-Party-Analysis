package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: loaded from: classes4.dex */
final class bs extends com.xiaomi.push.o.a {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Notification f739a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Context f740a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f741a;
    final /* synthetic */ String b;

    bs(int r1, String r2, Context r3, String r4, Notification r5) {
        this.a = r1;
        this.f741a = r2;
        this.f740a = r3;
        this.b = r4;
        this.f739a = r5;
    }

    @Override // com.xiaomi.push.o.a
    public String a() {
        return br.a(this.a, this.f741a);
    }

    @Override // java.lang.Runnable
    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public void run() {
        br.b(this.f740a, this.b, this.a, this.f741a, this.f739a);
    }
}
