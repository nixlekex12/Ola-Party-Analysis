package com.yy.appbase.web;

import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes5.dex */
public interface e {
    public static final JsMethod.Builder a = null;
    public static final JsMethod b = null;
    public static final JsMethod c = null;
    public static final JsMethod d = null;
    public static final JsMethod e = null;
    public static final JsMethod f = null;
    public static final JsMethod g = null;
    public static final JsMethod h = null;
    public static final JsMethod i = null;
    public static final JsMethod j = null;
    public static final JsMethod k = null;
    public static final JsMethod l = null;
    public static final JsMethod m = null;
    public static final JsMethod n = null;
    public static final JsMethod o = null;
    public static final JsMethod p = null;
    public static final JsMethod q = null;
    public static final JsMethod r = null;
    public static final JsMethod s = null;
    public static final JsMethod t = null;
    public static final JsMethod u = null;
    public static final JsMethod v = null;

    static {
        JsMethod.Builder r0 = JsMethod.newBuilder("channel");
        a = r0;
        b = r0.build("getCurChannelInfo");
        c = r0.build("openPkInviteList");
        d = r0.build("startVideoPkMatch");
        e = r0.build("channelSitDown");
        f = r0.build("sendGiftJoinFansClub");
        g = r0.build("channelAct");
        h = r0.build("openAudioPkInviteList");
        i = r0.build("startAudioPkMatch");
        j = r0.build("getGiftPanelSeatInfo");
        k = r0.build("openEmjioPanel");
        l = r0.build("sendMsgFromH5ToGame");
        m = r0.build("secretCallMatch");
        n = r0.build("secretCallMic");
        o = r0.build("secretCallSpeaker");
        p = r0.build("secretCallPlaySound");
        q = r0.build("createFansClubFinish");
        r = r0.build("getCurChannelSeatInfo");
        s = r0.build("getCurChannelMaster");
        t = r0.build("createAndInvite");
        u = r0.build("getActivityAward");
        v = r0.build("setActivityAward");
    }
}
