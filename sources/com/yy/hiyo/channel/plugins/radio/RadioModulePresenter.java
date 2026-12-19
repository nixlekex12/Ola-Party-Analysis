package com.yy.hiyo.channel.plugins.radio;

import com.yy.hiyo.channel.base.bean.b1;
import com.yy.hiyo.channel.base.bean.c1;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.plugins.radio.bottommore.RadioBottomMorePresenter;
import com.yy.hiyo.channel.plugins.radio.fansclub.FansClubPresenter;
import com.yy.hiyo.channel.plugins.radio.screenrecord.CaptureScreenPresenter;
import com.yy.hiyo.channel.plugins.radio.sticker.StickerPresenter;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.RadioLivePresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinMicType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioModulePresenter extends IRadioModulePresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
    public RadioModulePresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void Af() {
        ((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).hg();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void Bf() {
        ((CaptureScreenPresenter) getPresenter(CaptureScreenPresenter.class)).Pf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    @Nullable
    public String Cf() {
        String r0 = ((com.yy.hiyo.channel.plugins.radio.cloudgame.service.a) getChannel().c3(com.yy.hiyo.channel.plugins.radio.cloudgame.service.a.class)).Zh().getStartInfo().b();
        if (kotlin.text.h.C(r0) == false) goto L6;
        return null;
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void Df() {
        ((RadioToolsHelper) getPresenter(RadioToolsHelper.class)).yf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void Ef() {
        ((RadioToolsHelper) getPresenter(RadioToolsHelper.class)).zf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void Ff() {
        ((RadioBottomMorePresenter) getPresenter(RadioBottomMorePresenter.class)).Cf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void Gf(@NotNull b1 r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "paidLiveConfig");
        ((RadioToolsHelper) getPresenter(RadioToolsHelper.class)).Bf(r3, getChannel().R2().yf().isPaidLive(), r4);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void Hf() {
        ((RadioBottomMorePresenter) getPresenter(RadioBottomMorePresenter.class)).Df();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void If() {
        ((StickerPresenter) getPresenter(StickerPresenter.class)).qf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void Jf(boolean r2) {
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Zf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void Kf(boolean r2, @Nullable c1 r3) {
        ((RadioBottomMorePresenter) getPresenter(RadioBottomMorePresenter.class)).Ef(true, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void Lf() {
        ((RadioPresenter) getPresenter(RadioPresenter.class)).cg();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void jf(boolean r2) {
        if (r2 == false) goto L5;
        ((RadioTopBarPresenter) getPresenter(RadioTopBarPresenter.class)).ch();
        return;
    L5:
        ((RadioTopBarPresenter) getPresenter(RadioTopBarPresenter.class)).Qg();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void kf(@NotNull com.yy.base.callback.a<Integer> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (vf() == true) goto L5;
        return;
    L5:
        if (((ChannelPageContext) getMvpContext()).Eb(UserLinkMicPresenter.class) == false) goto L15;
        UserLinkMicPresenter r0 = (UserLinkMicPresenter) ((ChannelPageContext) getMvpContext()).getPresenter(UserLinkMicPresenter.class);
        if (r0.mf() == true) goto L9;
        return;
    L9:
        if (r0.Wf() == JoinMicType.JAT_VIDEO.getValue()) goto L11;
        return;
    L11:
        if (r0.jg() == false) goto L18;
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) ((ChannelPageContext) getMvpContext()).getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(r4);
        return;
    L18:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void lf(boolean r2) {
        ((RadioToolsHelper) getPresenter(RadioToolsHelper.class)).nf(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    @Nullable
    public FansBadgeBean mf() {
        if (((ChannelPageContext) getMvpContext()).Eb(FansClubPresenter.class) == true) goto L5;
        return null;
    L5:
        return ((FansClubPresenter) getPresenter(FansClubPresenter.class)).rf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public int nf() {
        return ((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).Wf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void pf(@NotNull com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Gf(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public boolean qf() {
        if (((ChannelPageContext) getMvpContext()).Eb(FansClubPresenter.class) == true) goto L5;
        return false;
    L5:
        return ((FansClubPresenter) getPresenter(FansClubPresenter.class)).uf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void rf(@NotNull com.yy.hiyo.channel.cbase.module.radio.mask.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        ((RadioToolsHelper) getPresenter(RadioToolsHelper.class)).tf(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public boolean sf() {
        if (((ChannelPageContext) getMvpContext()).Eb(UserLinkMicPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).mf() == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void switchCamera() {
        ((RadioLivePresenter) getPresenter(RadioLivePresenter.class)).switchCamera();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public boolean tf() {
        return ((RadioLivePresenter) getPresenter(RadioLivePresenter.class)).wf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public boolean uf() {
        if (((com.yy.hiyo.channel.plugins.radio.cloudgame.service.a) getChannel().c3(com.yy.hiyo.channel.plugins.radio.cloudgame.service.a.class)).Zh().getStartInfo().a() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public boolean vf() {
        if (((ChannelPageContext) getMvpContext()).Eb(VideoPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((VideoPresenter) getPresenter(VideoPresenter.class)).nf() == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public boolean wf() {
        return ((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).jg();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public boolean xf() {
        if (((ChannelPageContext) getMvpContext()).Eb(VideoPkPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void yf() {
        ((RadioToolsHelper) getPresenter(RadioToolsHelper.class)).vf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter
    public void zf() {
        ((RadioToolsHelper) getPresenter(RadioToolsHelper.class)).wf();
    }
}
