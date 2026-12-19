package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class GrsApp {
    private static final String BRAND = null;
    private static final GrsApp INSTANCE = null;
    private static final String TAG = "GrsApp";
    private String appConfigName;

    static {
        INSTANCE = new GrsApp();
        String r0 = GrsApp.class.getPackage().getName();
        if ("com.huawei.hms.framework.network.grs".equals(r0) == false) goto L5;
        String r1 = "";
    L6:
        BRAND = r1;
        return;
    L5:
        String[] r2 = r0.split("\\.");
        Logger.v(TAG, "current brand is:" + r2[1]);
        r1 = r2[1];
        goto L6
    }

    private GrsApp() {
    }

    public static GrsApp getInstance() {
        return INSTANCE;
    }

    public String getAppConfigName() {
        return this.appConfigName;
    }

    public String getBrand(String r3) {
        String r0 = BRAND;
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return "";
    L7:
        return r0 + r3;
    }

    public String getIssueCountryCode(Context r2) {
        return a.a(r2, false).getCountryCode();
    }

    public void setAppConfigName(String r1) {
        this.appConfigName = r1;
    }
}
