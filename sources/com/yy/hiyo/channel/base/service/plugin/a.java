package com.yy.hiyo.channel.base.service.plugin;

import androidx.annotation.Nullable;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.plugins.c;
import com.yy.hiyo.channel.base.bean.x;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.service.plugin.a$a, reason: collision with other inner class name */
    public interface InterfaceC1217a {
        void onError(int r1, String r2);

        void onSuccess();
    }

    public interface b {
        void JI(boolean r1, ChannelDetailInfo r2, x r3);

        void fh(String r1, ChannelPluginData r2);

        void n9(String r1, boolean r2);

        void q5(String r1, ChannelPluginData r2, ChannelPluginData r3);
    }

    void Dc(@Nullable InterfaceC1217a r1);

    void Oc(com.yy.base.callback.a<com.yy.hiyo.channel.base.bean.plugins.b> r1);

    void Y2(b r1);

    void k1(b r1);

    void kf(boolean r1, com.yy.base.callback.a<Boolean> r2);

    void s6(c r1, InterfaceC1217a r2);

    void v0(com.yy.base.callback.a<Boolean> r1);

    ChannelPluginData yf();
}
