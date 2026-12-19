package com.bytedance.sdk.open.tiktok.common.handler;

import android.content.Intent;
import com.bytedance.sdk.open.tiktok.common.model.BaseReq;
import com.bytedance.sdk.open.tiktok.common.model.BaseResp;

/* JADX INFO: loaded from: classes2.dex */
public interface IApiEventHandler {
    void onErrorIntent(Intent r1);

    void onReq(BaseReq r1);

    void onResp(BaseResp r1);
}
