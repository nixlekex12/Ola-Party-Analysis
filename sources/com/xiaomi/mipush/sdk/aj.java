package com.xiaomi.mipush.sdk;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.service.bf;

/* JADX INFO: loaded from: classes4.dex */
class aj extends ContentObserver {
    final /* synthetic */ ag a;

    aj(ag r1, Handler r2) {
        this.a = r1;
        super(r2);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean r2) {
        ag r3 = this.a;
        ag.a(r3, Integer.valueOf(bf.a(ag.a(r3)).a()));
        if (ag.m215a(this.a).intValue() == 0) goto L8;
        ag.a(this.a).getContentResolver().unregisterContentObserver(this);
        if (com.xiaomi.push.y.m704a(ag.a(this.a)) == false) goto L9;
        this.a.m228c();
        return;
    L9:
        return;
    }
}
