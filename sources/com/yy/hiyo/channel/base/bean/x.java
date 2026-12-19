package com.yy.hiyo.channel.base.bean;

import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class x {
    public v0 a;
    public ChannelPluginData b;
    public List<m1> c;
    public int d;
    public j e;
    public ChannelUser f;
    public EnterInfo g;
    public boolean h;
    public boolean i;
    public String j;
    public boolean k;

    public x() {
        this.j = "";
    }

    public String toString() {
        String r7 = "";
        if (ChannelDefine.a == false) goto L18;
        StringBuilder r0 = new StringBuilder();
        r0.append("EnterChannelData{pluginData='");
        ChannelPluginData r9 = this.b;
        if (r9 == null) goto L7;
        String r10 = r9.toString();
    L8:
        r0.append(r10);
        r0.append('\'');
        r0.append(", seatList='");
        List<m1> r6 = this.c;
        if (r6 == null) goto L11;
        String r8 = r6.toString();
    L12:
        r0.append(r8);
        r0.append('\'');
        r0.append(", memberInThisChannel='");
        ChannelUser r5 = this.f;
        if (r5 == null) goto L15;
        r7 = r5.toString();
    L15:
        r0.append(r7);
        r0.append('\'');
        r0.append(", useOldRoomStyle='");
        r0.append(this.h);
        r0.append('\'');
        r0.append(", enterInfo='");
        r0.append(this.g);
    L16:
        r0.append('\'');
        r0.append(", lightEffect='");
        r0.append(this.j);
        r0.append('\'');
        r0.append(", seatPattern='");
        r0.append(this.d);
        r0.append('\'');
        r0.append('}');
        return r0.toString();
    L11:
        r8 = "";
        goto L12
    L7:
        r10 = "";
        goto L8
    L18:
        r0 = new StringBuilder();
        r0.append("EnterChannelData{mediaToken='");
        v0 r11 = this.a;
        if (r11 == null) goto L21;
        String r12 = r11.toString();
    L22:
        r0.append(r12);
        r0.append('\'');
        r0.append(", pluginData='");
        ChannelPluginData r13 = this.b;
        if (r13 == null) goto L25;
        String r14 = r13.toString();
    L26:
        r0.append(r14);
        r0.append('\'');
        r0.append(", seatList='");
        List<m1> r15 = this.c;
        if (r15 == null) goto L29;
        String r16 = r15.toString();
    L30:
        r0.append(r16);
        r0.append('\'');
        r0.append(", bannedData='");
        j r17 = this.e;
        if (r17 == null) goto L33;
        String r18 = r17.toString();
    L34:
        r0.append(r18);
        r0.append('\'');
        r0.append(", memberInThisChannel='");
        ChannelUser r19 = this.f;
        if (r19 == null) goto L37;
        r7 = r19.toString();
    L37:
        r0.append(r7);
        r0.append('\'');
        r0.append(", useOldRoomStyle='");
        r0.append(this.h);
        goto L16
    L33:
        r18 = "";
        goto L34
    L29:
        r16 = "";
        goto L30
    L25:
        r14 = "";
        goto L26
    L21:
        r12 = "";
        goto L22
    }
}
