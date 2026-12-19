package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter;

import android.annotation.SuppressLint;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AssistChannelTLCornerActPresenter extends ChannelTLCornerActPresenter {
    public AssistChannelTLCornerActPresenter() {
    }

    @Override // com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    @SuppressLint({"MissingSuperCall"})
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        m.l("AssistChannelTLCornerActPresenter", "AssistGamePlugin no need show!!!", new Object[0]);
    }
}
