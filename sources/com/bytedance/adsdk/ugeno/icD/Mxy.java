package com.bytedance.adsdk.ugeno.icD;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class Mxy extends Handler {
    private final WeakReference<pvs> pvs;

    public interface pvs {
        void pvs(Message r1);
    }

    public Mxy(Looper r1, pvs r2) {
        super(r1);
        this.pvs = new WeakReference(r2);
    }

    @Override // android.os.Handler
    public void handleMessage(Message r2) {
        pvs r0 = this.pvs.get();
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.pvs(r2);
        return;
    L8:
        return;
    }
}
