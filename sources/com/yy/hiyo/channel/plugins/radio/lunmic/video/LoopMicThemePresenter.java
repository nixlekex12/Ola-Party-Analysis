package com.yy.hiyo.channel.plugins.radio.lunmic.video;

import biz.ChannelCarouselType;
import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.theme.a;
import com.yy.hiyo.channel.plugins.radio.video.RadioThemePresenter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class LoopMicThemePresenter extends RadioThemePresenter {
    public LoopMicThemePresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.RadioThemePresenter
    @NotNull
    protected a pf() {
        ChannelDetailInfo r0 = getChannel().x().a1();
        if (r0 == null) goto L7;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L7;
        Integer r2 = Integer.valueOf(r1.carouselType);
    L8:
        int r3 = ChannelCarouselType.CCT_OFFICIAL.getValue();
        if (r2 != null) goto L12;
    L14:
        int r4 = ChannelCarouselType.CCT_UNION.getValue();
        if (r2 == null) goto L21;
        if (r2.intValue() != r4) goto L21;
        return new a(R.drawable.icon_radio_bg_union, com.yy.hiyo.channel.plugins.radio.lunmic.a.b);
    L21:
        return super.pf();
    L12:
        if (r2.intValue() != r3) goto L14;
        return new a(R.drawable.icon_radio_bg_official, com.yy.hiyo.channel.plugins.radio.lunmic.a.a);
    L7:
        r2 = null;
        goto L8
    }
}
