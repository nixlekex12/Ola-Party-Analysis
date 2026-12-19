package com.yy.appbase.http.netquality;

import com.yy.framework.core.y;
import com.yy.framework.core.z;

/* JADX INFO: loaded from: classes5.dex */
public final class PoorWifiImproveSwitch extends NetworkSettingSwitch {
    public PoorWifiImproveSwitch() {
        super(NetworkSettingType.POOR_WIFI, "poor_wifi_switch_user");
    }

    @Override // com.yy.appbase.http.netquality.NetworkSettingSwitch
    public void changeStatus() {
        super.changeStatus();
        if (getCurrentState() == false) goto L5;
        int r0 = com.yy.appbase.notify.a.Y0;
    L6:
        y r1 = y.a(r0);
        z.i().l(r1);
        stat(1, getCurrentState());
        return;
    L5:
        r0 = com.yy.appbase.notify.a.X0;
        goto L6
    }
}
