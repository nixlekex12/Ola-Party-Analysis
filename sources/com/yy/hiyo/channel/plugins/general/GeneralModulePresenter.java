package com.yy.hiyo.channel.plugins.general;

import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.general.IGeneralModulePresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.InviteVoiceCallPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.VoiceCallPresenter;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class GeneralModulePresenter extends IGeneralModulePresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
    public GeneralModulePresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.general.IGeneralModulePresenter
    public void jf() {
        if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
        return;
    L5:
        ((InviteVoiceCallPresenter) getPresenter(InviteVoiceCallPresenter.class)).xf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.general.IGeneralModulePresenter
    public void kf(@Nullable Runnable r2) {
        if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
        return;
    L5:
        ((VoiceCallPresenter) getPresenter(VoiceCallPresenter.class)).vf(r2);
    }
}
