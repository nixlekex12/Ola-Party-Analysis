package com.yy.hiyo.channel.component.interactivegame;

import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsInteractiveGamePresenter extends BaseChannelPresenter<b, c<b>> {
    public AbsInteractiveGamePresenter() {
    }

    public abstract void jf(@NotNull BaseImMsg r1);
}
