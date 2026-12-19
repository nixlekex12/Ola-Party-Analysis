package com.bytedance.sdk.open.tiktok.helper;

import android.content.Context;
import com.bytedance.sdk.open.tiktok.base.BaseCheckHelperImpl;

/* JADX INFO: loaded from: classes2.dex */
public class TikTokCheckHelperImpl extends BaseCheckHelperImpl {
    public TikTokCheckHelperImpl(Context r1) {
        super(r1);
    }

    @Override // com.bytedance.sdk.open.tiktok.base.BaseCheckHelperImpl
    protected int getAuthRequestApi() {
        return 1;
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IAPPCheckHelper
    public String getPackageName() {
        return "com.ss.android.ugc.trill";
    }

    @Override // com.bytedance.sdk.open.tiktok.base.BaseCheckHelperImpl
    public String getSignature() {
        return "aea615ab910015038f73c47e45d21466";
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IAPPCheckHelper
    public boolean isShareSupportFileProvider() {
        return isAppSupportAPI(getPackageName(), getRemoteAuthEntryActivity(), 5);
    }
}
