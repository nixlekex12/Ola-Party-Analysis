package com.yy.hiyo.ktvtool.base.common;

import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;

/* JADX INFO: loaded from: classes8.dex */
public class f {
    private RoomData a;
    private com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> b;

    public f() {
    }

    public com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a() {
        return this.b;
    }

    public RoomData b() {
        return this.a;
    }

    public void c(ChannelPageContext<com.yy.hiyo.channel.cbase.c> r1) {
        this.b = r1;
        this.a = r1.h();
    }
}
