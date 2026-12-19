package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class dyT extends Handler {
    protected WeakReference<pvs> pvs;

    public interface pvs {
        void pvs(Message r1);
    }

    public dyT(Looper r1, pvs r2) {
        super(r1);
        if (r2 == null) goto L6;
        this.pvs = new WeakReference(r2);
        return;
    }

    public dyT(pvs r2) {
        if (r2 == null) goto L6;
        this.pvs = new WeakReference(r2);
        return;
    }

    @Override // android.os.Handler
    public void handleMessage(Message r2) {
        WeakReference<pvs> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        pvs r1 = r0.get();
        if (r1 == null) goto L10;
        if (r2 == null) goto L11;
        r1.pvs(r2);
        return;
    L11:
        return;
    }
}
