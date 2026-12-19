package com.yy.hiyo.channel.plugins.voiceroom.plugin;

import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;

/* JADX INFO: loaded from: classes7.dex */
public class e {
    private d a;
    private final com.yy.base.event.kvo.helper.a b;

    public e(d r2) {
        this.b = new com.yy.base.event.kvo.helper.a(this);
        this.a = r2;
    }

    void a() {
        m.l("PluginKvoDelegate", "onDestroy", new Object[0]);
        this.b.a();
    }

    public void b(ChannelPluginData r4) {
        m.l("PluginKvoDelegate", "onInit", new Object[0]);
        this.b.d(r4);
    }

    @KvoMethodAnnotation(name = "isStarted", sourceClass = ChannelPluginData.class, thread = 1)
    public void onStarted(com.yy.base.event.kvo.b r4) {
        m.l("PluginKvoDelegate", "onStarted: " + r4.o(), new Object[0]);
        this.a.M5(Boolean.TRUE.equals(r4.o()));
    }
}
