package com.yy.appbase.unifyconfig;

import com.yy.base.g;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class BussinessLogicOptConfigData {
    public int channelSessionDisturbOptOff;
    public int cimMsgFrequencyOptOff;
    public int feedback_upload_type;
    public int heartCallByChannelJoinAndExit;
    public int homeRecylceMsgOptOff;
    public int imageLoadInitOpt;
    public int preloadHomeDataInApplicationOff;
    public int relationRepositoryOptOff;
    public int splashLoadTime;
    public int svgaSoundMaxStreams;
    public int webSameSiteOffAndroid11;
    public int webTokenOptOff;
    public int wsClientTokenUniformityOptOff;

    public BussinessLogicOptConfigData() {
        this.channelSessionDisturbOptOff = -1;
        this.relationRepositoryOptOff = -1;
        this.cimMsgFrequencyOptOff = -1;
        this.homeRecylceMsgOptOff = -1;
        this.wsClientTokenUniformityOptOff = -1;
        this.svgaSoundMaxStreams = -1;
        this.feedback_upload_type = -1;
        if (g.e != 3) goto L5;
        int r1 = 4000;
    L6:
        this.splashLoadTime = r1;
        if (com.yy.base.utils.g.e() == false) goto L9;
        int r2 = 1;
    L10:
        this.imageLoadInitOpt = r2;
        this.heartCallByChannelJoinAndExit = 1;
        this.preloadHomeDataInApplicationOff = -1;
        this.webTokenOptOff = -1;
        this.webSameSiteOffAndroid11 = -1;
        return;
    L9:
        r2 = -1;
        goto L10
    L5:
        r1 = 3000;
        goto L6
    }
}
