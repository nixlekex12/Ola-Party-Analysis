package com.bytedance.sdk.open.tiktok.common.model;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseResp {
    public int errorCode;
    public String errorMsg;
    public Bundle extras;

    public BaseResp() {
    }

    public boolean checkArgs() {
        return true;
    }

    public void fromBundle(Bundle r2) {
        this.errorCode = r2.getInt("_bytedance_params_error_code");
        this.errorMsg = r2.getString("_bytedance_params_error_msg");
        this.extras = r2.getBundle("_bytedance_params_extra");
    }

    public abstract int getType();

    public boolean isCancel() {
        if (this.errorCode != (-2)) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isSuccess() {
        if (this.errorCode != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void toBundle(Bundle r3) {
        r3.putInt("_bytedance_params_error_code", this.errorCode);
        r3.putString("_bytedance_params_error_msg", this.errorMsg);
        r3.putInt("_bytedance_params_type", getType());
        r3.putBundle("_bytedance_params_extra", this.extras);
    }
}
