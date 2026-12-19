package com.bytedance.sdk.openadsdk.api;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface PAGExpressAdWrapperListener extends PAGAdWrapperListener {
    void onAdDismissed();

    void onAdShow(View r1, int r2);

    void onRenderFail(View r1, String r2, int r3);

    void onRenderSuccess(View r1, float r2, float r3);
}
