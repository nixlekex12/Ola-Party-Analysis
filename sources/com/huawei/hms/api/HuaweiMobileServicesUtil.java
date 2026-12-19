package com.huawei.hms.api;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.app.Fragment;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.common.ActivityMgr;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ReadApkFileUtil;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HuaweiMobileServicesUtil {
    public static final String HMS_ERROR_DIALOG = "HuaweiMobileServicesErrorDialog";
    private static final int HMS_VERSION_CODE_NOMDM = 20500000;
    private static final String TAG = "HuaweiMobileServicesUtil";

    public HuaweiMobileServicesUtil() {
    }

    public static Dialog getErrorDialog(int r2, Activity r3, int r4) {
        return HuaweiApiAvailability.getInstance().getErrorDialog(r3, r2, r4, null);
    }

    public static Dialog getErrorDialog(int r1, Activity r2, int r3, DialogInterface.OnCancelListener r4) {
        return HuaweiApiAvailability.getInstance().getErrorDialog(r2, r1, r3, r4);
    }

    public static String getErrorString(int r1) {
        return HuaweiApiAvailability.getInstance().getErrorString(r1);
    }

    @Deprecated
    public static String getOpenSourceSoftwareLicenseInfo(Context r0) {
        return "";
    }

    public static Context getRemoteContext(Context r2) {
        return r2.createPackageContext(HMSPackageManager.getInstance(r2).getHMSPackageName(), 2);
    L4:
        return null;
    }

    public static Resources getRemoteResource(Context r1) {
        return r1.getPackageManager().getResourcesForApplication(HMSPackageManager.getInstance(r1).getHMSPackageName());
    L4:
        return null;
    }

    public static int isHuaweiMobileServicesAvailable(Context r1) {
        return HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(r1);
    }

    public static int isHuaweiMobileServicesAvailable(Context r12, int r13) {
        Checker.checkNonNull(r12, "context must not be null.");
        PackageManagerHelper r0 = new PackageManagerHelper(r12);
        String r1 = HMSPackageManager.getInstance(r12).getHMSPackageNameForMultiService();
        HMSLog.i(TAG, "hmsPackageName is " + r1);
        PackageManagerHelper.PackageStates r2 = HMSPackageManager.getInstance(r12).getHMSPackageStatesForMultiService();
        PackageManagerHelper.PackageStates r4 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
        if (r4.equals(r2) == false) goto L6;
        HMSLog.i(TAG, "HMS is not installed");
        return 1;
    L6:
        String r5 = ReadApkFileUtil.getHmsPath(r12);
        if (HwBuildEx.VERSION.EMUI_SDK_INT >= 5) goto L21;
        if (r0.getPackageVersionCode(r1) >= HMS_VERSION_CODE_NOMDM) goto L21;
        if (ReadApkFileUtil.isCertFound(r5) == false) goto L21;
        String r14 = r0.getPackageSignature(r1);
        if ("B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05".equalsIgnoreCase(r14) == false) goto L15;
    L19:
        return 2;
    L15:
        if ("3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C".equalsIgnoreCase(r14) == true) goto L19;
        if ("3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C".equalsIgnoreCase(r14) == true) goto L19;
        return 9;
    L21:
        if (PackageManagerHelper.PackageStates.SPOOF.equals(r2) == false) goto L25;
        HMSLog.i(TAG, "HMS is spoofed");
        return 9;
    L25:
        if (PackageManagerHelper.PackageStates.DISABLED.equals(r2) == false) goto L29;
        HMSLog.i(TAG, "HMS is disabled");
        return 3;
    L29:
        if (r4.equals(r2) == false) goto L37;
        String r3 = r0.getPackageSignature(r1);
        if ("B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05".equalsIgnoreCase(r3) == true) goto L37;
        if ("3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C".equalsIgnoreCase(r3) == true) goto L37;
        if ("3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C".equalsIgnoreCase(r3) == true) goto L37;
        return 9;
    L37:
        HMSLog.i(TAG, "connect versionCode:" + HMSPackageManager.getInstance(r12).getHmsMultiServiceVersion());
        if (HMSPackageManager.getInstance(r12).isApkUpdateNecessary(r13) == false) goto L41;
        HMSLog.i(TAG, "The current version does not meet the minimum version requirements");
        return 2;
    L41:
        return 0;
    }

    public static boolean isUserRecoverableError(int r1) {
        return HuaweiApiAvailability.getInstance().isUserResolvableError(r1);
    }

    public static boolean popupErrDlgFragment(int r1, Activity r2, int r3, DialogInterface.OnCancelListener r4) {
        return HuaweiApiAvailability.getInstance().showErrorDialogFragment(r2, r1, r3, r4);
    }

    public static boolean popupErrDlgFragment(int r6, Activity r7, Fragment r8, int r9, DialogInterface.OnCancelListener r10) {
        return HuaweiApiAvailability.getInstance().showErrorDialogFragment(r7, r6, r8, r9, r10);
    }

    public static void setApplication(Application r1) {
        ActivityMgr.INST.init(r1);
    }

    public static boolean showErrorDialogFragment(int r2, Activity r3, int r4) {
        return HuaweiApiAvailability.getInstance().showErrorDialogFragment(r3, r2, r4, null);
    }

    public static void showErrorNotification(int r1, Context r2) {
        HuaweiApiAvailability.getInstance().showErrorNotification(r2, r1);
    }
}
