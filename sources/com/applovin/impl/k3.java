package com.applovin.impl;

import com.applovin.sdk.AppLovinSdkConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class k3 {
    private final AppLovinSdkConfiguration.ConsentFlowUserGeography a;

    public k3(AppLovinSdkConfiguration.ConsentFlowUserGeography r1) {
        this.a = r1;
    }

    public AppLovinSdkConfiguration.ConsentFlowUserGeography a() {
        return this.a;
    }

    protected boolean a(Object r1) {
        return r1 instanceof k3;
    }

    public boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof k3) == true) goto L8;
        return false;
    L8:
        k3 r5 = (k3) r4;
        if (r5.a(this) == true) goto L11;
        return false;
    L11:
        AppLovinSdkConfiguration.ConsentFlowUserGeography r1 = a();
        AppLovinSdkConfiguration.ConsentFlowUserGeography r6 = r5.a();
        if (r1 != null) goto L16;
        if (r6 != null) goto L17;
    L18:
        return true;
    L17:
        return false;
    L16:
        if (r1.equals(r6) == true) goto L18;
        goto L17
    }

    public int hashCode() {
        AppLovinSdkConfiguration.ConsentFlowUserGeography r0 = a();
        if (r0 != null) goto L5;
        int r1 = 43;
    L7:
        return r1 + 59;
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    public String toString() {
        return "CmpAdapterParameters(debugUserGeography=" + a() + ")";
    }
}
