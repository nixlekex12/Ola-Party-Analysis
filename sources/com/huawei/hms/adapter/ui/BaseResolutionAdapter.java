package com.huawei.hms.adapter.ui;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class BaseResolutionAdapter implements IBridgeActivityDelegate {
    public WeakReference<Activity> a;
    public String b;

    public BaseResolutionAdapter() {
        this.b = "";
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

    public final Activity b() {
        WeakReference<Activity> r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public final void c() {
        SystemManager.getInstance().notifyResolutionResult(null, this.b);
        a();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 1001;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity r11) {
        this.a = new WeakReference(r11);
        Intent r0 = r11.getIntent();
        if (r0 != null) goto L6;
        c();
        return;
    L6:
        Bundle r1 = r0.getExtras();
        this.b = r0.getStringExtra(CommonCode.MapKey.TRANSACTION_ID);
        if (r1 != null) goto L10;
        c();
        return;
    L10:
        Parcelable r2 = r1.getParcelable(CommonCode.MapKey.HAS_RESOLUTION);
        if (r2 != null) goto L15;
        c();
        return;
    L15:
        if ((r2 instanceof Intent) == false) goto L21;
        r11.startActivityForResult((Intent) r2, 1001);     // Catch: ActivityNotFoundException -> L18
        return;
    L18:
        c();
        String r12 = "ActivityNotFoundException:exception";
    L19:
        HMSLog.e("BaseResolutionAdapter", r12);
        return;
    L21:
        if ((r2 instanceof PendingIntent) == false) goto L30;
        r11.startIntentSenderForResult(((PendingIntent) r2).getIntentSender(), 1001, null, 0, 0, 0);     // Catch: IntentSender.SendIntentException -> L24
        return;
    L24:
        c();
        r12 = "SendIntentException:exception";
        goto L19
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.i("BaseResolutionAdapter", "onBridgeActivityDestroy");
        this.a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int r2, int r3, Intent r4) {
        if (r2 == getRequestCode()) goto L6;
        return false;
    L6:
        HMSLog.i("BaseResolutionAdapter", "onBridgeActivityResult, resultCode: " + r3);
        if (r3 != 1001) goto L9;
    L10:
        if (r4 != null) goto L12;
        r4 = new Intent();
    L12:
        r4.putExtra(CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT, r3);
    L14:
        if (r3 != (-1)) goto L16;
    L21:
        SystemManager r5 = SystemManager.getInstance();
        String r6 = this.b;
    L22:
        r5.notifyResolutionResult(r4, r6);
        a();
        return true;
    L16:
        if (r4.hasExtra(KpmsConstant.KIT_UPDATE_RESULT) == true) goto L21;
        if (r4.hasExtra(CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT) == true) goto L21;
        r5 = SystemManager.getInstance();
        r6 = this.b;
        r4 = null;
        goto L22
    L9:
        if (r3 != 1002) goto L14;
        goto L10
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.i("BaseResolutionAdapter", "onBridgeConfigurationChanged");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int r1, KeyEvent r2) {
        HMSLog.i("BaseResolutionAdapter", "On key up when resolve conn error");
    }
}
