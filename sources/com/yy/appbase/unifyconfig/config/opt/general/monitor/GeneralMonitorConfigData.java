package com.yy.appbase.unifyconfig.config.opt.general.monitor;

import com.yy.base.utils.DontProguardClass;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GeneralMonitorConfigData {
    public List<GeneralMonitorSwitchData> perfSwitches;
    public GeneralMonitorBaseSwitchData totalSwitch;

    public GeneralMonitorConfigData() {
    }

    public boolean isPerfSwitchOn(int r5, int r6, String r7, String r8) {
        GeneralMonitorBaseSwitchData r0 = this.totalSwitch;
        if (r0 != null) goto L5;
    L21:
        return false;
    L5:
        if (r0.isSwitchOn() == false) goto L21;
        List<GeneralMonitorSwitchData> r1 = this.perfSwitches;
        if (r1 == null) goto L21;
        if (r1 == null) goto L21;
        if (r1.size() <= 0) goto L21;
        Iterator<GeneralMonitorSwitchData> r2 = r1.iterator();
    L14:
        if (r2.hasNext() == false) goto L21;
        GeneralMonitorSwitchData r3 = r2.next();
        if (r3 == null) goto L14;
        if (r3.isMatch(r5, r6, r7, r8) == false) goto L14;
        return r3.isSwitchOn();
    }
}
