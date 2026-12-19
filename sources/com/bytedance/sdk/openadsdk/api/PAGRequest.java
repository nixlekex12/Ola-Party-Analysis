package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class PAGRequest {
    private Map<String, Object> icD;
    private String pvs;
    private Bundle vG;

    public PAGRequest() {
    }

    public final void addNetworkExtrasBundle(Class<?> r2, Bundle r3) {
        if (this.vG != null) goto L5;
        this.vG = new Bundle();
    L5:
        this.vG.putBundle(r2.getName(), r3);
    }

    public String getAdString() {
        return this.pvs;
    }

    public Map<String, Object> getExtraInfo() {
        return this.icD;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.vG;
    }

    public void setAdString(String r1) {
        this.pvs = r1;
    }

    public void setExtraInfo(Map<String, Object> r1) {
        this.icD = r1;
    }
}
