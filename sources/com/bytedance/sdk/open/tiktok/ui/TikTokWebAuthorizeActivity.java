package com.bytedance.sdk.open.tiktok.ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.bytedance.sdk.open.tiktok.TikTokOpenApiFactory;
import com.bytedance.sdk.open.tiktok.api.TikTokOpenApi;
import com.bytedance.sdk.open.tiktok.authorize.model.Authorization;
import com.bytedance.sdk.open.tiktok.authorize.ui.BaseWebAuthorizeActivity;
import com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler;
import com.bytedance.sdk.open.tiktok.common.model.BaseResp;
import com.bytedance.sdk.open.tiktok.utils.ViewUtils;

/* JADX INFO: loaded from: classes2.dex */
public class TikTokWebAuthorizeActivity extends BaseWebAuthorizeActivity {
    private TikTokOpenApi ttOpenApi;

    public TikTokWebAuthorizeActivity() {
    }

    @Override // com.bytedance.sdk.open.tiktok.authorize.ui.BaseWebAuthorizeActivity
    protected String errorCode2Message(int r1) {
        return "";
    }

    @Override // com.bytedance.sdk.open.tiktok.authorize.ui.BaseWebAuthorizeActivity
    protected String getAuthPath() {
        return "/platform/oauth/connect/";
    }

    @Override // com.bytedance.sdk.open.tiktok.authorize.ui.BaseWebAuthorizeActivity
    protected String getDomain() {
        return "open-api.tiktok.com";
    }

    @Override // com.bytedance.sdk.open.tiktok.authorize.ui.BaseWebAuthorizeActivity
    protected String getHost() {
        return "open-api.tiktok.com";
    }

    @Override // com.bytedance.sdk.open.tiktok.authorize.ui.BaseWebAuthorizeActivity
    protected boolean handleIntent(Intent r2, IApiEventHandler r3) {
        return this.ttOpenApi.handleIntent(r2, r3);
    }

    @Override // com.bytedance.sdk.open.tiktok.authorize.ui.BaseWebAuthorizeActivity
    protected boolean isNetworkAvailable() {
        return true;
    }

    @Override // com.bytedance.sdk.open.tiktok.authorize.ui.BaseWebAuthorizeActivity, android.app.Activity
    protected void onCreate(Bundle r2) {
        this.ttOpenApi = TikTokOpenApiFactory.create(this);
        super.onCreate(r2);
        this.mCancelImg.setColorFilter(-16777216);
        ViewUtils.setStatusBarColor(this, 0);
    }

    @Override // com.bytedance.sdk.open.tiktok.authorize.ui.BaseWebAuthorizeActivity
    protected void sendInnerResponse(Authorization.Request r4, BaseResp r5) {
        if (r5 != null) goto L4;
    L9:
        sendInnerResponse("tiktokapi.TikTokEntryActivity", r4, r5);
        return;
    L4:
        if (this.mContentWebView == null) goto L9;
        if (r5.extras != null) goto L8;
        r5.extras = new Bundle();
    L8:
        r5.extras.putString("wap_authorize_url", this.mContentWebView.getUrl());
        goto L9
    }

    @Override // com.bytedance.sdk.open.tiktok.authorize.ui.BaseWebAuthorizeActivity
    protected void setContainerViewBgColor() {
        RelativeLayout r0 = this.mContainer;
        if (r0 == null) goto L6;
        r0.setBackgroundColor(Color.parseColor("#FFFFFF"));
        return;
    }
}
