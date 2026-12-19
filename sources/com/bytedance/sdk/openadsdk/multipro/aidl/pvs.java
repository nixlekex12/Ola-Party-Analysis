package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.multipro.aidl.pvs.Jd;
import com.bytedance.sdk.openadsdk.multipro.aidl.pvs.NB;
import com.bytedance.sdk.openadsdk.multipro.aidl.pvs.sUS;
import com.bytedance.sdk.openadsdk.multipro.aidl.pvs.yiw;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.jlb;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static final pvs icD = null;
    private long Jd;
    private final ServiceConnection NB;
    private IBinderPool pvs;
    private final IBinder.DeathRecipient sUS;
    private icD vG;

    static {
        icD = new pvs();
    }

    private pvs() {
        this.NB = new AnonymousClass2(this);
        this.sUS = new AnonymousClass3(this);
        Jd();
    }

    static /* synthetic */ long Jd(pvs r2) {
        return r2.Jd;
    }

    private void Jd() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L5;
        return;
    L5:
        vG();
    }

    static /* synthetic */ void NB(pvs r0) {
        r0.Jd();
    }

    static /* synthetic */ IBinder.DeathRecipient icD(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ IBinderPool pvs(pvs r0, IBinderPool r1) {
        r0.pvs = r1;
        return r1;
    }

    static /* synthetic */ icD pvs(pvs r0) {
        return r0.vG;
    }

    public static pvs pvs() {
        return icD;
    }

    static /* synthetic */ IBinderPool vG(pvs r0) {
        return r0.pvs;
    }

    public void icD() {
        Context r0 = mnm.pvs();     // Catch: Exception -> L4
        r0.startService(new Intent(r0, BinderPoolService.class));     // Catch: Exception -> L4
        return;
    }

    public IBinder pvs(int r3) {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L29;
        if (r3 == 0) goto L20;
        if (r3 == 1) goto L36;
        if (r3 == 5) goto L35;
        if (r3 == 6) goto L34;
        if (r3 == 7) goto L33;
        return null;
    L33:
        return com.bytedance.sdk.openadsdk.multipro.aidl.pvs.icD.pvs();
    L34:
        return Jd.pvs();
    L35:
        return sUS.icD();
    L36:
        return NB.pvs();
    L20:
        return yiw.pvs();
    L29:
        IBinderPool r1 = this.pvs;     // Catch: RemoteException -> L25
        if (r1 == null) goto L37;
        return r1.queryBinder(r3);
    L37:
        return null;
    L25:
        e = move-exception;
        Ju.pvs("TTAD.BinderPool", e.getMessage());
        jlb.so("queryBinder error");
        return null;
    L39:
        return null;
    }

    public void pvs(icD r2) {
        this.vG = r2;
        if (this.pvs == null) goto L6;
        final String r0 = "onServiceConnected2";
        ae.pvs(new AnonymousClass1(this, r0), 5);
        return;
    }

    public void vG() {
        Context r0 = mnm.pvs();     // Catch: Throwable -> L4
        r0.bindService(new Intent(r0, BinderPoolService.class), this.NB, 1);     // Catch: Throwable -> L4
        this.Jd = System.currentTimeMillis();     // Catch: Throwable -> L4
        return;
    }
}
