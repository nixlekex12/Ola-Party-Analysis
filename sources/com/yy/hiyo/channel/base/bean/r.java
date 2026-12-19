package com.yy.hiyo.channel.base.bean;

import net.ihago.channel.srv.mgr.RobotIns;

/* JADX INFO: loaded from: classes6.dex */
public class r {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public boolean f;
    public String g;
    public String h;
    public String i;
    public String j;
    public int k;
    public boolean l;

    public r() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
    }

    public boolean a() {
        if (this.a.isEmpty() == false) goto L5;
    L12:
        return true;
    L5:
        if (this.c.isEmpty() == true) goto L12;
        if (this.e.isEmpty() == true) goto L12;
        if (this.g.isEmpty() == true) goto L12;
        return false;
    }

    public RobotIns b() {
        return new RobotIns.Builder().tid(this.a).name(this.c).desc(this.d).avatar(this.e).cid(this.j).ttype(this.b).insId(this.g).build();
    }

    public String toString() {
        return "ChannelRobotInfo{robotId='" + this.a + "', ttype='" + this.b + "', robotName='" + this.c + "', detail='" + this.d + "', avatar='" + this.e + "', isAdded=" + this.f + ", instanceId='" + this.g + "', owner='" + this.h + "', ext='" + this.i + "', cid='" + this.j + "', status=" + this.k + ", hasManageRobotAuthority=" + this.l + '}';
    }
}
