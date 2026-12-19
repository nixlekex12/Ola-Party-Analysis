package com.bytedance.sdk.component.so.pvs;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.dyT;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class icD extends dyT implements vG {
    private final HandlerThread icD;

    icD(HandlerThread r2, dyT.pvs r3) {
        super(r2.getLooper(), r3);
        this.icD = r2;
    }

    public void icD() {
        HandlerThread r0 = this.icD;
        if (r0 == null) goto L6;
        r0.quit();
        return;
    }

    @Override // com.bytedance.sdk.component.so.pvs.vG
    public void pvs() {
        removeCallbacksAndMessages(null);
        WeakReference<dyT.pvs> r1 = this.pvs;
        if (r1 == null) goto L6;
        r1.clear();
        this.pvs = null;
        return;
    }

    public void pvs(dyT.pvs r2) {
        this.pvs = new WeakReference(r2);
    }
}
