package com.yy.appbase.unifyconfig.config.opt.net.notify;

import com.yy.base.g;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class NotifyFrequencyConfigItem {
    public int canNotifyListByPhoneType;
    public ArrayList<Integer> canReplaceableUris;
    public int forceClearThreshold;
    public long frequencyTime;
    public String serviceName;
    public int swtichOnByPhoneType;
    public int uri;

    public NotifyFrequencyConfigItem() {
    }

    public static boolean isSwitchOnByPhoneType(int r5) {
        int r0 = g.a();
        if (r5 != 0) goto L6;
        return false;
    L6:
        if (r5 != 1) goto L11;
        if (r0 != 1) goto L27;
        return true;
    L27:
        return false;
    L11:
        if (r5 != 2) goto L17;
        if (r0 == 1) goto L14;
        if (r0 == 2) goto L14;
        return false;
    L14:
        return true;
    L17:
        if (r5 != 3) goto L24;
        if (r0 == 1) goto L21;
        if (r0 == 2) goto L21;
        if (r0 == 3) goto L21;
        return false;
    L21:
        return true;
    L24:
        if (r5 != 10) goto L26;
        return true;
    L26:
        return false;
    }
}
