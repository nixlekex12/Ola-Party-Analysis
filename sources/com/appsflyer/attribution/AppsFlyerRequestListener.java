package com.appsflyer.attribution;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface AppsFlyerRequestListener {
    void onError(int r1, @NonNull String r2);

    void onSuccess();
}
