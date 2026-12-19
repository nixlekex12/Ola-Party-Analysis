package com.bytedance.sdk.component.adexpress.NB;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.pvs.dyT;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private WeakReference<dyT> pvs;

    public Jd(dyT r2) {
        this.pvs = new WeakReference(r2);
    }

    @JavascriptInterface
    public void invokeMethod(String r2) {
        WeakReference<dyT> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().invokeMethod(r2);
        return;
    }

    public void pvs(dyT r2) {
        this.pvs = new WeakReference(r2);
    }
}
