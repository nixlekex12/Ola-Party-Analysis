package com.huawei.hms.framework.common.check;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class ProviderCheckUtil {
    private static String TAG = "ProviderCheckUtil";

    static {
    }

    public ProviderCheckUtil() {
    }

    public static boolean isValid(Uri r5) {
        if (r5 == null) goto L15;
        PackageManager r1 = ContextHolder.getAppContext().getPackageManager();
        ProviderInfo r6 = r1.resolveContentProvider(r5.getAuthority(), 0);
        if (r6 == null) goto L13;
        ApplicationInfo r7 = r6.applicationInfo;
        if (r7 == null) goto L16;
        String r8 = r7.packageName;
        Logger.v(TAG, "Target provider service's package name is : " + r8);
        if (r8 != null) goto L11;
        return false;
    L11:
        if (r1.checkSignatures("com.huawei.hwid", r8) == 0) goto L19;
        return false;
    L19:
        return true;
    L16:
        return false;
    L13:
        Logger.w(TAG, "Invalid param");
        return false;
    L15:
        return false;
    }
}
