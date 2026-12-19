package com.huawei.hms.opendevice;

import android.content.Context;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.common.internal.ClientSettings;

/* JADX INFO: loaded from: classes4.dex */
public class OpenDeviceHmsClientBuilder extends AbstractClientBuilder<OpenDeviceHmsClient, OpenDeviceOptions> {
    public OpenDeviceHmsClientBuilder() {
    }

    @Override // com.huawei.hms.common.internal.AbstractClientBuilder
    public /* bridge */ /* synthetic */ AnyClient buildClient(Context r1, ClientSettings r2, BaseHmsClient.OnConnectionFailedListener r3, BaseHmsClient.ConnectionCallbacks r4) {
        return buildClient(r1, r2, r3, r4);
    }

    @Override // com.huawei.hms.common.internal.AbstractClientBuilder
    public OpenDeviceHmsClient buildClient(Context r2, ClientSettings r3, BaseHmsClient.OnConnectionFailedListener r4, BaseHmsClient.ConnectionCallbacks r5) {
        return new OpenDeviceHmsClient(r2, r3, r4, r5);
    }
}
