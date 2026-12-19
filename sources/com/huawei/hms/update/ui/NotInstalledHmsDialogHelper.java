package com.huawei.hms.update.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.ResourceLoaderUtil;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class NotInstalledHmsDialogHelper {
    public NotInstalledHmsDialogHelper() {
    }

    public static int a(Context r2) {
        if (r2 != null) goto L6;
        return 0;
    L6:
        return r2.getResources().getIdentifier("androidhwext:style/Theme.Emui", null, null);
    }

    public static String a(Context r4, String r5) {
        if (r4 != null) goto L7;
        String r6 = "In getAppName, context is null.";
    L5:
        HMSLog.e("NotInstalledHmsDialogHelper", r6);
        return "";
    L7:
        PackageManager r2 = r4.getPackageManager();
        if (r2 != null) goto L19;
        r6 = "In getAppName, Failed to get 'PackageManager' instance.";
        goto L5
    L19:
    L18:
        r6 = "In getAppName, Failed to get app name.";
        goto L5
    L11:
        if (TextUtils.isEmpty(r5) == false) goto L13;
        r5 = r4.getPackageName();     // Catch: Throwable -> L18
    L13:
        CharSequence r7 = r2.getApplicationLabel(r2.getApplicationInfo(r5, TJ.FLAG_FORCESSE3));     // Catch: Throwable -> L18
        if (r7 == null) goto L21;
        return r7.toString();
    L21:
        return "";
    }

    public static void b(Context r1) {
        if (ResourceLoaderUtil.getmContext() != null) goto L6;
        ResourceLoaderUtil.setmContext(r1.getApplicationContext());
        return;
    }

    public static String getAppName(Activity r1) {
        return a(r1, r1.getPackageName());
    }

    public static int getConfirmResId(Activity r1) {
        Checker.checkNonNull(r1, "activity must not be null");
        b(r1);
        return ResourceLoaderUtil.getStringId("hms_confirm");
    }

    public static AlertDialog.Builder getDialogBuilder(Activity r5) {
        Checker.checkNonNull(r5, "activity must not be null");
        b(r5);
        int r0 = ResourceLoaderUtil.getStringId("hms_apk_not_installed_hints");
        String r1 = a(r5, r5.getPackageName());
        return new AlertDialog.Builder(r5, getDialogThemeId(r5)).setMessage(r5.getString(r0, new Object[]{r1}));
    }

    public static int getDialogThemeId(Activity r2) {
        if (a(r2) == 0) goto L7;
        return 0;
    L7:
        if (r2 != null) goto L10;
        return 3;
    L10:
        if ((r2.getResources().getConfiguration().uiMode & 48) != 32) goto L13;
        return 2;
    L13:
        return 3;
    }
}
