package com.thunder.livesdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderVideoEncodeParamConfiguration {
    public int defPublishMode;
    public List<ThunderVideoEncodeParam> encodeParamList;
    public int playType;

    public ThunderVideoEncodeParamConfiguration() {
        this.defPublishMode = -1;
        this.encodeParamList = new ArrayList();
    }

    public String toString() {
        Iterator<ThunderVideoEncodeParam> r0 = this.encodeParamList.iterator();
        String r1 = "";
    L4:
        if (r0.hasNext() == false) goto L7;
        r1 = r1 + r0.next().toString() + ", ";
        goto L4
    L7:
        return "{ThunderVideoEncodeParamConfiguration playType:" + this.playType + ", defPublishMode:" + this.defPublishMode + ", encodeParamList[" + r1 + "]}";
    }
}
