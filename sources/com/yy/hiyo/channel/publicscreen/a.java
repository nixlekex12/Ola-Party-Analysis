package com.yy.hiyo.channel.publicscreen;

import com.yy.hiyo.channel.base.ChannelDefine;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public final String a;
    public final String b;
    public final int c;

    public a(String r1, String r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public String toString() {
        if (ChannelDefine.a == true) goto L7;
        return "";
    L7:
        return "HideMsgConfig{groupId='" + this.a + "', msgId='" + this.b + "', wType=" + this.c + '}';
    }
}
