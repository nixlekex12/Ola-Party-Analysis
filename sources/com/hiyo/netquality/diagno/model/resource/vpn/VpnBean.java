package com.hiyo.netquality.diagno.model.resource.vpn;

import androidx.annotation.Keep;
import com.hiyo.netquality.diagno.tester.BaseTestResult;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class VpnBean extends BaseTestResult {
    private boolean isUseProxy;
    private boolean isUseVpn;

    public VpnBean(boolean r1) {
        super(r1);
    }

    public boolean isUseProxy() {
        return this.isUseProxy;
    }

    public boolean isUseVpn() {
        return this.isUseVpn;
    }

    public void setUseProxy(boolean r1) {
        this.isUseProxy = r1;
    }

    public void setUseVpn(boolean r1) {
        this.isUseVpn = r1;
    }

    public String toString() {
        return "VpnBean{isUseVpn=" + this.isUseVpn + ", isUseProxy=" + this.isUseProxy + '}';
    }
}
