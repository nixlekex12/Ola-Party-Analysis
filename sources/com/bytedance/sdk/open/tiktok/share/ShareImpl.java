package com.bytedance.sdk.open.tiktok.share;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.open.tiktok.common.handler.IDataHandler;
import com.bytedance.sdk.open.tiktok.utils.AppUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ShareImpl {
    private List<IDataHandler> handlers;
    private String mClientKey;
    private Context mContext;

    public ShareImpl(Context r2, String r3) {
        ArrayList r0 = new ArrayList();
        this.handlers = r0;
        this.mContext = r2;
        this.mClientKey = r3;
        r0.add(new ShareDataHandler());
    }

    private String buildComponentClassName(String r2, String r3) {
        return "com.ss.android.ugc.aweme." + r3;
    }

    public boolean share(String r4, String r5, String r6, Share.Request r7, String r8, String r9, String r10) {
        if (TextUtils.isEmpty(r5) == true) goto L28;
        if (r7 == null) goto L28;
        if (this.mContext == null) goto L28;
        if (r7.checkArgs() == true) goto L11;
        return false;
    L11:
        Bundle r0 = new Bundle();
        if (AppUtil.getPlatformSDKVersion(this.mContext, r5, r8) < 3) goto L14;
        r7.toBundle(r0);
    L14:
        r0.putString("_aweme_open_sdk_params_client_key", this.mClientKey);
        r0.putString("_aweme_open_sdk_params_caller_package", this.mContext.getPackageName());
        r0.putString("_aweme_open_sdk_params_caller_sdk_version", "1");
        if (TextUtils.isEmpty(r7.callerLocalEntry) == false) goto L17;
        r0.putString("_aweme_open_sdk_params_caller_local_entry", this.mContext.getPackageName() + "." + r4);
    L17:
        Bundle r11 = r7.extras;
        if (r11 == null) goto L20;
        r0.putBundle("_bytedance_params_extra", r11);
    L20:
        r0.putString("_aweme_params_caller_open_sdk_name", r9);
        r0.putString("_aweme_params_caller_open_sdk_version", r10);
        Intent r12 = new Intent();
        r12.setComponent(new ComponentName(r5, buildComponentClassName(r5, r6)));
        r12.putExtras(r0);
        if ((this.mContext instanceof Activity) == true) goto L24;
        r12.addFlags(268435456);
    L24:
        r12.addFlags(32768);
        this.mContext.startActivity(r12);     // Catch: Exception -> L29
        return true;
    L28:
        return false;
    }
}
