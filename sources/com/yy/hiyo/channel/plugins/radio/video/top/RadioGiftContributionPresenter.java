package com.yy.hiyo.channel.plugins.radio.video.top;

import com.yy.hiyo.channel.component.contribution.GiftContributionPresenter;

/* JADX INFO: loaded from: classes7.dex */
public class RadioGiftContributionPresenter extends GiftContributionPresenter {
    public RadioGiftContributionPresenter() {
    }

    public void Hf(boolean r2) {
        if (r2 == false) goto L6;
        Df(true);
        if (wf() == null) goto L8;
        wf().setVisibility(8);
        return;
    L8:
        return;
    L6:
        Df(false);
        tf(e());
    }

    @Override // com.yy.hiyo.channel.component.contribution.GiftContributionPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r2) {
        super.mo751if(r2);
        if (wf() != null) goto L5;
        return;
    L5:
        Hf(com.yy.hiyo.channel.plugins.radio.i.a.b(getChannel().R2().yf().isVideoMode()));
    }
}
