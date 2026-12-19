package com.yy.pushsvc.receiver;

import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class PushCallbackBundle {
    public final String action;
    public String channel;
    public Map<String, String> extra;
    public byte[] msgBody;
    public final long msgId;
    public int notificationType;

    public PushCallbackBundle(String r1, long r2) {
        this.action = r1;
        this.msgId = r2;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("PushCallbackBundle{action='");
        r0.append(this.action);
        r0.append('\'');
        r0.append(", msgBody=");
        byte[] r2 = this.msgBody;
        int r3 = 0;
        if (r2 != null) goto L5;
        int r4 = 0;
    L6:
        r0.append(r4);
        r0.append(", msgId=");
        r0.append(this.msgId);
        r0.append(", channel='");
        r0.append(this.channel);
        r0.append('\'');
        r0.append(", extra=");
        Map<String, String> r1 = this.extra;
        if (r1 == null) goto L10;
        r3 = r1.size();
    L10:
        r0.append(r3);
        r0.append(", notificationType=");
        r0.append(this.notificationType);
        r0.append('}');
        return r0.toString();
    L5:
        r4 = r2.length;
        goto L6
    }
}
