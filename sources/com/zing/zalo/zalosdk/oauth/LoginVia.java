package com.zing.zalo.zalosdk.oauth;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes10.dex */
public final enum LoginVia extends Enum<LoginVia> {
    private static final /* synthetic */ LoginVia[] $VALUES = null;
    public static final LoginVia APP = null;
    public static final LoginVia APP_OR_WEB = null;
    public static final LoginVia WEB = null;

    static {
        LoginVia r0 = new LoginVia(GrsBaseInfo.CountryCodeSource.APP, 0);
        APP = r0;
        LoginVia r1 = new LoginVia("WEB", 1);
        WEB = r1;
        LoginVia r3 = new LoginVia("APP_OR_WEB", 2);
        APP_OR_WEB = r3;
        $VALUES = new LoginVia[]{r0, r1, r3};
    }

    private LoginVia(String r1, int r2) {
        super(r1, r2);
    }

    public static LoginVia valueOf(String r1) {
        return (LoginVia) Enum.valueOf(LoginVia.class, r1);
    }

    public static LoginVia[] values() {
        return (LoginVia[]) $VALUES.clone();
    }
}
