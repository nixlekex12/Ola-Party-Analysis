package com.huawei.hms.common.internal;

import android.app.Activity;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.ui.NotInstalledHmsDialogHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectionErrorMessages {
    public ConnectionErrorMessages() {
    }

    public static String getErrorDialogButtonMessage(Activity r0, int r1) {
        if (ResourceLoaderUtil.getmContext() != null) goto L6;
        ResourceLoaderUtil.setmContext(r0.getApplicationContext());
    L6:
        return ResourceLoaderUtil.getString("hms_confirm");
    }

    public static String getErrorMessage(Activity r3, int r4) {
        if (ResourceLoaderUtil.getmContext() != null) goto L6;
        ResourceLoaderUtil.setmContext(r3.getApplicationContext());
    L6:
        if (r4 == 1) goto L12;
        if (r4 == 2) goto L12;
        return null;
    L12:
        return r3.getString(ResourceLoaderUtil.getStringId("hms_apk_not_installed_hints"), new Object[]{NotInstalledHmsDialogHelper.getAppName(r3)});
    }

    public static String getErrorTitle(Activity r3, int r4) {
        if (ResourceLoaderUtil.getmContext() != null) goto L6;
        ResourceLoaderUtil.setmContext(r3.getApplicationContext());
    L6:
        if (r4 != 1) goto L8;
    L19:
        return null;
    L8:
        if (r4 == 2) goto L19;
        if (r4 == 3) goto L18;
        if (r4 == 9) goto L16;
        String r5 = "Unexpected error code " + r4;
    L14:
        HMSLog.e("HuaweiApiAvailability", r5);
        return null;
    L16:
        r5 = "Huawei Mobile Services is invalid. Cannot recover.";
        goto L14
    L18:
        return ResourceLoaderUtil.getString("hms_bindfaildlg_message");
    }
}
