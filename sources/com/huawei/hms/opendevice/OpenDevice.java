package com.huawei.hms.opendevice;

import android.content.Context;
import com.huawei.hms.utils.Checker;

/* JADX INFO: loaded from: classes4.dex */
public class OpenDevice {
    public OpenDevice() {
    }

    public static OpenDeviceClient getOpenDeviceClient(Context r1) {
        Checker.assertNonNull(r1);
        return new OpenDeviceClientImpl(r1);
    }
}
