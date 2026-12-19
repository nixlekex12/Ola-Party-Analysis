package com.bytedance.sdk.open.tiktok.authorize;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.open.tiktok.authorize.model.Authorization;
import com.bytedance.sdk.open.tiktok.utils.AppUtil;

/* JADX INFO: loaded from: classes2.dex */
public class AuthImpl {
    private Activity mActivity;
    private String mClientKey;

    public AuthImpl(Activity r1, String r2) {
        this.mActivity = r1;
        this.mClientKey = r2;
    }

    public boolean authorizeNative(Authorization.Request r5, String r6, String r7, String r8, String r9, String r10) {
        if (TextUtils.isEmpty(r6) == true) goto L18;
        if (r5 == null) goto L18;
        if (this.mActivity == null) goto L18;
        if (r5.checkArgs() == true) goto L11;
        return false;
    L11:
        Bundle r0 = new Bundle();
        r5.toBundle(r0);
        r0.putString("_bytedance_params_client_key", this.mClientKey);
        r0.putString("_bytedance_params_type_caller_package", this.mActivity.getPackageName());
        if (TextUtils.isEmpty(r5.callerLocalEntry) == false) goto L14;
        r0.putString("_bytedance_params_from_entry", AppUtil.buildComponentClassName(this.mActivity.getPackageName(), r8));
    L14:
        r0.putString("_aweme_params_caller_open_sdk_name", r9);
        r0.putString("_aweme_params_caller_open_sdk_version", r10);
        Intent r11 = new Intent();
        r11.setComponent(new ComponentName(r6, AppUtil.buildComponentClassName(r6, r7)));
        r11.putExtras(r0);
        this.mActivity.startActivityForResult(r11, 100);     // Catch: Exception -> L19
        return true;
    L18:
        return false;
    }

    public boolean authorizeWeb(Class r4, Authorization.Request r5) {
        if (r5 != null) goto L5;
    L14:
        return false;
    L5:
        if (this.mActivity == null) goto L14;
        if (r5.checkArgs() == true) goto L10;
        return false;
    L10:
        Bundle r1 = new Bundle();
        r5.toBundle(r1);
        r1.putString("_bytedance_params_client_key", this.mClientKey);
        r1.putString("_bytedance_params_type_caller_package", this.mActivity.getPackageName());
        Intent r6 = new Intent(this.mActivity, r4);
        r6.putExtras(r1);
        this.mActivity.startActivity(r6);     // Catch: Exception -> L15
        return true;
    }
}
