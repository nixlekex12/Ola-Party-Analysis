package com.bytedance.sdk.open.tiktok.base;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.open.tiktok.utils.AppUtil;
import com.bytedance.sdk.open.tiktok.utils.SignatureUtils;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseCheckHelperImpl implements IAPPCheckHelper {
    private Context mContext;

    public BaseCheckHelperImpl(Context r1) {
        this.mContext = r1;
    }

    private boolean isAppSupportAuthApi() {
        return isAppSupportAPI(getPackageName(), getRemoteAuthEntryActivity(), getAuthRequestApi());
    }

    private boolean isAppSupportShareApi(String r1, String r2, int r3) {
        return isAppSupportAPI(r1, r2, r3);
    }

    protected abstract int getAuthRequestApi();

    public int getPlatformSDKVersion(String r3, String r4) {
        if (this.mContext != null) goto L5;
    L15:
        return -1;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L15;
        ComponentName r0 = new ComponentName(r3, AppUtil.buildComponentClassName(r3, r4));     // Catch: PackageManager.NameNotFoundException -> L13
        ActivityInfo r5 = this.mContext.getPackageManager().getActivityInfo(r0, TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L13
        if (r5 == null) goto L15;
        Bundle r6 = r5.metaData;     // Catch: PackageManager.NameNotFoundException -> L13
        if (r6 == null) goto L15;
        return r6.getInt("BD_PLATFORM_SDK_VERSION", -1);
    L13:
        e = move-exception;
        e.printStackTrace();
        goto L15
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IAPPCheckHelper
    public String getRemoteAuthEntryActivity() {
        return "openauthorize.AwemeAuthorizedActivity";
    }

    public abstract String getSignature();

    @Override // com.bytedance.sdk.open.tiktok.base.IAPPCheckHelper
    public boolean isAppInstalled() {
        return isAppSupportAPI(getPackageName(), getRemoteAuthEntryActivity(), getAuthRequestApi());
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IAPPCheckHelper
    public boolean isAppSupportAPI(int r3) {
        return isAppSupportAPI(getPackageName(), getRemoteAuthEntryActivity(), r3);
    }

    public boolean isAppSupportAPI(String r5, String r6, int r7) {
        if (this.mContext != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L18;
        Intent r0 = new Intent();
        r0.setComponent(new ComponentName(r5, AppUtil.buildComponentClassName(r5, r6)));
        ActivityInfo r1 = r0.resolveActivityInfo(this.mContext.getPackageManager(), 65536);
        int r8 = getPlatformSDKVersion(r5, r6);
        if (r1 != null) goto L10;
        return false;
    L10:
        if (r1.exported == false) goto L16;
        if (r8 < r7) goto L17;
        return true;
    L17:
        return false;
    L16:
        return false;
    L18:
        return false;
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IAPPCheckHelper
    public boolean isAppSupportAuthorization() {
        if (isAppSupportAuthApi() == true) goto L5;
    L7:
        return false;
    L5:
        if (SignatureUtils.validateSign(this.mContext, getPackageName(), getSignature()) == false) goto L7;
        return true;
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IAPPCheckHelper
    public boolean isAppSupportShare() {
        return isAppSupportShareApi(getPackageName(), getRemoteAuthEntryActivity(), 3);
    }
}
