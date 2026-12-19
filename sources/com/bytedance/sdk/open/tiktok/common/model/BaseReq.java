package com.bytedance.sdk.open.tiktok.common.model;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseReq {
    public String callerLocalEntry;
    public String callerPackage;
    public String callerVersion;
    public Bundle extras;

    public BaseReq() {
    }

    public boolean checkArgs() {
        return true;
    }

    public void fromBundle(Bundle r2) {
        this.callerPackage = r2.getString("_bytedance_params_type_caller_package");
        this.callerVersion = r2.getString("__bytedance_base_caller_version");
        this.extras = r2.getBundle("_bytedance_params_extra");
        this.callerLocalEntry = r2.getString("_bytedance_params_from_entry");
    }

    public String getCallerLocalEntry() {
        return this.callerLocalEntry;
    }

    public String getCallerPackage() {
        return this.callerPackage;
    }

    public String getCallerVersion() {
        return this.callerVersion;
    }

    public abstract int getType();

    public void toBundle(Bundle r3) {
        r3.putInt("_bytedance_params_type", getType());
        r3.putBundle("_bytedance_params_extra", this.extras);
        r3.putString("_bytedance_params_from_entry", this.callerLocalEntry);
        r3.putString("_aweme_params_caller_open_sdk_common_name", "opensdk-oversea-external");
        r3.putString("_aweme_params_caller_open_sdk_common_version", "0.2.0.2");
    }
}
