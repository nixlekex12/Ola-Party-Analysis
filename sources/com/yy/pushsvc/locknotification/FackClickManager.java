package com.yy.pushsvc.locknotification;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.RomUtils;

/* JADX INFO: loaded from: classes10.dex */
public class FackClickManager {
    public FackClickManager() {
    }

    static /* synthetic */ void access$000(FackClickManager r0, Context r1, Intent r2) {
        r0.reportClick(r1, r2);
    }

    private void gotoDisableKeyguard(final Activity r5) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
    L7:
        long r0 = 500;
    L8:
        new Handler(Looper.getMainLooper()).postDelayed(new AnonymousClass2(this, r5), r0);
        return;
    L5:
        if (RomUtils.isOppo() == true) goto L7;
        r0 = 0;
        goto L8
    }

    private boolean isKeyguardLocked(Activity r2) {
        KeyguardManager r3 = (KeyguardManager) r2.getSystemService("keyguard");
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.isKeyguardLocked();
    }

    private void reportClick(Context r6, Intent r7) {
        if (r7 == null) goto L10;
        long r0 = r7.getLongExtra(RemoteMessageConst.MSGID, 0);     // Catch: Throwable -> L5
        String r2 = r7.getStringExtra("pushId");     // Catch: Throwable -> L5
        String r8 = r7.getStringExtra("channelType");     // Catch: Throwable -> L5
        Property r3 = new Property();     // Catch: Throwable -> L5
        r3.putString("msgid", String.valueOf(r0));     // Catch: Throwable -> L5
        r3.putString("pushid", String.valueOf(r2));     // Catch: Throwable -> L5
        PushReporter.getInstance().reportNotificationEventToHiido(r6, "PushLockNotificationClicked", r8, r3);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        PushLog.inst().log("FackClickManager,reportClick,erro=" + th);
        return;
    }

    public void onClick(final Activity r4, final Intent r5) {
        if (r4 == null) goto L20;
        KeyguardManager r0 = (KeyguardManager) r4.getSystemService("keyguard");     // Catch: Throwable -> L16
        if (r0 != null) goto L6;
        return;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L11;
        if (RomUtils.isOppo() == true) goto L11;
        a.a(r0, r4, new AnonymousClass1(this, r4, r5));     // Catch: Throwable -> L16
        return;
    L11:
        if (isKeyguardLocked(r4) == false) goto L14;
        gotoDisableKeyguard(r4);     // Catch: Throwable -> L16
        reportClick(r4, r5);     // Catch: Throwable -> L16
    L13:
        r4.finish();     // Catch: Throwable -> L16
        return;
    L14:
        r4.sendBroadcast(r5);     // Catch: Throwable -> L16
        reportClick(r4, r5);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        PushLog.inst().log("FackClickManager,onViewClick,erro=" + th);
        return;
    }
}
