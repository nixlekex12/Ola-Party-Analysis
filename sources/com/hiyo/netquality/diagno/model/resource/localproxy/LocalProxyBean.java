package com.hiyo.netquality.diagno.model.resource.localproxy;

import androidx.annotation.Keep;
import com.hiyo.netquality.diagno.tester.BaseTestResult;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class LocalProxyBean extends BaseTestResult {
    public String proxyAddress;
    public int proxyPort;

    public LocalProxyBean() {
        super(true);
        this.proxyAddress = "";
        this.proxyPort = -1;
    }
}
