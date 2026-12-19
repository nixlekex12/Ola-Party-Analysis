package com.huawei.hms.adapter.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.ui.NotInstalledHmsDialogHelper;

/* JADX INFO: loaded from: classes4.dex */
public class NotInstalledHmsAdapter implements IBridgeActivityDelegate {
    public static final Object c = null;
    public static boolean d;
    public Activity a;
    public Dialog b;

    public static class a implements DialogInterface.OnCancelListener {
        public final Activity a;

        public a(Activity r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r2) {
            HMSLog.i("NotInstalledHmsAdapter", "<Dialog onCancel>");
            SystemManager.getInstance().notifyUpdateResult(13);
            this.a.finish();
        }
    }

    public static class b implements DialogInterface.OnClickListener {
        public final Activity a;

        public b(Activity r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            HMSLog.i("NotInstalledHmsAdapter", "<Dialog onClick>");
            SystemManager.getInstance().notifyUpdateResult(30);
            this.a.finish();
        }
    }

    static {
        c = new Object();
    }

    public NotInstalledHmsAdapter() {
    }

    public static boolean getShowLock() {
        Object r0 = c;
        monitor-enter(r0);
        HMSLog.i("NotInstalledHmsAdapter", "<canShowDialog> sIsShowingDialog: " + d);     // Catch: Throwable -> L13
        if (d == true) goto L8;
        d = true;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return false;
    L13:
        th = move-exception;
        throw th;
    }

    public final void a(Activity r4) {
        Dialog r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        int r1 = NotInstalledHmsDialogHelper.getConfirmResId(r4);
        this.b = NotInstalledHmsDialogHelper.getDialogBuilder(r4).setPositiveButton(r1, new b(r4)).setOnCancelListener(new a(r4)).show();
        return;
    L5:
        if (r0.isShowing() == false) goto L7;
        this.b.setOnCancelListener(null);
        this.b.cancel();
        goto L7
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        HMSLog.i("NotInstalledHmsAdapter", "<getRequestCode>");
        return 0;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity r3) {
        HMSLog.i("NotInstalledHmsAdapter", "<onBridgeActivityCreate>");
        if (r3 != null) goto L5;
    L9:
        HMSLog.e("NotInstalledHmsAdapter", "<onBridgeActivityCreate> activity is null or finishing");
        return;
    L5:
        if (r3.isFinishing() == true) goto L9;
        this.a = r3;
        a(r3);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.i("NotInstalledHmsAdapter", "<onBridgeActivityDestroy>");
        Object r0 = c;
        monitor-enter(r0);
        d = false;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int r1, int r2, Intent r3) {
        HMSLog.i("NotInstalledHmsAdapter", "<onBridgeActivityResult>");
        return false;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.i("NotInstalledHmsAdapter", "<onBridgeConfigurationChanged>");
        Activity r1 = this.a;
        if (r1 != null) goto L5;
    L9:
        HMSLog.e("NotInstalledHmsAdapter", "<onBridgeConfigurationChanged> mActivity is null or finishing");
        return;
    L5:
        if (r1.isFinishing() == true) goto L9;
        a(this.a);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int r1, KeyEvent r2) {
        HMSLog.i("NotInstalledHmsAdapter", "<onKeyUp>");
    }
}
