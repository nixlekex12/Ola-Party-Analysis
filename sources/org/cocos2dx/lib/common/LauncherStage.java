package org.cocos2dx.lib.common;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes12.dex */
public class LauncherStage {
    public LauncherStage() {
    }

    public static String getStageString(byte r0) {
        switch(r0) {
            case 0: goto L21;
            case 1: goto L19;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L9;
            case 7: goto L7;
            case 8: goto L5;
            default: goto L3;
        };
    L3:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L5:
        return "DESTROYED";
    L7:
        return "DESTROY_START";
    L9:
        return "GAME_RUNNING";
    L11:
        return "START_GAME_FAILED";
    L13:
        return "START_GAME";
    L15:
        return "INIT_FAILURE";
    L17:
        return "INIT_SUCCESS";
    L19:
        return "INIT_START";
    L21:
        return "NONE";
    }
}
