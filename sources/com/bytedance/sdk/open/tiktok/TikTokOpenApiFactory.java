package com.bytedance.sdk.open.tiktok;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.sdk.open.tiktok.api.TikTokOpenApi;
import com.bytedance.sdk.open.tiktok.authorize.AuthImpl;
import com.bytedance.sdk.open.tiktok.impl.TikTokOpenApiImpl;
import com.bytedance.sdk.open.tiktok.share.ShareImpl;

/* JADX INFO: loaded from: classes2.dex */
public class TikTokOpenApiFactory {
    private static TikTokOpenConfig sConfig;

    public TikTokOpenApiFactory() {
    }

    public static TikTokOpenApi create(Activity r3) {
        TikTokOpenConfig r0 = sConfig;
        if (r0 != null) goto L6;
        return null;
    L6:
        ShareImpl r1 = new ShareImpl(r3, r0.clientKey);
        return new TikTokOpenApiImpl(r3, new AuthImpl(r3, sConfig.clientKey), r1);
    }

    public static boolean init(TikTokOpenConfig r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (TextUtils.isEmpty(r1.clientKey) == true) goto L9;
        sConfig = r1;
        return true;
    L9:
        return false;
    }
}
