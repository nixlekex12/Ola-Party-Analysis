package com.bytedance.sdk.open.tiktok.api;

import android.content.Intent;
import com.bytedance.sdk.open.tiktok.authorize.model.Authorization;
import com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler;
import com.bytedance.sdk.open.tiktok.share.Share;
import com.bytedance.sdk.open.tiktok.share.ShareRequest;

/* JADX INFO: loaded from: classes2.dex */
public interface TikTokOpenApi {
    boolean authorize(Authorization.Request r1);

    String getSdkVersion();

    boolean handleIntent(Intent r1, IApiEventHandler r2);

    boolean isAppInstalled();

    boolean isAppSupportAuthorization();

    boolean isAppSupportShare();

    boolean isShareSupportFileProvider();

    boolean share(Share.Request r1);

    boolean share(ShareRequest r1);
}
