package com.huawei.hms.adapter.ui;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.availableupdate.a;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateAdapter implements IBridgeActivityDelegate {
    public WeakReference<Activity> a;
    public int b;
    public boolean c;

    public UpdateAdapter() {
        this.c = false;
    }

    public final void a() {
        Activity r0 = b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isFinishing() == true) goto L10;
        r0.finish();
        return;
    }

    public final void a(Intent r3) {
        int r4 = r3.getIntExtra(BridgeActivity.EXTRA_RESULT, -1);
        if (r4 != 0) goto L5;
        HMSLog.i("UpdateAdapter", "Error resolved successfully!");
        SystemManager.getInstance().notifyUpdateResult(0);
        return;
    L5:
        int r1 = 13;
        if (r4 != 13) goto L9;
        String r5 = "Resolve error process canceled by user!";
    L8:
        HMSLog.i("UpdateAdapter", r5);
        SystemManager.getInstance().notifyUpdateResult(r1);
        return;
    L9:
        r1 = 8;
        if (r4 != 8) goto L12;
        r5 = "Internal error occurred, recommended retry.";
        goto L8
    L12:
        HMSLog.i("UpdateAdapter", "Other error codes.");
        SystemManager.getInstance().notifyUpdateResult(r4);
    }

    public final boolean a(Context r4, String r5, int r6) {
        if (r4 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L16;
        if (r6 == 0) goto L18;
        PackageManagerHelper r1 = new PackageManagerHelper(r4);
        PackageManagerHelper.PackageStates r7 = r1.getPackageStates(r5);
        if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(r7) == false) goto L12;
        return true;
    L12:
        if (r1.getPackageVersionCode(r5) >= r6) goto L17;
        return true;
    L17:
        return false;
    L18:
        return false;
    L16:
        return false;
    }

    public final boolean a(Intent r5, Activity r6) {
        if (r5.getBooleanExtra(CommonCode.MapKey.NEW_UPDATE, false) == false) goto L6;
        HMSLog.i("UpdateAdapter", "4.0 framework HMSCore upgrade process");
        String r7 = HMSPackageManager.getInstance(r6.getApplicationContext()).getHMSPackageName();
        ComponentName r0 = new ComponentName(r7, "com.huawei.hms.fwksdk.stub.UpdateStubActivity");
        Intent r1 = new Intent();
        r1.putExtra(KpmsConstant.CALLER_PACKAGE_NAME, r6.getApplicationContext().getPackageName());
        r1.putExtra(KpmsConstant.UPDATE_PACKAGE_NAME, r7);
        r1.setComponent(r0);
        r6.startActivityForResult(r1, 1001);
        return true;
    L6:
        return false;
    }

    public final Activity b() {
        WeakReference<Activity> r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public final void c() {
        SystemManager.getInstance().notifyUpdateResult(8);
        a();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 1001;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity r4) {
        if (r4 != null) goto L5;
        HMSLog.i("UpdateAdapter", "activity == null");
        c();
        return;
    L5:
        r4.getApplicationContext();
        this.a = new WeakReference(r4);
        if (a.b.a(b()) == true) goto L8;
        return;
    L8:
        Intent r0 = r4.getIntent();
        if (r0 != null) goto L12;
        c();
        return;
    L12:
        int r1 = r0.getIntExtra(CommonCode.MapKey.UPDATE_VERSION, 0);
        this.b = r1;
        if (r1 != 0) goto L17;
        c();
        return;
    L17:
        if (r0.hasExtra("installHMS") == false) goto L19;
        this.c = true;
    L19:
        a(r0, r4);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.i("UpdateAdapter", "onBridgeActivityDestroy");
        a.b.b(b());
        this.a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int r4, int r5, Intent r6) {
        if (r4 == getRequestCode()) goto L5;
        return false;
    L5:
        HMSLog.i("UpdateAdapter", "onBridgeActivityResult " + r5);
        if (r5 != (-1)) goto L13;
        if (r6 != null) goto L9;
    L27:
        a();
        return true;
    L9:
        if (r6.getIntExtra(KpmsConstant.KIT_UPDATE_RESULT, 0) != 1) goto L12;
        HMSLog.i("UpdateAdapter", "new framework update process,Error resolved successfully!");
        SystemManager.getInstance().notifyUpdateResult(0);
        a();
        return true;
    L12:
        a(r6);
        goto L27
    L13:
        if (r5 != 0) goto L24;
        HMSLog.i("UpdateAdapter", "Activity.RESULT_CANCELED");
        Activity r7 = b();
        if (r7 != null) goto L17;
        return true;
    L17:
        String r8 = HMSPackageManager.getInstance(r7.getApplicationContext()).getHMSPackageName();
        if (this.c == false) goto L20;
    L23:
        HMSLog.i("UpdateAdapter", "Resolve error, process canceled by user clicking back button!");
        SystemManager r9 = SystemManager.getInstance();
        int r10 = 13;
    L26:
        r9.notifyUpdateResult(r10);
        goto L27
    L20:
        if (a(r7, r8, this.b) == true) goto L23;
        SystemManager.getInstance().notifyUpdateResult(0);
        goto L27
    L24:
        if (r5 != 1) goto L27;
        r9 = SystemManager.getInstance();
        r10 = 28;
        goto L26
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.i("UpdateAdapter", "onBridgeConfigurationChanged");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int r1, KeyEvent r2) {
        HMSLog.i("UpdateAdapter", "On key up when resolve conn error");
    }
}
