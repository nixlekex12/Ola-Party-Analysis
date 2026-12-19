package com.huawei.hms.push;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class t extends Handler {
    public WeakReference<a> a;

    public interface a {
        void handleMessage(Message r1);
    }

    public t(a r2) {
        this.a = new WeakReference(r2);
    }

    @Override // android.os.Handler
    public void handleMessage(Message r2) {
        super.handleMessage(r2);
        a r0 = this.a.get();
        if (r0 == null) goto L6;
        r0.handleMessage(r2);
        return;
    }
}
