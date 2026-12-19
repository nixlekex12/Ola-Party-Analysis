package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.so;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.multipro.aidl.pvs.Jd;
import com.bytedance.sdk.openadsdk.multipro.aidl.pvs.NB;
import com.bytedance.sdk.openadsdk.multipro.aidl.pvs.sUS;
import com.bytedance.sdk.openadsdk.multipro.aidl.pvs.yiw;

/* JADX INFO: loaded from: classes2.dex */
public class BinderPoolService extends Service {
    public static volatile boolean pvs;
    private static boolean vG;
    private final Binder icD;

    public static class pvs extends IBinderPool.Stub {
        public pvs() {
        }

        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int r2) throws RemoteException {
            if (r2 == 0) goto L20;
            if (r2 == 1) goto L26;
            if (r2 == 4) goto L25;
            if (r2 == 5) goto L24;
            if (r2 == 6) goto L23;
            if (r2 == 7) goto L22;
            return null;
        L22:
            return com.bytedance.sdk.openadsdk.multipro.aidl.pvs.icD.pvs();
        L23:
            return Jd.pvs();
        L24:
            return sUS.icD();
        L25:
            return com.bytedance.sdk.openadsdk.multipro.aidl.pvs.vG.pvs();
        L26:
            return NB.pvs();
        L20:
            return yiw.pvs();
        }
    }

    public BinderPoolService() {
        this.icD = new pvs();
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent r1) {
        return this.icD;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        mnm.pvs(getApplicationContext());
        pvs = true;
        if (vG == true) goto L5;
        so.icD().post(new AnonymousClass1(this));
    L5:
        vG = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
