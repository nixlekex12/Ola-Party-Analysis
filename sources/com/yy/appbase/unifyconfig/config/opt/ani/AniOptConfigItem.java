package com.yy.appbase.unifyconfig.config.opt.ani;

import com.yy.appbase.unifyconfig.config.opt.OptStrategy;
import com.yy.appbase.unifyconfig.config.opt.general.monitor.GeneralMonitorConfigData;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class AniOptConfigItem {
    public OptStrategy defaultActiveOpt;
    public OptStrategy defaultAutoResume;
    public OptStrategy defaultStartOpt;
    public boolean enableMonitor;
    public ArrayList<OneAniOptConfigData> items;
    public GeneralMonitorConfigData stat;
    public boolean totalSwitch;
    public boolean useHardwareLayerOpt;
    public boolean useWindowAsTarget;

    public AniOptConfigItem() {
        this.useHardwareLayerOpt = true;
    }

    public OneAniOptConfigData getItemByResLoadUri(String r6) {
        if (p1.E(r6) == false) goto L6;
        return null;
    L6:
        monitor-enter(a.class);
        ArrayList<OneAniOptConfigData> r2 = this.items;     // Catch: Throwable -> L28
        if (r2 != null) goto L10;
    L26:
        monitor-exit(a.class);     // Catch: Throwable -> L28
        return null;
    L10:
        if (r2.size() <= 0) goto L26;
        Iterator<OneAniOptConfigData> r3 = this.items.iterator();     // Catch: Throwable -> L28
    L13:
        if (r3.hasNext() == false) goto L26;
        OneAniOptConfigData r4 = r3.next();     // Catch: Throwable -> L28
        if (r4 == null) goto L13;
        OptStrategy r5 = r4.resLoad;     // Catch: Throwable -> L28
        if (r5 == null) goto L13;
        if (r5.type <= 0) goto L13;
        AniOptConfigItemMatchData r7 = r4.matchData;     // Catch: Throwable -> L28
        if (r7 == null) goto L13;
        if (p1.k(r6, r7.uri) == false) goto L13;
        monitor-exit(a.class);     // Catch: Throwable -> L28
        return r4;
    L28:
        th = move-exception;
        throw th;
    }

    public OneAniOptConfigData isBaseContextMatched(String r5, String r6, int r7) {
        monitor-enter(a.class);
        ArrayList<OneAniOptConfigData> r1 = this.items;     // Catch: Throwable -> L20
        if (r1 != null) goto L7;
    L17:
        monitor-exit(a.class);     // Catch: Throwable -> L20
        return null;
    L7:
        if (r1.size() <= 0) goto L17;
        Iterator<OneAniOptConfigData> r2 = this.items.iterator();     // Catch: Throwable -> L20
    L10:
        if (r2.hasNext() == false) goto L17;
        OneAniOptConfigData r3 = r2.next();     // Catch: Throwable -> L20
        if (r3 == null) goto L10;
        if (r3.matchBaseContext(r5, r6, r7) == false) goto L10;
        monitor-exit(a.class);     // Catch: Throwable -> L20
        return r3;
    L20:
        th = move-exception;
        throw th;
    }
}
