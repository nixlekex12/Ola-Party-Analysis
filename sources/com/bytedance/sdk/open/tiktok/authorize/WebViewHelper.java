package com.bytedance.sdk.open.tiktok.authorize;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.open.tiktok.authorize.model.Authorization;
import com.bytedance.sdk.open.tiktok.utils.Md5Utils;
import com.bytedance.sdk.open.tiktok.utils.SignatureUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewHelper {
    public WebViewHelper() {
    }

    public static String getLoadUrl(Context r7, Authorization.Request r8, String r9, String r10) {
        StringBuilder r0 = new StringBuilder();
        int r2 = 0;
        if (TextUtils.isEmpty(r8.optionalScope1) == true) goto L12;
        String[] r1 = r8.optionalScope1.split(",");
        int r4 = 0;
    L6:
        if (r4 >= r1.length) goto L12;
        if (r0.length() <= 0) goto L10;
        r0.append(",");
    L10:
        r0.append(r1[r4] + ",1");
        r4 = r4 + 1;
    L12:
        if (TextUtils.isEmpty(r8.optionalScope0) == true) goto L21;
        String[] r3 = r8.optionalScope0.split(",");
    L15:
        if (r2 >= r3.length) goto L21;
        if (r0.length() <= 0) goto L19;
        r0.append(",");
    L19:
        r0.append(r3[r2] + ",0");
        r2 = r2 + 1;
    L21:
        return new Uri.Builder().scheme("https").authority(r9).path(r10).appendQueryParameter("response_type", "code").appendQueryParameter("redirect_uri", r8.redirectUri).appendQueryParameter("client_key", r8.getClientKey()).appendQueryParameter("state", r8.state).appendQueryParameter(RemoteMessageConst.FROM, "opensdk").appendQueryParameter("scope", r8.scope).appendQueryParameter("optionalScope", r0.toString()).appendQueryParameter("signature", SignatureUtils.packageSignature(SignatureUtils.getMd5Signs(r7, r8.getCallerPackage()))).appendQueryParameter("app_identity", Md5Utils.hexDigest(r8.getCallerPackage())).appendQueryParameter("device_platform", "android").build().toString();
    }
}
