package com.huawei.hms.update.note;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.ui.AbstractDialog;
import com.huawei.hms.ui.AbstractPromptDialog;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* JADX INFO: loaded from: classes4.dex */
public class AppSpoofResolution implements IBridgeActivityDelegate {
    public Activity a;
    public b b;

    public class a implements AbstractDialog.Callback {
        public final /* synthetic */ AppSpoofResolution a;

        public a(AppSpoofResolution r1) {
            this.a = r1;
        }

        @Override // com.huawei.hms.ui.AbstractDialog.Callback
        public void onCancel(AbstractDialog r2) {
            com.huawei.hms.availableupdate.b.c.a(true);
            AppSpoofResolution.a(this.a, null);
            AppSpoofResolution.a(this.a);
        }

        @Override // com.huawei.hms.ui.AbstractDialog.Callback
        public void onDoWork(AbstractDialog r2) {
            com.huawei.hms.availableupdate.b.c.a(true);
            AppSpoofResolution.a(this.a, null);
            AppSpoofResolution.a(this.a);
        }
    }

    public static class b extends AbstractPromptDialog {
        public b() {
        }

        public /* synthetic */ b(a r1) {
            this();
        }

        @Override // com.huawei.hms.ui.AbstractDialog
        public String onGetMessageString(Context r4) {
            String r1 = "com.huawei.hwid";
            String r0 = new PackageManagerHelper(r4).getApplicationName("com.huawei.hwid");
            if (TextUtils.isEmpty(r0) == true) goto L7;
            r1 = r0;
        L7:
            if (ResourceLoaderUtil.getmContext() != null) goto L10;
            ResourceLoaderUtil.setmContext(r4);
        L10:
            return ResourceLoaderUtil.getString("hms_is_spoof", new Object[]{r1});
        }

        @Override // com.huawei.hms.ui.AbstractDialog
        public String onGetPositiveButtonString(Context r2) {
            if (ResourceLoaderUtil.getmContext() != null) goto L6;
            ResourceLoaderUtil.setmContext(r2);
        L6:
            return ResourceLoaderUtil.getString("hms_confirm");
        }

        @Override // com.huawei.hms.ui.AbstractPromptDialog, com.huawei.hms.ui.AbstractDialog
        public String onGetTitleString(Context r2) {
            if (ResourceLoaderUtil.getmContext() != null) goto L6;
            ResourceLoaderUtil.setmContext(r2);
        L6:
            return ResourceLoaderUtil.getString("hms_spoof_hints");
        }
    }

    public AppSpoofResolution() {
    }

    public static /* synthetic */ b a(AppSpoofResolution r0, b r1) {
        r0.b = r1;
        return r1;
    }

    public static /* synthetic */ void a(AppSpoofResolution r0) {
        r0.a();
    }

    public final void a() {
        Activity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isFinishing() == true) goto L13;
        HMSLog.i("AppSpoofResolution", "enter AppSpoofResolution finishBridgeActivity：");
        if (com.huawei.hms.availableupdate.b.c.a().compareAndSet(true, false) == false) goto L10;
        SystemManager.getInstance().notifyNoticeResult(29);
    L10:
        r0.finish();
        return;
    }

    public final void b() {
        Activity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isFinishing() == true) goto L14;
        b r1 = this.b;
        if (r1 != null) goto L10;
        this.b = new b(null);
    L11:
        HMSLog.i("AppSpoofResolution", "enter AppSpoofResolution showPromptdlg to resolve conn error");
        this.b.show(r0, new a(this));
        return;
    L10:
        r1.dismiss();
        goto L11
    }

    public Activity getActivity() {
        return this.a;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 0;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity r3) {
        HMSLog.i("AppSpoofResolution", "enter AppSpoofResolution onBridgeActivityCreate");
        this.a = r3;
        com.huawei.hms.availableupdate.b r0 = com.huawei.hms.availableupdate.b.c;
        r0.a(r3);
        r0.a(false);
        b();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.i("AppSpoofResolution", "enter AppSpoofResolution onBridgeActivityDestroy");
        com.huawei.hms.availableupdate.b r0 = com.huawei.hms.availableupdate.b.c;
        if (r0.a().compareAndSet(true, false) == false) goto L5;
        SystemManager.getInstance().notifyNoticeResult(29);
    L5:
        r0.b(this.a);
        this.a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int r1, int r2, Intent r3) {
        if (r1 == getRequestCode()) goto L6;
        return false;
    L6:
        HMSLog.i("AppSpoofResolution", "enter AppSpoofResolution onBridgeActivityResult");
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        if (this.b != null) goto L5;
        return;
    L5:
        HMSLog.i("AppSpoofResolution", "enter AppSpoofResolution re show prompt dialog");
        b();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int r1, KeyEvent r2) {
        HMSLog.i("AppSpoofResolution", "enter AppSpoofResolution On key up when resolve spoof error");
    }
}
