package com.yy.appbase.unifyconfig.config.opt.general.monitor;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GeneralMonitorBaseSwitchData {
    public int percent;
    public int runtimeSwitch;
    public boolean swtichOn;
    public String version;

    public GeneralMonitorBaseSwitchData() {
        this.version = "";
        this.runtimeSwitch = -1;
    }

    public boolean isSwitchOn() {
        if (this.runtimeSwitch != (-1)) goto L24;
        if (this.swtichOn == true) goto L7;
    L9:
        int r0 = 0;
    L10:
        if (r0 != 0) goto L12;
    L15:
        if (r0 != 0) goto L17;
    L22:
        this.runtimeSwitch = r0;
        goto L24
    L17:
        if (p1.G(this.version) == false) goto L22;
        if (p1.k(this.version, VersionUtils.g()) == false) goto L21;
        r0 = 1;
        goto L22
    L21:
        r0 = 0;
        goto L22
    L12:
        if ((System.currentTimeMillis() % 1000) >= this.percent) goto L14;
        r0 = 1;
        goto L15
    L14:
        r0 = 0;
        goto L15
    L7:
        if (this.percent <= 0) goto L9;
        r0 = 1;
    L24:
        if (this.runtimeSwitch != 1) goto L27;
        return true;
    L27:
        return false;
    }
}
