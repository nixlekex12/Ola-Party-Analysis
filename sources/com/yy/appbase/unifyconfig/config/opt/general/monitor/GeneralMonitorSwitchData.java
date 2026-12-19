package com.yy.appbase.unifyconfig.config.opt.general.monitor;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GeneralMonitorSwitchData {
    public int subType;
    public String subUri;
    public GeneralMonitorBaseSwitchData switchData;
    public int type;
    public String uri;

    public GeneralMonitorSwitchData() {
    }

    public boolean isMatch(int r3, int r4, String r5, String r6) {
        int r0 = this.type;
        if (r0 <= 0) goto L6;
        if (r0 == r3) goto L6;
        return false;
    L6:
        int r1 = this.subType;
        if (r1 <= 0) goto L11;
        if (r1 == r4) goto L11;
        return false;
    L11:
        if (p1.G(this.uri) == false) goto L16;
        if (p1.k(this.uri, r5) == true) goto L16;
        return false;
    L16:
        if (p1.G(this.subUri) == true) goto L18;
    L20:
        if (r3 <= 0) goto L22;
    L23:
        return true;
    L22:
        if (p1.G(r5) == true) goto L23;
        return false;
    L18:
        if (p1.k(this.subUri, r6) == true) goto L20;
        return false;
    }

    public boolean isSwitchOn() {
        GeneralMonitorBaseSwitchData r0 = this.switchData;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isSwitchOn() == false) goto L7;
        return true;
    }
}
