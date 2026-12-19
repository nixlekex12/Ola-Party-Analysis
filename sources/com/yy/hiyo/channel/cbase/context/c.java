package com.yy.hiyo.channel.cbase.context;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.n;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.t;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.mvp.base.h;

/* JADX INFO: loaded from: classes6.dex */
public interface c<PAGE extends com.yy.hiyo.channel.cbase.c> extends h, n {
    com.yy.hiyo.channel.cbase.context.pagelifecycle.c E5();

    EnterParam F7();

    com.yy.hiyo.mvp.base.b<q> L2();

    void MC();

    ChannelPluginData Nd();

    @NonNull
    e0 getChannel();

    @Override // com.yy.hiyo.mvp.base.h
    @NonNull
    FragmentActivity getContext();

    com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager();

    m getEnv();

    @Deprecated
    c0 getServiceManager();

    void hA(PAGE r1);

    void ky(com.yy.hiyo.channel.cbase.context.pagelifecycle.c r1);

    t n0();

    void tF(PAGE r1);
}
