package com.huawei.hms.opendevice;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Messenger;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    public ServiceConnection a;
    public Messenger b;

    public h() {
        this.b = null;
    }

    public static /* synthetic */ Messenger a(h r0) {
        return r0.b;
    }

    public static /* synthetic */ Messenger a(h r0, Messenger r1) {
        r0.b = r1;
        return r1;
    }

    public static /* synthetic */ ServiceConnection b(h r0) {
        return r0.a;
    }

    public boolean a(Context r2, Bundle r3, Intent r4) {
        Context r5 = r2.getApplicationContext();
        this.a = new g(this, r3, r5);
        HMSLog.i("RemoteService", "remote service bind service start");
        return r5.bindService(r4, this.a, 1);
    }
}
