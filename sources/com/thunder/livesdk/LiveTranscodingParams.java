package com.thunder.livesdk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class LiveTranscodingParams {
    public HashMap<String, String> extendInfo;
    public String transcodingCofig;
    public HashSet<String> transcodingStreamUrls;
    public ArrayList<LiveTranscoding.TranscodingUser> usersLayout;

    public LiveTranscodingParams() {
        this.usersLayout = new ArrayList();
        this.extendInfo = new HashMap();
    }

    public String extendInfoToString() {
        StringBuffer r0 = new StringBuffer();
        r0.append("extendInfo: ");
        Iterator<String> r1 = this.extendInfo.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        String r2 = r1.next();
        r0.append("[" + r2 + "->" + this.extendInfo.get(r2) + "], ");
        goto L4
    L7:
        return r0.toString();
    }

    public String userToString() {
        StringBuffer r0 = new StringBuffer();
        r0.append("user List: ");
        Iterator<LiveTranscoding.TranscodingUser> r1 = this.usersLayout.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        LiveTranscoding.TranscodingUser r2 = r1.next();
        r0.append("channel :" + r2.roomId);
        r0.append("uid: " + r2.uid);
        r0.append("layoutx :" + String.valueOf(r2.layoutX));
        r0.append("layoutY :" + String.valueOf(r2.layoutY));
        r0.append("layoutw :" + String.valueOf(r2.layoutW));
        r0.append("layouth :" + String.valueOf(r2.layoutH));
        r0.append(" ### ");
        goto L4
    L7:
        return r0.toString();
    }
}
