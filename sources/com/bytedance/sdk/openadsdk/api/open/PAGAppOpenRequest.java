package com.bytedance.sdk.openadsdk.api.open;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: loaded from: classes2.dex */
public class PAGAppOpenRequest extends PAGRequest {
    private int pvs;

    public PAGAppOpenRequest() {
    }

    public int getTimeout() {
        return this.pvs;
    }

    public void setTimeout(int r1) {
        this.pvs = r1;
    }
}
