package com.bytedance.sdk.open.tiktok.impl;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.sdk.open.tiktok.api.TikTokOpenApi;
import com.bytedance.sdk.open.tiktok.authorize.AuthImpl;
import com.bytedance.sdk.open.tiktok.authorize.handler.SendAuthDataHandler;
import com.bytedance.sdk.open.tiktok.authorize.model.Authorization;
import com.bytedance.sdk.open.tiktok.base.IAPPCheckHelper;
import com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler;
import com.bytedance.sdk.open.tiktok.common.handler.IDataHandler;
import com.bytedance.sdk.open.tiktok.helper.MusicallyCheckHelperImpl;
import com.bytedance.sdk.open.tiktok.helper.TikTokCheckHelperImpl;
import com.bytedance.sdk.open.tiktok.share.Share;
import com.bytedance.sdk.open.tiktok.share.ShareDataHandler;
import com.bytedance.sdk.open.tiktok.share.ShareImpl;
import com.bytedance.sdk.open.tiktok.share.ShareRequest;
import com.bytedance.sdk.open.tiktok.ui.TikTokWebAuthorizeActivity;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TikTokOpenApiImpl implements TikTokOpenApi {
    private AuthImpl authImpl;
    private Map<Integer, IDataHandler> handlerMap;
    private final IAPPCheckHelper[] mAuthcheckApis;
    private Context mContext;
    private final IAPPCheckHelper[] mSharecheckApis;
    private ShareImpl shareImpl;

    public TikTokOpenApiImpl(Context r4, AuthImpl r5, ShareImpl r6) {
        HashMap r0 = new HashMap(2);
        this.handlerMap = r0;
        this.mContext = r4;
        this.shareImpl = r6;
        this.authImpl = r5;
        r0.put(1, new SendAuthDataHandler());
        this.handlerMap.put(2, new ShareDataHandler());
        this.mAuthcheckApis = new IAPPCheckHelper[]{new MusicallyCheckHelperImpl(r4), new TikTokCheckHelperImpl(r4)};
        this.mSharecheckApis = new IAPPCheckHelper[]{new MusicallyCheckHelperImpl(r4), new TikTokCheckHelperImpl(r4)};
    }

    private IAPPCheckHelper getSupportApiAppInfo(int r5) {
        int r0 = 0;
        if (r5 != 0) goto L5;
        IAPPCheckHelper[] r6 = this.mAuthcheckApis;
        int r1 = r6.length;
    L14:
        if (r0 >= r1) goto L26;
        IAPPCheckHelper r2 = r6[r0];
        if (r2.isAppSupportAuthorization() == true) goto L17;
        r0 = r0 + 1;
        goto L14
    L17:
        return r2;
    L26:
        return null;
    L5:
        if (r5 != 1) goto L19;
        IAPPCheckHelper[] r7 = this.mSharecheckApis;
        int r3 = r7.length;
    L8:
        if (r0 >= r3) goto L25;
        IAPPCheckHelper r4 = r7[r0];
        if (r4.isAppSupportShare() == true) goto L11;
        r0 = r0 + 1;
        goto L8
    L11:
        return r4;
    L25:
        return null;
    L19:
        return null;
    }

    private boolean sendWebAuthRequest(Authorization.Request r3) {
        return this.authImpl.authorizeWeb(TikTokWebAuthorizeActivity.class, r3);
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean authorize(Authorization.Request r9) {
        IAPPCheckHelper r0 = getSupportApiAppInfo(0);
        if (r0 == null) goto L7;
        return this.authImpl.authorizeNative(r9, r0.getPackageName(), r0.getRemoteAuthEntryActivity(), "tiktokapi.TikTokEntryActivity", "opensdk-oversea-external", "0.2.0.2");
    L7:
        return sendWebAuthRequest(r9);
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public String getSdkVersion() {
        return "0.2.0.2";
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean handleIntent(Intent r4, IApiEventHandler r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r4 != null) goto L8;
        r5.onErrorIntent(r4);
        return false;
    L8:
        Bundle r1 = r4.getExtras();
        if (r1 != null) goto L12;
        r5.onErrorIntent(r4);
        return false;
    L12:
        int r6 = r1.getInt("_bytedance_params_type");
        if (r6 != 0) goto L16;
        r6 = r1.getInt("_aweme_open_sdk_params_type");
    L16:
        if (r6 != 1) goto L18;
    L25:
        IDataHandler r0 = this.handlerMap.get(1);
    L24:
        return r0.handle(r6, r1, r5);
    L18:
        if (r6 == 2) goto L25;
        if (r6 != 3) goto L22;
    L22:
        r0 = this.handlerMap.get(2);
        goto L24
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean isAppInstalled() {
        IAPPCheckHelper[] r0 = this.mSharecheckApis;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].isAppInstalled() == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean isAppSupportAuthorization() {
        if (getSupportApiAppInfo(1) != null) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean isAppSupportShare() {
        if (getSupportApiAppInfo(1) != null) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean isShareSupportFileProvider() {
        IAPPCheckHelper[] r0 = this.mSharecheckApis;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].isShareSupportFileProvider() == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean share(Share.Request r11) {
        if (r11 != null) goto L6;
        return false;
    L6:
        if (isAppSupportShare() == false) goto L9;
        String r4 = getSupportApiAppInfo(1).getPackageName();
        return this.shareImpl.share("tiktokapi.TikTokEntryActivity", r4, "share.SystemShareActivity", r11, getSupportApiAppInfo(1).getRemoteAuthEntryActivity(), "opensdk-oversea-external", "0.2.0.2");
    L9:
        return false;
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean share(ShareRequest r1) {
        return share(r1.getShareRequest());
    }
}
