package com.bytedance.sdk.openadsdk.api;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;

/* JADX INFO: loaded from: classes2.dex */
public interface PAGLoadCallback<Ad> {
    @MainThread
    void onAdLoaded(Ad r1);

    @MainThread
    void onError(@NonNull PAGErrorModel r1);
}
