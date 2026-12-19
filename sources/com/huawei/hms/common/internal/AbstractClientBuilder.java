package com.huawei.hms.common.internal;

import android.content.Context;
import com.huawei.hms.common.internal.AnyClient;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractClientBuilder<TClient extends AnyClient, TOption> {
    public AbstractClientBuilder() {
    }

    public abstract TClient buildClient(Context r1, ClientSettings r2, BaseHmsClient.OnConnectionFailedListener r3, BaseHmsClient.ConnectionCallbacks r4);
}
