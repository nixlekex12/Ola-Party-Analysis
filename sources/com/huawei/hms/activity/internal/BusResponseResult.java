package com.huawei.hms.activity.internal;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public class BusResponseResult {
    private int code;
    private Intent intent;

    public BusResponseResult() {
    }

    public int getCode() {
        return this.code;
    }

    public Intent getIntent() {
        return this.intent;
    }

    public void setCode(int r1) {
        this.code = r1;
    }

    public void setIntent(Intent r1) {
        this.intent = r1;
    }
}
