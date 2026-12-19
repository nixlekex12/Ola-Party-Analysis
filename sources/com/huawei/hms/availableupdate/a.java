package com.huawei.hms.availableupdate;

import android.app.Activity;
import com.huawei.hms.support.log.HMSLog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final a b = null;
    public WeakReference<Activity> a;

    static {
        b = new a();
    }

    public a() {
    }

    public final Activity a() {
        WeakReference<Activity> r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public boolean a(Activity r3) {
        HMSLog.i("UpdateAdapterMgr", "onActivityCreate");
        Activity r1 = a();
        if (r1 != null) goto L5;
    L8:
        this.a = new WeakReference(r3);
        return true;
    L5:
        if (r1.isFinishing() == true) goto L8;
        r3.finish();
        HMSLog.i("UpdateAdapterMgr", "finish one");
        return false;
    }

    public void b(Activity r3) {
        HMSLog.i("UpdateAdapterMgr", "onActivityDestroy");
        Activity r1 = a();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.equals(r1) == false) goto L9;
        HMSLog.i("UpdateAdapterMgr", "reset");
        this.a = null;
        return;
    }
}
