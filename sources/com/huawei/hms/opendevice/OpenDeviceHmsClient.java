package com.huawei.hms.opendevice;

import android.content.Context;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.common.internal.ClientSettings;
import com.huawei.hms.common.internal.HmsClient;

/* JADX INFO: loaded from: classes4.dex */
public class OpenDeviceHmsClient extends HmsClient {
    public OpenDeviceHmsClient(Context r1, ClientSettings r2, BaseHmsClient.OnConnectionFailedListener r3, BaseHmsClient.ConnectionCallbacks r4) {
        super(r1, r2, r3, r4);
    }

    @Override // com.huawei.hms.common.internal.BaseHmsClient
    public int getMinApkVersion() {
        return 30000000;
    }
}
