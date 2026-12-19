package com.yy.appbase.unifyconfig.config;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SceneOptConfigItem {
    public boolean aggregationSwitch;
    public int aggregationThreshold;
    public int discardMinRemain;
    public float discardRatio;
    public boolean discardSwitch;
    public int discardThreshold;
    public int forceClearThreshold;
    public long frequencyInterval;
    public int frequencyTime;
    public boolean isCloseFlyMic;
    public boolean isSimpleAnim;
    public long maxDelayTime;
    public boolean needDelay;
    public int phoneType;
    public float redPacketIntervalGain;
    public String sceneName;
    public boolean stopAllWhenDelay;
    public int thresholdControlTimes;
    public boolean unconventionalSwitchOn;

    public SceneOptConfigItem() {
        this.discardRatio = 0.5f;
        this.discardMinRemain = 5;
        this.redPacketIntervalGain = 1.0f;
    }

    public static boolean isSwitchOnByPhoneType(int r4) {
        int r0 = com.yy.base.g.a();
        if (r4 != 0) goto L6;
        return false;
    L6:
        if (r4 != 1) goto L11;
        if (r0 != 1) goto L25;
        return true;
    L25:
        return false;
    L11:
        if (r4 != 2) goto L17;
        if (r0 == 1) goto L14;
        if (r0 == 2) goto L14;
        return false;
    L14:
        return true;
    L17:
        if (r4 != 3) goto L22;
        if (r0 != 3) goto L27;
        return true;
    L27:
        return false;
    L22:
        if (r4 != 10) goto L24;
        return true;
    L24:
        return false;
    }
}
