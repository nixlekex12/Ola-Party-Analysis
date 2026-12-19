package com.huawei.hms.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.adapter.sysobs.SystemObserver;
import com.huawei.hms.adapter.ui.NotInstalledHmsAdapter;
import com.huawei.hms.adapter.ui.UpdateAdapter;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.note.AppSpoofResolution;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.UIUtil;

/* JADX INFO: loaded from: classes4.dex */
public class AvailableAdapter {
    public final int a;
    public AvailableCallBack b;
    public boolean c;
    public SystemObserver d;

    public interface AvailableCallBack {
        void onComplete(int r1);
    }

    public class a implements SystemObserver {
        public final /* synthetic */ AvailableAdapter a;

        public a(AvailableAdapter r1) {
            this.a = r1;
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemObserver
        public boolean onNoticeResult(int r3) {
            AvailableCallBack r0 = AvailableAdapter.a(this.a);
            if (r0 != null) goto L6;
            HMSLog.e("AvailableAdapter", "onNoticeResult baseCallBack null");
            return true;
        L6:
            r0.onComplete(r3);
            return true;
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemObserver
        public boolean onSolutionResult(Intent r1, String r2) {
            return false;
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemObserver
        public boolean onUpdateResult(int r3) {
            AvailableCallBack r0 = AvailableAdapter.a(this.a);
            if (r0 != null) goto L6;
            HMSLog.e("AvailableAdapter", "onUpdateResult baseCallBack null");
            return true;
        L6:
            r0.onComplete(r3);
            return true;
        }
    }

    public AvailableAdapter(int r2) {
        this.d = new a(this);
        this.a = r2;
        this.c = false;
    }

    public static /* synthetic */ AvailableCallBack a(AvailableAdapter r0) {
        return r0.a();
    }

    public final int a(Context r3) {
        PackageManagerHelper.PackageStates r4 = HMSPackageManager.getInstance(r3).getHMSPackageStatesForMultiService();
        if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(r4) == false) goto L7;
        HMSLog.i("AvailableAdapter", "HMS is not installed");
        return 1;
    L7:
        if (PackageManagerHelper.PackageStates.SPOOF.equals(r4) == false) goto L11;
        HMSLog.i("AvailableAdapter", "HMS is spoofed");
        return 29;
    L11:
        if (PackageManagerHelper.PackageStates.DISABLED.equals(r4) == false) goto L14;
        HMSLog.i("AvailableAdapter", "HMS is disabled");
        return 3;
    L14:
        return 0;
    }

    public final AvailableCallBack a() {
        return this.b;
    }

    public final void a(Activity r3, AvailableCallBack r4) {
        HMSLog.i("AvailableAdapter", "<showHmsApkNotInstalledDialog> startResolution");
        if (NotInstalledHmsAdapter.getShowLock() == false) goto L5;
        this.b = r4;
        SystemManager.getSystemNotifier().registerObserver(this.d);
        r3.startActivity(BridgeActivity.getIntentStartBridgeActivity(r3, NotInstalledHmsAdapter.class.getName()));
        return;
    L5:
        r4.onComplete(31);
    }

    public final boolean a(Activity r2) {
        if (HMSPackageManager.getInstance(r2).getHmsVersionCode() < 40000000) goto L5;
        HMSLog.i("AvailableAdapter", "enter 4.0 HmsCore upgrade process");
        return true;
    L5:
        return false;
    }

    public int checkHuaweiMobileServicesForUpdate(Context r3) {
        Checker.checkNonNull(r3, "context must not be null.");
        int r0 = a(r3);
        if (r0 == 0) goto L6;
        return r0;
    L6:
        if (HMSPackageManager.getInstance(r3).isApkNeedUpdate(this.a) == false) goto L9;
        HMSLog.i("AvailableAdapter", "The current version does not meet the target version requirements");
        return 2;
    L9:
        return r0;
    }

    public int isHuaweiMobileServicesAvailable(Context r3) {
        Checker.checkNonNull(r3, "context must not be null.");
        int r0 = a(r3);
        if (r0 == 0) goto L6;
        return r0;
    L6:
        if (HMSPackageManager.getInstance(r3).isApkUpdateNecessary(this.a) == false) goto L9;
        HMSLog.i("AvailableAdapter", "The current version does not meet the minimum version requirements");
        return 2;
    L9:
        return r0;
    }

    public boolean isUserNoticeError(int r2) {
        if (r2 == 29) goto L6;
        return false;
    L6:
        return true;
    }

    public boolean isUserResolvableError(int r3) {
        if (r3 != 1) goto L5;
    L8:
        return true;
    L5:
        if (r3 == 2) goto L8;
        return false;
    }

    public void setCalledBySolutionInstallHms(boolean r1) {
        this.c = r1;
    }

    public void startNotice(Activity r3, AvailableCallBack r4) {
        if (r3 == null) goto L11;
        if (r4 != null) goto L6;
        return;
    L6:
        if (UIUtil.isBackground(r3) == false) goto L9;
        HMSLog.i("AvailableAdapter", "current app is in Background");
        r4.onComplete(28);
        return;
    L9:
        HMSLog.i("AvailableAdapter", "startNotice");
        this.b = r4;
        SystemManager.getSystemNotifier().registerObserver(this.d);
        r3.startActivity(BridgeActivity.getIntentStartBridgeActivity(r3, AppSpoofResolution.class.getName()));
        return;
    }

    public void startResolution(Activity r3, AvailableCallBack r4) {
        if (r3 == null) goto L18;
        if (r4 != null) goto L6;
        return;
    L6:
        if (UIUtil.isBackground(r3) == false) goto L10;
        HMSLog.i("AvailableAdapter", "current app is in Background");
        r4.onComplete(28);
        return;
    L10:
        if (a(r3) == true) goto L13;
        a(r3, r4);
        return;
    L13:
        HMSLog.i("AvailableAdapter", "startResolution");
        this.b = r4;
        SystemManager.getSystemNotifier().registerObserver(this.d);
        Intent r5 = BridgeActivity.getIntentStartBridgeActivity(r3, UpdateAdapter.class.getName());
        r5.putExtra(CommonCode.MapKey.UPDATE_VERSION, this.a);
        if (this.c == false) goto L16;
        r5.putExtra("installHMS", "installHMS");
    L16:
        r5.putExtra(CommonCode.MapKey.NEW_UPDATE, true);
        r3.startActivity(r5);
        return;
    }
}
