package com.huawei.hms.aaid.task;

import android.content.Context;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.common.internal.ClientSettings;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class PushClientBuilder extends AbstractClientBuilder<PushClient, Api.ApiOptions.NoOptions> {
    public PushClientBuilder() {
    }

    @Override // com.huawei.hms.common.internal.AbstractClientBuilder
    public PushClient buildClient(Context r3, ClientSettings r4, BaseHmsClient.OnConnectionFailedListener r5, BaseHmsClient.ConnectionCallbacks r6) {
        r4.setApiName(Arrays.asList(new String[]{HuaweiApiAvailability.HMS_API_NAME_PUSH, "Core.API"}));
        return new PushClient(r3, r4, r5, r6);
    }

    @Override // com.huawei.hms.common.internal.AbstractClientBuilder
    public /* bridge */ /* synthetic */ AnyClient buildClient(Context r1, ClientSettings r2, BaseHmsClient.OnConnectionFailedListener r3, BaseHmsClient.ConnectionCallbacks r4) {
        return buildClient(r1, r2, r3, r4);
    }
}
