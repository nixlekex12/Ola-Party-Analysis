package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public class BundleResult {
    private int a;
    private Bundle b;

    public BundleResult(int r1, Bundle r2) {
        this.a = r1;
        this.b = r2;
    }

    public int getResultCode() {
        return this.a;
    }

    public Bundle getRspBody() {
        return this.b;
    }

    public void setResultCode(int r1) {
        this.a = r1;
    }

    public void setRspBody(Bundle r1) {
        this.b = r1;
    }
}
