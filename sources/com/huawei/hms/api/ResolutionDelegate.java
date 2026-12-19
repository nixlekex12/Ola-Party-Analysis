package com.huawei.hms.api;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.ForegroundBusResponseMgr;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.log.HMSLog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class ResolutionDelegate implements IBridgeActivityDelegate {
    public static final String CALLBACK_METHOD = "CALLBACK_METHOD";
    private static final int REQUEST_CODE = 1002;
    private static final String TAG = "ResolutionDelegate";
    private WeakReference<Activity> mThisWeakRef;

    public ResolutionDelegate() {
    }

    private void finishBridgeActivity() {
        Activity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isFinishing() == true) goto L10;
        r0.finish();
        return;
    }

    private Activity getActivity() {
        WeakReference<Activity> r0 = this.mThisWeakRef;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    private BusResponseCallback getResponseCallback(String r2) {
        return ForegroundBusResponseMgr.getInstance().get(r2);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 1002;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity r3) {
        this.mThisWeakRef = new WeakReference(r3);
        Bundle r0 = r3.getIntent().getExtras();
        if (r0 == null) goto L6;
        r3.startActivityForResult((Intent) r0.getParcelable(CommonCode.MapKey.HAS_RESOLUTION), 1002);
        return;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        this.mThisWeakRef = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int r3, int r4, Intent r5) {
        if (r3 == getRequestCode()) goto L6;
        return false;
    L6:
        BusResponseCallback r6 = getResponseCallback(CALLBACK_METHOD);
        Activity r7 = this.mThisWeakRef.get();
        int r8 = HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(r7, 30000000);
        if (r4 != (-1)) goto L10;
        if (r8 != 0) goto L10;
        HMSLog.i(TAG, "Make service available success.");
    L11:
        finishBridgeActivity();
        return true;
    L10:
        r6.innerError(this.mThisWeakRef.get(), r4, "Make service available failed.");
        goto L11
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int r1, KeyEvent r2) {
    }
}
