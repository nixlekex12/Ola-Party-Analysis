package com.yy.appbase.http.netquality;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkSettingService {

    @NotNull
    public static final NetworkSettingService INSTANCE = null;

    @NotNull
    private static final PoorWifiImproveSwitch poorWifiImprove = null;

    static {
        INSTANCE = new NetworkSettingService();
        poorWifiImprove = new PoorWifiImproveSwitch();
    }

    private NetworkSettingService() {
    }

    @NotNull
    public final PoorWifiImproveSwitch getPoorWifiImprove() {
        return poorWifiImprove;
    }
}
